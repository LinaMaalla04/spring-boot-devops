pipeline {
    agent any
    environment {
        REGISTRY_IMAGE = 'linamaalla/backend-app:latest'
        NETWORK = 'devops-net'
    }
    stages {
        stage('Checkout') {
            steps { checkout scm }
        }
        stage('Build & Test Maven') {
            steps { sh 'mvn clean package' }
        }
        stage('Docker Build') {
            steps {
                sh 'docker build -t backend-app:latest .'
                sh 'docker tag backend-app:latest $REGISTRY_IMAGE'
            }
        }
        stage('Docker Push') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'dockerhub', usernameVariable: 'DH_USER', passwordVariable: 'DH_PASS')]) {
                    sh 'echo "$DH_PASS" | docker login -u "$DH_USER" --password-stdin'
                    sh 'docker push $REGISTRY_IMAGE'
                }
            }
        }
        stage('Deploy MySQL') {
            steps {
                sh '''
                    docker network create $NETWORK || true
                    docker rm -f mysql || true
                    docker run -d --name mysql --network $NETWORK \
                      -e MYSQL_ROOT_PASSWORD=root -e MYSQL_DATABASE=test_db \
                      -v mysql-data:/var/lib/mysql mysql:8.0
                    for i in $(seq 1 30); do
                      docker exec mysql mysqladmin ping -uroot -proot --silent && break
                      sleep 2
                    done
                '''
            }
        }
        stage('Deploy backend-app') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'dockerhub', usernameVariable: 'DH_USER', passwordVariable: 'DH_PASS')]) {
                    sh 'echo "$DH_PASS" | docker login -u "$DH_USER" --password-stdin'
                    sh '''
                        docker stop backend-app || true
                        docker rm backend-app || true
                        docker pull $REGISTRY_IMAGE
                        docker run -d --name backend-app --network $NETWORK -p 8090:8080 \
                          -e SPRING_DATASOURCE_URL="jdbc:mysql://mysql:3306/test_db?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true" \
                          -e SPRING_DATASOURCE_USERNAME=root -e SPRING_DATASOURCE_PASSWORD=root \
                          $REGISTRY_IMAGE
                    '''
                }
            }
        }
        stage('Verification') {
            steps {
                sh 'sleep 30'
                sh 'docker ps'
                sh 'docker logs backend-app'
            }
        }
    }
}
