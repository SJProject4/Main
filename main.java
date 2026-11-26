class StartTriangolo {
    public static void main(String args[]){

        Triangolo t1 = new TriangoloIsoscele("primo", 6, 5);
        Triangolo t2 = new TriangoloIsoscele("secondo", 8, 6);
        Triangolo t3 = new TriangoloIsoscele("terzo", 4, 4);

        System.out.println("\n--- STATO DEI TRIANGOLI ---");
        System.out.println("Triangolo " + t1.nome + " - Base: " + t1.base + ", Lato: " + t1.lato +  " | altezza: " + t1.Altezza() +" | Perimetro: " + t1.Perimetro() +" | Area: " + t1.Area());
        System.out.println("Triangolo " + t2.nome + " - Base: " + t2.base + ", Lato: " + t2.lato + " | altezza: " + t2.Altezza() +" | Perimetro: " + t2.Perimetro() +" | Area: " + t2.Area());
        System.out.println("Triangolo " + t3.nome + " - Base: " + t3.base + ", Lato: " + t3.lato + " | altezza: " + t3.Altezza() + " | Perimetro: " + t3.Perimetro() +" | Area: " + t3.Area());

        System.out.println("\n--- CONFRONTO TRA DUE TRIANGOLI ---");
        if (t1.Perimetro() < t2.Perimetro()) {
            System.out.println(t1.nome + " e' piu' piccolo (perimetro minore) di " + t2.nome);
        } else {
            System.out.println(t1.nome + " e' maggiore o uguale a " + t2.nome);
        }

        System.out.println("\n--- IL PIU' PICCOLO ---");
        TriangoloIsoscele minore = t1;

        if (t2.Perimetro() < minore.Perimetro()) { 
            minore = t2;
        }
        if (t3.Perimetro() < minore.Perimetro()) {
            minore = t3;
        }

        System.out.println("Il triangolo minore e': " + minore.nome);
    }
}