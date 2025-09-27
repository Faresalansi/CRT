import java.util.Scanner;
public class Test {

	
	
	public static void main(String[] args) {
		Scanner m = new Scanner(System.in);
		
		ChineseRemainderTheory c = new ChineseRemainderTheory();
		System.out.println("enter a number of equation ");
		int n =m.nextInt();
		int M = 1;
		int x =0;
		
		Equation[] e = new Equation[n];
		
		
		
		
	
		if(n>1) {
			
			for(int b=0;b<e.length;b++) {
				System.out.print("Enter the m"+(b+1)+":");
				int z = m.nextInt();
				System.out.print("Enter b"+(b+1)+":");
				int r = m.nextInt();
				System.out.print("Enter a"+(b+1)+":");
				int o = m.nextInt();
				if(o!=1||o<0) {
					if(c.gcd(z, o)!=1) {
						System.out.print("No solution , because the gcd(a,m) != 1 ");
						return;
					}
				}	
					if(c.gcd(z,o)==1) {
				int s=	c.FindInverseModulo(o, z);
					r=r*s;
					
									}
				
				
				if(r>z)
					r=r%z;
				
				e[b]=	new Equation(z,r,o);
			
				
			}
			
	
		
			
		
		
		
		
		
		for(int j=0;j<e.length-1;j++)
			for(int O=j+1;O<e.length;O++)
		if(c.gcd(e[j].Mode, e[O].Mode)!=1) {
				System.out.println("There is no solution , because the modes are not relatively prime ");
				return;
		}
		
		
		for(int a =0;a<e.length;a++)
			M *=e[a].Mode;
		
		
		
		
		
		for(int B =0;B<e.length;B++) {
			e[B].m=M/e[B].Mode;
			
		}
		
		
		

      for(int d =0;d<e.length;d++) {
    	 
		x = c.FindInverseModulo(e[d].m, e[d].Mode) * e[d].m*e[d].b+x;
		
				
      }
      System.out.println("The solution is : "+x%M+" + "+M+"k  , where k is integer");
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		}
		
		
		
		
		
		
		
		
		
	}

}

