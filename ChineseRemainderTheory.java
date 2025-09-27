
public class ChineseRemainderTheory {
	
	
	public int gcd(int x,int y) {
		while(y!=0) {
			int temp=y;
			y=x%y;
			x=temp;
		}
		return x;
		
		
		
		
	}
	

	
	public int FindInverseModulo(int x,int y) {
		int inverse =0;
		for(int i=1;i<y;i++)
			if(i*x%y==1)
				inverse = i;
		
		return inverse;
		
		
		
	}
	
	
	
	
	
	
}
