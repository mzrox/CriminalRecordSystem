
package criminalrecordsystem;

public class Criminal {
    private String name;
    private String dob;
    private String gender;
    private String address;
    private String cnic;
    private int noOfCharges;
    public Charges[] charge = new Charges[100];
    public void setCriminal(){
        
    }
    Criminal(){
        for(int i=0; i<20;i++){
          this.charge[i] = new Criminal.Charges();        
        }
    }
    public void setNoc(int noc){
        this.noOfCharges = noc;
    }
    public String getName(){
        return name;
    }
    public String getDob(){
        return dob;
    }
    public String getGender(){
        return gender;
    }
    public String getAddress(){
        return address;
    }
    public String getCnic(){
        return cnic;
    }
    public int getNoc(){
        return noOfCharges;
    }
    public class Charges{
        public String Offense;
        public String OffenseDate;
        public String OffenseLocation;
        public String penalty;
        public Charges(){
            
        }   
        public void setCharges(String o, String od, String ol, String p){
            this.Offense = o;
            this.OffenseDate = od;
            this.OffenseLocation = ol;
            this.penalty = p;
        }
    }
}
