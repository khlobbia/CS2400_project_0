// Kyan Lobbia
// CS 1400
// Assignment 7
// 25-12-08


public class AccessibleFeature{

    String name;
    String desc;
    boolean enabled;

    public AccessibleFeature(String name, String desc, boolean enabled){
        this.name = name;
        this.desc = desc;
        this.enabled = enabled;
        FeatureTracker.incrementCount();
    }
    public AccessibleFeature(AccessibleFeature other){
        this(other.name, other.desc, other.enabled);
    }
    @Override
    public String toString(){
        return name+"- enabled: "+enabled;
    }
    
    public boolean equals(AccessibleFeature other){
        return name.equals(other.name) && enabled == other.enabled;
    }
}