$ErrorActionPreference = "Stop"

$Root = Split-Path -Parent $MyInvocation.MyCommand.Path
$BuildDir = Join-Path $Root "build"
$LibClasses = Join-Path $BuildDir "classes-lib"
$SampleClasses = Join-Path $BuildDir "classes-sample"
$DistDir = Join-Path $Root "dist"

if (Test-Path $BuildDir) { Remove-Item -Recurse -Force $BuildDir }
if (Test-Path $DistDir) { Remove-Item -Recurse -Force $DistDir }
New-Item -ItemType Directory -Force -Path $LibClasses, $SampleClasses, $DistDir | Out-Null

$LibSources = Get-ChildItem -Path (Join-Path $Root "src") -Recurse -Filter "*.java" | ForEach-Object { $_.FullName }
Write-Host "Compiling $($LibSources.Count) library sources..."
& javac -source 17 -target 17 -d $LibClasses $LibSources
if ($LASTEXITCODE -ne 0) { throw "Library javac failed ($LASTEXITCODE)" }

$UiJar = Join-Path $DistDir "kora-ui.jar"
& jar cf $UiJar -C $LibClasses .
if ($LASTEXITCODE -ne 0) { throw "jar cf kora-ui.jar failed ($LASTEXITCODE)" }

$SampleSources = Get-ChildItem -Path (Join-Path $Root "samples") -Filter "*.java" | ForEach-Object { $_.FullName }
Write-Host "Compiling $($SampleSources.Count) sample sources..."
& javac -source 17 -target 17 -cp $LibClasses -d $SampleClasses $SampleSources
if ($LASTEXITCODE -ne 0) { throw "Sample javac failed ($LASTEXITCODE)" }

# Bundle only the kora.ui classes reachable from LauncherDemoApp for kbc-cli lowering
$Reachable = @(
    "AppBar.class",
    "BoxConstraints.class",
    "Button.class",
    "Color.class",
    "Column.class",
    "Divider.class",
    "FocusManager.class",
    "KoraApp.class",
    "Row.class",
    "Scaffold.class",
    "SnackBar.class",
    "Switch.class",
    "ThemeData.class",
    "UiCanvas.class",
    "UiEvent.class",
    "UiWidget.class"
)
$SampleUiDir = Join-Path $SampleClasses "kora\ui"
New-Item -ItemType Directory -Force -Path $SampleUiDir | Out-Null
foreach ($cls in $Reachable) {
    Copy-Item -Force (Join-Path $LibClasses "kora\ui\$cls") (Join-Path $SampleUiDir $cls)
}

$SampleJar = Join-Path $DistDir "launcher-demo.jar"
& jar cf $SampleJar -C $SampleClasses .
if ($LASTEXITCODE -ne 0) { throw "jar cf launcher-demo.jar failed ($LASTEXITCODE)" }

Write-Host "Built:"
Get-Item $UiJar, $SampleJar | Select-Object Name, Length | Format-Table -AutoSize
