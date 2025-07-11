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

# Create a group with the same GID as the host's docker group
ARG DOCKER_GID
RUN CONFLICTING_GROUP=$(getent group ${DOCKER_GID} | cut -d: -f1) &&     if [ -n "$CONFLICTING_GROUP" ]; then groupdel $CONFLICTING_GROUP; fi &&     groupadd -g ${DOCKER_GID} docker &&     usermod -aG docker jenkins

USER jenkins

# Copy plugins.txt to the correct location for automatic installation by Jenkins
COPY plugins.txt /usr/share/jenkins/ref/plugins.txt