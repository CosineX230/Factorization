//Stores the prime factor and its multiplicity in one object
public class Pair {
    private int prime;
    private int multiplicity;

    public Pair(int p, int m)
    {
        prime = p;
        multiplicity = m;
    }

    public int getPrime()
    {
        return prime;
    }

    public int getMultiplicity()
    {
        return multiplicity;
    }
}
