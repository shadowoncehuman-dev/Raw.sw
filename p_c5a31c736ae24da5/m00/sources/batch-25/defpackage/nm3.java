package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class nm3 {
    public final int a;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList(0);
    public final ArrayList d = new ArrayList(0);
    public final ArrayList e;

    public nm3(int i) {
        this.a = i;
        nd4.a.getClass();
        List listA = md4.a();
        ArrayList arrayList = new ArrayList(il0.j0(listA, 10));
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            ((fg3) ((nd4) it.next())).getClass();
            arrayList.add(new uf3());
        }
        this.e = arrayList;
    }
}
