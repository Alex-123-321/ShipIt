import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ParcelTest {

    @Test
    public void shouldCalculateStandardParcelCost() {
        StandardParcel parcel = new StandardParcel("Книги", 5, "Москва", 10);
        assertEquals(10, parcel.calculateDeliveryCost());
    }

    @Test
    public void shouldCalculateFragileParcelCost() {
        FragileParcel parcel = new FragileParcel("Ваза", 3, "Санкт-Петербург", 10);
        assertEquals(12, parcel.calculateDeliveryCost());
    }

    @Test
    public void shouldCalculatePerishableParcelCost() {
        PerishableParcel parcel = new PerishableParcel("Пирог", 4, "Казань", 10, 3);
        assertEquals(12, parcel.calculateDeliveryCost());
    }

    @Test
    public void shouldReturnFalseWhenParcelIsNotExpired() {
        PerishableParcel parcel = new PerishableParcel("Молоко", 2, "Тверь", 5, 4);
        assertFalse(parcel.isExpired(8));
    }

    @Test
    public void shouldReturnFalseOnBoundaryDay() {
        PerishableParcel parcel = new PerishableParcel("Молоко", 2, "Тверь", 5, 4);
        assertFalse(parcel.isExpired(9));
    }

    @Test
    public void shouldReturnTrueWhenParcelIsExpired() {
        PerishableParcel parcel = new PerishableParcel("Молоко", 2, "Тверь", 5, 4);
        assertTrue(parcel.isExpired(10));
    }

    @Test
    public void shouldAddParcelWhenWeightWithinLimit() {
        ParcelBox<StandardParcel> box = new ParcelBox<>(10);
        box.addParcel(new StandardParcel("Одежда", 6, "Москва", 1));
        assertEquals(1, box.getAllParcels().size());
    }

    @Test
    public void shouldAddParcelOnExactMaxWeightBoundary() {
        ParcelBox<StandardParcel> box = new ParcelBox<>(10);
        box.addParcel(new StandardParcel("Одежда", 6, "Москва", 1));
        box.addParcel(new StandardParcel("Обувь", 4, "Москва", 1));
        assertEquals(2, box.getAllParcels().size());
    }

    @Test
    public void shouldNotAddParcelWhenMaxWeightExceeded() {
        ParcelBox<StandardParcel> box = new ParcelBox<>(10);
        box.addParcel(new StandardParcel("Одежда", 6, "Москва", 1));
        box.addParcel(new StandardParcel("Обувь", 4, "Москва", 1));
        box.addParcel(new StandardParcel("Книга", 1, "Москва", 1));
        assertEquals(2, box.getAllParcels().size());
    }
}
