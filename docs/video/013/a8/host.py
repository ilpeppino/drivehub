import socket,time
with socket.create_server(('127.0.0.1',39183)) as server:
 end=time.monotonic()+1200
 server.settimeout(1200)
 while time.monotonic()<end:
  with server.accept()[0] as client:
   try:
    while time.monotonic()<end:
     client.sendall(b'bench013-A8-738cd91e\n')
     time.sleep(.15)
   except OSError: pass
