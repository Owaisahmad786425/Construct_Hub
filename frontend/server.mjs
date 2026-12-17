import http from 'node:http';
import {readFileSync} from 'node:fs';

const html = readFileSync(new URL('./index.html',import.meta.url));
const port = 5173;
http.createServer(async (req,res)=>{
  res.setHeader('Cache-Control','no-store');
  if(req.headers.host !== '127.0.0.1:'+port ||
     (req.headers.origin && req.headers.origin !== 'http://'+req.headers.host)){
    res.writeHead(403).end(); return;
  }
  if(req.url==='/'){
    res.writeHead(200,{'Content-Type':'text/html; charset=utf-8'}).end(html); return;
  }
  if(!/^\/users\/(register|login|get\/\d+|update(\/password)?|\d+\/role|all)$/.test(req.url)){
    res.writeHead(404).end(); return;
  }
  try{
    const headers={'Content-Type':'application/json'};
    if(req.headers.authorization) headers.Authorization=req.headers.authorization;
    const reply=await fetch('http://127.0.0.1:8081'+req.url,{
      headers,method:req.method,redirect:'error',signal:AbortSignal.timeout(15000),
      ...(req.method==='GET'?{}:{body:req,duplex:'half'})
    });
    const data=await reply.text();
    res.writeHead(reply.status,{'Content-Type':'application/json'}).end(data);
  }catch{
    res.writeHead(502).end();
  }
}).listen(port,'127.0.0.1',()=>console.log('Construct Hub running at http://127.0.0.1:'+port));
