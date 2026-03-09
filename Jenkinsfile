pipeline {
    agent {
        label 'CMP_BUILD_NODE'
    }

    environment {
        SERVICE_NAME = "auth"
        REPO_PREFIX = "one-dac"
        REPO_ADDRESS = "rdrepo.vnpt-technology.vn:8087"
    }

    stages {
        stage('Deploy to Nexus With Hash') {
            when {
                expression { return (env.TAG_NAME==null) }
            }
            steps {
                withCredentials([
                    usernamePassword(credentialsId: 'STC_DAC_NEXUS_ACCESS',
                    usernameVariable: 'username',
                    passwordVariable: 'password')
                ]) {
                    sh "docker build . -t ${REPO_ADDRESS}/${REPO_PREFIX}/${SERVICE_NAME}:${GIT_COMMIT} --build-arg NEXUS_USERNAME=${username} --build-arg NEXUS_PWD=${password} --build-arg SERVICE_NAME=${SERVICE_NAME} --build-arg VERSION=${GIT_COMMIT}"
                    sh "docker login --username ${username} --password ${password} ${REPO_ADDRESS}"
                  	sh "docker push ${REPO_ADDRESS}/${REPO_PREFIX}/${SERVICE_NAME}:${GIT_COMMIT}"

                }
            }
        }

        stage('Deploy to Nexus With Tag') {
            when {
                expression { return (env.TAG_NAME!=null) }
            }
            steps {
                withCredentials([
                    usernamePassword(credentialsId: 'STC_DAC_NEXUS_ACCESS',
                    usernameVariable: 'username',
                    passwordVariable: 'password')
                ]) {
                    sh "docker build . -t ${REPO_ADDRESS}/${REPO_PREFIX}/${SERVICE_NAME}:${TAG_NAME} --build-arg NEXUS_USERNAME=${username} --build-arg NEXUS_PWD=${password} --build-arg SERVICE_NAME=${SERVICE_NAME}"
                    sh "docker login --username ${username} --password ${password} ${REPO_ADDRESS}"
                    sh "docker push ${REPO_ADDRESS}/${REPO_PREFIX}/${SERVICE_NAME}:${TAG_NAME}"
                }
            }
        }
    }
}