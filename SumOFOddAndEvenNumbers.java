class SumOFOddAndEvenNumbers{

public static void main (String [] args){



int sumOfEven=0;

int sumOfOdd=0;

int [] numbers={1,2,3,4,5,6,7,8,9,10};

for(int i=0;i<numbers.length;i++){
	
	if(numbers[i]%2==0){
		sumOfEven=sumOfEven+numbers[i];
	}
	else{
		
		sumOfOdd=sumOfOdd+numbers[i];
	}
	
	
}

System.out.println("Sum of even number : "+sumOfEven);
		System.out.println("Sum of odd number : "+sumOfOdd);
}
}