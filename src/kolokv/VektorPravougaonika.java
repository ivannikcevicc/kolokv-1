package kolokv;
import java.util.Arrays;
public class VektorPravougaonika {

	private Pravougaonik[] data;
	private int kapacitet;
	private int brElem;
	
	
	public VektorPravougaonika() {
		this.kapacitet = 100;
		this.data = new Pravougaonik[kapacitet];
		this.brElem = 0;
	}
	
	public void dodaj(Pravougaonik p) {
		if (brElem==kapacitet) {
			return;
		}
		// nije brElem+1 jer je brElem i dalje +1 od zadnjeg indeksa
		// jer indeksi su od 0;
		this.data[brElem] = p;
		brElem++;
	}
	
	public int sadrziTacku(Tacka t) {
		int counter = 0;
		for (int i=0;i<brElem;i++) {
			Pravougaonik p = data[i];
			// Uzimamo pravougaonik po pravougaonik iz data
			// Koristimo definisanu metodu u klasi p, nismo je dzabe pravili.
			if(p.sadrzi(t)) {
				counter++;
			}
		}
		return counter;
	}
	
	public void sort() {
		for(int i=0;i<brElem-1;i++) {
			int min = i;
			for(int j=i+1;j<brElem;j++) {
				if(data[j].compareTo(data[min]) < 0) {
					min=j;
				}
			}
			Pravougaonik tmp = data[i];
			data[i] = data[min];
			data[min] = tmp;
		}
		
	}

}
