param(
    [string]$JdkPath
)

# Resolve project root relative to script
$scriptDir = Split-Path -Parent $MyInvocation.MyCommand.Definition
$projectRoot = Resolve-Path (Join-Path $scriptDir "..")
$srcFile = Join-Path $projectRoot "src\AnimalCollectionFE.java"
$binDir = Join-Path $projectRoot "bin"

if ($JdkPath) {
    if (!(Test-Path $JdkPath)) {
        Write-Host "Provided JDK path '$JdkPath' does not exist. Please provide the correct install path." -ForegroundColor Yellow
    } else {
        $env:JAVA_HOME = $JdkPath
        $env:PATH = "$env:JAVA_HOME\bin;$env:PATH"
    }
}

Write-Host "Using java:" -NoNewline; java -version 2>&1 | Select-Object -First 1
Write-Host "Using javac:" -NoNewline; javac -version 2>&1 | Select-Object -First 1

if (!(Test-Path $binDir)) { New-Item -ItemType Directory -Path $binDir | Out-Null }

Write-Host "Compiling $srcFile to $binDir..."
& javac -d $binDir $srcFile
if ($LASTEXITCODE -ne 0) {
    Write-Error "Compilation failed (javac exit code $LASTEXITCODE)."
    exit $LASTEXITCODE
}

Write-Host "Running the program..."
& java -cp $binDir AnimalCollectionFE

