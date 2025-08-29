package Interview;

import java.util.LinkedHashMap;
import java.util.Map;

public class CacheClass {
    static int count =0;

    static LinkedHashMap<CacheClass,Integer> map = new LinkedHashMap<>();


    private CacheClass(){

    }

    public static CacheClass createInstance(){
        if(count > 5)
            for(Map.Entry<CacheClass,Integer> element : map.entrySet()){
                map.remove(element);
                break;
        }
        CacheClass cs = new CacheClass();
        map.put(cs,count);
        count++;
        return cs;

    }


}
