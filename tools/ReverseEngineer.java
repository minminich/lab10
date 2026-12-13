import java.io.File;
import java.lang.reflect.*;
import java.util.*;

// строит диаграмму классов PlantUML по скомпилированным классам из out/
public class ReverseEngineer {
    static Set<String> names = new TreeSet<>();

    public static void main(String[] args) throws Exception {
        for (File f : new File("out").listFiles()) {
            String n = f.getName();
            if (n.endsWith(".class") && !n.contains("$")) names.add(n.replace(".class", ""));
        }
        StringBuilder links = new StringBuilder();
        System.out.println("@startuml\nskinparam classAttributeIconSize 0\ntitle Обратный инжиниринг (построено по коду)");
        for (String n : names) {
            Class<?> c = Class.forName(n);
            System.out.println((Modifier.isAbstract(c.getModifiers()) ? "abstract class " : "class ") + n + " {");
            for (Field f : c.getDeclaredFields()) {
                if (f.isSynthetic()) continue;
                System.out.println("  " + mod(f.getModifiers()) + f.getName() + " : " + type(f.getGenericType()));
                String t = type(f.getGenericType()).replace("List<", "").replace(">", "");
                if (names.contains(t)) {
                    String many = f.getType() == List.class ? "\"*\" " : "\"1\" ";
                    links.append(n + " --> " + many + t + " : " + f.getName() + "\n");
                }
            }
            for (Constructor<?> k : c.getDeclaredConstructors()) {
                System.out.println("  " + mod(k.getModifiers()) + n + "(" + params(k.getGenericParameterTypes()) + ")");
            }
            Method[] ms = c.getDeclaredMethods();
            Arrays.sort(ms, Comparator.comparing(Method::getName));
            for (Method m : ms) {
                if (m.isSynthetic()) continue;
                System.out.println("  " + mod(m.getModifiers()) + m.getName() + "(" + params(m.getGenericParameterTypes())
                        + ") : " + type(m.getGenericReturnType()));
            }
            System.out.println("}");
            if (names.contains(c.getSuperclass().getSimpleName())) {
                links.append(c.getSuperclass().getSimpleName() + " <|-- " + n + "\n");
            }
        }
        System.out.print(links);
        System.out.println("@enduml");
    }

    static String mod(int m) {
        String s = Modifier.isPublic(m) ? "+" : Modifier.isPrivate(m) ? "-" : Modifier.isProtected(m) ? "#" : "~";
        return Modifier.isStatic(m) ? "{static} " + s : s;
    }

    static String type(Type t) {
        return t.getTypeName().replaceAll("\\b[a-z]+\\.", "");
    }

    static String params(Type[] types) {
        StringJoiner j = new StringJoiner(", ");
        for (Type t : types) j.add(type(t));
        return j.toString();
    }
}
