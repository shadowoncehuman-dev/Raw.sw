package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class w75 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final HashMap e;
    public final HashMap f;
    public final HashMap g;
    public final HashMap h;
    public final HashSet i;

    public w75(int i, int i2, int i3, int i4, HashMap map, HashMap map2, HashMap map3, HashMap map4, HashSet hashSet) {
        hashSet.getClass();
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = map;
        this.f = map2;
        this.g = map3;
        this.h = map4;
        this.i = new HashSet(hashSet);
    }

    public final ArrayList a() {
        Object obj = this.f.get(Integer.valueOf(this.b));
        if (obj == null) {
            a66.m("Required value was null.");
            return null;
        }
        Iterable iterable = (Iterable) obj;
        ArrayList arrayList = new ArrayList(il0.j0(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((cd7) it.next()).a));
        }
        return arrayList;
    }
}
