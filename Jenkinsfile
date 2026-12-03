pipeline {
    agent any

    tools {
        // Must match the exact tool names configured in Manage Jenkins -> Tools
        maven 'Maven_3'
        jdk 'JDK_21'
    }

    stages {
        stage('Checkout') {
            steps {
                // Pulls code from the configured SCM repository
                checkout scm
            }
        }

        stage('Build & Compile') {
            steps {
                bat 'mvn clean test-compile'
            }
        }

        stage('Run Selenium Test Suite') {
            steps {
                bat 'mvn test'
            }
        }
    }

    post {
        always {
            // Publishes TestNG/Surefire XML reports in Jenkins UI
            junit '**/target/surefire-reports/*.xml'
        }
    }
}