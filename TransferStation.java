import java.util.ArrayList;

/**
 * TransferStation extends Station by holding a list of otherStations which
 * are the transfer connections (stations on other lines that transfer to
 * this station). The project expects that the TransferStation prints a
 * "Transfers:" block listing those connected stations.
 */
public class TransferStation extends Station{

    // otherStations holds the transfer connections. These are not the
    // primary prev/next (those are in prev/next fields), but additional
    // alternate connections used when transferring between lines.
    public ArrayList<Station> otherStations;


    public TransferStation(String lineColor, String name){
        super(lineColor, name);
        otherStations = new ArrayList<>();
    } 

    /**
     * Add a transfer station that is "before" this transfer when considered
     * as a transfer link. Tests expect that the added station's next pointer
     * will point to this TransferStation so that when the added station is
     * printed it shows next station: <TransferStation name>.
     */
   

    public void addTransferStationPrev(Station s) {
        // add to transfer list
        otherStations.add(s);
        // ensure the transferred station points forward (next) at this transfer
        if (s != null) {
            s.next = this;
        }
    }

    /**
     * Add a transfer station that is "after" this transfer when considered
     * as a transfer link. Tests expect the added station's prev pointer to
     * point to this TransferStation so the transferred station prints the
     * correct previous station.
     */

    public void addTransferStationNext(Station s) {
        otherStations.add(s);
        if (s != null) {
            s.prev = this;
        }
    }

    /**
     * toString prints the transfer info block. Example format expected by
     * the unit tests:
     * TRANSFERSTATION Metro Center: orange/red/purple line, in service: true, previous station: McPherson Square, next station: Federal Triangle
     * 	Transfers: 
     * 	STATION Farragut North: red line, in service: true, previous station: Dupont Circle, next station: Metro Center
     * 	STATION Gallery Place: red line, in service: true, previous station: Metro Center, next station: Judiciary Square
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

        String result = "TRANSFERSTATION " + name + ": " + lineColor + " line, in service: "
                        + inService + ", previous station: " + prevName + ", next station: "
                        + nextName + "\n\tTransfers: \n";
        // append each transfer station's own toString representation, indented
        for (Station s : otherStations) {
            result = result + "\t" + s.toString() + "\n";
        }

        return result; 
    }
}