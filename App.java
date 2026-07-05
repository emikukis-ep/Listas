public class App {

    public static void main(String[] args) {

        ArrayList<String> lista = new ArrayList<>();

        lista.agregarElemento("Ana");
        lista.agregarElemento("Luis");
        lista.agregarInicio("Juan");

        System.out.println("Número de elementos: "
                + lista.numElementos());

        System.out.println("Elemento en posición 1: "
                + lista.consultar(1));

        System.out.println("\nRecorriendo la lista:");

        for (String nombre : lista) {
            System.out.println(nombre);
        }

        System.out.println("\nEliminando último elemento...");
        System.out.println("Eliminado: "
                + lista.eliminarElemento());

        System.out.println("\nLista actual:");

        for (String nombre : lista) {
            System.out.println(nombre);
        }
    }
}
