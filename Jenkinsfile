
pipeline {
    agent any

    environment {
        DOCKER_IMAGE = 'm308/jenkins-docker-demo'
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'Source code is downloaded from GitHub'
            }
        }

        stage('Maven Build and Test') {
            steps {
                echo 'Building Java application and running tests'
                bat 'mvn clean package'
            }
        }

        stage('Docker Image Build') {
            steps {
                echo 'Creating Docker image'
                bat 'docker build -t %DOCKER_IMAGE%:build-%BUILD_NUMBER% .'
            }
        }

        stage('Docker Image Tagging') {
            steps {
                echo 'Tagging Docker image'
                bat 'docker tag %DOCKER_IMAGE%:build-%BUILD_NUMBER% %DOCKER_IMAGE%:latest'
            }
        }

        stage('Push to Docker Hub') {
            steps {
                withCredentials([
                    usernamePassword(
                        credentialsId: 'dockerhub-creds',
                        usernameVariable: 'DOCKER_USERNAME',
                        passwordVariable: 'DOCKER_PASSWORD'
                    )
                ]) {
                    bat '''
                        @echo off
                        echo %DOCKER_PASSWORD% | docker login -u %DOCKER_USERNAME% --password-stdin
                        if errorlevel 1 exit /b 1

                        docker push %DOCKER_IMAGE%:build-%BUILD_NUMBER%
                        if errorlevel 1 exit /b 1

                        docker push %DOCKER_IMAGE%:latest
                        if errorlevel 1 exit /b 1

                        docker logout
                    '''
                }
            }
        }
    }

    post {
        success {
            echo 'Docker image successfully pushed to Docker Hub!'
        }

        failure {
            echo 'Pipeline failed. Check Jenkins Console Output.'
        }
    }
}
