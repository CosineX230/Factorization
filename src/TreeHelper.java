import java.awt.Color;
import java.util.ArrayList;
import java.util.Stack;

public class TreeHelper {
    private static GraphDraw graph;
    private static ArrayList<ArrayList<Integer>> treeList;

    public TreeHelper()
    {
        graph = new GraphDraw();
        graph.setSize(700, 450);
        graph.setLocation(25, 25);

        treeList = new ArrayList<ArrayList<Integer>>();
    }
/* 
    public static ArrayList<ArrayList<Integer>> findTreeList(ArrayList<Integer> primes)
    {
        //Use a nested for loop
        //Iterate by multipling every value, then the length / 2, then that length / 2
        //Create a level order tree for which I can use to build the tree
        for(int i = 0; i < Math.log(2) / Math.log(primes.size() + 1); i++)
        //Todo figure out how to round up to the nearest power of 2
        {
            for(int j = 0;)
            //Todo figure out inverse relationship of log to the number of terms in each subarray
            {
                for(int k = 0;)
                //Todo traverse each subarray based on values found in j
                {

                }
            }
        }
    }*/

    public static void buildTree(int num)
    {
        disableTree();

        //factor and Node lists
        ArrayList<Integer> factors = MathFunc.findPrimeFactors(num);
        ArrayList<Node> nextLevel = new ArrayList<>();
        ArrayList<Node> priorLevel = new ArrayList<>();
        ArrayList<Node> finalList = new ArrayList<>();
        ArrayList<Edge> edgeList = new ArrayList<>();
        Stack<Integer> tempList = new Stack<>();

        //calculate tree height
        int length = factors.size();
        System.out.println("Length: " + length);
        while((Math.log(length) / Math.log(2)) % 1 != 0)
        {
            length++;
        }
        int height = (int)(Math.log(length) / Math.log(2)) + 1;
        System.out.println("Height: " + height);

        //if not 2^n number of prime factors, pull out some factors for the next level up
        int fSize = factors.size();
        while(Math.log(fSize) / Math.log(2) % 1 != 0)
        {
            System.out.println(fSize + "  " + factors.size());
            tempList.push(factors.remove(factors.size() - 1));
            fSize += 1;
        }
        //setup lowest level with leaf nodes
        for(int i = 0; i < factors.size(); i++)
        {
            Node n = new Node();
            n.setValue((int)factors.get(i));
            n.setDisplayName(Integer.toString(factors.get(i)));
            n.setColor(Color.RED);
            n.setPosition(new Node.Position((2 * i + 1) * 650 / (int)Math.pow(2, height), (20 + 50 * height)));
            System.out.println("x:" + (2 * i + 1) * 650 / (int)Math.pow(2, height) + "y: " + (20 + 50 * height));
            priorLevel.add(n);
        }
        //Add lowest level to finalList
        for(Node n : priorLevel)
        {
            finalList.add(n);
        }

        //setup next lowest level
        System.out.println("Here");
        for(int i = 0; i < priorLevel.size() - 1; i = i + 2)
        {
            System.out.println("Here");
            Node p1 = priorLevel.get(i);
            System.out.println("Here");
            Node p2 = priorLevel.get(i + 1);
            Node n = new Node();
            int x = p1.getValue() * p2.getValue();
            n.setValue(x);
            n.setDisplayName(Integer.toString(x));
            n.setColor(Color.RED);
            int xPos = (int)((p1.getX() + p2.getX()) / 2);
            int yPos = p1.getY() - 50;
            System.out.println("X)" + xPos + "Y)" + yPos);
            n.setPosition(new Node.Position(xPos, yPos));
            nextLevel.add(n);

            Edge e = new Edge(p1, n);
            Edge e1 = new Edge(p2, n);
            edgeList.add(e);
            edgeList.add(e1);
        }
        

        //if there was not 2^n number of factors, this adds them to the next level
        int space = 0;
        while(!tempList.isEmpty())
        {
            int temp = tempList.pop();
            System.out.println("temp: " + temp);
            System.out.println("yes");
            Node t = new Node();
            t.setValue(temp);
            t.setDisplayName(Integer.toString(temp));
            t.setColor(Color.RED);

            //int size = nextLevel.size();
            //int xChange = nextLevel.get(size - 1).getX() - nextLevel.get(size - 2).getX();
            //t.setPosition(new Node.Position(nextLevel.get(size - 1).getX() + xChange, nextLevel.get(size - 1).getY()));


            int xPos1 = priorLevel.get(priorLevel.size() - 2).getX();
            int xPos2 = priorLevel.get(priorLevel.size() - 1).getX();
            int yPos = priorLevel.get(0).getY();
            int xChange = xPos2 - xPos1;
            t.setPosition(new Node.Position(((2 * xPos2 + 3 * xChange) / 2) + (2 * space * xChange), yPos - 50));

            nextLevel.add(t);
            System.out.println(t.getX() + " " + t.getY());
            space += 1;
        }
        priorLevel.clear();
        for(Node n : nextLevel)
        {
            finalList.add(n);
            priorLevel.add(n);
        }
        
        //all subsequent levels
        while(nextLevel.size() >= 1)
        {
            nextLevel.clear();
            for(int i = 0; i < priorLevel.size() - 1; i = i + 2)
            {
                System.out.println("Here");
                Node p1 = priorLevel.get(i);
                System.out.println("Here");
                Node p2 = priorLevel.get(i + 1);
                Node n = new Node();
                int x = p1.getValue() * p2.getValue();
                n.setValue(x);
                n.setDisplayName(Integer.toString(x));
                n.setColor(Color.RED);
                int xPos = (int)((p1.getX() + p2.getX()) / 2);
                int yPos = p1.getY() - 50;
                System.out.println("X)" + xPos + "Y)" + yPos);
                n.setPosition(new Node.Position(xPos, yPos));
                nextLevel.add(n);

                Edge e = new Edge(p1, n);
                Edge e1 = new Edge(p2, n);
                edgeList.add(e);
                edgeList.add(e1);
            }

            priorLevel.clear();
            for(Node n : nextLevel)
            {
                finalList.add(n);
                priorLevel.add(n);
            }
        }

        for(Edge e : edgeList)
        {
            graph.addEdge(e);
        }

        graph.setNodesList(finalList);
        graph.setVisible(true);
        System.out.println("DONE");
        graph.repaint();
        //TODO create nodes
        //TODO create edges
        //TODO create graph
        //TODO add graph to panel
    }

    public static GraphDraw getGraph()
    {
        return graph;
    }

    public static void disableTree()
    {
        graph.clearNodesList();
        graph.clearEdgeList();
        graph.repaint();
    }
}
