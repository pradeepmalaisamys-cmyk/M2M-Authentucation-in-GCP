@echo off
echo Setting Google Cloud Project...
call gcloud config set project project-2-479006
if %errorlevel% neq 0 exit /b %errorlevel%

echo Configuring Docker Authentication...
call gcloud auth configure-docker us-east4-docker.pkg.dev
if %errorlevel% neq 0 exit /b %errorlevel%
echo Building Docker image...
docker build -t us-east4-docker.pkg.dev/project-2-479006/client/spring-boot-demo:v3 .
if %errorlevel% neq 0 exit /b %errorlevel%

echo Pushing Docker image to GCloud Artifact Registry...
docker push us-east4-docker.pkg.dev/project-2-479006/client/spring-boot-demo:v3
if %errorlevel% neq 0 exit /b %errorlevel%

echo Build and Push completed successfully!
pause
