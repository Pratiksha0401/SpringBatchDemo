#!/bin/bash

OUTPUT_DIR="uploads"
FILE="$OUTPUT_DIR/employee.csv"

mkdir -p $OUTPUT_DIR
rm -f $FILE

echo "id,name,email" >> $FILE

TOTAL=1000000   # change to 10M if needed

for (( i=1; i<=TOTAL; i++ ))
do
  if (( i % 10 == 0 )); then
    echo "$i,,missingname@test.com" >> $FILE
  elif (( i % 15 == 0 )); then
    echo "$i,User$i," >> $FILE
  elif (( i % 20 == 0 )); then
    echo "$i,User$i,invalidemail" >> $FILE
  elif (( i % 25 == 0 )); then
    echo "$i,   User$i   ,   user$i@test.com   " >> $FILE
  else
    echo "$i,User$i,user$i@test.com" >> $FILE
  fi
done

echo "CSV generated at: $FILE"