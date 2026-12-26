const cacheName='solecito-static-1';
const files=['./','./index.html','./manifest.webmanifest','./icon.svg','./icon-180.png','./icon-192.png','./icon-512.png'];
self.addEventListener('install',e=>e.waitUntil(caches.open(cacheName).then(c=>c.addAll(files)).then(()=>self.skipWaiting())));
self.addEventListener('activate',e=>e.waitUntil(self.clients.claim()));
self.addEventListener('fetch',event=>{
 const url=new URL(event.request.url);
 if(event.request.method!=='GET'||!files.some(f=>new URL(f,self.registration.scope).pathname===url.pathname))return;
 url.search='';
 event.respondWith((async()=>{
   const c=await caches.open(cacheName);
   try{
    const res=await fetch(event.request);
    if(res.ok)await c.put(url.href,res.clone());
    return res;
   }catch{return await c.match(url.href)||Response.error()}
 })());
});
