docker-compose down -v
Write-Host "Cleaning up complete. Starting Instance 1..."
docker-compose up -d --scale book-service=1
Write-Host "Waiting 40s for instance 1 to initialize schema..."
Start-Sleep -Seconds 40

Write-Host "Starting Instance 2..."
docker-compose up -d --scale book-service=2
Write-Host "Waiting 20s for instance 2..."
Start-Sleep -Seconds 20

Write-Host "Starting Instance 3..."
docker-compose up -d --scale book-service=3
Write-Host "Waiting 20s for instance 3..."
Start-Sleep -Seconds 20

docker ps
Write-Host "Startup Sequence Complete."
