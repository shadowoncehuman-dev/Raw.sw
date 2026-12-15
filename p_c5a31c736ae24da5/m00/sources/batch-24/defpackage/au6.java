package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class au6 {
    public static final ArrayList a;
    public static final ArrayList b;
    public static final Map c;
    public static final LinkedHashMap d;
    public static final Set e;
    public static final Set f;
    public static final wt6 g;
    public static final Map h;
    public static final LinkedHashMap i;
    public static final HashSet j;
    public static final LinkedHashMap k;

    static {
        Set setZ0 = zk.z0(new String[]{"containsAll", "removeAll", "retainAll"});
        ArrayList arrayList = new ArrayList(il0.j0(setZ0, 10));
        Iterator it = setZ0.iterator();
        while (it.hasNext()) {
            arrayList.add(dk4.e("java/util/Collection", (String) it.next(), "Ljava/util/Collection;", jg3.B.z));
        }
        a = arrayList;
        ArrayList arrayList2 = new ArrayList(il0.j0(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((wt6) it2.next()).e);
        }
        b = arrayList2;
        ArrayList arrayList3 = a;
        ArrayList arrayList4 = new ArrayList(il0.j0(arrayList3, 10));
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            arrayList4.add(((wt6) it3.next()).b.b());
        }
        String strConcat = "java/util/".concat("Collection");
        jg3 jg3Var = jg3.B;
        String str = jg3Var.z;
        String str2 = jg3Var.z;
        wt6 wt6VarE = dk4.e(strConcat, "contains", "Ljava/lang/Object;", str);
        zt6 zt6Var = zt6.A;
        Pair pair = new Pair(wt6VarE, zt6Var);
        Pair pair2 = new Pair(dk4.e("java/util/".concat("Collection"), "remove", "Ljava/lang/Object;", str2), zt6Var);
        Pair pair3 = new Pair(dk4.e("java/util/".concat("Map"), "containsKey", "Ljava/lang/Object;", str2), zt6Var);
        Pair pair4 = new Pair(dk4.e("java/util/".concat("Map"), "containsValue", "Ljava/lang/Object;", str2), zt6Var);
        Pair pair5 = new Pair(dk4.e("java/util/".concat("Map"), "remove", "Ljava/lang/Object;Ljava/lang/Object;", str2), zt6Var);
        Pair pair6 = new Pair(dk4.e("java/util/".concat("Map"), "getOrDefault", "Ljava/lang/Object;Ljava/lang/Object;", "Ljava/lang/Object;"), zt6.B);
        wt6 wt6VarE2 = dk4.e("java/util/".concat("Map"), "get", "Ljava/lang/Object;", "Ljava/lang/Object;");
        zt6 zt6Var2 = zt6.y;
        Pair pair7 = new Pair(wt6VarE2, zt6Var2);
        Pair pair8 = new Pair(dk4.e("java/util/".concat("Map"), "remove", "Ljava/lang/Object;", "Ljava/lang/Object;"), zt6Var2);
        String strConcat2 = "java/util/".concat("List");
        jg3 jg3Var2 = jg3.F;
        wt6 wt6VarE3 = dk4.e(strConcat2, "indexOf", "Ljava/lang/Object;", jg3Var2.z);
        zt6 zt6Var3 = zt6.z;
        Map mapU = x14.U(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, new Pair(wt6VarE3, zt6Var3), new Pair(dk4.e("java/util/".concat("List"), "lastIndexOf", "Ljava/lang/Object;", jg3Var2.z), zt6Var3)});
        c = mapU;
        LinkedHashMap linkedHashMap = new LinkedHashMap(y14.Q(mapU.size()));
        for (Map.Entry entry : mapU.entrySet()) {
            linkedHashMap.put(((wt6) entry.getKey()).e, entry.getValue());
        }
        d = linkedHashMap;
        LinkedHashSet linkedHashSetG = ml6.G(c.keySet(), a);
        ArrayList arrayList5 = new ArrayList(il0.j0(linkedHashSetG, 10));
        Iterator it4 = linkedHashSetG.iterator();
        while (it4.hasNext()) {
            arrayList5.add(((wt6) it4.next()).b);
        }
        e = gl0.f1(arrayList5);
        ArrayList arrayList6 = new ArrayList(il0.j0(linkedHashSetG, 10));
        Iterator it5 = linkedHashSetG.iterator();
        while (it5.hasNext()) {
            arrayList6.add(((wt6) it5.next()).e);
        }
        f = gl0.f1(arrayList6);
        jg3 jg3Var3 = jg3.F;
        String str3 = jg3Var3.z;
        String str4 = jg3Var3.z;
        wt6 wt6VarE4 = dk4.e("java/util/List", "removeAt", str3, "Ljava/lang/Object;");
        g = wt6VarE4;
        Map mapU2 = x14.U(new Pair[]{new Pair(dk4.e("java/lang/".concat("Number"), "toByte", "", jg3.D.z), vi4.e("byteValue")), new Pair(dk4.e("java/lang/".concat("Number"), "toShort", "", jg3.E.z), vi4.e("shortValue")), new Pair(dk4.e("java/lang/".concat("Number"), "toInt", "", str4), vi4.e("intValue")), new Pair(dk4.e("java/lang/".concat("Number"), "toLong", "", jg3.H.z), vi4.e("longValue")), new Pair(dk4.e("java/lang/".concat("Number"), "toFloat", "", jg3.G.z), vi4.e("floatValue")), new Pair(dk4.e("java/lang/".concat("Number"), "toDouble", "", jg3.I.z), vi4.e("doubleValue")), new Pair(wt6VarE4, vi4.e("remove")), new Pair(dk4.e("java/lang/".concat("CharSequence"), "get", str4, jg3.C.z), vi4.e("charAt")), new Pair(dk4.e("java/util/concurrent/atomic/".concat("AtomicInteger"), "load", "", "I"), vi4.e("get")), new Pair(dk4.e("java/util/concurrent/atomic/".concat("AtomicInteger"), "store", "I", "V"), vi4.e("set")), new Pair(dk4.e("java/util/concurrent/atomic/".concat("AtomicInteger"), "exchange", "I", "I"), vi4.e("getAndSet")), new Pair(dk4.e("java/util/concurrent/atomic/".concat("AtomicInteger"), "fetchAndAdd", "I", "I"), vi4.e("getAndAdd")), new Pair(dk4.e("java/util/concurrent/atomic/".concat("AtomicInteger"), "addAndFetch", "I", "I"), vi4.e("addAndGet")), new Pair(dk4.e("java/util/concurrent/atomic/".concat("AtomicLong"), "load", "", "J"), vi4.e("get")), new Pair(dk4.e("java/util/concurrent/atomic/".concat("AtomicLong"), "store", "J", "V"), vi4.e("set")), new Pair(dk4.e("java/util/concurrent/atomic/".concat("AtomicLong"), "exchange", "J", "J"), vi4.e("getAndSet")), new Pair(dk4.e("java/util/concurrent/atomic/".concat("AtomicLong"), "fetchAndAdd", "J", "J"), vi4.e("getAndAdd")), new Pair(dk4.e("java/util/concurrent/atomic/".concat("AtomicLong"), "addAndFetch", "J", "J"), vi4.e("addAndGet")), new Pair(dk4.e("java/util/concurrent/atomic/".concat("AtomicBoolean"), "load", "", "Z"), vi4.e("get")), new Pair(dk4.e("java/util/concurrent/atomic/".concat("AtomicBoolean"), "store", "Z", "V"), vi4.e("set")), new Pair(dk4.e("java/util/concurrent/atomic/".concat("AtomicBoolean"), "exchange", "Z", "Z"), vi4.e("getAndSet")), new Pair(dk4.e("java/util/concurrent/atomic/".concat("AtomicReference"), "load", "", "Ljava/lang/Object;"), vi4.e("get")), new Pair(dk4.e("java/util/concurrent/atomic/".concat("AtomicReference"), "store", "Ljava/lang/Object;", "V"), vi4.e("set")), new Pair(dk4.e("java/util/concurrent/atomic/".concat("AtomicReference"), "exchange", "Ljava/lang/Object;", "Ljava/lang/Object;"), vi4.e("getAndSet")), new Pair(dk4.e("java/util/concurrent/atomic/".concat("AtomicIntegerArray"), "loadAt", "I", "I"), vi4.e("get")), new Pair(dk4.e("java/util/concurrent/atomic/".concat("AtomicIntegerArray"), "storeAt", "II", "V"), vi4.e("set")), new Pair(dk4.e("java/util/concurrent/atomic/".concat("AtomicIntegerArray"), "exchangeAt", "II", "I"), vi4.e("getAndSet")), new Pair(dk4.e("java/util/concurrent/atomic/".concat("AtomicIntegerArray"), "compareAndSetAt", "III", "Z"), vi4.e("compareAndSet")), new Pair(dk4.e("java/util/concurrent/atomic/".concat("AtomicIntegerArray"), "fetchAndAddAt", "II", "I"), vi4.e("getAndAdd")), new Pair(dk4.e("java/util/concurrent/atomic/".concat("AtomicIntegerArray"), "addAndFetchAt", "II", "I"), vi4.e("addAndGet")), new Pair(dk4.e("java/util/concurrent/atomic/".concat("AtomicLongArray"), "loadAt", "I", "J"), vi4.e("get")), new Pair(dk4.e("java/util/concurrent/atomic/".concat("AtomicLongArray"), "storeAt", "IJ", "V"), vi4.e("set")), new Pair(dk4.e("java/util/concurrent/atomic/".concat("AtomicLongArray"), "exchangeAt", "IJ", "J"), vi4.e("getAndSet")), new Pair(dk4.e("java/util/concurrent/atomic/".concat("AtomicLongArray"), "compareAndSetAt", "IJJ", "Z"), vi4.e("compareAndSet")), new Pair(dk4.e("java/util/concurrent/atomic/".concat("AtomicLongArray"), "fetchAndAddAt", "IJ", "J"), vi4.e("getAndAdd")), new Pair(dk4.e("java/util/concurrent/atomic/".concat("AtomicLongArray"), "addAndFetchAt", "IJ", "J"), vi4.e("addAndGet")), new Pair(dk4.e("java/util/concurrent/atomic/".concat("AtomicReferenceArray"), "loadAt", "I", "Ljava/lang/Object;"), vi4.e("get")), new Pair(dk4.e("java/util/concurrent/atomic/".concat("AtomicReferenceArray"), "storeAt", "ILjava/lang/Object;", "V"), vi4.e("set")), new Pair(dk4.e("java/util/concurrent/atomic/".concat("AtomicReferenceArray"), "exchangeAt", "ILjava/lang/Object;", "Ljava/lang/Object;"), vi4.e("getAndSet")), new Pair(dk4.e("java/util/concurrent/atomic/".concat("AtomicReferenceArray"), "compareAndSetAt", "ILjava/lang/Object;Ljava/lang/Object;", "Z"), vi4.e("compareAndSet"))});
        h = mapU2;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(y14.Q(mapU2.size()));
        for (Map.Entry entry2 : mapU2.entrySet()) {
            linkedHashMap2.put(((wt6) entry2.getKey()).e, entry2.getValue());
        }
        i = linkedHashMap2;
        Map map = h;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry3 : map.entrySet()) {
            wt6 wt6Var = (wt6) entry3.getKey();
            vi4 vi4Var = (vi4) entry3.getValue();
            String str5 = wt6Var.a;
            String str6 = wt6Var.c;
            String str7 = wt6Var.d;
            vi4Var.getClass();
            linkedHashSet.add(str5 + '.' + (vi4Var + '(' + str6 + ')' + str7));
        }
        Set setKeySet = h.keySet();
        HashSet hashSet = new HashSet();
        Iterator it6 = setKeySet.iterator();
        while (it6.hasNext()) {
            hashSet.add(((wt6) it6.next()).b);
        }
        j = hashSet;
        Set<Map.Entry> setEntrySet = h.entrySet();
        ArrayList<Pair> arrayList7 = new ArrayList(il0.j0(setEntrySet, 10));
        for (Map.Entry entry4 : setEntrySet) {
            arrayList7.add(new Pair(((wt6) entry4.getKey()).b, entry4.getValue()));
        }
        int iQ = y14.Q(il0.j0(arrayList7, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(iQ);
        for (Pair pair9 : arrayList7) {
            linkedHashMap3.put((vi4) pair9.y, (vi4) pair9.x);
        }
        k = linkedHashMap3;
    }
}
