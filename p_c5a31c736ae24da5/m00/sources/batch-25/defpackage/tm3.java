package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class tm3 {
    public final int a;
    public final ArrayList b;
    public final ArrayList c;
    public final ArrayList d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList g;
    public final ArrayList h;

    public tm3(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = new ArrayList(0);
        this.c = new ArrayList(0);
        this.d = new ArrayList(0);
        this.e = new ArrayList();
        this.f = new ArrayList(0);
        this.g = new ArrayList(0);
        nd4.a.getClass();
        List listA = md4.a();
        ArrayList arrayList = new ArrayList(il0.j0(listA, 10));
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            ((fg3) ((nd4) it.next())).getClass();
            arrayList.add(new xf3());
        }
        this.h = arrayList;
    }
}
