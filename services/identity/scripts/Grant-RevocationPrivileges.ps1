$ErrorActionPreference = 'Stop'
# Explicitly scoped operator step; never called by runtime startup or the test runner.
function Require-Env([string]$Name) { $value = [Environment]::GetEnvironmentVariable($Name); if ([string]::IsNullOrWhiteSpace($value)) { throw "$Name is required" }; return $value }
$mysql = Require-Env 'IAS_MYSQL_CLIENT'
$config = '--defaults-extra-file=' + (Require-Env 'IAS_MYSQL_OPTION_FILE')
$expectedDataDir = ((Require-Env 'IAS_MYSQL_DATADIR') -replace '\\','/').TrimEnd('/') + '/'
$check = & $mysql $config --host=127.0.0.1 --port=3307 --database=ias_identity_test --raw --batch --skip-column-names --execute='SELECT @@port,DATABASE(),@@datadir;'
if ($LASTEXITCODE -ne 0 -or ($check -replace '\\','/').Trim() -ne "3307`tias_identity_test`t$expectedDataDir") { throw 'Refusing privilege changes outside dedicated test instance.' }
$credentials = Get-Content -LiteralPath (Require-Env 'IAS_MYSQL_CREDENTIALS_CONFIG') -Raw | ConvertFrom-Json
$app = $credentials.appUser
Remove-Variable credentials
if ($app -notmatch '^[a-zA-Z0-9_]+$') { throw 'Unexpected app account identifier.' }
$sql = "GRANT UPDATE (security_version,row_version,updated_at) ON ias_identity_test.identity_user TO '$app'@'127.0.0.1'; GRANT INSERT ON ias_identity_test.identity_revocation_operation TO '$app'@'127.0.0.1';"
& $mysql $config --host=127.0.0.1 --port=3307 --database=ias_identity_test --execute=$sql
if ($LASTEXITCODE -ne 0) { throw 'Dedicated privilege update failed.' }
Write-Host 'Dedicated revocation privileges applied; no capability grants or users created.'
