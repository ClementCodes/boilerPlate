pipelineJob('pokes-pipeline') {
    definition {
        cpsScm {
            scm {
                git {
                    remote {
                        url('https://gitlab.com/clementwork/pokes.git')
                        credentials('gitlab-token')
                    }
                    branch('*/main')
                }
            }
            scriptPath('Jenkinsfile')
        }
    }
}
