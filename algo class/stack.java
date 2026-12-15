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


