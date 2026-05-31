@echo off
echo =======================================================
echo Initiating DecodeLabs Enterprise Architecture Setup...
echo =======================================================
echo.

echo [1/2] Building Spring Boot Backend Structure...
:: Create Backend Directories
mkdir grade-calculator-backend\src\main\java\com\decodelabs\gradecalc\controller
mkdir grade-calculator-backend\src\main\java\com\decodelabs\gradecalc\model
mkdir grade-calculator-backend\src\main\java\com\decodelabs\gradecalc\repository
mkdir grade-calculator-backend\src\main\java\com\decodelabs\gradecalc\service
mkdir grade-calculator-backend\src\main\resources\graphql
mkdir grade-calculator-backend\src\test\java\com\decodelabs\gradecalc

:: Create Backend Files
type nul > grade-calculator-backend\pom.xml
type nul > grade-calculator-backend\src\main\java\com\decodelabs\gradecalc\GradeCalcApplication.java
type nul > grade-calculator-backend\src\main\java\com\decodelabs\gradecalc\controller\GradeController.java
type nul > grade-calculator-backend\src\main\java\com\decodelabs\gradecalc\model\Student.java
type nul > grade-calculator-backend\src\main\java\com\decodelabs\gradecalc\model\StudentMark.java
type nul > grade-calculator-backend\src\main\java\com\decodelabs\gradecalc\repository\StudentRepo.java
type nul > grade-calculator-backend\src\main\java\com\decodelabs\gradecalc\repository\StudentMarkRepo.java
type nul > grade-calculator-backend\src\main\java\com\decodelabs\gradecalc\service\GradeCalcService.java
type nul > grade-calculator-backend\src\main\resources\application.properties
type nul > grade-calculator-backend\src\main\resources\graphql\schema.graphqls

echo Backend created successfully!
echo.

echo [2/2] Building React Frontend Structure...
:: Create Frontend Directories
mkdir grade-calculator-frontend\public
mkdir grade-calculator-frontend\src\components
mkdir grade-calculator-frontend\src\graphql
mkdir grade-calculator-frontend\src\styles

:: Create Frontend Files
type nul > grade-calculator-frontend\package.json
type nul > grade-calculator-frontend\index.html
type nul > grade-calculator-frontend\src\main.jsx
type nul > grade-calculator-frontend\src\App.jsx
type nul > grade-calculator-frontend\src\components\Dashboard.jsx
type nul > grade-calculator-frontend\src\components\StudentInputForm.jsx
type nul > grade-calculator-frontend\src\components\ReportCard.jsx
type nul > grade-calculator-frontend\src\graphql\queries.js
type nul > grade-calculator-frontend\src\styles\global.css

echo Frontend created successfully!
echo.

echo =======================================================
echo Build Complete! You can now start coding.
echo =======================================================
pause