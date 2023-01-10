package codeathon;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class Roundone {

    public static void demoListsRemoveDuplicates() {
        removeDuplicatesFromList();
        removeDuplicatesFromListUsingSets();
    }

    private static void removeDuplicatesFromList() {
        System.out.println("-> removeDuplicatesFromList | using list only");
        List<String> duplicatList = new ArrayList<String>(Arrays.asList("ram", "sham", "jyoti", "ram", "jyoti"));
        System.out.println("\tOriginal List: " + duplicatList);
        List<String> uniqueList = new ArrayList<String>();

        for (String item : duplicatList) {
            if (!uniqueList.contains(item)) {
                uniqueList.add(item);
            }
        }

        System.out.println("\tUnique List: " + uniqueList);

    }

    private static void removeDuplicatesFromListUsingSets() {

        System.out.println("-> removeDuplicatesFromListUsingSets | using sets ");

        List<String> duplicatList = new ArrayList<String>(Arrays.asList("ram", "sham", "jyoti", "ram", "jyoti"));
        Set<String> uniqSet = new LinkedHashSet<String>(duplicatList);

        System.out.println("\tOriginal List: " + duplicatList);
        System.out.println("\tUnique List: " + uniqSet);

    }

    public static void findUniqueElementsInTwoLists() {
        List<String> list1 = new ArrayList<String>(Arrays.asList("ram", "sham", "jyoti"));
        System.out.println("\tlist1 = " + list1);
        List<String> list2 = new ArrayList<String>(Arrays.asList("ram", "hari", "jyoti"));
        System.out.println("\tlist2 = " + list2);

        Set<String> uniqueElements = new LinkedHashSet<String>(list1);
        uniqueElements.addAll(list2);

        System.out.println("Unique elements in both lists: " + uniqueElements);
    }

}