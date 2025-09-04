package seriesapp;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class SeriesTest {

    private Series series;

    @Before
    public void setUp() {
        //Chatgpt helped me adding the public void setUp to be able to run the test
        series = new Series();
        series.captureTestSeries("101", "Extreme Sports", "12", "10");
        series.captureTestSeries("102", "Bargain Hunters", "10", "10");
    }

    @Test
    //The test will determine that no series was found
    public void TestSearchSeries() {
        SeriesModel result = series.searchTestSeries("101");
        assertNotNull("Series should be found", result);
        assertEquals("Series name should match", "Extreme Sports", result.SeriesName);
        assertEquals("Series age should match", "12", result.SeriesAge);
        assertEquals("Episode count should match", "10", result.SeriesNumberOfEpisodes);
    }

    @Test
    //The test will determine that no series was found
    public void TestSearchSeries_SeriesNotFound() {
        SeriesModel result = series.searchTestSeries("999");
        assertNull("Series should not be found", result);
    }

    @Test
    //The test will determine that the series has been successfully updated
    public void TestUpdateSeries() {
        boolean updateResult = series.updateTestSeries("101", "Extreme Sports 2025", "14", "12");
        assertTrue("Series should be updated successfully", updateResult);

        SeriesModel updated = series.searchTestSeries("101");
        assertEquals("Name should be updated", "Extreme Sports 2025", updated.SeriesName);
        assertEquals("Age should be updated", "14", updated.SeriesAge);
        assertEquals("Episodes should be updated", "12", updated.SeriesNumberOfEpisodes);
    }

    @Test
    //The test will determine that the series has been successfully deleted 
    public void TestDeleteSeries() {
        boolean deleteResult = series.deleteTestSeries("101");
        assertTrue("Series should be deleted successfully", deleteResult);

        SeriesModel deleted = series.searchTestSeries("101");
        assertNull("Series should no longer exist", deleted);
    }

    @Test
    //The test will determine that the series has not been deleted
    public void TestDeleteSeries_SeriesNotFound() {
        boolean deleteResult = series.deleteTestSeries("999");
        assertFalse("Delete should fail for non-existent series", deleteResult);
    }

    @Test
    //The test will determine that the series age restriction is valid
    public void TestSeriesAgeRestriction_AgeValid() {
        assertTrue("Age 5 should be valid", series.isAgeValid("5"));
        assertTrue("Age 12 should be valid", series.isAgeValid("12"));
        assertTrue("Age 18 should be valid", series.isAgeValid("18"));
    }

    @Test
    //The test will determine that the series age is invalid
    public void TestSeriesAgeRestriction_SeriesAgeInValid() {
        assertFalse("Age 1 should be invalid", series.isAgeValid("1"));
        assertFalse("Age 19 should be invalid", series.isAgeValid("19"));
        assertFalse("Non-numeric age should be invalid", series.isAgeValid("abc"));
        assertFalse("Empty age should be invalid", series.isAgeValid(""));
    }
}
