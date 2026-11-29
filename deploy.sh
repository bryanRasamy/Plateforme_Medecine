#!/bin/bash

# Définition des variables
APP_NAME="Plateforme_Medecine"
SRC_DIR="src/main/java"
WEB_DIR="src/main/webapp"
BUILD_DIR="build"
LIB_DIR="/home/bryan/Documents/ITU/Tomcat/lib"
TOMCAT_WEBAPPS="/home/bryan/Documents/ITU/Tomcat/webapps"
DATABASE_DIR="src/main/webapp/WEB-INF/lib"
SERVLET_API_JAR="$LIB_DIR/servlet-api.jar:$LIB_DIR/servlet-api.jar:$DATABASE_DIR/*"

# Nettoyage et création du répertoire temporaire
rm -rf $BUILD_DIR
mkdir -p $BUILD_DIR/WEB-INF/classes

# Compilation des fichiers Java avec le JAR des Servlets
find $SRC_DIR -wholename "*/*.java" > sources.txt
javac -parameters -cp $SERVLET_API_JAR -d $BUILD_DIR/WEB-INF/classes @sources.txt
rm sources.txt

# Copier les fichiers web (web.xml, JSP, etc.)
cp -r $WEB_DIR/* $BUILD_DIR/

if [ -d "src/main/ressource" ]; then
    cp -r src/main/ressource/* $BUILD_DIR/WEB-INF/classes/
fi

# Générer le fichier .war dans le dossier build
cd $BUILD_DIR || exit
jar -cvf $APP_NAME.war *
cd ..

# Déploiement dans Tomcat
cp -f $BUILD_DIR/$APP_NAME.war $TOMCAT_WEBAPPS/

echo ""

echo "Déploiement terminé. Redémarrez Tomcat si nécessaire."

echo ""

cd  ~/Documents/ITU/Tomcat/bin/
./shutdown.sh

./startup.sh

