import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
  ChocAnDataCenter class: central controller for the entire system

  responsible for:
  - validating member and provider id's
  - processing service records
  - loading and saving data to CSV files (persistence)
  - providing data to the ReportGenerator

  author = Usaid Siddiqui
 */
public class ChocAnDataCenter {

    private List<Member> memberList = new ArrayList<>();

    private List<Provider> providerList = new ArrayList<>();

    private List<Service> serviceDirectory = new ArrayList<>();

    private List<ServiceRecord> serviceRecords = new ArrayList<>();

    /*
      constructs the data center and initializes the service directory with default data
     */
    public ChocAnDataCenter() {
        serviceDirectory.add(new Service("598470", "Dietitian", 100.00));
        serviceDirectory.add(new Service("883948", "Aerobics", 50.00));
        serviceDirectory.add(new Service("111111", "General Checkup", 75.00));
    }

    /*
    PERSISTENCE (bonus):
      saves all member and provider data to CSV files
      called when the system shuts down.
     */
    public void saveData() {
        try (PrintWriter out = new PrintWriter(new FileWriter("members.csv"))) {
            for (Member m : memberList) out.println(m.toCSV());
        } catch (IOException e) { e.printStackTrace(); }

        try (PrintWriter out = new PrintWriter(new FileWriter("providers.csv"))) {
            for (Provider p : providerList) out.println(p.toCSV());
        } catch (IOException e) { e.printStackTrace(); }
    }

    /*
      loads member and provider data from CSV files at startup
     */
    public void loadData() {
        try (BufferedReader br = new BufferedReader(new FileReader("members.csv"))) {
            String line;
            while ((line = br.readLine()) != null) memberList.add(Member.fromCSV(line));
        } catch (IOException e) { System.out.println("No saved members found."); }

        try (BufferedReader br = new BufferedReader(new FileReader("providers.csv"))) {
            String line;
            while ((line = br.readLine()) != null) providerList.add(Provider.fromCSV(line));
        } catch (IOException e) { System.out.println("No saved providers found."); }
    }


    /*
    member management:

      adds a new member to the system
      m = member object to add
     */
    public void addMember(Member m) { memberList.add(m); System.out.println("Member added."); }


    public void deleteMember(String id) { memberList.removeIf(m -> m.getId().equals(id)); System.out.println("Member deleted."); }

    public void editMember(String id, String newName) {
        for(Member m : memberList) if(m.getId().equals(id)) m.setName(newName);
        System.out.println("Member updated.");
    }

    public String verifyMember(String id) {
        for (Member m : memberList) {
            if (m.getId().equals(id)) return m.isSuspended() ? "Member suspended" : "Validated";
        }
        return "Invalid number";
    }


    public Member getMember(String id) {
        for (Member m : memberList) if(m.getId().equals(id)) return m;
        return null;
    }



    /*
    provider management:
      adding/editing/deleting a new provider to the system
     */
    public void addProvider(Provider p) { providerList.add(p); System.out.println("Provider added."); }

    public void deleteProvider(String id) { providerList.removeIf(p -> p.getId().equals(id)); System.out.println("Provider deleted."); }

    public void editProvider(String id, String newName) {
        for(Provider p : providerList) if(p.getId().equals(id)) p.setName(newName);
        System.out.println("Provider updated.");
    }

    public boolean verifyProvider(String id) {
        for (Provider p : providerList) if (p.getId().equals(id)) return true;
        return false;
    }

    public Provider getProvider(String id) {
        for (Provider p : providerList) if(p.getId().equals(id)) return p;
        return null;
    }

    /*
      generates a file containing the provider directory.
     */
    public void requestProviderDirectory(String providerId) {
        // In a real app, email logic goes here. Here we write to file.
        try (PrintWriter out = new PrintWriter("ProviderDirectory.txt")) {
            for(Service s : serviceDirectory) out.println(s.getName() + " - " + s.getCode() + " - $" + s.getFee());
        } catch(IOException e) {}
    }

    /* recording service: 
      looks up a service name by its code
      return the service name (or null if not found)
     */
    public String getServiceName(String code) {
        for (Service s : serviceDirectory) if (s.getCode().equals(code)) return s.getName();
        return null;
    }

    public double getServiceFee(String code) {
        for (Service s : serviceDirectory) if (s.getCode().equals(code)) return s.getFee();
        return 0.0;
    }

    /**
      creates a new service record and adds it to the system log

      pId = provider ID
      mId = member ID
      date = date of service
      code = service code
      comments = optional comments
     */
    public void createServiceRecord(String pId, String mId, String date, String code, String comments) {
        String currentDateTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("MM-dd-yyyy HH:mm:ss"));
        ServiceRecord record = new ServiceRecord(currentDateTime, date, pId, mId, code, getServiceFee(code), comments);
        serviceRecords.add(record);
    }

    public List<ServiceRecord> getServiceRecords() { return serviceRecords; }

    /*
      triggers the main accounting procedure
      delegates to the ReportGenerator to create all weekly reports
     */
    public void runMainAccountingProcedure() {
        ReportGenerator.generateAllReports(this);
    }

}