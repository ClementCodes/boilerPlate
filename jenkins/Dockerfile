# MODIFICATION 1 : Utilisation de la version LTS (Long-Term Support) de Jenkins
FROM jenkins/jenkins:lts-jdk17

USER root

# --- Installation Docker CLI (Méthode moderne et officielle) ---
RUN apt-get update && \
    apt-get install -y ca-certificates curl && \
    install -m 0755 -d /etc/apt/keyrings && \
    curl -fsSL https://download.docker.com/linux/debian/gpg -o /etc/apt/keyrings/docker.asc && \
    chmod a+r /etc/apt/keyrings/docker.asc && \
    echo \
      "deb [arch=$(dpkg --print-architecture) signed-by=/etc/apt/keyrings/docker.asc] https://download.docker.com/linux/debian \
      $(. /etc/os-release && echo "$VERSION_CODENAME") stable" | \
      tee /etc/apt/sources.list.d/docker.list > /dev/null && \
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
