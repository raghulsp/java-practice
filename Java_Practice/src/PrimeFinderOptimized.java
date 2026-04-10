import java.util.ArrayList; // Import ArrayList class for dynamic array
import java.util.List; // Import List interface for collection operations

public class PrimeFinderOptimized { // Class definition for prime number finder

    public static boolean isPrime(int num) { // Method to check if a number is prime

        if (num <= 1)
            return false; // Numbers ≤ 1 are not prime by definition
        if (num == 2 || num == 3)
            return true; // 2 and 3 are prime (base cases)
        if (num % 2 == 0 || num % 3 == 0)
            return false; // Eliminate even numbers and multiples of 3

        // All primes > 3 are of the form 6k ± 1 (mathematical property)
        for (int i = 5; i * i <= num; i += 6) { // Start at 5, check until √num, increment by 6
            if (num % i == 0 || num % (i + 2) == 0) { // Check both 6k-1 (i) and 6k+1 (i+2)
                return false; // Found a divisor, not prime
            }
        }
        return true; // No divisors found, number is prime
    }

    public static List<Integer> findPrimes(int limit) { // Method to find all primes up to limit
        List<Integer> primes = new ArrayList<>(); // Create empty list to store primes

        if (limit >= 2)
            primes.add(2); // Add 2 if it's within limit (only even prime)
        if (limit >= 3)
            primes.add(3); // Add 3 if it's within limit

        // Check numbers of form 6k±1 (skip 2 and 3, already added)
        for (int i = 5; i <= limit; i += 6) { // Start at 5 (first 6k-1), increment by 6 each iteration
            if (isPrime(i))
                primes.add(i); // Check 6k-1 form, add if prime
            if (i + 2 <= limit && isPrime(i + 2))
                primes.add(i + 2); // Check 6k+1 form, add if prime and within limit
        }

        return primes; // Return list containing all primes found
    }

    public static void main(String[] args) { // Main method - entry point of program
        List<Integer> primes = findPrimes(1000); // Find all primes up to 1000
        System.out.println("Total primes: " + primes.size()); // Print count of primes found

        // Print in formatted rows (10 primes per line)
        for (int i = 0; i < primes.size(); i++) { // Loop through all primes
            System.out.printf("%4d ", primes.get(i)); // Print each prime with 4-char width and space
            if ((i + 1) % 10 == 0)
                System.out.println(); // New line after every 10th prime
        }
    }
}