import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Тест LinkedList ===");
        Linkedlist linkedList = new Linkedlist();

        // Добавление элементов
        linkedList.add("A");
        linkedList.add("B");
        linkedList.add("C");
        linkedList.add("D");

        // Печать списка
        System.out.println("Исходный LinkedList:");
        linkedList.print();

        // Получение элемента
        System.out.println("Элемент по индексу 2: " + linkedList.get(2)); // C

        // Удаление элемента
        linkedList.remove(1); // удаляем B
        System.out.println("После удаления элемента с индексом 1:");
        linkedList.print();

        // Удаление первого элемента
        linkedList.remove(0); // удаляем A
        System.out.println("После удаления первого элемента:");
        linkedList.print();

        // Удаление последнего элемента
        linkedList.remove(linkedList.getSize() - 1); // удаляем D
        System.out.println("После удаления последнего элемента:");
        linkedList.print();

        System.out.println("\n=== Тест ArrayList ===");
        Arraylist arrayList = new Arraylist();

        // Добавление элементов
        arrayList.add("X");
        arrayList.add("Y");
        arrayList.add("Z");

        // Печать элементов через get
        System.out.println("Исходный ArrayList:");
        for (int i = 0; i < arrayList.size(); i++) {
            System.out.println(arrayList.get(i));
        }

        // Изменение элемента
        arrayList.set(1, "Y-modified");
        System.out.println("После set(1, 'Y-modified'):");
        for (int i = 0; i < arrayList.size(); i++) {
            System.out.println(arrayList.get(i));
        }

        // Удаление элемента
        arrayList.remove(0); // удаляем X
        System.out.println("После удаления элемента с индексом 0:");
        for (int i = 0; i < arrayList.size(); i++) {
            System.out.println(arrayList.get(i));
        }

        // Очистка списка
        arrayList.clear();
        System.out.println("После clear(), размер ArrayList: " + arrayList.size());


    }
}