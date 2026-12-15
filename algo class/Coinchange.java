
import java.util.Arrays;

public class Coinchange {

 
public static void greedyCoins(int[] coins, int amount) {


Arrays.sort(coins);

int totalCoins = 0;

System.out.println("\nAmount: KSh " + amount);

for (int i = coins.length - 1; i >= 0; i--) {

int count = amount / coins[i];

if (count > 0) {
System.out.println(
"KSh " + coins[i] + " : " + count + " coin(s)"
);

totalCoins += count;
amount %= coins[i];
}
}

System.out.println("Total number of coins: " + totalCoins);
}

public static void main(String[] args) {

int[] coins = {1000, 500, 200, 100, 50, 20, 10, 5, 1};

greedyCoins(coins, 1875);

    
greedyCoins(coins, 67);

int[] coins2 = {4, 3, 1};

greedyCoins(coins2, 6);

    
}
}
