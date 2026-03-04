package fr.nexus.erp;

public class SystemBoot {

    public static boolean checkAccess(int level) {
        if (level < 5) {
            System.out.println("Accès refusé");
            return false;
        }
        System.out.println("Accès autorisé");
        return true;
    }

    public static void printSteps() {
        String[] steps = {"Initialisation", "Connexion DB", "Nettoyage", "Export"};
        for (String s : steps) {
            System.out.println(s);
        }
    }
}
