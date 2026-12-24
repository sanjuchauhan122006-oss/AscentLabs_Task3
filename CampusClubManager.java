
class Member {

    String name;

    Member(String name) {
        this.name = name;
    }

    void display() {
        System.out.println("Member name: " + name);
    }
}

class President extends Member {

    President(String name) {
        super(name);
    }

    void display() {
        super.display();
        System.out.println("Role: President");
        System.out.println("Responsibility: Manage club activities");
        System.out.println("Permission: Approve events");
    }
}

class Treasurer extends Member {

    Treasurer(String name) {
        super(name);
    }

    void display() {
        super.display();
        System.out.println("Role: Treasurer");
        System.out.println("Responsibility: Manage club funds");
        System.out.println("Permission: Manage expenses");
    }
}

class Volunteer extends Member {

    Volunteer(String name) {
        super(name);
    }

    void display() {
        super.display();
        System.out.println("Role: Volunteer");
        System.out.println("Responsibility: Help in club events");
        System.out.println("Permission: Participate in activities");
    }
}

public class CampusClubManager {

    public static void main(String[] args) {

        President p = new President("Sanju");
        Treasurer t = new Treasurer("Riya");
        Volunteer v = new Volunteer("Rahul");

        p.display();
        System.out.println();

        t.display();
        System.out.println();

        v.display();
    }
}
