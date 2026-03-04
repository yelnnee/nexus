package fr.nexus.erp;

public class Main {
    public static void main(String[] args) {

        boolean access = SystemBoot.checkAccess(5);
        if (!access) {
            return;
        }

        SystemBoot.printSteps();
        DataEngine.runPipeline();
    }
}
