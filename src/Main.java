import models.AgeComparator;
import models.Person;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import static java.util.Comparator.comparing;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        List<Person> lista = new ArrayList<>();
        lista.add(new Person("Vasile", 15 ));
        lista.add(new Person("Marin", 20));
        lista.add(new Person("Ion", 10));

        //pentru a crea un Comparator am nevoie de a crea o clasa aparte
        lista.sort(new AgeComparator());
        System.out.println(lista);

        List<Person> lista2 = new ArrayList<>();
        lista2.add(new Person("Ioana", 15 ));
        lista2.add(new Person("Ana", 20));
        lista2.add(new Person("Marina", 10));

        lista2.sort(new Comparator<Person>() {
            @Override
            public int compare(Person p1, Person p2) {
                return Integer.compare(p1.age, p2.age) ;
            }
        });

        List<Person> lista3 = new ArrayList<>();
        lista3.add(new Person("Cora", 15 ));
        lista3.add(new Person("Andei", 20));
        lista3.add(new Person("Marin2", 10));

        //LamdaExpresion
        lista3.sort((p1, p2 ) -> Integer.compare(p1.age, p2.age));

        //mai scurta sintax Shugger
        lista3.sort(Comparator.comparing((p1->p1.name) ));

        System.out.println(lista3);


    }
}