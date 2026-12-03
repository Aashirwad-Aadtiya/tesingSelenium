pipeline {
    agent any

    tools {
        // Must match the exact names configured in Manage Jenkins -> Tools
        jdk 'JDK_21'
        maven 'Maven_3'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Compile Tests') {
            steps {
                bat 'mvn clean test-compile'
            }
        }

        stage('Run TestNG Suite') {
            steps {
                bat 'mvn test'
            }
        }
    }

    post {
        always {
            // Parses Surefire/TestNG XML results into Jenkins' Test Result dashboard
            junit '**/target/surefire-reports/*.xml'
        }
    }
}