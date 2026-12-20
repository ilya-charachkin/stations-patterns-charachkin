package by.bch.stations;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class JsonFormatTest {

    @Test
    public void testJsonFormat() {
        Station station = new Station("Речица", StationType.PASSENGER, 8);
        JsonFormat formatter = new JsonFormat();
        String result = formatter.format(List.of(station));
        assertEquals("[{\"name\":\"Речица\",\"type\":\"PASSENGER\",\"tracks\":8}]", result);
    }
}
