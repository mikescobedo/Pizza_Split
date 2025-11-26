
public class PizzaSplit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int personas;
        int porcionesPorPizza;
        do {
            System.out.print("Ingrese el número de personas : ");
            personas = sc.nextInt();
        } while (personas <= 0);
        do {
            System.out.print("Ingrese el número de porciones por pizza : ");
            porcionesPorPizza = sc.nextInt();
        } while (porcionesPorPizza <= 0);

        sc.close();
        int pizzas = 1;
        while ((pizzas * porcionesPorPizza) % personas != 0) {
            pizzas++;
        }

        System.out.println("Necesitamos: " + pizzas + " pizzas para las  personas indicadas.");
    }
}