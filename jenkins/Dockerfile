FROM jenkins/jenkins:2.452.1-jdk17

USER root

# Install Docker CLI
RUN apt-get update && \
    apt-get install -y apt-transport-https \
                       ca-certificates \
                       curl \
                       gnupg-agent \
                       software-properties-common && \
    curl -fsSL https://download.docker.com/linux/debian/gpg | apt-key add - && \
    add-apt-repository "deb [arch=amd64] https://download.docker.com/linux/debian $(lsb_release -cs) stable" && \
    apt-get update && \
    apt-get install -y docker-ce-cli

# Create docker group if it doesn't exist and add jenkins user to it
RUN groupadd -f docker && usermod -aG docker jenkins

USER jenkins

# Copy plugins.txt to the correct location for automatic installation by Jenkins
COPY plugins.txt /usr/share/jenkins/ref/plugins.txt