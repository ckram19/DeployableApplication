pipeline {
  agent any
  stages {
    stage('Checkout Code') {
      steps {
        git 'https://github.com/ckram19/DeployableApplication'
      }
    }
    stage('Build') {
      steps {
        bat 'echo "building the app"'
      }
    }
    stage('Test') {
      steps {
        bat 'echo "running tests"'
      }
    }
    stages {
        stage('Run Container') {
            steps {
                script {
                    docker.withRegistry('https://docker.io', '') {
                        bat 'docker run --rm your-repo/DeployableApplication:tag'
                    }
                }
            }
        }
    }
    stage('Deploy Container') {
            steps {
                script {
                    // Stop and remove the existing container if it is already running (ignore errors if it doesn't exist)
                    bat "docker stop %spring-boot-app% 2>nul || exit /b 0"
                    bat "docker rm %spring-boot-app% 2>nul || exit /b 0"

                    // Run the new container in detached mode (-d)
                    bat "docker run -d --name %spring-boot-app% -p 8080:8080 %DeployableApplication%"
                }
            }
        }
  }
}
