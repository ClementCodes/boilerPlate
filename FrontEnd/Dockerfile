# FrontSable/Dockerfile (pour la production)

# ======================================================================
# ÉTAPE 1: BUILD - Utilise une image Node.js pour construire l'application Angular
# ======================================================================
FROM node:20-alpine AS build

WORKDIR /app

# Copier les fichiers de dépendances et les installer
# On profite ici aussi du cache Docker
COPY package*.json ./
RUN npm install

# Copier le reste du code de l'application
COPY . .

# Lancer le build de production d'Angular
RUN npm run build

# ======================================================================
# ÉTAPE 2: SERVE - Utilise une image Nginx très légère pour servir les fichiers statiques
# ======================================================================
FROM nginx:1.25-alpine

# Copier les fichiers statiques générés par le build Angular
# depuis l'étape "build" vers le répertoire par défaut de Nginx
COPY --from=build /app/dist/frontsable/browser /usr/share/nginx/html

# (Optionnel mais recommandé pour les SPAs) Copier une configuration Nginx
# pour que le rechargement des pages fonctionne correctement.
# On verra ça plus tard si besoin.

# Exposer le port 80, qui est le port par défaut de Nginx
EXPOSE 80