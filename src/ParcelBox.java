import java.util.ArrayList;
import java.util.List;

public class ParcelBox <T extends Parcel>{
    private final int maxWeight;
    private final List<T> parcels = new ArrayList<>();
    private int currentWeight = 0;

    public ParcelBox(int maxWeight) {
        this.maxWeight = maxWeight;
    }

    public void addParcel(T parcel) {
        if (currentWeight + parcel.getWeight() <= maxWeight) {
            parcels.add(parcel);
            currentWeight += parcel.getWeight();
        } else {
            System.out.println("Превышен максимальный вес коробки! Посылка не добавлена.");
        }
    }

    public List<T> getAllParcels(){
        return parcels;
    }
}
