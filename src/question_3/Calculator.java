package question_3;

public class Calculator {

	public int mul(int a, int b) {
		int res = 0;
		int value = (a<0 ? -a : a);
		int count = (b<0 ? -b : b);
		for (int i=0; i<count; i++) {
			res += value;
		}
		if (a < 0 ^ b < 0) {
			return -res;
		} else {
			return res;
		}
	}
	
	public int div(int a, int b) {
		if (b == 0) {
			System.err.println("Erro: divisão por zero!");
			return 0;
		} else {
			int res = 0;
			int value = (a<0 ? -a : a);
			int sub = (b<0 ? -b : b);			
			while (value > 0) {
				res++;
				value -= sub;
			}
			if (value < 0) {
				res--;
			}
			if (a < 0 ^ b < 0) {
				return -res;
			} else {
				return res;
			}			
		}
	}
	
	public int mod(int a, int b) {
		if (b == 0) {
			System.err.println("Erro: divisão por zero!");
			return 0;
		} else {
			b = (b < 0 ? -b : b);
			int value = (a < 0 ? -a : a);
			int q = this.div(value, b);
			int res = value - this.mul(q,b);
			if (a < 0) {
				return -res;
			} else {
				return res;
			}
		}
	}
	
	public int fatorial(int x) {
		if (x < 0) {
			System.err.println("Erro: não existe fatorial de número negativo!");
			return 0;
		} else if (x == 0) {
			return 1;
		} else {
			int res = this.mul(x, this.fatorial(x-1));
			return res;
		}
	}
	
}
