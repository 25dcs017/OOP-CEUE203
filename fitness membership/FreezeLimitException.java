
package club.model;

public class FreezeLimitException extends Exception {

    public FreezeLimitException(int daysLeft) {
        super("Freeze limit exceeded: only "
                + daysLeft + " day(s) left");
    }
}

//javac -d out src/club/model/*.java src/club/app/Main.java
//java -cp out club.app.Main