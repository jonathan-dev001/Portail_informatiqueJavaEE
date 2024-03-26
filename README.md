******************************************NOS DAOS******************************************************************


1)findAll(): Cette méthode récupère tous les utilisateurs depuis la base de données et les retourne sous forme de liste.

2)findById(int id): Cette méthode récupère un utilisateur spécifique par son ID depuis la base de données et le retourne s'il existe, sinon elle retourne null.

3)findByName(String nom): Cette méthode récupère un utilisateur spécifique par son nom depuis la base de données et le retourne s'il existe, sinon elle retourne null.

4)findByEmail(String email): Cette méthode récupère un utilisateur spécifique par son adresse email depuis la base de données et le retourne s'il existe, sinon elle retourne null.

5)existsByEmailAndPassword(String email, String motDePasse): Cette méthode vérifie si un utilisateur avec l'email et le mot de passe fournis existe dans la base de données, et le retourne s'il existe, sinon elle retourne null.

6)findAllRoles(): Cette méthode récupère tous les rôles depuis la base de données et les retourne sous forme de liste.

7)findAllUsersByRole(String nomRole): Cette méthode récupère tous les utilisateurs ayant un rôle spécifique depuis la base de données et les retourne sous forme de liste.

8)findRoleByName(String nomRole): Cette méthode récupère un rôle spécifique par son nom depuis la base de données et le retourne s'il existe, sinon elle retourne null.

9)ajouterDocument(Document document): Cette méthode ajoute un nouveau document à la base de données.

10)create(Utilisateur utilisateur, String nomRole): Cette méthode crée un nouvel utilisateur dans la base de données avec le rôle spécifié.

11)update(Utilisateur utilisateur): Cette méthode met à jour les informations d'un utilisateur existant dans la base de données.

12)delete(int id): Cette méthode supprime un utilisateur de la base de données en fonction de son ID.

12)findAllDocuments(): Cette méthode récupère tous les documents depuis la base de données et les retourne sous forme de liste.