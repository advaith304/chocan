/*
  Represents a record of a service provided by a provider to a ChocAn member
  Stores billing and report details, including the timestamps, provider/member IDs, service codes, and fees

  author = Jason Liu
 */
public class ServiceRecord { 

    private String currentDateTime;
    
    private String serviceDate;
    
    private String providerId;
    
    private String memberId;
    
    private String serviceCode;
    
    private double fee;
    
    private String comments;

    /*
      Constructs a new ServiceRecord:

      now = current system date and time
      sDate = date the service was provided
      pId =  provider's ID
      mId = member's ID
      sCode = 6-digit service code
      fee = fee to be paid for this service
      comm = comments about the service
     */
    public ServiceRecord(String now, String sDate, String pId, String mId, String sCode, double fee, String comm) {
        this.currentDateTime = now;
        this.serviceDate = sDate;
        this.providerId = pId;
        this.memberId = mId;
        this.serviceCode = sCode;
        this.fee = fee;
        this.comments = comm;
    }

    public String getProviderId() { return providerId; }

    public String getMemberId() { return memberId; }

    public String getServiceDate() { return serviceDate; }

    public String getServiceCode() { return serviceCode; }

    public double getFee() { return fee; }

    public String getCurrentDateTime() { return currentDateTime; }
}