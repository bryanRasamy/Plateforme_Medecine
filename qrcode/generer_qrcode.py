import os
import shutil
import qrcode
import requests
from variable import URL_API, URL_APPLI, CHEMIN_CDN

reponse = requests.get(URL_API+"/api/patients")

if reponse.status_code == 200:
    donnees = reponse.json()

    for p in donnees:
        if "erreur" in p:
            print("Erreur de l'api :", p["erreur"])
            exit(1)

    # Generation des qrcodes manquants
    for p in donnees:
        dossier = CHEMIN_CDN+"/patient/"+str(p["id"])+"/qrcode"
        fichier = dossier+"/"+str(p["id"])+"-qrcode.png"

        if os.path.exists(fichier):
            print("Deja existant :", p["nom"], p["prenom"])
            continue

        os.makedirs(dossier, exist_ok=True)

        img = qrcode.make(URL_APPLI+"/patient/"+str(p["id"]))
        img.save(fichier)
        print("Genere :", p["nom"], p["prenom"])

    # Suppression des dossiers des patients qui ne sont plus dans l'api
    id_patients = [str(p["id"]) for p in donnees]
    dossier_patients = CHEMIN_CDN+"/patient"

    if os.path.exists(dossier_patients):
        for nom_dossier in os.listdir(dossier_patients):
            chemin = dossier_patients+"/"+nom_dossier

            if nom_dossier not in id_patients:
                shutil.rmtree(chemin)
                print("Supprime : patient", nom_dossier)
else:
    print("Erreur :", reponse.status_code)
