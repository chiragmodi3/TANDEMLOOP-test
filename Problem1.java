public class Problem1 {
	double a;
	double b;
	String typeop;
	
	public Problem1(double a, double b, String typeop) {
		this.a = a;
		this.b = b;
		this.typeop = typeop;
	}
	public double addition(double a, double b) {
		return a + b;
	}
	public double subtraction(double a, double b) {
		return a - b;
	}
	public double multiplication(double a, double b) {
		return a * b;
	}
	public double division(double a, double b) {
		return a / b;
	}
	
}
