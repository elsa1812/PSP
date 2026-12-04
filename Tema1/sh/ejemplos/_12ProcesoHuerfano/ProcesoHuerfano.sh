#!/bin/bash
bash -c 'sleep 60 & echo "Soy bash $$ y mi hijo sleep es $!"'
ps -o pid,ppid,cmd -C sleep
ps -o pid,cmd -p $(ps -o ppid= -C sleep | head -n 1)
pkill -f "sleep 60"
#pag 49