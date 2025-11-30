package myapp.testowanie; // KLASA JEST W INNYM PAKIECIE

// Musimy zaimportować klasę, bo jest w innym pakiecie (myapp)
import myapp.MyCharacter;

public class TestCharacter {
    public static void main(String[] args) {

        // Ustawienie wartości odbywa się przez konstruktor
        MyCharacter bohater = new MyCharacter(
                "Artemis",
                "Łucznik",
                "Elf",
                12
        );

        // Wyświetl informacje o osobie na konsoli (użycie metody toString())
        System.out.println("TESTOWANIE KLASY MYCHARACTER:");
        System.out.println(bohater);
    }
}