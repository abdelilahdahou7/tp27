$url = "http://localhost:8080/books/1/borrow"
$concurrentRequests = 50
$jobs = @()

Write-Host "Starting Start Load Test with $concurrentRequests requests..."

for ($i = 0; $i -lt $concurrentRequests; $i++) {
    $jobs += Start-Job -ScriptBlock {
        param($url)
        try {
            $response = Invoke-WebRequest -Uri $url -Method Post -ErrorAction Stop
            return "Success: " + $response.StatusCode
        }
        catch {
            return "Error: " + $_.Exception.Message
        }
    } -ArgumentList $url
}

Write-Host "Requests sent. Waiting for completion..."
$results = $jobs | Receive-Job -Wait
$successCount = ($results | Where-Object { $_ -like "Success*" }).Count
$errorCount = ($results | Where-Object { $_ -like "Error*" }).Count

Write-Host "Load Test Completed."
Write-Host "Successful Requests: $successCount"
Write-Host "Failed Requests: $errorCount"

# Verify Stock Consistency
$finalStock = Invoke-RestMethod -Uri "http://localhost:8080/books/1" -Method Get
Write-Host "Final Stock in DB: $($finalStock.stock)"
