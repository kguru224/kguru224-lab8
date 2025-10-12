import java.util.ArrayList;

/**
 * Station: single stop on the metro line. 
 * Each Station has a line color and a name, it keeps reference to a primary
 * previous station and a primary next station. Subclasses (EndStation,
 * TransferStation) add or modify behavior.))
 *
 */
public class Station{

    // The color/identifier for the line
    protected String lineColor;

    // The name of the station
    protected String name;

    // Whether the station is currently in service (true) or closed (false)
    protected boolean inService;

    // Primary previous and next stations for the line this Station sits on
    protected Station prev;
    protected Station next;

    /**
     * Construct a Station with the given color and name.
     * prev and next default to null (no connections) and the station is
     * initially in service.
     */
    public Station(String color, String name){
        this.lineColor = color;
        this.name = name;
        this.inService = true; 
        this.prev = null;
        this.next = null;
    }

    /**
     * connect this station's next to s and set s.prev to this station.
     * This sets up the primary forward/backward link used on a line.
     */
    public void addNext(Station s) {
        this.next = s;
        if (s != null) {
            s.prev = this;
        }
    }

    /**
     * connect this stations's prev to s and set s.next to this station. 
     */
    public void addPrev (Station s) {
        this.prev = s;
        if (s != null) {
            s.next = this;
        }
    }

    /**
     * returns true if the station is in service.
     */
    public boolean isAvailable() {
        return inService;
    }

    /**
     * flip the inService flag.
     */
    public void switchAvailable() {
        inService = !inService;
    }

    /**
     * convenience method that aliases addNext.
     */
    public void connect(Station s) {
        this.addNext(s);
    }

    /**
     * The format based on the test cases : STATION <Name>: <lineColor> line, in service: <true/false>, previous station: <prevName|none>, next station: <nextName|none>
     */
    @Override
    public String toString() {
        String prevName;
        if (prev == null) {
            prevName = "none";
        }
        else {
            prevName = prev.name;
        }

        String nextName;
        if (next == null) {
            nextName = "none";
        }
        else {
            nextName = next.name;
        }

        String result = "STATION " + name + ": " + lineColor + " line, in service: " + inService + ", previous station: " + prevName + ", next station: " + nextName;
        return result;
    }

    /**
     * Two stations compare equal when both name and lineColor are equal.
     * We override equals(Object) so equality checks work across subclasses
     * (Station, EndStation, TransferStation).
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null) return false;
        if (!(o instanceof Station)) return false;
        Station other = (Station) o;
        if (this.name == null) return other.name == null;
        return this.name.equals(other.name) && ((this.lineColor == null && other.lineColor == null) || (this.lineColor != null && this.lineColor.equals(other.lineColor)));
    }

    /**
     * Count the number of stops between this station and the destination.
     * Implemented using a recursive helper function and a visited list to avoid infine loops.
     *
     * The method returns -1 if no path is found; tests guarantee a path,
     * but defensive return is provided.
     */
    public int tripLength(Station dest) {
        ArrayList<Station> visited = new ArrayList<>();
        int res = tripLengthHelper(dest, visited);
        // If no path found, it will be Integer.MAX_VALUE; return -1 as sentinel
        if (res == Integer.MAX_VALUE) return -1;
        return res;
    }

    /**
     * Recursive helper for tripLength. Strategy:
     * - If current station equals dest -> base case 0
     * - Mark current as visited
     * - Recurse along primary next (if present and not visited)
     * - If this is a TransferStation, also recurse into each transfer station
     * - For each successful recursive path, take min(1 + recursiveResult)
     * - Unmark visited and return min stops or Integer.MAX_VALUE if unreachable
     */
    private int tripLengthHelper(Station dest, ArrayList<Station> visited) {
        if (this.equals(dest)) {
            return 0;
        }

        visited.add(this);
        int stops = Integer.MAX_VALUE; // represent unreachable until proven otherwise

        // Check primary next
        if (next != null && !visited.contains(next)) {
            int temp = next.tripLengthHelper(dest, visited);
            if (temp != Integer.MAX_VALUE) {
                stops = Math.min(stops, 1 + temp);
            }
        }

        // If this station is a transfer station, explore its other transfer connections
        if (this instanceof TransferStation) {
            TransferStation ts = (TransferStation) this;
            for (Station s : ts.otherStations) {
                if (!visited.contains(s)) {
                    int temp = s.tripLengthHelper(dest, visited);
                    if (temp != Integer.MAX_VALUE) {
                        stops = Math.min(stops, 1 + temp);
                    }
                }
            }
        }

        // done exploring this node
        visited.remove(this);
        return stops;
    }

}