#!/bin/bash

# Script pour démarrer l'environnement sur Linux
echo "Lancement de la configuration pour Linux..."
docker-compose -f docker-compose.yml -f docker-compose.linux.yml up --build backend

