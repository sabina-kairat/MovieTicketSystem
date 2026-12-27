
public class Viewer extends Person {

    public Viewer(String name, int age) {
        super(name, age);
    }

    @Override
    public void displayInfo() {
        System.out.println("Viewer: " + getName());
        System.out.println("Age: " + getAge());
    }

    @Override
    public String toString() {
        return "Viewer: " + getName()
                + ", Age: " + getAge();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Viewer viewer = (Viewer) obj;

        return getAge() == viewer.getAge()
                && java.util.Objects.equals(
                getName(), viewer.getName()
        );
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(getName(), getAge());
    }
}
