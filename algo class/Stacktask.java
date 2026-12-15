
public class Stacktask {

int capacity = 4;
int[] stack = new int[capacity];
int top = -1;


boolean isEmpty() {
return top == -1;
}

   
void push(int value) {
if (top == capacity - 1) {
System.out.println("Overflow: Cannot push " + value);
return;
}

stack[++top] = value;
}


int pop() {
if (isEmpty()) {
System.out.println("Underflow: Stack is empty");
return -1;
}

return stack[top--];
}

int peek() {
if (isEmpty()) {
System.out.println("Stack is empty");
return -1;
}

return stack[top];
}

public static void main(String[] args) {
Stacktask s = new Stacktask();

        
s.push(5);
s.push(10);
s.push(15);
s.push(20);
s.push(25); 

      
System.out.println("Popped: " + s.pop());
System.out.println("Popped: " + s.pop());

String word = "KENYA";

for (int i = 0; i < word.length(); i++) {
s.push(word.charAt(i));
}

System.out.print("Reversed word: ");

while (!s.isEmpty()) {
System.out.print((char) s.pop());
}

System.out.println();
}
}

