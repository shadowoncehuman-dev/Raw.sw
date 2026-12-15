package defpackage;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class en8 {
    public static final char[] a;

    static {
        char[] cArr = new char[80];
        a = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static void a(StringBuilder sb, int i, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                a(sb, i, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                a(sb, i, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        c(i, sb);
        if (!str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Character.toLowerCase(str.charAt(0)));
            for (int i2 = 1; i2 < str.length(); i2++) {
                char cCharAt = str.charAt(i2);
                if (Character.isUpperCase(cCharAt)) {
                    sb2.append("_");
                }
                sb2.append(Character.toLowerCase(cCharAt));
            }
            str = sb2.toString();
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            el8 el8Var = el8.z;
            sb.append(vv.R(new el8(((String) obj).getBytes(jm8.a))));
            sb.append('\"');
            return;
        }
        if (obj instanceof el8) {
            sb.append(": \"");
            sb.append(vv.R((el8) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof bm8) {
            sb.append(" {");
            b((bm8) obj, sb, i + 2);
            sb.append("\n");
            c(i, sb);
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        int i3 = i + 2;
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        a(sb, i3, "key", entry.getKey());
        a(sb, i3, "value", entry.getValue());
        sb.append("\n");
        c(i, sb);
        sb.append("}");
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0200 */
    public static void b(bm8 bm8Var, StringBuilder sb, int i) {
        int i2;
        int i3;
        boolean zEquals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = bm8Var.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i4 = 0;
        while (true) {
            i2 = 3;
            if (i4 >= length) {
                break;
            }
            Method method3 = declaredMethods[i4];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        map.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i4++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i2);
            if (!strSubstring.endsWith("List") || strSubstring.endsWith("OrBuilderList") || strSubstring.equals("List") || (method2 = (Method) entry.getValue()) == null) {
                i3 = i2;
            } else {
                i3 = i2;
                if (method2.getReturnType().equals(List.class)) {
                    a(sb, i, strSubstring.substring(0, strSubstring.length() - 4), bm8.m(method2, bm8Var, new Object[0]));
                }
                i2 = i3;
            }
            if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                a(sb, i, strSubstring.substring(0, strSubstring.length() - 3), bm8.m(method, bm8Var, new Object[0]));
            } else if (hashSet.contains("set".concat(strSubstring)) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey("get".concat(strSubstring.substring(0, strSubstring.length() - 5))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objM = bm8.m(method4, bm8Var, new Object[0]);
                    if (method5 == null) {
                        if (objM instanceof Boolean) {
                            if (((Boolean) objM).booleanValue()) {
                                a(sb, i, strSubstring, objM);
                            }
                        } else if (objM instanceof Integer) {
                            if (((Integer) objM).intValue() != 0) {
                                a(sb, i, strSubstring, objM);
                            }
                        } else if (objM instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) objM).floatValue()) != 0) {
                                a(sb, i, strSubstring, objM);
                            }
                        } else if (!(objM instanceof Double)) {
                            if (objM instanceof String) {
                                zEquals = objM.equals("");
                            } else if (objM instanceof el8) {
                                zEquals = objM.equals(el8.z);
                            } else if (objM instanceof uk8) {
                                if (objM != ((bm8) ((bm8) ((uk8) objM)).n(6))) {
                                    a(sb, i, strSubstring, objM);
                                }
                            } else if (!(objM instanceof Enum) || ((Enum) objM).ordinal() != 0) {
                                a(sb, i, strSubstring, objM);
                            }
                            if (!zEquals) {
                                a(sb, i, strSubstring, objM);
                            }
                        } else if (Double.doubleToRawLongBits(((Double) objM).doubleValue()) != 0) {
                            a(sb, i, strSubstring, objM);
                        }
                    } else if (((Boolean) bm8.m(method5, bm8Var, new Object[0])).booleanValue()) {
                        a(sb, i, strSubstring, objM);
                    }
                }
            }
            i2 = i3;
        }
        co8 co8Var = bm8Var.zzc;
        if (co8Var != null) {
            for (int i5 = 0; i5 < co8Var.a; i5++) {
                a(sb, i, String.valueOf(co8Var.b[i5] >>> 3), co8Var.c[i5]);
            }
        }
    }

    public static void c(int i, StringBuilder sb) {
        while (i > 0) {
            int i2 = 80;
            if (i <= 80) {
                i2 = i;
            }
            sb.append(a, 0, i2);
            i -= i2;
        }
    }
}
