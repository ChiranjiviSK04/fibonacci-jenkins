
cat > Jenkinsfile <<'EOF'
pipeline {
    agent any

    tools {
        maven 'Maven-3.10'
    }

    environment {
        DOCKER_REPO = 'chiranjivisk04/fibonacci'
    }

    stages {
        stage('Build and Test') {
            steps {
                sh 'mvn clean package'
            }
            post {
                always {
                    junit allowEmptyResults: true,
                          testResults: 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('Build Docker Image') {
            steps {
                sh 'docker build -t $DOCKER_REPO:$BUILD_NUMBER .'
            }
        }

        stage('Push Docker Image') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub-credentials',
                    usernameVariable: 'DOCKER_USERNAME',
                    passwordVariable: 'DOCKER_PASSWORD'
                )]) {
                    sh '''
                        echo "$DOCKER_PASSWORD" | docker login -u "$DOCKER_USERNAME" --password-stdin
                        docker push "$DOCKER_REPO:$BUILD_NUMBER"
                        docker logout
                    '''
                }
            }
        }
    }
}
EOF
