public class Main {
    public static void main(String[] args) {
        Author bulgakov = new Author("Mikhail", "Bulgakov");
        Book morphine = new Book("Morphine", 1926, bulgakov);
        System.out.println("morphine.title = " + morphine.title);
        System.out.println("morphine.year = " + morphine.year);
        System.out.println(morphine.getAuthor().getFirstname() + " " + morphine.getAuthor().getLastname());

        Author dostoyevsky = new Author("Fyodor", "Dostoyevsky");
        Book crimeAndPunishment = new Book("Crime and Punishment", 1865, dostoyevsky);
        crimeAndPunishment.setYear(1866);
        System.out.println("crimeAndPunishment.title = " + crimeAndPunishment.title);
        System.out.println("crimeAndPunishment.year = " + crimeAndPunishment.year);
        System.out.println(crimeAndPunishment.getAuthor().firstname + " " + crimeAndPunishment.getAuthor().lastname);
    }
}