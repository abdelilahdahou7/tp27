#!/bin/bash
URL="http://localhost:8080/books/1/borrow"
requests=50

echo "Starting Load Test with $requests requests..."

for ((i=1; i<=requests; i++)); do
   curl -X POST "$URL" &
done

wait
echo "Load Test Completed."
