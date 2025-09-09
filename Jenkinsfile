pipeline {
    agent any
    stages {
    	stage('SonarQube Analysis') {
            steps {
                bat 'mvn clean verify sonar:sonar'
            }
        }        
        stage('Build') {
            steps {
                script {
                    def props = readProperties file: 'src/main/resources/application.properties'
                    def portNumber = props.get('server.port')                    
                    def jobName = env.JOB_NAME                    
                    def pom = readMavenPom file: 'pom.xml'
                    def finalName = pom.build.finalName
                    
                    bat "\"%userprofile%\\Downloads\\Jenkins\\BatchFiles\\Kill_Process.bat\" ${portNumber}"
                    bat 'mvn install'
                    bat "\"%userprofile%\\Downloads\\Jenkins\\BatchFiles\\Deploy_Maven.bat\" ${jobName} ${finalName}"
                }
            }
        }
        //stage('Deploy') {
             //steps {               
            //    bat 'mvn deploy'
          //  }
        //}       
        stage('Wait for Frontend Deployment') {
            steps {
                script {
                    def frontendJob = build job: 'InfyMovie_Angular'
                    frontendJob.join()
                }
            }
        }       
    }
}