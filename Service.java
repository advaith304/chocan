/*
  Represents a specific health care service available in the Provider Directory
  Contains the service code, the service name, and the associated fee

  author = Arya Arun
 */
public class Service {
    private String code;
    
    private String name;
    
    private double fee;

    /*
      Constructs a new Service object:
      
      code = 6-digit service code
      name = service name
      fee = service cost associated with the service

     */
    public Service(String code, String name, double fee) {
        this.code = code;
        this.name = name;
        this.fee = fee;
    }

    public String getCode() { return code; }

    public String getName() { return name; }

    public double getFee() { return fee; }
}