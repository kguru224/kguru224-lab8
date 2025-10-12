/**
 * EndStation is a station at the end of a line. The special behavior is
 * that an end station's previous and next should both point to the single
 * connecting neighbor after makeEnd() is called. For example, if an
 * EndStation has a next but no prev, calling makeEnd() makes prev point
 * to the same station as next (and vice versa).
 */
public class EndStation extends Station{

    public EndStation (String lineColor, String name) {
        super(lineColor, name); 
    }

    /**
     * After building the line, call makeEnd() on end stations so that both
     * prev and next point to the single neighbor. Tests rely on this so
     * that printing an end station shows the neighbor in both previous and
     * next positions.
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
     * toString must match the exact test formatting for an end station.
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