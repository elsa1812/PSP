#!/bin/bash
# P1 · Lanza dos procesos en segundo plano y espera solo al primero
echo "Soy el script, mi PID es $$"
sleep 5 & # proceso 1
PID1=$!
sleep 9 & # proceso 2
PID2=$!
echo "Procesos lanzados con PID: $PID1 y $PID2"
wait $PID1
echo "El proceso $PID1 ha terminado (el $PID2 puede seguir en marcha)"