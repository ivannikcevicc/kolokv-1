package kolokv;
public class Pravougaonik {

	private Tacka t1;
	private Tacka t2;
	
	// vertikalna ivica
	private double a;
	// horizontalna ivica
	private double b;
	
	public Pravougaonik(Tacka t1, Tacka t2) {
		//Interpretiramo tjemena po def. konvencija zadatka.
	    // nije receno da moraju da se handluju edge cases.
		// t1 - donje lijevo tjeme.
		this.setT1(t1);
		// t2 - gornje desno tjeme
		this.setT2(t2);
		double x1 = t1.getX();
		double y1 = t1.getY();
		double x2 = t2.getX();
		double y2 = t2.getY();
		// t2 ima veci y value jer je GORNJE tjeme, pa ide y2-y1
		this.setA(y2 - y1);
		// Isto za b
		this.setB(x2 - x1);
	}
	
	public Pravougaonik(Tacka t1, double a, double b) {
		if (a <= 0 || b <= 0) {
	        throw new IllegalArgumentException(
	            "Dimenzije pravougaonika moraju biti vece od nule."
	        );
	    }
		// donje lijevo tjeme
		this.setT1(t1);
		this.setA(a);
		this.setB(b);
		double x1 = t1.getX();
		double y1 = t1.getY();
		double x2 = x1 + b;
		double y2 = y1 + a;
		// Koristimo Tacka klasu za inicijalizaciju objekta, logicno
		this.setT2(new Tacka(x2, y2));
	}
	
	public double povrsina() {
		return a*b;
	}
	public double obim() {
		return (2*a)+(2*b);
	}
	
	public boolean sadrzi(Tacka t) {
		double x = t.getX();
		double y = t.getY();
		// <= umjesto < jer recimo da se racuna i sama ivica, u suprotnom <
		if ((x>=t1.getX() && x<=t2.getX()) && (y>=t1.getY() && y<=t2.getY())) {
			return true;
		}
		return false;
	}
	
	public int compareTo(Pravougaonik p) {
		// 1 ako je veci. 0 ako jednaki i -1 ako je manji
		return (this.povrsina() < p.povrsina()) ? -1 : (this.povrsina() > p.povrsina()) ? 1 : 0;
	}

	public Tacka getT1() {
		return t1;
	}

	public void setT1(Tacka t1) {
		this.t1 = t1;
	}

	public Tacka getT2() {
		return t2;
	}

	public void setT2(Tacka t2) {
		this.t2 = t2;
	}

	public double getA() {
		return a;
	}

	public void setA(double a) {
		this.a = a;
	}

	public double getB() {
		return b;
	}

	public void setB(double b) {
		this.b = b;
	}


}
