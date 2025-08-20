package Automation.Automation;

public class countduplicates {
	
	public static void main( String[] args){
		int [] arr ={0,1,2,0,1,3,4,5,6,7,1,2,5};
		int n = arr.length;
		boolean[] visited= new boolean[n];
		for (int i=0; i<n; i++){
		 
		 
				if(visited[i]) continue;
				int count=1;
					for (int j=i+1;j<n; j++){
				if ( arr[j]== arr[i]){
					count ++;
					visited[j]=true;
		}
		}
		System.out.println(arr[i] + "  = " + count + " times");

}
	}
}
	
