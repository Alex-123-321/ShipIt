public class PerishableParcel extends Parcel {
    private static final int BASE_PRICE = 3;
    private final int timeToLive;

    public PerishableParcel(String description, int weight, String deliveryAddress, int sendDay, int timeToLive) {
        super(description, weight, deliveryAddress, sendDay);
        this.timeToLive = timeToLive;
    }

    @Override
    protected int getBasePrice(){
        return BASE_PRICE;
    }

    public boolean isExpired(int currentDay){
        if((sendDay + timeToLive) >= currentDay){
            return false;
        } else {
            return true;
        }
    }
}
