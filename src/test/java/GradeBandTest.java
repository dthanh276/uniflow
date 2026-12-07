import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;

public class GradeBandTest {
    @ParameterizedTest 
    @CsvSource({
        "HD,100",
        "HD,85",
        "D,84",
        "D,75",
        "C,74",
        "C,65",
        "P,64",
        "P,50",
        "F,49",
        "F,0"
    })
    void boundaries_mapToCorrectBand(GradeBand expected,int mark) {
        assertEquals(expected, GradeBand.fromMark(mark));
        
    }

    @ParameterizedTest 
    @ValueSource(ints = {101,-1})
    void fromMark_rejectsOutofRange(int mark) {
        assertThrows(IllegalArgumentException.class, () -> GradeBand.fromMark(mark));
    }



}
