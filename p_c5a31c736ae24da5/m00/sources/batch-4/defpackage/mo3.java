package defpackage;

import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mo3 {
    public final List a;
    public final zy3 b;
    public final String c;
    public final long d;
    public final int e;
    public final long f;
    public final String g;
    public final List h;
    public final db i;
    public final int j;
    public final int k;
    public final int l;
    public final float m;
    public final float n;
    public final float o;
    public final float p;
    public final xa q;
    public final ba5 r;
    public final ya s;
    public final List t;
    public final int u;
    public final boolean v;
    public final z98 w;
    public final k71 x;
    public final int y;

    public mo3(List list, zy3 zy3Var, String str, long j, int i, long j2, String str2, List list2, db dbVar, int i2, int i3, int i4, float f, float f2, float f3, float f4, xa xaVar, ba5 ba5Var, List list3, int i5, ya yaVar, boolean z, z98 z98Var, k71 k71Var, int i6) {
        this.a = list;
        this.b = zy3Var;
        this.c = str;
        this.d = j;
        this.e = i;
        this.f = j2;
        this.g = str2;
        this.h = list2;
        this.i = dbVar;
        this.j = i2;
        this.k = i3;
        this.l = i4;
        this.m = f;
        this.n = f2;
        this.o = f3;
        this.p = f4;
        this.q = xaVar;
        this.r = ba5Var;
        this.t = list3;
        this.u = i5;
        this.s = yaVar;
        this.v = z;
        this.w = z98Var;
        this.x = k71Var;
        this.y = i6;
    }

    public final String a(String str) {
        int i;
        StringBuilder sbM = bv0.m(str);
        sbM.append(this.c);
        sbM.append("\n");
        long j = this.f;
        zy3 zy3Var = this.b;
        mo3 mo3Var = (mo3) zy3Var.i.b(j);
        if (mo3Var != null) {
            sbM.append("\t\tParents: ");
            sbM.append(mo3Var.c);
            for (mo3 mo3Var2 = (mo3) zy3Var.i.b(mo3Var.f); mo3Var2 != null; mo3Var2 = (mo3) zy3Var.i.b(mo3Var2.f)) {
                sbM.append("->");
                sbM.append(mo3Var2.c);
            }
            sbM.append(str);
            sbM.append("\n");
        }
        List list = this.h;
        if (!list.isEmpty()) {
            sbM.append(str);
            sbM.append("\tMasks: ");
            sbM.append(list.size());
            sbM.append("\n");
        }
        int i2 = this.j;
        if (i2 != 0 && (i = this.k) != 0) {
            sbM.append(str);
            sbM.append("\tBackground: ");
            sbM.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(i2), Integer.valueOf(i), Integer.valueOf(this.l)));
        }
        List list2 = this.a;
        if (!list2.isEmpty()) {
            sbM.append(str);
            sbM.append("\tShapes:\n");
            for (Object obj : list2) {
                sbM.append(str);
                sbM.append("\t\t");
                sbM.append(obj);
                sbM.append("\n");
            }
        }
        return sbM.toString();
    }

    public final String toString() {
        return a("");
    }
}
