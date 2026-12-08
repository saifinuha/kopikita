package com.saifinuha.kopkita;

import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

public class SavedOrderTest {

    @Test
    public void testSavedOrder_SerializationAndDeserialization() {
        long timestamp = 1700000000000L;
        SavedOrder order = new SavedOrder("ORD-12345", "Ahmad", "Detail pesanan\nLine 2", timestamp);

        String serialized = order.serialize();
        assertNotNull(serialized);

        SavedOrder restored = SavedOrder.deserialize(serialized);
        assertNotNull(restored);
        assertEquals("ORD-12345", restored.getId());
        assertEquals("Ahmad", restored.getCustomerName());
        assertEquals("Detail pesanan\nLine 2", restored.getSummaryText());
        assertEquals(timestamp, restored.getTimestamp());
    }

    @Test
    public void testSavedOrder_InvalidData_ReturnsNull() {
        assertNull(SavedOrder.deserialize(null));
        assertNull(SavedOrder.deserialize(""));
        assertNull(SavedOrder.deserialize("invalid:::data"));
    }
}
