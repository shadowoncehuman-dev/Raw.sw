package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ae5 {
    public final ArrayList a;
    public final i57 b;
    public int c;
    public boolean d;

    public ae5(i57 i57Var, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        this.a = arrayList2;
        if (arrayList.size() > 0) {
            throw d37.h(0, arrayList);
        }
        if (arrayList.size() > 0) {
            throw d37.h(0, arrayList);
        }
        ArrayList arrayList3 = i57Var.b;
        if (!arrayList3.contains(this)) {
            arrayList3.add(this);
            int size = arrayList2.size() - 1;
            if (size >= 0) {
                throw d37.h(size, arrayList2);
            }
            int size2 = arrayList2.size() - 1;
            if (size2 >= 0) {
                throw d37.h(size2, arrayList2);
            }
        }
        this.b = i57Var;
    }
}
