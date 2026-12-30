# Roda os testes das solucoes em Java e Python que existirem.
# Uso: .\run-tests.ps1 [nome-da-pasta] [-Language java|python]
param(
    [string]$Name = '*',
    [ValidateSet('all', 'java', 'python')][string]$Language = 'all'
)

$folders = @(Get-ChildItem "$PSScriptRoot\algorithms" -Directory | Where-Object { $_.Name -like $Name })
$javaFolders = @()
$pythonFolders = @()
if ($Language -ne 'python') {
    $javaFolders = @($folders | Where-Object {
        (Test-Path "$($_.FullName)\solution.java") -and (Test-Path "$($_.FullName)\SolutionTest.java") })
}
if ($Language -ne 'java') {
    $pythonFolders = @($folders | Where-Object {
        (Get-Item "$($_.FullName)\solution.py" -ErrorAction SilentlyContinue).Length -gt 0 -and (Test-Path "$($_.FullName)\solution_test.py") })
}
if ($javaFolders.Count + $pythonFolders.Count -eq 0) {
    Write-Host "Nenhuma solucao com teste encontrada para '$Name' ($Language)." -ForegroundColor Red
    exit 2
}

$failed = @()
$skipped = @()

if ($javaFolders.Count -gt 0) {
    $javac = $null
    if ($env:JAVA_HOME -and (Test-Path "$env:JAVA_HOME\bin\javac.exe")) {
        $javac = "$env:JAVA_HOME\bin\javac.exe"
    } else {
        $command = Get-Command javac -ErrorAction SilentlyContinue
        if ($command) { $javac = $command.Source }
    }

    if (-not $javac) {
        $skipped += 'Java (javac nao encontrado: instale um JDK 9+ e abra um terminal novo)'
    } else {
        # Usa o java do mesmo JDK: o do PATH pode ser um JRE mais antigo.
        $java = Join-Path (Split-Path $javac) 'java.exe'
        $utf8 = New-Object System.Text.UTF8Encoding $false
        $build = Join-Path ([IO.Path]::GetTempPath()) "leetcode-tests-$PID"
        try {
            foreach ($folder in $javaFolders) {
                Write-Host "`n$($folder.Name) [Java]" -ForegroundColor Cyan
                $out = Join-Path $build $folder.Name
                New-Item -ItemType Directory -Force $out | Out-Null

                # Import na mesma linha, para os erros do javac manterem o numero da linha original.
                $code = [IO.File]::ReadAllText("$($folder.FullName)\solution.java")
                [IO.File]::WriteAllText("$out\Solution.java", "import java.util.*; $code", $utf8)

                & $javac -encoding UTF-8 -d $out "$out\Solution.java" "$($folder.FullName)\SolutionTest.java" "$PSScriptRoot\tests\Check.java"
                if ($LASTEXITCODE -eq 0) { & $java -cp $out SolutionTest }
                if ($LASTEXITCODE -ne 0) { $failed += "$($folder.Name) [Java]" }
            }
        } finally {
            if (Test-Path $build) { Remove-Item -Recurse -Force $build }
        }
    }
}

if ($pythonFolders.Count -gt 0) {
    if (-not (Get-Command python -ErrorAction SilentlyContinue)) {
        $skipped += 'Python (comando python nao encontrado)'
    } else {
        foreach ($folder in $pythonFolders) {
            Write-Host "`n$($folder.Name) [Python]" -ForegroundColor Cyan
            & python "$($folder.FullName)\solution_test.py"
            if ($LASTEXITCODE -ne 0) { $failed += "$($folder.Name) [Python]" }
        }
    }
}

Write-Host ''
foreach ($item in $skipped) { Write-Host "Nao rodou: $item" -ForegroundColor Yellow }
if ($failed.Count -gt 0) {
    Write-Host "Falhou: $($failed -join ', ')" -ForegroundColor Red
    exit 1
}
if ($skipped.Count -gt 0) { exit 2 }
Write-Host "Tudo certo: $($javaFolders.Count) em Java, $($pythonFolders.Count) em Python." -ForegroundColor Green
