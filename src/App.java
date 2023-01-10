import codeathon.Roundone;
import lists.HeadInsertBenchmark;
import sets.SetDemo;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Removing Duplicates from List");
        Roundone.demoListsRemoveDuplicates();
        System.out.println("\nUnique Elements b/w 2 lists");
        Roundone.findUniqueElementsInTwoLists();
        // System.out.println("/////////////////////////// Illustration of Collections performances ///////////////////////////////////");
        // System.out.println("\n\n\n--------------------------------Lists--------------------------------\n\n");
        
        // // Lists benchmark - ArrayList vs LinkedList (head insertion)
        // HeadInsertBenchmark.run(99999, 2);
        
        // System.out.println("\n\n\n--------------------------------sets--------------------------------\n\n");

        // // Sets demonstration - HashSet, LinkedHashSet, TreeSet (ordering & performance)
        // SetDemo.demonstrateAll();
    }
}
