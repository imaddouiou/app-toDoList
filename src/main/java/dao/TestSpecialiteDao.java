package dao;

import java.util.List;

public class TestSpecialiteDao {
    public static void main(String[] args) {
        SpecialiteDao dao = new SpecialiteDao();

        // 🔹 Insertion de nouvelles spécialités
        Specialite s1 = new Specialite("DLA", "Développement Logiciel et Applicatif");
        Specialite s2 = new Specialite("RSI", "Réseaux et Systèmes Informatiques");

        dao.add(s1);
        dao.add(s2);

        System.out.println("==> Spécialités ajoutées avec succès !");
        System.out.println(s1);
        System.out.println(s2);

        // 🔹 Recherche par ID
        Specialite s = dao.getById(1);
        if (s != null) {
            System.out.println("\n==> Spécialité trouvée : " + s);
        } else {
            System.out.println("\n❌ Aucune spécialité trouvée avec cet ID !");
        }

        // 🔹 Affichage de toutes les spécialités
        System.out.println("\n==> Liste complète des spécialités :");
        List<Specialite> liste = dao.listAll();
        for (Specialite sp : liste) {
            System.out.println(sp);
        }
    }
}
