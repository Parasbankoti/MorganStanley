package StreamsAPI;

import java.util.List;

class Parent {
    private List<Child> childs;
}
class Child {
    private List<SubChild> subChilds;
}
class SubChild {
    private String name; // e.g. "abc-123-xyz", "abc-456", "789-xyz", "abc-def-321-xyz"
    private String type; // Possible values: "http", "https", "ssl", "tcp"
}
public class YatharthStreams {
/*
 write a method that takes List<Parent> as input and returns a Map<String, List<String>> where:
        Key: type of the SubChild (http, https, ssl)
        Value: A list of numeric parts extracted from the name field of each SubChild, excluding any entry where type is "tcp".
      ex
      {
        "ssl": ["123", "456"],
        "https": ["321"],
        "http": ["789"]
      }*
*/
    public static void main(String[] args) {

    }
}
