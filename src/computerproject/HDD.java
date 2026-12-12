 
package computerproject;

 
public class HDD extends Storage{

    
    
     private static final long Read_Speed = 20;
     private static final long Write_Speed = 30;
    
     
    public HDD(String DeviceName , long TotalCapacity) {
        super(DeviceName, TotalCapacity);
    }
      
    @Override
    public boolean ReadData(long amount)
    { 
        
          if(amount <=0||amount>getUsedCapacity())
           return false;

         
        long AccessTime = amount*Read_Speed;
        
         System.out.println("HDD Reading...");
         System.out.println("Access Time: " + AccessTime + " ms");
         
         return true; 
    }
      
    @Override
      public boolean WriteData(long amount) {

        if (!StoreData(amount))
            return false;

        long AccessTime = amount * Write_Speed;

        System.out.println("HDD Writing...");
        System.out.println("Access Time: " + AccessTime + " ms");

        return true;
    }
    
    
    
}
