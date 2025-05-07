package attributes_constraints_and_ordered;


import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

/**
 * This class will be used to show an example for static and dynamic constrains
 * When it comes to reusal of setLicensePlate, it makes sense because sometimes there are temporary license plates or they have to be re-registered due to reasons like (lost license plate, change in ownership).
 */
public class Car {
    private int mileage;
    private String licensePlate;
    private static List<Car> extentCars = new LinkedList<>();

    public Car(int mileage, String licensePlate) throws Exception {
        setLicensePlate(licensePlate);
        setMileage(mileage);
        extentCars.add(this);

    }
    //setter for Milage with conditions
    public void setMileage(int mileage) {
        //This is if statement responsible for static constraint
        if(mileage <0)
                throw new IllegalArgumentException("(Static Constraint)The mileage cannot be negative!");
        //This is if statement responsible for dynamic constraint!
        if(this.mileage <= mileage){
        this.mileage = mileage;}
        else{
            throw new IllegalArgumentException("(Dynamic constraint)The new milage cannot be lower, than current one!");
        }
    }
    //setter for license plate with condition
    public void setLicensePlate(String licensePlate) throws Exception {

        if(licensePlate==null)
            throw new NullPointerException("The license plate cannot be null!");
        if(licensePlate.isBlank())
            throw new IllegalArgumentException("The license plate cannot be blank!");
        //This is if statement responsible for static constraint
        if(licensePlate.matches("^[A-Z]{2}[0-9]{4}[A-Z]")){
            this.licensePlate = licensePlate;
        }else {
            throw new Exception("(Static Constraint)The license plate has to be in proper format (2 capital letters, 4 numbers and 1 capital letter)! Ex.: WT8722P");
        }
    }
    //getters::
    public int getMileage() {
        return mileage;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    /**
     * This method is removal from extent
     */
    public void towCar(){
        mileage = 0;
        licensePlate = null;
        extentCars.remove(this);
    }

    public static List<Car> getExtentCars() {
        return new ArrayList<>(extentCars);
    }

    /**
     * This method is implementation of ordered constraint, which implies that by this getter we get ordered Extent of Car class by the Mileage.
     * @return
     */
    public static List<Car> getCarsSortedByMilage(){
        Comparator<Car> sortByMileageAscending = Comparator.comparing(Car::getMileage);
        return extentCars.stream().sorted(sortByMileageAscending).toList();
    }
    @Override
    public String toString() {
        return "Car{" +
                "mileage=" + mileage +
                ", licensePlate='" + licensePlate + '\'' +
                '}';
    }
}
