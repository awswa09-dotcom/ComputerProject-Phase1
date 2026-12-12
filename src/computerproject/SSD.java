 
package computerproject;
 
public class SSD extends Storage{
    private static final long Read_Speed = 2;
    private static final long Write_Speed = 3;

    public SSD(String DeviceName, long TotalCapacity) {
        super(DeviceName, TotalCapacity);
    }
    
   @Override
    public boolean ReadData(long amount)
    { 
        
       if(amount <= 0 || amount > getUsedCapacity())
            return false ;
                  
        long AccessTime = amount*Read_Speed;
        
         System.out.println("SSD Reading...");
         System.out.println("Access Time: " + AccessTime + " ms");
         
         return true; 
    }
     
    @Override
      public boolean WriteData(long amount) {

        if (!StoreData(amount))
            return false;
      
        long AccessTime = amount * Write_Speed;

        System.out.println("SSD Writing...");
        System.out.println("Access Time: " + AccessTime + " ms");

        return true;
    }
    
    
}
