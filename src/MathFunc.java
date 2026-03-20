import java.util.ArrayList;
import java.util.Objects;
public class MathFunc
{
    //Returns true or false if the number is prime
    public static boolean isPrime(int n)
    {
        if(n == 2 || n == 3)
        {
            return true;
        }
        for(int i = 2; i <= n/2; i++)
        {
            if(n % i == 0)
            {
                return false;
            }
        }
        return true;
    }

    //Returns the prime factors in the form of an integer array
    public static ArrayList<Integer> findPrimeFactors(int n)
    {
        ArrayList<Integer> list = new ArrayList<>();
        for(int i = 2; !(isPrime(n)); i++)
        {
            while(n % i == 0 && isPrime(i))
            {
                n /= i;
                list.add(i);
            }
        }
        if(n != 1)
        {
            list.add(n);
        }
        return list;
    }

    //Returns the prime factors and their multiplicities in the form of a Pair array
    public static ArrayList<Pair> findMultiplicity(ArrayList<Integer> factors)
    {
        ArrayList<Pair> list = new ArrayList<>();
        int value = 1;
        int j;
        for(int i = 0; i < factors.size(); i++)
        {
            j = i + 1;
            while(j < factors.size() && Objects.equals(factors.get(i), factors.get(j)))
            {
                value++;
                factors.remove(j);
            }
            list.add(new Pair(factors.get(i), value));
            value = 1;
        }
        return list;
    }

    //Return the square root using the prime factors of a number
    public static int findSquareRoot(ArrayList<Integer> factors)
    {
        int root = 1;
        for(int i = 0; i < factors.size(); i += 2)
        {
            int j = i + 1;
            if(j < factors.size() && Objects.equals(factors.get(i), factors.get(j)))
            {
                root *= factors.get(i);
            }
            else
            {
                return 0;
            }
        }
        return root;
    }

    //Return the greatest common factor of two numbers
    public static int findGCF(ArrayList<Integer> l1, ArrayList<Integer> l2)
    {
        int gcf = 1;
        int i = 0;
        int j = 0;
        while(i < l1.size() && j < l2.size())
        {
            if(Objects.equals(l1.get(i), l2.get(j)))
            {
                gcf *= l1.get(i);
                i++;
                j++;
            }
            else if(l1.get(i) < l2.get(j))
            {
                i++;
            }
            else if(l1.get(i) > l2.get(j))
            {
                j++;
            }
        }
        return gcf;
    }

    //Return the least common multiple of two integers
    public static int findLCM(ArrayList<Integer> l1, ArrayList<Integer> l2)
    {
        int lcm = 1;
        int i = 0;
        int j = 0;
        while(i < l1.size() && j < l2.size())
        {
            if(Objects.equals(l1.get(i), l2.get(j)))
            {
                lcm *= l1.get(i);
                i++;
                j++;
            }
            else if(l1.get(i) < l2.get(j))
            {
                lcm *= l1.get(i);
                i++;
            }
            else if(l1.get(i) > l2.get(j))
            {
                lcm *= l2.get(j);
                j++;
            }
        }
        while(i < l1.size())
        {
            lcm *= l1.get(i);
            i++;
        }
        while(j < l2.size())
        {
            lcm *= l2.get(j);
            j++;
        }
        return lcm;
    }
}