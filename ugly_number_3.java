class Solution {

	public int nthUglyNumber(int n, int a, int b, int c) {

		long lcm_ab = lcm((long) a, b);
		long pres = lcm(lcm_ab, c);
		long count_pres = ugly_numbers_less_than_n(pres, a, b, c);
		long prev = 0;
		while ((long)n > count_pres){
			prev = pres;
			pres = pres*2;
			count_pres = ugly_numbers_less_than_n(pres, a, b, c);
		}

		long left = prev;
		long right = pres;
		long mid = 0;
		
		while (left<=right){
			mid = left + (right-left)/2;
			long no_ugly_nos = ugly_numbers_less_than_n(mid, a, b, c);
			if (no_ugly_nos>n){
				right = mid - 1;
			} else if (no_ugly_nos<n){
				left = mid + 1;
			} else {
				break;
			}
			
		}

        while (!isUglyNumber(mid, a, b, c)){
            mid--;
        }
	
		return (int) mid;
		
		

	}

    boolean isUglyNumber(long num, int a, int b, int c){
        if (num%a==0 || num%b==0 || num%c==0){
            return true;
        }
        return false;
    }

	long ugly_numbers_less_than_n(long n, int a, int b, int c){

		long common_3 = n/lcm(lcm(a,b),c);
		long common_ab = n/lcm(a,b);
		long common_bc = n/lcm(b,c);
		long common_ac = n/lcm(a,c);
		long mult_a = n/a;
		long mult_b = n/b;
		long mult_c = n/c;
		
		return mult_a + mult_b + mult_c - common_ab - common_bc - common_ac + common_3;

	}

	long gcd(long a, long b){
		long temp;
		while (b!=0){
			temp = b;
			b = a%b;
			a = temp;
		}
		return a;
	}
		
	long lcm(long a, long b){
		return (a*b)/gcd(a, b);
	}

}