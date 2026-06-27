class Pet {
    public String nome;

    public Pet(String nome) {
        this.nome = nome;
    }
}

class Maquina {
    public boolean isOcupado;
    public boolean status;
    public int capacidadeAgua;
    public int capacidadeShampoo;
    public Pet pet;

    public Maquina() {
        this.pet = null;
        this.isOcupado = false;
        this.capacidadeAgua = 30;
        this.capacidadeShampoo = 10;
        this.status = false;
    }

    public String darBanho() {
        if (this.isOcupado) {
            return "Já existe pet no banho..";
        }
        if (this.capacidadeAgua < 10 || this.capacidadeShampoo < 2) {
            return "Capacidade de água ou shampoo insuficiente";
        }
        this.capacidadeAgua -= 10;
        this.capacidadeShampoo -= 2;
        this.status = true;

        return "Dando banho no pet " + this.pet.nome + "!";
    }

    public void abastecerAgua() {
        if (this.capacidadeAgua <= 28) {
            this.capacidadeAgua += 2;
            System.out.println("Máquina abastecida. Litros de agua restantes: " + this.capacidadeAgua);
        } else {
            System.out.println("Máquina já tem a capacidade máxima de água atingida");
        }

    }

    public void abastecerShampoo() {
        if (this.capacidadeShampoo <= 8) {
            this.capacidadeShampoo += 2;
            System.out.println("Máquina abastecida. Litros de shampoo restantes: " + this.capacidadeShampoo);
        } else {
            System.out.println("Máquina já tem a capacidade máxima de shampoo atingida");
        }
    }

    public int verificarAgua() {
        System.out.println("Capacidade de água restante: " + this.capacidadeAgua);
        return this.capacidadeAgua;
    }

    public int verificaShampoo() {
        System.out.println("Capacidade de shampoo restante: " + this.capacidadeShampoo);
        return this.capacidadeShampoo;
    }

    public Boolean banhoOcupado() {
        System.out.println("Banho ocupado: " + this.isOcupado);
        return this.isOcupado;
    }

    public String colocarPet(Pet pet) {
        if (isOcupado) {
            return "A máquina já está ocupada por outro pet.";
        }
        this.pet = pet;
        this.isOcupado = true;
        return "Colocando pet na máquina: " + pet.nome;
    }

    public void retirarPet() {
        System.out.println("Retirando pet da máquina: " + pet.nome);
        this.pet = null;
        if (!this.status && this.isOcupado) {
            limparMaquina();
        }
        this.isOcupado = false;
    }

    public void limparMaquina() {
        System.out.println("Pet retirado sem finalizar limpeza. Limpando máquina..");
        this.capacidadeAgua -= 3;
        this.capacidadeShampoo -= 1;
    }
}

public class Petshop {
    public static void main(String[] args) {
        Maquina maquina = new Maquina();

        Pet gato = new Pet("Frajola");
        Pet cachorro = new Pet("Caramelo");

        System.out.println(maquina.colocarPet(gato));
        System.out.println(maquina.darBanho());
        maquina.retirarPet();

        System.out.println("---");

        System.out.println(maquina.colocarPet(cachorro));
        maquina.retirarPet(); 

        System.out.println("---");

        maquina.verificarAgua();
        maquina.verificaShampoo();
    }
}
