#!/bin/bash
# P1 · Lanza tres procesos en segundo plano y espera a todos
echo "Soy el script, mi PID es $$"
sleep 3 &
PID1=$!
sleep 5 &
PID2=$!
sleep 2 &
PID3=$!
echo "Procesos lanzados con PID: $PID1, $PID2 y $PID3"
wait
echo "Todos los procesos hijo han terminado"