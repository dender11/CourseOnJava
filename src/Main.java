public class Main {

    public static void main(String[] args) {
        Address address = new Address("Omsk", "Lenina");

        Person person = new Person("Danila", 25, address);

        System.out.println("Initial person:");
        System.out.println(person);

        address.setCity("Moscow");

        System.out.println("\nAfter changing original address:");
        System.out.println(person);

        Address personAddress = person.getAddress();
        personAddress.setCity("Saint Petersburg");

        System.out.println("\nAfter changing address returned by getter:");
        System.out.println(person);
    }
}