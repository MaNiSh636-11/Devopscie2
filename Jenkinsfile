
pipeline {

    agent any

    tools {
        jdk 'JDK 21'
        maven 'Maven-3.10.0'
    }

    stages {

        // 1. Checkout
        stage('Checkout') {
            steps {
                echo 'Checking out source code'
                checkout scm
            }
        }

        // 2. Compile
        stage('Compile') {
            steps {
                echo 'Compiling Maven project'
                bat 'mvn clean compile'
            }
        }

        // 3. Test
        stage('Test') {
            steps {
                echo 'Running JUnit tests'

                script {
                    int testExitCode = bat(
                        script: 'mvn test',
                        returnStatus: true
                    )

                    echo "Maven test exit code: ${testExitCode}"

                    if (testExitCode != 0) {
                        echo 'Some test cases failed. Continuing pipeline.'
                    } else {
                        echo 'All test cases passed.'
                    }
                }

                junit testResults: 'target/surefire-reports/TEST-*.xml',
                      allowEmptyResults: false

                echo 'JUnit test execution completed.'
            }
        }

        // 4. Package
        stage('Package') {
            steps {
                echo 'Packaging Maven project'
                bat 'mvn package -DskipTests'
            }
        }

        // 5. SonarQube Analysis
        stage('SonarQube Analysis') {
            steps {
                echo 'Starting SonarQube Analysis'

                withSonarQubeEnv('SonarQube-Local') {
                    bat 'mvn org.sonarsource.scanner.maven:sonar-maven-plugin:sonar -Dsonar.projectKey=Devopscie2 -Dsonar.projectName=Devopscie2 -DskipTests'
                }
            }
        }

        // 6. Quality Gate
        stage('Quality Gate') {
            steps {
                echo 'Waiting for SonarQube Quality Gate result'

                timeout(time: 10, unit: 'MINUTES') {
                    script {
                        def qg = waitForQualityGate()

                        echo "SonarQube Quality Gate Status: ${qg.status}"

                        if (qg.status != 'OK') {
                            error "Quality Gate Failed: ${qg.status}"
                        }

                        echo 'SonarQube Quality Gate PASSED!'
                    }
                }
            }
        }
    }

    // Post Actions
    post {

        success {
            echo 'BUILD SUCCESSFUL!'
            echo 'TEST EXECUTION COMPLETED!'
            echo 'SONARQUBE ANALYSIS SUCCESSFUL!'
            echo 'QUALITY GATE PASSED!'
        }

        failure {
            echo 'BUILD FAILED!'
            echo 'Please check Console Output for errors.'
        }

        aborted {
            echo 'BUILD ABORTED!'
            echo 'Check SonarQube webhook and Quality Gate status.'
        }

        always {
            echo 'Jenkins pipeline execution completed.'
        }
    }
}
