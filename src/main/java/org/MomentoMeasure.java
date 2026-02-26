package org;

import java.lang.reflect.Field;
import java.util.IdentityHashMap;


public class MomentoMeasure {

    public static long measure(Object obj) throws Exception {
        if(obj == null) return 0;
        IdentityHashMap<Object, Boolean> visited = new IdentityHashMap<>();
        return measure(obj, visited);
    }

    private static long measure(Object obj,
                                IdentityHashMap<Object, Boolean> visited) throws Exception {
        if (obj == null) return 0; // if objects is not exist, return 0 bytes.
        if (visited.containsKey(obj)){
            return 0;
        }else{
            visited.put(obj, true);
        }
        long sum = 0;

        //Wir become all of fields here.
        Field[] fields = obj.getClass().getDeclaredFields();

        // here wir going throw the field.
        for (Field field : fields) {

            field.setAccessible(true);
            Class<?> type = field.getType();  // Here is like am taking a pass with info about class or something like.

            //Here i made another method,which calculated it itself
            if (type.isPrimitive()) {
                sum += primitiveSize(type.getName());
            } else {
                sum += 8;
                Object value = field.get(obj);
                if (value != null){
                    sum += measure(value, visited);
                }
            }
        }
        return sum;
    }

    private static int primitiveSize(String name) {
        switch (name) {
            case "int": return 4;
            case "long": return 8;
            case "double": return 8;
            case "char": return 2;
            case "short": return 2;
            case "float": return 4;
            case "byte": return 1;
            case "boolean": return 1;
            default: throw new IllegalArgumentException("Unknown primitive: " + name);
        }
    }
}