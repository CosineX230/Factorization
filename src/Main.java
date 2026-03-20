

public class Main {
    public static void main(String[] args)
    {
        Window win = new Window();
        CheckList c = new CheckList();
        Input in = new Input();
        Output out = new Output();
        TreeHelper t = new TreeHelper();
        
        Window.addToCheckPanel(CheckList.getBox1());
        Window.addToCheckPanel(CheckList.getBox2());
        Window.addToCheckPanel(CheckList.getBox3());
        Window.addToCheckPanel(CheckList.getBox4());
        Window.addToCheckPanel(CheckList.getButton());

        Window.addToInputPanel(Input.getInput1());
        Window.addToInputPanel(Input.getInput2());
        Window.addToInputPanel(Input.getButton());

        Window.addToOutputPanel(Output.getFactorsField());
        Window.addToOutputPanel(Output.getMultiField());
        Window.addToOutputPanel(Output.getSingleField());

        Window.addToTreePanel(TreeHelper.getGraph());
        Window.setFrameVisible(true);
    }
}