/**
 * Station at the end of the line. 
 * End station's previous and next should both point to the single 
 * connecting neighbor after makeEnd() is called. 
 */
public class EndStation extends Station{

    public EndStation (String lineColor, String name) {
        super(lineColor, name); 
    }

    /**.
     * After building the line, call makeEnd() on end stations so that both
     * prev and next point to the single neighbor. 
     */
    public void makeEnd(){
        if (prev != null && next == null) {
            next = prev;
        }
        else if (next != null && prev == null) {
            prev = next;
        }
    }

    /**
     * toString based on the unit test
     */
    @Override
    public String toString() {
        String prevName;
        String nextName;

        if (prev == null) {
            prevName = "none";
        }
        else {
            prevName = prev.name;
        }

        if (next == null) {
            nextName = "none";
        }
        else{
            nextName = next.name;
        }

        return "ENDSTATION " + name + ": " + lineColor + " line, in service: "
        + inService + ", previous station: " + prevName + ", next station: " + nextName;
        
    }
}