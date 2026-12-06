import os
import shutil
import qrcode
import requests
import pika
from variable import URL_API, URL_APPLI, CHEMIN_CDN

conn = pika.BlockingConnection(pika.ConnectionParameters("localhost"))
ch = conn.channel()
ch.queue_declare(queue="qrcode_id", durable=True)

def creerQrcode(ch, method, properties, body):
    reponse = requests.get(URL_API+"/api/patients/"+body.decode())

    if reponse.status_code == 200:
        donnee = reponse.json()

        if "erreur" in donnee:
            print("Erreur de l'api :", donnee["erreur"])
            exit(1)

        # Generation du qrcode
        dossier = CHEMIN_CDN+"/patient/"+str(donnee["id"])+"/qrcode"
        fichier = dossier+"/"+str(donnee["id"])+"-qrcode.png"

        if os.path.exists(fichier):
            print("Deja existant :", donnee["nom"], donnee["prenom"])
            exit(1)

        os.makedirs(dossier, exist_ok=True)

        img = qrcode.make(URL_APPLI+"/patient/"+str(donnee["id"]))
        img.save(fichier)
        print("Genere :", donnee["nom"], donnee["prenom"])
    else:
        print("Erreur :", reponse.status_code)

    ch.basic_ack(delivery_tag=method.delivery_tag)

ch.basic_consume(queue="qrcode_id", on_message_callback=creerQrcode)
ch.start_consuming()