public class Tester {
    public static void main(String[] args) {
        DoublyLinkedList list = new DoublyLinkedList();
        list.insertAtEnd('C');
        list.insertAtEnd('O');
        list.insertAtEnd('M');
        list.insertAtEnd('P');
        list.insertAtEnd('U');
        list.insertAtEnd('T');
        list.insertAtEnd('E');

        System.out.println("1. Print the contents of the list: " + list);

        list.insertAtBeginning('M');
        System.out.println("2. Insert M at the beginning: " + list);

        list.insertAtEnd('R');
        System.out.println("3. Insert R at the end: " + list);

        list.removeFromBeginning();
        System.out.println("4. Remove from the beginning: " + list);

        list.removeFromEnd();
        System.out.println("5. Remove from the end: " + list);

        list.insertBeforeNode('M', 'P');
        System.out.println("6. Insert M before P: " + list);

        list.insertBeforeNode('H', 'M');
        System.out.println("7. Insert H before M: " + list);

        list.insertBeforeNode('B', 'A');
        System.out.println("8. Insert B before A: " + list);

        list.insertAfterNode('C', 'P');
        System.out.println("9. Insert C after P: " + list);

        list.insertAfterNode('L', 'M');
        System.out.println("10. Insert L after M: " + list);

        System.out.print("11. Remove M: ");
        list.removeGivenNode('M');
        System.out.println(list);

        System.out.print("12. Remove G: ");
        list.removeGivenNode('G');
        System.out.println(list); // i did this because console looked like it was printing the wrong message
        // ignore the extra print statement above

        list.moveToFront('P');
        System.out.println("13. Move P to the front: " + list);

        list.moveToEnd('L');
        System.out.println("14. Move L to the end: " + list);

    }
}

/*

"C:\Users\a s\.jdks\openjdk-23.0.2\bin\java.exe" "-javaagent:C:\Program Files\JetBrains\IntelliJ IDEA 2024.3.3\lib\idea_rt.jar=49768:C:\Program Files\JetBrains\IntelliJ IDEA 2024.3.3\bin" -Dfile.encoding=UTF-8 -Dsun.stdout.encoding=UTF-8 -Dsun.stderr.encoding=UTF-8 -classpath "C:\Users\a s\IdeaProjects\CIS 27 Assignment 2\out\production\CIS 27 Assignment 2" Tester

1. Print the contents of the list: C <-> O <-> M <-> P <-> U <-> T <-> E
2. Insert M at the beginning: M <-> C <-> O <-> M <-> P <-> U <-> T <-> E
3. Insert R at the end: M <-> C <-> O <-> M <-> P <-> U <-> T <-> E <-> R
4. Remove from the beginning: C <-> O <-> M <-> P <-> U <-> T <-> E <-> R
5. Remove from the end: C <-> O <-> M <-> P <-> U <-> T <-> E
6. Insert M before P: C <-> O <-> M <-> M <-> P <-> U <-> T <-> E
7. Insert H before M: C <-> O <-> H <-> M <-> M <-> P <-> U <-> T <-> E
8. Insert B before A: C <-> O <-> H <-> M <-> M <-> P <-> U <-> T <-> E <-> B
9. Insert C after P: C <-> O <-> H <-> M <-> M <-> P <-> C <-> U <-> T <-> E <-> B
10. Insert L after M: C <-> O <-> H <-> M <-> L <-> M <-> P <-> C <-> U <-> T <-> E <-> B
11. Remove M: C <-> O <-> H <-> L <-> M <-> P <-> C <-> U <-> T <-> E <-> B
12. Remove G: Nothing was removed
C <-> O <-> H <-> L <-> M <-> P <-> C <-> U <-> T <-> E <-> B
13. Move P to the front: P <-> C <-> O <-> H <-> L <-> M <-> C <-> U <-> T <-> E <-> B
14. Move L to the end: P <-> C <-> O <-> H <-> M <-> C <-> U <-> T <-> E <-> B <-> L

Process finished with exit code 0


 */
