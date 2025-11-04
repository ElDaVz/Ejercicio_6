package ejercicio_6;

public class Main {
    public static void main(String[] args) {
        ConsoleView vista = new ConsoleView();

        Controller c = new Controller(vista);
        c.init();
    }
}
