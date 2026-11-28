
package computerproject; 
import java.util.Scanner;

public class MainScreen {
    
    public static Computer Pc;
    private static Scanner input  = new Scanner(System.in);

   enum enOptions {
    CreateComputer,
    PowerComputer,
    ViewComputer,
    DisplayAvailableRam,
    DisplayUsedRam,
    AllocateRamAndReleaseRam,
    DisplayAvailableStorageCapacity,
    Exit
}
    
    
    private static Cpu ChooseCPU(){
        String Modle;
        int Cores;
        double clkSpeed;
        System.out.println("1-)Enter Model : ");
        Modle = input.next();
        
        System.out.println("2-)Enter Number of cores : ");
        Cores = input.nextInt();
        
        while(Cores<=0){
            System.out.println("Pls Enter Correct number of cores!");
            Cores = input.nextInt();
        } 
        
        System.out.println("3-)Enter clk Speed : ");
        clkSpeed = input.nextDouble();
        
          while(clkSpeed<=0){
            System.out.println("Pls Enter Correct clkSpeed!");
            clkSpeed = input.nextDouble();
        }
          
          
          
        Cpu cpu = new Cpu(Modle, Cores, clkSpeed);
      
        return cpu; 
    }
    
    private static RAM ChooseRAM() {

    System.out.println("Enter Total Capacity : ");
    long TotalCapacityRAM = input.nextLong();

    while(TotalCapacityRAM <= 0) {

        System.out.println("Please Enter a Valid Capacity!");
        TotalCapacityRAM = input.nextLong();

    }

    return new RAM(TotalCapacityRAM);
}
    private static Storage ChooseStorage(){
         String DeviceName;
        long TotalCapicty;
        System.out.println("Enter Device Name : ");
        DeviceName = input.next();
       
        System.out.println("Enter Total Capacity : ");
        TotalCapicty = input.nextLong();
        while(TotalCapicty<=0)
        { 
            System.out.println("Pls enter correct Total capacity : "); 
            TotalCapicty = input.nextLong();
        }
        
           Storage storage = new Storage(DeviceName,TotalCapicty); 
           return storage;
    }
      
    
    private static void CreateComputerScreen(){ 
        
        
    if(Pc != null) {
        System.out.println("Computer already exists!");
        return;
    }

       Computer NewPc = new Computer();
        
       
        String ComputerName ;
        
        System.out.println("Please Enter Computer Specifications :-");
        System.out.println("---------------------------------------");
         System.out.println("********************************");
        System.out.println("pls Enter Computer Name : ");
          ComputerName = input.next();
          NewPc.setName(ComputerName);
         System.out.println("********************************");
        
        System.out.println("---------------------------------------");
        System.out.println("CPU Specifications :-)"); 
        System.out.println("---------------------------------------");
        NewPc.setCpu(ChooseCPU());
        System.out.println("---------------------------------------");
        System.out.println("RAM Specifications :-)");
        System.out.println("---------------------------------------");
         NewPc.setRam(ChooseRAM());
        System.out.println("---------------------------------------");
        System.out.println("Storage Specifications :-)");
        System.out.println("---------------------------------------");
        NewPc.setStorage(ChooseStorage());
        System.out.println("---------------------------------------");
        
        Pc = NewPc;
        System.out.println("Computer Created Successfully:-)"); 
    }
    
    private static void DisplayComputerSpecifications(){ 
    Pc.DisplayComputerSpecifications(); 
    }
    
    private static void PowerComputer(){
        
         
        int Choice;
        System.out.println("1-)On\n2-)Off");
        Choice = input.nextInt();
        while(Choice<1||Choice>2)
        {
            System.out.println("Invalid,please enter correct choice :");
            Choice = input.nextInt();
        }
        
        if(Choice==1){
            Pc.PowerOn();
        }
        else{
            Pc.ShutDown();
        }
         
    }
    
    private static void DisplayAvailableRAM(){
         
        System.out.println("Available Ram : "+ Pc.getRam().AvailableMemory()); 
         
    }
    private  static  void DisplayUsedRam(){
         
          System.out.println("Used Ram : "+ Pc.getRam().getUsedMemory());
            
    }
    private static void DisplayAvailableStorage(){
        
        System.out.println("Available Storage : "+Pc.getStorage().GetAvailableSpace());
          
    }
    private static void AllocateAndRelease(){
         
        if(!Pc.IsPowerOn()){
            System.out.println("The Computer status is off, pls go power on the computer then return to allocate or release");
            return;
        }
      
        int Choice;
        System.out.println("Do you want to\n1-)Allocate RAM\n2-)Release RAM");
        Choice = input.nextInt();
        while(Choice<1||Choice>2)
        {
            System.out.println("Invalid,please enter correct choice :");
            Choice = input.nextInt();
        }
        
        if(Choice==1){
            
            System.out.print("Enter Amount to Alocate :");
            long Amount = input.nextLong();
            
            if(Pc.getRam().AllocateMemory(Amount)){
                System.out.println("Alocated Successfully!");
            }
            else{
                 System.out.println("Alocated Faild!");
            }
             
        }
        else{
         System.out.print("Enter Amount to Relaese :");
            long Amount = input.nextLong();
            
            if(Pc.getRam().ReleaseMemory(Amount)){
                System.out.println("Released Successfully!");
            }
            else{
                 System.out.println("Released Faild!");
            }
             
        }
     
       
    }
    private static void Perform(enOptions Option){
    
     switch (Option) {
    case CreateComputer:
        CreateComputerScreen();
        break;

    case PowerComputer:
        PowerComputer();
        break;

    case ViewComputer:
        DisplayComputerSpecifications();
        break;

    case DisplayAvailableRam:
        DisplayAvailableRAM();
        break;

    case DisplayUsedRam:
        DisplayUsedRam();
        break;

    case AllocateRamAndReleaseRam:
        AllocateAndRelease();
        break;

    case DisplayAvailableStorageCapacity:
        DisplayAvailableStorage();
        break;

    case Exit:
        break;

    default:
        System.out.println("Invalid Choice!");
}
    
    
    }
    public static int Choice() {

    int Choice;

    System.out.println("Please Enter option : ");
    Choice = input.nextInt();

    while(Choice > 8 || Choice < 1) {
        System.out.println("Invalid, Pls Enter another choice :");
        Choice = input.nextInt();
    }

    return Choice;
}
      public static void DisplayMenu()
      { 
          
        System.out.println("---------------------------------------------------");
        System.out.println("                     Main Menu                     ");
        System.out.println("---------------------------------------------------");
        System.out.println("1-)Create a Computer");
        System.out.println("2-)Power Computer(On,Off)");
        System.out.println("3-)View computer's hardware specifications");
        System.out.println("4-)Display available RAM");
        System.out.println("5-)Display Used Ram");
        System.out.println("6-)Allocate RAM,Release RAM"); 
        System.out.println("7-)Display Available Storage Capacity");  
        System.out.println("8-)Exist!"); 
        System.out.println("---------------------------------------------------");
        
      }
       public static  void RUN()
       {
           while(true){
          DisplayMenu();
          int SelectedChoice = Choice(); 
          if(SelectedChoice==8)
          {break;}
          
        if(Pc == null && SelectedChoice != 1) {
        System.out.println("Please Create Computer first!");
        continue;
        } 
         Perform(enOptions.values()[SelectedChoice - 1]);
         
          }
       
     }
       
    }
    
    
    
    
    
    
    
    

