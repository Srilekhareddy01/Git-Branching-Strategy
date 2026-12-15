pipeline {

    agent any

    tools {
        maven 'Maven3'
    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                sh 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                sh 'mvn test'
            }
        }
		stage('SonarQube') {
            steps {
                sh '''
                mvn org.sonarsource.scanner.maven:sonar-maven-plugin:sonar \
                -Dsonar.host.url=http://host.docker.internal:9000 \
                -Dsonar.token=squ_c9616990be5e2e5c8ad203f4ad2dc665eb1ab327 \
                -Dsonar.projectKey=demoapp
                '''
            }
        }
		stage('Docker Build') {
			steps {
				sh 'docker build -t demoapp:v1 .'
			}
		}
		stage('Deploy') {
			steps {
				sh 'kubectl apply -f k8s/deployment.yaml'
				sh 'kubectl apply -f k8s/service.yaml'
			}
		}
}
}