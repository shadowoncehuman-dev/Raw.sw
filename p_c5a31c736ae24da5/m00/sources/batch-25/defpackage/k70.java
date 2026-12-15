package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class k70 {
    public static final Map a;
    public static final LinkedHashMap b;
    public static final Set c;
    public static final Set d;

    static {
        of2 of2Var = uy6.j;
        Pair pair = new Pair(of2Var.a(vi4.e("name")).g(), vy6.d);
        Pair pair2 = new Pair(of2Var.a(vi4.e("ordinal")).g(), vi4.e("ordinal"));
        Pair pair3 = new Pair(hl0.c(uy6.C, "size"), vi4.e("size"));
        nf2 nf2Var = uy6.G;
        Map mapU = x14.U(pair, pair2, pair3, new Pair(hl0.c(nf2Var, "size"), vi4.e("size")), new Pair(uy6.e.a(vi4.e("length")).g(), vi4.e("length")), new Pair(hl0.c(nf2Var, "keys"), vi4.e("keySet")), new Pair(hl0.c(nf2Var, "values"), vi4.e("values")), new Pair(hl0.c(nf2Var, "entries"), vi4.e("entrySet")), new Pair(hl0.c(uy6.a0, "size"), vi4.e("length")), new Pair(hl0.c(uy6.b0, "size"), vi4.e("length")), new Pair(hl0.c(uy6.c0, "size"), vi4.e("length")));
        a = mapU;
        Set<Map.Entry> setEntrySet = mapU.entrySet();
        ArrayList<Pair> arrayList = new ArrayList(il0.j0(setEntrySet, 10));
        for (Map.Entry entry : setEntrySet) {
            arrayList.add(new Pair(((nf2) entry.getKey()).a.f(), entry.getValue()));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Pair pair4 : arrayList) {
            vi4 vi4Var = (vi4) pair4.y;
            Object arrayList2 = linkedHashMap.get(vi4Var);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(vi4Var, arrayList2);
            }
            ((List) arrayList2).add((vi4) pair4.x);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(y14.Q(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Object key = entry2.getKey();
            Iterable iterable = (Iterable) entry2.getValue();
            iterable.getClass();
            linkedHashMap2.put(key, gl0.b1(gl0.e1(iterable)));
        }
        b = linkedHashMap2;
        Map map = a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry3 : map.entrySet()) {
            String str = gb3.a;
            uh0 uh0VarG = gb3.g(((nf2) entry3.getKey()).b().a);
            uh0VarG.getClass();
            linkedHashSet.add(uh0VarG.a().a((vi4) entry3.getValue()));
        }
        Set setKeySet = a.keySet();
        c = setKeySet;
        ArrayList arrayList3 = new ArrayList(il0.j0(setKeySet, 10));
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            arrayList3.add(((nf2) it.next()).a.f());
        }
        d = gl0.f1(arrayList3);
    }
}
