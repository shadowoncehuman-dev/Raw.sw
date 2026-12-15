package defpackage;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v28 {
    public static int f;
    public ArrayList a;
    public int b;
    public int c;
    public ArrayList d;
    public int e;

    public final void a(ArrayList arrayList) {
        int size = this.a.size();
        if (this.e != -1 && size > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                v28 v28Var = (v28) arrayList.get(i);
                if (this.e == v28Var.b) {
                    c(this.c, v28Var);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public final int b(as3 as3Var, int i) {
        int iN;
        int iN2;
        ArrayList arrayList = this.a;
        if (arrayList.size() == 0) {
            return 0;
        }
        pr0 pr0Var = (pr0) ((or0) arrayList.get(0)).T;
        as3Var.t();
        pr0Var.b(as3Var, false);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((or0) arrayList.get(i2)).b(as3Var, false);
        }
        if (i == 0 && pr0Var.z0 > 0) {
            qx4.b(pr0Var, as3Var, arrayList, 0);
        }
        if (i == 1 && pr0Var.A0 > 0) {
            qx4.b(pr0Var, as3Var, arrayList, 1);
        }
        try {
            as3Var.p();
        } catch (Exception e) {
            System.err.println(e.toString() + "\n" + Arrays.toString(e.getStackTrace()).replace("[", "   at ").replace(",", "\n   at").replace("]", ""));
        }
        this.d = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            or0 or0Var = (or0) arrayList.get(i3);
            dk4 dk4Var = new dk4(11);
            new WeakReference(or0Var);
            as3.n(or0Var.I);
            as3.n(or0Var.J);
            as3.n(or0Var.K);
            as3.n(or0Var.L);
            as3.n(or0Var.M);
            this.d.add(dk4Var);
        }
        if (i == 0) {
            iN = as3.n(((or0) pr0Var).I);
            iN2 = as3.n(((or0) pr0Var).K);
            as3Var.t();
        } else {
            iN = as3.n(((or0) pr0Var).J);
            iN2 = as3.n(((or0) pr0Var).L);
            as3Var.t();
        }
        return iN2 - iN;
    }

    public final void c(int i, v28 v28Var) {
        int i2 = v28Var.b;
        for (or0 or0Var : this.a) {
            ArrayList arrayList = v28Var.a;
            if (!arrayList.contains(or0Var)) {
                arrayList.add(or0Var);
            }
            if (i == 0) {
                or0Var.n0 = i2;
            } else {
                or0Var.o0 = i2;
            }
        }
        this.e = i2;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        int i = this.c;
        if (i == 0) {
            str = "Horizontal";
        } else if (i == 1) {
            str = "Vertical";
        } else {
            str = i == 2 ? "Both" : "Unknown";
        }
        sb.append(str);
        sb.append(" [");
        String strL = dr0.l(sb, this.b, "] <");
        for (or0 or0Var : this.a) {
            StringBuilder sbO = pa3.o(strL, " ");
            sbO.append(or0Var.h0);
            strL = sbO.toString();
        }
        return strL.concat(" >");
    }
}
