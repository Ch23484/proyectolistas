package proyectolistas;

public class DataTypeExamples {
    public static void ejemploStrings() {
        LinkedList<String> lista = new LinkedList<>(false, false);
        lista.insert("Hola");
        lista.insert("Mundo");
        lista.display();
    }

    public static void ejemploNumeros() {
        LinkedList<Integer> lista = new LinkedList<>(false, false);
        lista.insert(10);
        lista.insert(20);
        lista.insert(30);
        lista.display();
    }

    public static void ejemploContactos() {
        LinkedList<Contact> lista = new LinkedList<>(true, false);
        lista.insert(new Contact("Carlos", "Calle Luna 123", "555-1234"));
        lista.insert(new Contact("María", "Av. Sol 456", "555-5678"));
        lista.display();
    }
}
