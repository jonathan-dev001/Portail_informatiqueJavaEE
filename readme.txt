On a créer un portail un portail informatique ou les utilisateurs peuvent communiquer, envoyer des 
documents, c'est une application de type MIO. Les visiteurs ont le privilège de visualisé les projets innovatifs
des élèves.








But:L'utilisateur peut se connecter, s'inscrire, déconnecter. Un site qui permet d'envoyer des documents 
entre des utilisateurs (pas encore fonctionnel), c'est seulement l'admin qui a accès a la page d'administration 
pour pouvoir modifier ou supprimer un utilisateur. Une page profil pour visualiser les informations de l'utilisateur connecté 
présentement.





Voici quelque classe et méthodes:









***entite Utilisateur :************************************************************************************************

Constructeurs:

Utilisateur(): Constructeur par défaut.
Utilisateur(String nom, String prenom, String email, String motDePasse, String role): Constructeur pour créer un utilisateur avec les informations de base et un rôle spécifié.
Utilisateur(int id, String nom, String prenom, String email, String motDePasse, Role role): Constructeur pour créer un utilisateur avec un ID, les informations de base et un rôle spécifié.
Getters et setters:

Méthodes pour accéder et modifier les attributs de l'utilisateur : getId(), setId(int id), getNom(), setNom(String nom), getPrenom(), setPrenom(String prenom), getEmail(), setEmail(String email), getMotDePasse(), setMotDePasse(String motDePasse), getRole(), setRole(Role role).
setRoleName(String roleName): Cette méthode n'est pas implémentée et lance une exception indiquant qu'elle n'est pas supportée.
ajouterFichierRecu(Document fichier): Cette méthode permet d'ajouter un fichier reçu à la liste des fichiers reçus par l'utilisateur.

getFichiersRecus(): Cette méthode retourne la liste des fichiers reçus par l'utilisateur.


***Notre Service:************************************************************************************************



Constructeur:

ApplicationService(ApplicationDao dao): Constructeur pour initialiser l'objet ApplicationService avec une instance de ApplicationDao.
Méthodes de récupération de données :

afficherLesUtilisateurs(): Récupère et retourne la liste de tous les utilisateurs à partir de dao.
afficherLesRoles(): Récupère et retourne la liste de tous les rôles à partir de dao.
chercherUtilisateurParNom(String nom): Récupère et retourne un utilisateur par son nom à partir de dao.
chercherUtilisateurParID(int id): Récupère et retourne un utilisateur par son ID à partir de dao.
chercherUtilisateurParEmail(String email): Récupère et retourne un utilisateur par son email à partir de dao.
trierUtilisateursParRole(String nomRole): Récupère et retourne la liste des utilisateurs par un rôle spécifié à partir de dao.
verifierEmailMotDePasse(String email, String motDePasse): Vérifie si un utilisateur avec un email et un mot de passe spécifiés existe dans la base de données à partir de dao.
Méthodes de modification de données :

ajouterUnUtilisateurAvecUnRole(Utilisateur utilisateur, String nomRole): Ajoute un utilisateur avec un rôle spécifié à la base de données à partir de dao.
supprimerUnUtilisateur(int id): Supprime un utilisateur de la base de données en fonction de son ID à partir de dao.
UpdateUnUtilisateur(Utilisateur utilisateur): Met à jour les informations d'un utilisateur dans la base de données à partir de dao.
Autres méthodes :

ajouterDocument(Document document): Ajoute un document à la base de données à partir de dao.
afficherLesDocuments(): Récupère et retourne la liste de tous les documents à partir de dao.