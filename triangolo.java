class Triangolo {
    String nome;
    int base;
    int lato;

    TriangoloIsoscele(String nome, int base, int lato) {
        this.nome = nome; 
        this.base = base;
        this.lato = lato;
    }

    double Perimetro() {
        return base + lato + lato;
    }

    double Altezza() {
        return Math.sqrt((lato / lato) - ((base / 2) * (base / 2)));
    }

    double Area() {
        return (base * Altezza()) / 2;
    }
}
