package ar.edu.unq.po2.tp3;

public class Pointer {
	int x;
	int y;
	
	public Pointer() {
		this.x=0;
		this.y=0;
	}
	
	public Pointer(int _x,int _y) {
		this.x=_x;
		this.y=_y;
	}
	
	public void move(int _x, int _y) {
		x+=_x;
		y+=_y;
	}
	
	public void mergePoint(Pointer point) {
		x+=point.getX();
		y+=point.getY();
	}
	
	public int getX() {
		return x;
	}
	
	public int getY() {
		return y;
	}
	
	
}
