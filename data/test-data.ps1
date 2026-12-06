$total = 10000; $threads = 50
$first   = 'Aarav','Vivaan','Aditya','Arjun','Rohan','Sneha','Priya','Ananya','Isha','Kavya'
$last    = 'Sharma','Patil','Deshmukh','Kulkarni','Joshi','Jadhav','Pawar','Shinde','More','Kale'
$courses = 'full stack','java','python','data science','devops','react','angular','spring boot','aws','ai'

$work = {
    param($from, $to, $first, $last, $courses)
    $r = New-Object System.Random
    $out = New-Object System.Collections.ArrayList
    for ($i = $from; $i -le $to; $i++) {
        $f = $first[$r.Next($first.Count)]; $l = $last[$r.Next($last.Count)]
        $body = @{
            firstName = $f; lastName = $l
            email     = ("{0}.{1}{2}@gmail.com" -f $f, $l, $i).ToLower()
            age       = 18 + $r.Next(23)
            course    = $courses[$r.Next($courses.Count)]
        } | ConvertTo-Json
        $sw = [Diagnostics.Stopwatch]::StartNew()
        try {
            $resp = Invoke-WebRequest -Uri 'http://localhost:8080/api/v1/students' -Method Post `
                    -ContentType 'application/json' -Body $body -UseBasicParsing
            $code = [int]$resp.StatusCode
        } catch {
            $code = if ($_.Exception.Response) { [int]$_.Exception.Response.StatusCode } else { 0 }
        }
        [void]$out.Add([pscustomobject]@{ Code = $code; Ms = $sw.Elapsed.TotalMilliseconds })
    }
    $out
}

$per  = [math]::Ceiling($total / $threads)
$pool = [runspacefactory]::CreateRunspacePool(1, $threads); $pool.Open()
$jobs = @()
$total_sw = [Diagnostics.Stopwatch]::StartNew()
for ($t = 0; $t -lt $threads; $t++) {
    $from = $t * $per + 1; $to = [math]::Min(($t + 1) * $per, $total)
    $ps = [powershell]::Create().AddScript($work).AddArgument($from).AddArgument($to).AddArgument($first).AddArgument($last).AddArgument($courses)
    $ps.RunspacePool = $pool
    $jobs += [pscustomobject]@{ PS = $ps; Handle = $ps.BeginInvoke() }
}
$results = foreach ($j in $jobs) { $j.PS.EndInvoke($j.Handle); $j.PS.Dispose() }
$total_sw.Stop(); $pool.Close()

$ms = $results.Ms | Sort-Object
$n = $ms.Count
"requests=$n errors=$(($results | Where-Object { $_.Code -lt 200 -or $_.Code -ge 300 }).Count) time=$([math]::Round($total_sw.Elapsed.TotalSeconds,1))s throughput=$([math]::Round($n / $total_sw.Elapsed.TotalSeconds)) req/s"
"avg=$([math]::Round(($ms | Measure-Object -Average).Average))ms p50=$([math]::Round($ms[[int]($n*0.5)]))ms p95=$([math]::Round($ms[[int]($n*0.95)]))ms p99=$([math]::Round($ms[[int]($n*0.99)]))ms max=$([math]::Round($ms[$n-1]))ms"
