import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/*
 Handles main accounting procedure for ChocAn
 Responsible for generating weekly reports for members, providers, and the accounts payable summary

 author = Advaith Teegalapalli 
 */
public class ReportGenerator {

    /*
     Runs the main accounting procedure
     Generates three types of files: member reports, provider reports, summary report for manager (totals)

     note: dc in the argument for following function is the data center
     */
    public static void generateAllReports(ChocAnDataCenter dc) {
        List<ServiceRecord> allRecords = dc.getServiceRecords();
        
        // Identify all unique members who received service this week
        List<String> servicedMemberIds = new ArrayList<>();
        for (ServiceRecord sr : allRecords) {
            if (!servicedMemberIds.contains(sr.getMemberId())) {
                servicedMemberIds.add(sr.getMemberId());
            }
        }

        // Generate a file for each member
        for (String mId : servicedMemberIds) {
            Member m = dc.getMember(mId);
            if (m == null) continue;
            
            try (PrintWriter out = new PrintWriter(new FileWriter(m.getName() + "_" + LocalDate.now() + ".txt"))) {
                out.println("--- MEMBER REPORT ---");
                out.println("Member: " + m.getName());
                out.println("ID number: " + m.getId());
                out.println("Address: " + m.getAddress() + ", " + m.getCity() + ", " + m.getState() + " " + m.getZip());
                out.println("Services Provided:");
                
                // List all services for this member
                for (ServiceRecord sr : allRecords) {
                    if (sr.getMemberId().equals(mId)) {
                        String pName = dc.getProvider(sr.getProviderId()).getName();
                        String sName = dc.getServiceName(sr.getServiceCode());
                        out.println("Date: " + sr.getServiceDate() + " | Provider: " + pName + " | Service: " + sName);
                    }
                }
            } catch (IOException e) { 
                e.printStackTrace(); 
            }
        }

        List<String> activeProviderIds = new ArrayList<>();
        double totalFeeAllProviders = 0;
        int totalConsultations = 0;

        // Identify all unique providers who provided service
        for (ServiceRecord sr : allRecords) {
            if (!activeProviderIds.contains(sr.getProviderId())) {
                activeProviderIds.add(sr.getProviderId());
            }
        }

        // Generate a file for each provider
        for (String pId : activeProviderIds) {
            Provider p = dc.getProvider(pId);
            if (p == null) continue;
            
            double providerTotal = 0;
            int providerConsultations = 0;

            try (PrintWriter out = new PrintWriter(new FileWriter(p.getName() + "_" + LocalDate.now() + ".txt"))) {
                out.println("--- PROVIDER REPORT ---");
                out.println("Provider: " + p.getName() + " [" + p.getId() + "]");
                out.println("Address: " + p.getAddress() + ", " + p.getCity() + ", " + p.getState() + " " + p.getZip());
                out.println("Services Provided:");
                
                // List all services provided by this provider
                for (ServiceRecord sr : allRecords) {
                    if (sr.getProviderId().equals(pId)) {
                        String mName = dc.getMember(sr.getMemberId()).getName();
                        String mID = dc.getMember(sr.getMemberId()).getId();
                        out.println("Date: " + sr.getServiceDate() + " | Rec: " + sr.getCurrentDateTime() + " | Member: " + mName + "| ID Number: " + mID + " | Code: " + sr.getServiceCode() + " | Fee: $" + sr.getFee());
                        
                        providerTotal += sr.getFee();
                        providerConsultations++;
                    }
                }
                out.println("Total Consultations: " + providerConsultations);
                out.println("Total Fee: $" + providerTotal);
                
                // Add to the overall summary totals
                totalFeeAllProviders += providerTotal;
                totalConsultations += providerConsultations;
                
            } catch (IOException e) { 
                e.printStackTrace(); 
            }
        }

        try (PrintWriter out = new PrintWriter(new FileWriter("SummaryReport.txt"))) {
            out.println("--- ACCOUNTS PAYABLE SUMMARY ---");
            out.println("Total Providers Paid: " + activeProviderIds.size());
            out.println("Total Consultations: " + totalConsultations);
            out.println("Total Fees: $" + totalFeeAllProviders);
        } catch (IOException e) { 
            e.printStackTrace(); 
        }
    }
}