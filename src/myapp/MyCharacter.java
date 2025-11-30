package myapp; // KLASA JEST W PAKIECIE MYAPP

public class MyCharacter {

    private String imie;
    private String klasaPostaci;
    private String rasa;
    private int sila;


    public MyCharacter(String imie, String klasaPostaci, String rasa, int sila) {
        this.imie = imie;
        this.klasaPostaci = klasaPostaci;
        this.rasa = rasa;
        this.sila = sila;
    }

    // Metoda do wyświetlania informacji
    @Override
    public String toString() {
        return "--- INFORMACJE O POSTACI ---" +
                "\nImię: " + imie +
                "\nKlasa: " + klasaPostaci +
                "\nRasa: " + rasa +
                "\nSiła: " + sila;
    }
}