package com.dels.ui;



public class TerminalUI {
  
    public static final String RESET = "\u001B[0m";
    public static final String GREEN = "\u001B[32m";
    public static final String RED = "\u001B[31m";
    public static final String CYAN = "\u001B[36m";
    public static final String GRAY = "\u001B[90m";

    
    public static void showLoadingScreen() {
        System.out.print(CYAN + "\n[DELS] Inicializando módulos forenses y criptografía...\n" + RESET);
        System.out.print(GRAY + "[" + RESET);
        
        try {
            
            for (int i = 0; i < 30; i++) {
                System.out.print(GREEN + "#" + RESET);
                Thread.sleep(50); 
            }
        } catch (InterruptedException e) {
            System.out.println("Error en la carga.");
        }
        
        System.out.println(GRAY + "] 100% Completado\n" + RESET);
    }

    public static void showBanner() {
        
        String banner = GREEN + """
            ____  ________   _____ 
           / __ \\/ ____/ /  / ___/
          / / / / __/ / /   \\__ \\ 
         / /_/ / /___/ /______/ / 
        /_____/_____/_____/____/  
        """ + RESET;
        
        System.out.println(banner);
        System.out.println(CYAN + "   Digital Evidence Locker System v1.0.0" + RESET);
        System.out.println(GRAY + "   =====================================\n" + RESET);
    }
    
    public static void showMenu() {
        System.out.println(GREEN + "[1]" + RESET + " Agregar Evidencia al Registro");
        System.out.println(GREEN + "[2]" + RESET + " Listar Evidencias en Custodia");
        System.out.println(RED + "[3]" + RESET + " Salir del Sistema");
        System.out.print(CYAN + "\nroot@dels:~# " + RESET); 
    }
    
}
