pipeline {
  agent any
  stages {
    stage('Checkout Code') {
      steps {
        git branch: 'master',url: 'https://github.com/ckram19/DeployableApplication.git'
      }
    }
    stage('Build') {
      steps {
        sh 'echo "building the app"'
      }
    }
    stage('Test') {
      steps {
        sh 'echo "running tests"'
      }
    }
    stage('Deploy') {
      steps {
       sh 'echo "Deploying application"'
      }
    }
  }
}
post
{
  success{
  bat 'echo "build successful"'
  }
  failure{
  bat 'echo "build failed"'
  }
}
