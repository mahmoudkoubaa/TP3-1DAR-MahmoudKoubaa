TP3-1 — Serveur/Client Java (multi-threaded)
=============================================

Description
-----------
Petit projet Java fournissant :
- `ServerMultiThread` : serveur TCP multithread écoutant sur un port (par défaut 1234).
- `ClientHandler` : thread gérant chaque connexion client; propose un calcul simple (ex: `3 + 4`).
- `Client` : client interactif capable de se connecter au serveur. Il supporte la découverte automatique du serveur sur le LAN.
- `Launcher` : utilitaire pour lancer facilement en mode `server`, `client` ou `both` (serveur en arrière-plan + client).

Prérequis
---------
- Java 11+ (JRE/JDK). Vérifier avec :

```powershell
java -version
```

Compiler
--------
Ouvrir PowerShell dans le dossier `src` et compiler :

```powershell
cd 'C:\Users\<votre_user>\...\TP3-1\src'
javac *.java
```

Si vous souhaitez garder des accents/UTF-8 dans les messages, compilez avec l'encodage :

```powershell
javac -encoding UTF-8 *.java
```

Exécution
---------
Les commandes ci-dessous supposent que vous êtes dans le dossier `src`.

Lancer uniquement le serveur (écoute sur le port 1234 par défaut) :

```powershell
java -cp . Launcher server 1234
```

Lancer uniquement le client (auto-découverte) :

```powershell
java -cp . Launcher client
```

Lancer le client en indiquant explicitement l'IP du serveur :

```powershell
java -cp . Launcher client 192.168.1.42 1234
```

Lancer serveur en arrière-plan puis client localement (sur la même machine) :

```powershell
java -cp . Launcher both
```

Comportement du `Client`
------------------------
- Sans argument (ou avec `auto`) : le client tente `localhost:port` puis effectue une découverte LAN (/24) pour trouver la première machine acceptant une connexion sur le port.
- Avec `host port` : se connecte directement à l'IP/nom d'hôte fourni.

Fichier de démonstration
------------------------
Un fichier `demo_input.txt` existe pour envoyer automatiquement quelques commandes (ex: `3 + 4` puis `exit`). Pour lancer une démonstration non interactive :

```powershell
Get-Content demo_input.txt | java -cp . Launcher both
```

(Remarque : sous PowerShell la syntaxe de redirection `< demo_input.txt` est différente ; l'exemple ci‑dessus passe correctement le contenu au processus.)

Firewall et réseau
------------------
- Assurez-vous que le pare-feu du serveur autorise les connexions TCP sur le port choisi (ex: 1234).
  Exemple pour Windows (exécuter en administrateur) :

```powershell
netsh advfirewall firewall add rule name="Java Server 1234" dir=in action=allow protocol=TCP localport=1234
```

- La découverte automatique suppose un réseau IPv4 de type `/24` (ex: 192.168.1.x). Si votre réseau utilise une autre plage ou plusieurs sous-réseaux, elle peut échouer ; dans ce cas, utilisez l'adresse IP explicite du serveur.

Limitations & améliorations possibles
------------------------------------
- La découverte actuelle effectue un balayage /24 par tentatives TCP. C'est simple mais moins élégant qu'une découverte par broadcast UDP. Si vous voulez, je peux implémenter une découverte basée sur broadcast UDP (serveur écoute/annonce; client envoie broadcast). Cela sera plus rapide et plus fiable sur des LAN classiques.
- Les messages utilisateur dans `ClientHandler` ont été simplifiés pour éviter des problèmes d'encodage sur Windows. Si vous préférez conserver les accents/emoji, utilisez UTF-8 et compilez avec `-encoding UTF-8`.

Contenu du dépôt
----------------
- src/ServerMultiThread.java
- src/ClientHandler.java
- src/Client.java
- src/Launcher.java
- src/demo_input.txt

Contact / suite
----------------
Si vous voulez que j'ajoute :
- une découverte UDP,
- des tests automatisés,
- un script Windows (PowerShell) pour lancer le serveur en tant que service,
faites-le moi savoir et je l'ajouterai.
