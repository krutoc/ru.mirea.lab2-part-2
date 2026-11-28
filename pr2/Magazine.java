package pr2;

public class Magazine implements Printable {
    private String name;

    public Magazine(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public void print() {
        System.out.println("Журнал: " + name);
    }

    public static void printMagazines(Printable[] printable) {
        System.out.println("Список журналов:");

        for (Printable item : printable) {
            if (item instanceof Magazine) {
                Magazine magazine = (Magazine) item;
                System.out.println(magazine.getName());
            }
        }
    }
}
