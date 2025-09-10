public class juca {

    enum State {
        WORKING, EATING, SLEEPING
    }

    private State currentState;
    private int hunger;
    private int fatigue;

    public juca() {
        this.currentState = State.WORKING; // Estado inicial
        this.hunger = 0;
        this.fatigue = 0;
        System.out.println("Hora de ir para o trabalho!");
    }

    public void tick() {
        // Atualiza de acordo com o estado
        switch (currentState) {
            case WORKING:
                hunger += 2;
                fatigue += 5;
                System.out.println("Trabalhando...");
                break;
            case EATING:
                hunger -= 5;
                System.out.println("Comendo...");
                break;
            case SLEEPING:
                hunger += 1;
                fatigue -= 10;
                System.out.println("Dormindo...");
                break;
        }

        // Garante limites inferiores
        hunger = Math.max(hunger, 0);
        fatigue = Math.max(fatigue, 0);

        // Mostra status
        System.out.println("Fome: " + hunger);
        System.out.println("Cansaço: " + fatigue);

        // Decide transição de estados
        switch (currentState) {
            case WORKING:
                if (fatigue > 50) {
                    currentState = State.SLEEPING;
                    System.out.println("Bateu um sono...");
                } else if (hunger > 10) {
                    currentState = State.EATING;
                    System.out.println("Bateu uma fome...");
                }
                break;

            case EATING:
                if (hunger <= 0) {
                    hunger = 0;
                    System.out.println("Ufa! Já estou cheio...");
                    currentState = State.WORKING;
                    System.out.println("Hora de ir para o trabalho!");
                }
                break;

            case SLEEPING:
                if (fatigue <= 0) {
                    fatigue = 0;
                    if (hunger > 10) {
                        currentState = State.EATING;
                        System.out.println("Bateu uma fome...");
                    } else {
                        currentState = State.WORKING;
                        System.out.println("Hora de ir para o trabalho!");
                    }
                }
                break;
        }
    }

    public static void main(String[] args) {
        juca juca = new juca();

        int tickCount = 1;
        while (true) { // loop infinito
            System.out.println("----- Tick " + (tickCount++) + " -----");
            juca.tick();

            try {
                Thread.sleep(2000); // pausa de 2 segundos
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
