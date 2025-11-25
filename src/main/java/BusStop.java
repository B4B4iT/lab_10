public class BusStop {
    String name;
    String oldName;
    double lat;
    double lon;
    String wheelchair;
    Boolean valid;

    @Override
    public String toString() {
        if(!(oldName == null))
            return name+" "+"("+oldName+")"+" "+wheelchair+" "+valid;
        else return name+" "+wheelchair+" "+valid;
    }
}
