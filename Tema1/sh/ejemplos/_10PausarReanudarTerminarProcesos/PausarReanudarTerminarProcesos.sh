#!/bin/bash
#Pausar y reanudar
sleep 300 & P=$!
ps -o pid,stat,cmd -p $P
kill -STOP $P
ps -o pid,stat,cmd -p $P
kill -CONT $P
ps -o pid,stat,cmd -p $P
#Terminar
kill $P
ps -o pid,stat,cmd -p $P
