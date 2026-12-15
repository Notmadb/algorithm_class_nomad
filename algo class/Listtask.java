
public class Listtask {


static class Node {
int data;
Node next;

Node(int data) {
this.data = data;
this.next = null;
}
}


Node head;


void insertAtBeginning(int data) {
Node newNode = new Node(data);
newNode.next = head;
head = newNode;
}


void insertAtEnd(int data) {
Node newNode = new Node(data);

if (head == null) {
head = newNode;
return;
}

Node current = head;

while (current.next != null) {
current = current.next;
}

current.next = newNode;
}

   
void delete(int key) {
if (head == null) {
System.out.println(key + " not found");
return;
}

  
if (head.data == key) {
head = head.next;
return;
}

Node current = head;

while (current.next != null && current.next.data != key) {
current = current.next;
}


if (current.next == null) {
System.out.println(key + " not found");
return;
}

current.next = current.next.next;
}

void reverse() {
Node previous = null;
Node current = head;
Node nextNode;

while (current != null) {
nextNode = current.next;
current.next = previous;
previous = current;
current = nextNode;
}

head = previous;
}

 
void display() {
Node current = head;

while (current != null) {
System.out.print(current.data + " -> ");
current = current.next;
}

System.out.println("null");
}
public static void main(String[] args) {
Listtask list = new Listtask();


list.insertAtEnd(20);
list.insertAtEnd(30);
list.insertAtBeginning(10);
list.insertAtEnd(40);

System.out.print("List: ");
list.display();


list.delete(10);
System.out.print("Delete 10: ");
list.display();

  
list.delete(30);
System.out.print("Delete 30: ");
list.display();


list.delete(99);
System.out.print("Delete 99: ");
list.display();


list.reverse();
System.out.print("Reversed: ");
list.display();
}
}




