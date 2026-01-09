pipeline {
    agent any

tools{
       maven 'maven'
     }

    environment {
        APP_NAME = "Framework Project"
        BUILD_ENV = "dev"
    }

    stages {


        stage('Build') {
            steps {
                echo "Building ${APP_NAME}"
                sh 'mvn clean package'
            }
        }

        stage('Regression Automation Test') {
            steps {
                catchError(buildResult: 'SUCCESS', stageResult: 'FAILURE'){
                git 'https://github.com/pratik261089/practice-framework.git'
                sh "mvn clean test -PSmoke -Dbrowser=chrome"
              }
            }
        }

      stage('Publish Extent Report'){
        steps{
                publishhTML([allowMissing: false,
                             alwaysLinkToLastBuild: false,
                             keepAll: true,
                             reportDir: 'test-output',
                             reportFiles: 'frameworkreport.html',
                             reportName: 'HTML Extent Report',
                             reportTitles: ''])
     }

        
    }
}
}