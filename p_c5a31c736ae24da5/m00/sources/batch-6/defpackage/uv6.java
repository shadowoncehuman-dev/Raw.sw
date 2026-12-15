package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class uv6 implements v82 {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;
    public final sv6 e;
    public final tv6[] f;
    public final long g;
    public final long h;

    public uv6(int i, int i2, long j, long j2, int i3, boolean z, sv6 sv6Var, tv6[] tv6VarArr) {
        this.a = i;
        this.b = i2;
        this.g = j;
        this.h = j2;
        this.c = i3;
        this.d = z;
        this.e = sv6Var;
        this.f = tv6VarArr;
    }

    public final Object a(List list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        tv6 tv6Var = null;
        int i = 0;
        while (i < arrayList.size()) {
            r07 r07Var = (r07) arrayList.get(i);
            tv6 tv6Var2 = this.f[r07Var.y];
            if (tv6Var2 != tv6Var && tv6Var != null) {
                arrayList2.add(tv6Var.a((ue2[]) arrayList3.toArray(new ue2[0])));
                arrayList3.clear();
            }
            arrayList3.add(tv6Var2.j[r07Var.z]);
            i++;
            tv6Var = tv6Var2;
        }
        if (tv6Var != null) {
            arrayList2.add(tv6Var.a((ue2[]) arrayList3.toArray(new ue2[0])));
        }
        return new uv6(this.a, this.b, this.g, this.h, this.c, this.d, this.e, (tv6[]) arrayList2.toArray(new tv6[0]));
    }
}
