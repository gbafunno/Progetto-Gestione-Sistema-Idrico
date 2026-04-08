public class Main {
    public static void main(String[] args) {
    
        String[] nomi = {"Luca", "Anna", "Marco", "Davide", "Elena"};:

        for (int i = 0; i < nomi.length - 1; i++) {
            for (int j = 0; j < nomi.length - 1 - i; j++) {
                if (nomi[j].compareToIgnoreCase(nomi[j + 1]) > 0) {
                
                    String temp = nomi[j];
                    nomi[j] = nomi[j + 1];
                    nomi[j + 1] = temp;
                }
            }
        }

        System.out.println("Elenco ordinato alfabeticamente:");
        for (int i = 0; i < nomi.length; i++) {
            System.out.println((i + 1) + ") " + nomi[i]);
        }
    }
}
