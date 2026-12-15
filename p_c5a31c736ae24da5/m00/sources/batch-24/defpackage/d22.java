package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class d22 {
    public static final LinkedHashMap a;
    public static final Map b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        a = linkedHashMap;
        b(ry6.x, a("java.util.ArrayList", "java.util.LinkedList"));
        b(ry6.y, a("java.util.HashSet", "java.util.TreeSet", "java.util.LinkedHashSet"));
        b(ry6.z, a("java.util.HashMap", "java.util.TreeMap", "java.util.LinkedHashMap", "java.util.concurrent.ConcurrentHashMap", "java.util.concurrent.ConcurrentSkipListMap"));
        nf2 nf2Var = new nf2("java.util.function.Function");
        b(new uh0(nf2Var.b(), nf2Var.a.f()), a("java.util.function.UnaryOperator"));
        nf2 nf2Var2 = new nf2("java.util.function.BiFunction");
        b(new uh0(nf2Var2.b(), nf2Var2.a.f()), a("java.util.function.BinaryOperator"));
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(new Pair(((uh0) entry.getKey()).a(), ((uh0) entry.getValue()).a()));
        }
        b = x14.a0(arrayList);
    }

    public static ArrayList a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            nf2 nf2Var = new nf2(str);
            arrayList.add(new uh0(nf2Var.b(), nf2Var.a.f()));
        }
        return arrayList;
    }

    public static void b(uh0 uh0Var, ArrayList arrayList) {
        for (Object obj : arrayList) {
            a.put(obj, uh0Var);
        }
    }
}
