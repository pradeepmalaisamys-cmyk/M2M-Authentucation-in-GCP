

echo Setting Google Cloud Project...
call gcloud config set project spry-byway-430015-d2
if %errorlevel% neq 0 exit /b %errorlevel%

echo Configuring Docker Authentication...
call gcloud auth configure-docker us-east1-docker.pkg.dev
if %errorlevel% neq 0 exit /b %errorlevel%
echo Building Docker image...
docker build -t us-east1-docker.pkg.dev/spry-byway-430015-d2/demo/spring-boot-demo:v4 .
if %errorlevel% neq 0 exit /b %errorlevel%

echo Pushing Docker image to GCloud Artifact Registry...
docker push us-east1-docker.pkg.dev/spry-byway-430015-d2/demo/spring-boot-demo:v4
if %errorlevel% neq 0 exit /b %errorlevel%

echo Build and Push completed successfully!
pause

