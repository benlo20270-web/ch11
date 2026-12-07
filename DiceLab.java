public class DiceLab {
    public static void main(String[] args) {
        // B1a.
        Die d1 = new Die();
        Die d2 = new Die();
        Die d3 = new Die();
        Die d4 = new Die();
        Die d5 = new Die();
        
      int times = 0;
        for (int i = 0; i < 1000; i++) {
           
            d1.roll();
            d2.roll();

            if (d1.getValue() + d2.getValue() == 7) {
                times++ ;
            }
        }
        System.out.println((double)(times/10) + "%");
        System.out.println(times);
        
        //B1b
        int rolls = 0;
   
        while (!(d1.matches(d2) && d1.matches(d3) && d1.matches(d4) && d1.matches(d5))) {
        d1.roll();
        d2.roll();  
        d3.roll();
        d4.roll();  
        d5.roll();
        rolls++;
      }  
       System.out.println(rolls);
       System.out.println(d1.getValue());
       
       
       
       
      Die d6 = new Die(20);
      
for (int i = 0; i < 10000; i++) {
           d6.roll();
    
   }
       
       
        
    }
}
