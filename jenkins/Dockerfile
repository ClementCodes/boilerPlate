FROM jenkins/jenkins:2.452.1-jdk17

USER root

# Install Docker CLI (votre configuration, qui est correcte)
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

# Create a group with the same GID as the host's docker group (votre configuration, qui est correcte)
ARG DOCKER_GID
RUN CONFLICTING_GROUP=$(getent group ${DOCKER_GID} | cut -d: -f1) && \
    if [ -n "$CONFLICTING_GROUP" ]; then groupdel $CONFLICTING_GROUP; fi && \
    groupadd -g ${DOCKER_GID} docker && \
    usermod -aG docker jenkins

# --- PARTIES CRUCIALES QUE VOUS AVEZ OUBLIÉES ---
# Copie le fichier plugins.txt
COPY plugins.txt /usr/share/jenkins/ref/plugins.txt

# Exécute le script d'installation des plugins
RUN jenkins-plugin-cli --plugin-file /usr/share/jenkins/ref/plugins.txt

# Copie le fichier de configuration "Configuration as Code"
COPY casc.yaml /usr/share/jenkins/ref/casc.yaml
# --- FIN DES PARTIES OUBLIÉES ---

# Assure que les fichiers dans ref/ sont la propriété de l'utilisateur jenkins
RUN chown -R jenkins:jenkins /usr/share/jenkins/ref

# Repasse à l'utilisateur jenkins par défaut pour la sécurité
USER jenkins