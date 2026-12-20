
class Contact {
    String name;
    String number;

    void show() {
        System.out.println(name + ": " + number);
    }
}

public class PhoneBook {
    public static void main (String[] args) {
        Contact[] book = new Contact[5];
        System.out.println(book[0]);
        book[0] = new Contact();
        book[0].name = "Contact 1";
        book[0].number = "9999999999";
        book[1] = new Contact();
        book[1].name = "Contact 2";
        book[1].number = "1111111111";
        book[2] = new Contact();
        book[2].name = "Contact 3";
        book[2].number = "4444444444";

        for (int i = 0; i < 5; i++) {
            if (book[i] == null) {
                System.out.println("There is no contact saved.");
            } else {
                book[i].show();
            }
        }

        Contact c = book[0];
        c.number = "8888888888";
        book[0].show();

        Contact d = book[1];
        book[4] = d;
        book[4].name = "Contact 4";
        book[4].number = "5555555555";
        book[4].show();
    }
}