
pipeline {

    agent any

    tools {
        jdk 'JDK 21'
        maven 'Maven-3.10.0'
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'Checking out source code'
                checkout scm
            }
        }

        stage('Compile') {
            steps {
                echo 'Compiling Maven project'
                bat 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                echo 'Running JUnit tests'
                bat 'mvn test'
            }
        }

        stage('Package') {
            steps {
                echo 'Packaging Maven project'
                bat 'mvn package'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                echo 'Starting SonarQube Analysis'

                withSonarQubeEnv('SonarQube-Local') {
                    bat 'mvn org.sonarsource.scanner.maven:sonar-maven-plugin:sonar -Dsonar.projectKey=Devopscie2 -Dsonar.projectName=Devopscie2'
                }
            }
        }

        stage('Quality Gate') {
            steps {
                echo 'Checking SonarQube Quality Gate'

                timeout(time: 5, unit: 'MINUTES') {
                    waitForQualityGate abortPipeline: true
                }
            }
        }
    }

    post {

        success {
            echo 'BUILD SUCCESSFUL!'
            echo 'SonarQube Analysis Completed Successfully!'
        }

        failure {
            echo 'BUILD FAILED!'
            echo 'Please check Console Output for errors.'
        }

        always {
            echo 'Jenkins pipeline execution completed.'
        }
    }
}
