#!/bin/bash
echo "Mi terminal (bash) es el proceso $$"
ps -f
sleep 300 &
P=$!
echo "El sleep es el proceso $P"
jobs -l
ps -o pid,ppid,stat,cmd -p $P
kill $P
jobs