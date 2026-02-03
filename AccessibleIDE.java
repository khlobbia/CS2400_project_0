// Kyan Lobbia
// CS 1400
// Assignment 7
// 25-12-08


//commit 1


public class AccessibleIDE{
    
    private String ideName;
    private AccessibleFeature[] features = new AccessibleFeature[0];

    public void addFeature(AccessibleFeature newfeature){
        AccessibleFeature[] oldFeatures = features.clone();
        features = new AccessibleFeature[oldFeatures.length+1];
        for(int i = 0; i < oldFeatures.length; i++){
            features[i] = oldFeatures[i];
        }
        features[features.length-1] = newfeature;
    }
    public void listFeatures(){
        for(int i = 0 ; i < features.length; i++){
            System.out.println(features[i]);
        }
    }
    public int countEnabled(){
        int amt = 0;
        for(AccessibleFeature looking: features){
            if (looking.enabled) amt++;
        }
        return amt;
    }

    public void setName(String newname){ideName = newname;}
    public String getName(){return ideName;}




    public static void main(String[] args)
    {
        AccessibleIDE myIDE = new AccessibleIDE();
        myIDE.setName("Notepad++");
        myIDE.addFeature(new AccessibleFeature("Distraction Free Mode", "Puts the application in fullscreen, hiding everything but the text.", true));
        myIDE.addFeature(new AccessibleFeature("Post-it", "Hides the title, menu, and toolbar while keeping the same window size, good for splitting with other windows while minimizing distractions.", false));
        myIDE.addFeature(new AccessibleFeature("Show Symbols", "Markers for tabs, spaces, end of line, word wrap, and more. Makes it easier to keep track of text.", true));

        System.out.println("Here's the IDE name: ");
        System.out.println(myIDE.getName());
        System.out.println("Features:");
        myIDE.listFeatures();
        System.out.println("Here's how many are enabled:");
        System.out.println(myIDE.countEnabled());
        System.out.println("Here's how many have been created in total:");
        System.out.println(FeatureTracker.getTotalFeatures());
    }




}