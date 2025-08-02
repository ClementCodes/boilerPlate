FROM jenkins/jenkins:2.452.1-jdk17

USER root

# --- Installation Docker CLI ---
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


# --- SECTION AJOUTÉE ---
# --- Installation de Docker Compose ---
# On télécharge la dernière version stable de Docker Compose et on la rend exécutable.
RUN curl -L "https://github.com/docker/compose/releases/download/v2.24.5/docker-compose-$(uname -s)-$(uname -m)" -o /usr/local/bin/docker-compose && \
    chmod +x /usr/local/bin/docker-compose
# -------------------------
# --- Création du groupe docker avec le GID hôte ---
ARG DOCKER_GID
RUN CONFLICTING_GROUP=$(getent group ${DOCKER_GID} | cut -d: -f1) && \
    if [ -n "$CONFLICTING_GROUP" ]; then groupdel $CONFLICTING_GROUP; fi && \
    groupadd -g ${DOCKER_GID} docker && \
    usermod -aG docker jenkins

# --- Installation de Maven et Node.js 20 ---
RUN curl -fsSL https://deb.nodesource.com/setup_20.x | bash - && \
    apt-get install -y nodejs maven && \
    apt-get clean

# --- Copie des plugins Jenkins ---
COPY plugins.txt /usr/share/jenkins/ref/plugins.txt
RUN jenkins-plugin-cli --plugin-file /usr/share/jenkins/ref/plugins.txt

# --- Copie de la configuration JCasC ---
COPY casc.yaml /usr/share/jenkins/ref/casc.yaml

# --- Permissions ---
RUN chown -R jenkins:jenkins /usr/share/jenkins/ref

# --- Retour à l'utilisateur Jenkins ---
USER jenkins
