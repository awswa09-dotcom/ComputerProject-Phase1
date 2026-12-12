 
package computerproject;
 
import java.util.ArrayList;

public class Computer {
    enum PowerStatus {
    PowerOn,
    PowerOff
    }
     private String Name;
     private Cpu cpu;
     private RAM ram;
     private Storage storage;
     private PowerStatus Power; 
     
     private ArrayList<Connectable>ConnectedDevices;
             
    public Computer(){
         Power = PowerStatus.PowerOff;
           ConnectedDevices = new ArrayList<>();
    }

    public Computer(String Name, Cpu cpu, RAM ram, Storage storage, PowerStatus Power) {
        this.Name = Name;
        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;
        this.Power = Power;
        ConnectedDevices = new ArrayList<>();
    }

    public String getName() {
        return Name;
    }

    public Cpu getCpu() {
        return cpu;
    }

    public RAM getRam() {
        return ram;
    }

    public Storage getStorage() {
        return storage;
    }

    public void setName(String Name) {
        this.Name = Name;
    }
    public int GetNumberOfConnectedDevices()
    {
        return ConnectedDevices.size();
    }

    public void setCpu(Cpu cpu) {
        this.cpu = cpu;
    }

    public void setRam(RAM ram) {
        this.ram = ram;
    }

    public void setStorage(Storage storage) {
        this.storage = storage;
    }
    
    public void PowerOn(){
    this.Power = PowerStatus.PowerOn;
    }
    
    public void ShutDown(){
     this.Power = PowerStatus.PowerOff; 
     ram.ClearMemory();
    }
    public boolean IsPowerOn(){
    return Power == PowerStatus.PowerOn; 
    }
    
    public void DisplayCurrentPowerStatus(){
    if(Power==PowerStatus.PowerOn){
        System.out.println("The Computer is on");
    }
    else{
        System.out.println("The Computer is off");
    }
    }
    
    public void DisplayComputerSpecifications(){
          System.out.println("-----------------------------------------");
          System.out.println("       Display Computer Information      ");
          System.out.println("-----------------------------------------");
          System.out.println("Name : " + Name); 
          System.out.println("*****************************************");
          this.cpu.DisplayCPUSpecifications();
           System.out.println("*****************************************");
          this.ram.DisplayMemoryInformation();
           System.out.println("*****************************************");
          this.storage.DisplaySpecifications(); 
          System.out.println("-----------------------------------------");
    }
    
    public boolean ConnectDevice(Connectable Device)
    {
      if(Device==null)
          return false ;
       
      if(ConnectedDevices.contains(Device))
          return false;
      
      Device.Connect();
      ConnectedDevices.add(Device); 
       return true;
    }
    
    public boolean DisConnectDevice(Connectable Device){
        if(Device==null)
          return false ;
    
        if(!ConnectedDevices.contains(Device))
        {
         return false ;
        }
        
        Device.Disconnect();
        ConnectedDevices.remove(Device);
        return true;
    
    }
    
     public void DisplayConnectedDevices(){
       System.out.println("===== Connected Devices =====");

    if (ConnectedDevices.isEmpty()) {
        System.out.println("No peripheral devices connected.");
        return;
    }

    int Count = 1;

    for (Connectable Cont : ConnectedDevices) {
        System.out.println(Count + ". " + Cont.getName());
        Count++;
    }
    
    }
     
     public boolean ReplaceStorage(Storage NewStorage)
     {
       if(IsPowerOn())
       {
           return false;
       }
       if(NewStorage==null)
           return false;
       if(NewStorage==storage)
           return false;
        
       this.storage = NewStorage;
       return true; 
     
     }
     
     
      public boolean ReplaceRam(RAM NewRam)
     {
       if(IsPowerOn())
       {
           return false;
       }
       if(NewRam==null)
           return false;
       if(NewRam==ram)
           return false;
        
       this.ram = NewRam;
       return true; 
     
     }
      
       public boolean ReplaceCPU(Cpu NewCpu)
     {
       if(IsPowerOn())
       {
           return false;
       }
       if(NewCpu==null)
           return false;
       if(NewCpu==cpu)
           return false;
        
       this.cpu = NewCpu;
       return true; 
     
     }
    
         public  Connectable GetConnectedDevice(int Index)
         {
              if (Index < 0 || Index >= ConnectedDevices.size())
               return null;
          return ConnectedDevices.get(Index);
         }
}
