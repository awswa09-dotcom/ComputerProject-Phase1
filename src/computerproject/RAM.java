
package computerproject;

public class RAM {
    
    private long TotalCapacity;
    private long UsedMemory; 

    public RAM(long TotalCapacity ) {
        this.TotalCapacity = TotalCapacity; 
    }
    
    public RAM(){
    }

    public long getTotalCapacity() {
        return TotalCapacity;
    }

    public long getUsedMemory() {
        return UsedMemory;
    }
   
     public long AvailableMemory(){
         return TotalCapacity - UsedMemory;
     }
     
     public boolean AllocateMemory(long Amount){
        if(Amount<=0)
           return false;
        
        if(Amount>(AvailableMemory()))
            return false;
        
        UsedMemory+=Amount;
        return true;
      }
     
     public void DisplayMemoryInformation(){
       System.out.println("-----------------------------------------");
        System.out.println("       Display Memory Information       ");
       System.out.println("-----------------------------------------");
        System.out.println("Total Capacity : " + TotalCapacity);
       System.out.println("Used Memory: " + UsedMemory);
       System.out.println("Available Memory : " + AvailableMemory());
       System.out.println("-----------------------------------------");
     }
    
     public boolean ReleaseMemory(long Amount){  
         if (Amount<=0)
             return false;
         if(Amount>UsedMemory)
             return false;
         
         UsedMemory-=Amount;
         
         return true; 
      }
     
     
     public void ClearMemory(){
         UsedMemory = 0;
     }
    
    
    
}
