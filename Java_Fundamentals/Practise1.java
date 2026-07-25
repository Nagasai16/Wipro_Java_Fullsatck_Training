package Java_Fundamentals;
import java.util.Random;

class mythread extends Thread implements Runnable{
	String[] colours = {"white","blue","black","green","red","Yellow"};
    Random rand = new Random();
	@Override
	public void run(){
	while(true){
	  int idx =rand.nextInt(colours.length);
	  if(colours[idx].equals("red"))
	  {
		  System.out.println("we found red in the index: "+idx);
		  break;
	  }
	 else
	 {
		 System.out.println(idx+" "+colours[idx]);
	 }
	}
	}
}
   

public class Practise1{

public static void main(String[] args)
{
    Thread t = new Thread(new mythread());
    mythread t1 = new mythread();
	 
	t1.setName("Nagasai");
	 
	t1.start();
	 
	 
}

}