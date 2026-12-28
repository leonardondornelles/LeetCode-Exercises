# Compila e roda os testes. Uso: .\run-tests.ps1 [nome-da-pasta]
param([string]$Name = '*')

$javac = $null
if ($env:JAVA_HOME -and (Test-Path "$env:JAVA_HOME\bin\javac.exe")) {
    $javac = "$env:JAVA_HOME\bin\javac.exe"
} else {
    $command = Get-Command javac -ErrorAction SilentlyContinue
    if ($command) { $javac = $command.Source }
}
if (-not $javac) {
    Write-Host 'javac nao encontrado: instale um JDK 9+ e abra um terminal novo.' -ForegroundColor Red
    exit 2
}
# Usa o java do mesmo JDK: o do PATH pode ser um JRE mais antigo.
$java = Join-Path (Split-Path $javac) 'java.exe'

$folders = @(Get-ChildItem "$PSScriptRoot\algorithms" -Directory |
    Where-Object { $_.Name -like $Name -and (Test-Path "$($_.FullName)\SolutionTest.java") })
if ($folders.Count -eq 0) {
    Write-Host "Nenhum teste encontrado para '$Name'." -ForegroundColor Red
    exit 2
}

$utf8 = New-Object System.Text.UTF8Encoding $false
$build = Join-Path ([IO.Path]::GetTempPath()) "leetcode-tests-$PID"
$failed = @()
try {
    foreach ($folder in $folders) {
        Write-Host "`n$($folder.Name)" -ForegroundColor Cyan
        $out = Join-Path $build $folder.Name
        New-Item -ItemType Directory -Force $out | Out-Null

        # Import na mesma linha, para os erros do javac manterem o numero da linha original.
        $code = [IO.File]::ReadAllText("$($folder.FullName)\solution.java")
        [IO.File]::WriteAllText("$out\Solution.java", "import java.util.*; $code", $utf8)

        & $javac -encoding UTF-8 -d $out "$out\Solution.java" "$($folder.FullName)\SolutionTest.java" "$PSScriptRoot\tests\Check.java"
        if ($LASTEXITCODE -eq 0) { & $java -cp $out SolutionTest }
        if ($LASTEXITCODE -ne 0) { $failed += $folder.Name }
    }
} finally {
    if (Test-Path $build) { Remove-Item -Recurse -Force $build }
}

Write-Host ''
if ($failed.Count -gt 0) {
    Write-Host "Falhou: $($failed -join ', ')" -ForegroundColor Red
    exit 1
}
Write-Host "Tudo certo: $($folders.Count) exercicio(s)." -ForegroundColor Green
