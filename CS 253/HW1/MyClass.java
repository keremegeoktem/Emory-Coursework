public class MyClass{
	public static double f2(double a, int n){
		double x = 1.0;
		for(int i = 0; i < n; i++){
			x = 0.5 * (x + a / x);
		}
		return x;
	}

	public static void main(String[] args){
		System.out.print(f2(10,6));
	}
}