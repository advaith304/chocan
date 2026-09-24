import java.util.Scanner;

/*

 This class handles:
 selection between provider, manager, and operator
 navigation through specific menus
 saves data upon exiting

 author = Reagan Kyle
 */
public class Main {
    
    private static ChocAnDataCenter dataCenter = new ChocAnDataCenter();

    private static Scanner scanner = new Scanner(System.in);

    /*
      main = initializes the system, loads existing data, and starts the main loop
      */
    public static void main(String[] args) {
        // load data from files at startup
        dataCenter.loadData();
        
        boolean running = true;
        while (running) {
            System.out.println("\n--- ChocAn System Terminal ---");
            System.out.println("1. Provider Terminal");
            System.out.println("2. Manager Interface");
            System.out.println("3. Operator Interface");
            System.out.println("4. Run Main Accounting Procedure");
            System.out.println("5. Exit");
            System.out.print("Select role: ");
            
            String choice = scanner.nextLine();
            
            switch (choice) {
                case "1":
                    runProviderMenu();
                    break;
                case "2":
                    runManagerMenu();
                    break;
                case "3":
                    runOperatorMenu();
                    break;
                case "4":
                    System.out.println("Running batch process...");
                    dataCenter.runMainAccountingProcedure();
                    System.out.println("Reports generated in project folder.");
                    break;
                case "5":
                    System.out.println("Saving data and exiting...");
                    dataCenter.saveData(); // Save before exit
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    /*
      displays the provider menu and handles provider actions
      includes authentication via provider ID and options to bill ChocAn or request directory
      */
    private static void runProviderMenu() {
        System.out.print("\nEnter Provider ID to login: ");
        String providerId = scanner.nextLine();
        
        // Authenticate provider before allowing access
        if (!dataCenter.verifyProvider(providerId)) {
            System.out.println("Invalid Provider ID.");
            return;
        }

        boolean inProvider = true;
        while (inProvider) {
            System.out.println("\n--- Provider Menu ---");
            System.out.println("1. Bill ChocAn (Provide Service)");
            System.out.println("2. Request Provider Directory");
            System.out.println("3. Logout");
            System.out.print("Choice: ");
            
            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    provideService(providerId);
                    break;
                case "2":
                    dataCenter.requestProviderDirectory(providerId);
                    System.out.println("Directory sent to email (simulated).");
                    break;
                case "3":
                    inProvider = false;
                    break;
            }
        }
    }

    /*
      handles the process of recording a service provided to a member
      validates the member, looks up the service code, and creates a service record

      providerId = ID of the currently logged-in provider.
      */
    private static void provideService(String providerId) {
        System.out.print("Swipe Member Card (Enter Member ID): ");
        String memberId = scanner.nextLine();
        
        // verify member status (valid/suspended/invalid)
        String status = dataCenter.verifyMember(memberId);
        System.out.println("Member Status: " + status);
        
        if (!status.equals("Validated")) {
            return; 
        }
        
        System.out.print("Enter Date of Service (MM-DD-YYYY): ");
        String date = scanner.nextLine();
        
        System.out.print("Enter Service Code: ");
        String serviceCode = scanner.nextLine();
        
        // verify service code exists
        String serviceName = dataCenter.getServiceName(serviceCode);
        if (serviceName == null) {
            System.out.println("Invalid Service Code.");
            return;
        }
        
        System.out.println("Service: " + serviceName);
        System.out.print("Verify? (yes/no): ");
        if (!scanner.nextLine().equalsIgnoreCase("yes")) return;
        
        System.out.print("Comments (optional): ");
        String comments = scanner.nextLine();
        
        // create and save the record
        dataCenter.createServiceRecord(providerId, memberId, date, serviceCode, comments);
        System.out.println("Fee to be paid: $" + dataCenter.getServiceFee(serviceCode));
        System.out.println("Service Recorded Successfully.");
    }

    /*
      displays manager menu
      includes manager ability to run  main accounting procedure 
      */
    private static void runManagerMenu() {
        System.out.println("\n--- Manager Menu ---");
        System.out.println("1. Run Main Accounting Procedure (Weekly Reports)");
        System.out.println("2. Back");
        System.out.print("Choice: ");
        if (scanner.nextLine().equals("1")) {
            System.out.println("Running batch process...");
            ReportGenerator.generateAllReports(dataCenter);
            System.out.println("Reports generated in project folder.");
        }
    }

    /*
      displays the operator menu (interactive mode)
      allows operators to create, read, update, and delete members and providers
      */
    private static void runOperatorMenu() {
        boolean inOp = true;
        while (inOp) {
            System.out.println("\n--- Operator Menu ---");
            System.out.println("1. Add Member");
            System.out.println("2. Edit Member");
            System.out.println("3. Delete Member");
            System.out.println("4. Add Provider");
            System.out.println("5. Edit Provider");
            System.out.println("6. Delete Provider");
            System.out.println("7. Back");
            System.out.print("Choice: ");
            
            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    System.out.print("Name: "); String n = scanner.nextLine();
                    System.out.print("ID (9 digits): "); String i = scanner.nextLine();
                    System.out.print("Address: "); String a = scanner.nextLine();
                    System.out.print("City: "); String c = scanner.nextLine();
                    System.out.print("State: "); String s = scanner.nextLine();
                    System.out.print("Zip: "); String z = scanner.nextLine();
                    dataCenter.addMember(new Member(n, i, a, c, s, z));
                    break;
                case "2":
                    System.out.print("Enter Member ID to edit: ");
                    String editId = scanner.nextLine();
                    // Simplified edit: just updates name for demo
                    System.out.print("Enter New Name: ");
                    String newName = scanner.nextLine();
                    dataCenter.editMember(editId, newName);
                    break;
                case "3":
                    System.out.print("Enter Member ID to delete: ");
                    dataCenter.deleteMember(scanner.nextLine());
                    break;
                case "4":
                    System.out.print("Name: "); String pn = scanner.nextLine();
                    System.out.print("ID (9 digits): "); String pi = scanner.nextLine();
                    System.out.print("Address: "); String pa = scanner.nextLine();
                    System.out.print("City: "); String pc = scanner.nextLine();
                    System.out.print("State: "); String ps = scanner.nextLine();
                    System.out.print("Zip: "); String pz = scanner.nextLine();
                    dataCenter.addProvider(new Provider(pn, pi, pa, pc, ps, pz));
                    break;
                case "5":
                    System.out.print("Enter Provider ID to edit: ");
                    String editPId = scanner.nextLine();
                    System.out.print("Enter New Name: ");
                    String newPName = scanner.nextLine();
                    dataCenter.editProvider(editPId, newPName);
                    break;
                case "6":
                    System.out.print("Enter Provider ID to delete: ");
                    dataCenter.deleteProvider(scanner.nextLine());
                    break;
                case "7":
                    inOp = false;
                    break;
            }
        }
    }
}