// Kyan Lobbia
// CS 1400
// Assignment 7
// 25-12-08

public class FeatureTracker{
    private static int totalFeaturesCreated = 0;
    public static void incrementCount(){totalFeaturesCreated++;}
    public static int getTotalFeatures(){return totalFeaturesCreated;}
}