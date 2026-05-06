import java.util.Arrays;

public class phone {
private String brand;
private String model;
private double price;
private int year;
private boolean isOn;
private boolean isLoked;
private boolean isSmart;
private char size;
private String[] features;

    public void setBrand(String brand) {
        if (brand.isEmpty()){
           brand = "error";

        }
        this.brand = brand;
    }
    public String getBrand(){
        return brand;
    }

    public void setModel(String model) {
        if (model.isEmpty()){
            model="error";
        }
        this.model = model;
    }
    public String getModel(){
        return model;
    }
    public void setPrice(double price){
        if (price>0){
            this.price=price;
        }

    }
    public double getPrice(){
        return price;
    }
    public void setYear(int year){
        if (year>2000) {
            this.year = year;
        }
    }
    public int getYear(){
        return year;
    }
    public void setIsOn(boolean isOn){

            this.isOn = isOn;

    }
    public boolean getIsOn(){
        return isOn;
    }
    public void setIsLoked(boolean isLoked) {

        this.isLoked = isLoked;

    }
    public boolean powerOn(){
        setIsOn(true);
        return getIsOn();
    }
    public boolean powerOff(){
        setIsOn(false);
        return getIsOn();
    }
    public boolean getIsLocked(){
        return isLoked;
    }
    public boolean lock(){
        setIsLoked(true);
        return getIsLocked();
    }
    public boolean unlock(){
        setIsLoked(false);
        return getIsLocked();
    }
    public void setIsSmart(boolean isSmart){
        this.isSmart=isSmart;
    }

    public boolean getIsSmart(){
        return isSmart;
    }
    public void setSize(char size){

        if (size=='s'|| size=='S'||size=='m'||size=='M'||size=='l'||size=='L')
            this.size=size;
    }
    public char getSize(){
        return size;
    }
    public void setFeatures(String[]features){
        if(features.length == 5){
            this.features = features;
        }


    }
    public String[] getFeatures(){
        return features;
    }
    public String makeCall(String number){
        if (isOn == true && isLoked ==false ) {
           number="{calling"+"-"+number +"}";

        } else {
           number="Cannot make a call – phone is locked or off";
        }
        return number;


    }

    public phone(){
        setBrand("");
        setModel("model");
        setPrice(149.9);
        setYear(2020);
        setIsOn(false);
        setIsLoked(false);
        setIsSmart(true);
        setSize('s');
        setFeatures(new String[]{"GPS","Bluetooth","Color","Wifi","GB"});
    }
    public String toString(){
        return "the brand is:"+getBrand()+"\n"+
                "the model is:"+getModel()+"\n"+
                "the price is:"+getPrice()+"\n"+
                "the year is:"+getYear()+"\n"+
                "is on?"+getIsOn()+"\n"+
                "is lock?"+getIsLocked()+"\n"+
                "is smart?"+getIsSmart()+"\n"+
                "the size is:"+getSize()+"\n"+
                "the features is:"+ Arrays.toString(getFeatures())+
                "\n"+  makeCall("0506404030");


    }













}
