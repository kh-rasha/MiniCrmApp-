package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.*;

public class App {
    public static void main(String[] args) {
        new App().run();
    }

    private void run() {

        System.out.println("Mini-CRM startat!");
    }
System.out.println ("0) Avsluta");

System.out.println ("Välj: ");
}


private void addCustomer() {
    System.out.print("Kund-id: ");
    String id = in.nextLine();
    System.out.print("Namn: ");
    String name = in.nextLine();
    boolean ok = crm.addCustomer(id, name);
    System.out.println(ok ? "Kund skapad." : "Misslyckades: id finns redan eller ogiltigt.");
}
    }
}