package h1;
import java.util.ArrayList;
public class PrioListe {
	public ArrayList<Patient> myList;

    public PrioListe() {
        myList = new ArrayList<Patient>();
    }

    public void addPatient(Patient p) { 
    	if (myList.isEmpty()) {
            myList.add(p);
            return;
        }
    	for (int i = 0; i < myList.size(); i++) {
    		Patient current = myList.get(i);
    		
    		if (p.prio < current.prio) {
                myList.add(i, p);
                return;
    		}
    	}
    	myList.add(p);
    }
    
    
    public Patient getNextPatient() { 
    	Patient next = myList.get(0);
        myList.remove(0);
        return next; 
    	}
    
    public int getPosition(Patient p) { 
    	for (int i = 0; i < myList.size(); i++) {

            if (myList.get(i) == p) {
                return i;
            }
        }
    	return -1; 
    	}
}
