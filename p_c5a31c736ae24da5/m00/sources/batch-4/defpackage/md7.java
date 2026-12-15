package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class md7 {
    public static final String f;
    public static final String g;
    public final int a;
    public final String b;
    public final int c;
    public final ue2[] d;
    public int e;

    static {
        String str = sq7.a;
        f = Integer.toString(0, 36);
        g = Integer.toString(1, 36);
    }

    public md7(String str, ue2... ue2VarArr) {
        t78.g(ue2VarArr.length > 0);
        this.b = str;
        this.d = ue2VarArr;
        this.a = ue2VarArr.length;
        String str2 = ue2VarArr[0].n;
        this.c = TextUtils.isEmpty(str2) ? je4.i(ue2VarArr[0].m) : je4.i(str2);
        String str3 = ue2VarArr[0].d;
        str3 = (str3 == null || str3.equals("und")) ? "" : str3;
        int i = ue2VarArr[0].f | 16384;
        for (int i2 = 1; i2 < ue2VarArr.length; i2++) {
            String str4 = ue2VarArr[i2].d;
            if (!str3.equals((str4 == null || str4.equals("und")) ? "" : str4)) {
                b("languages", ue2VarArr[0].d, ue2VarArr[i2].d, i2);
                return;
            } else {
                if (i != (ue2VarArr[i2].f | 16384)) {
                    b("role flags", Integer.toBinaryString(ue2VarArr[0].f), Integer.toBinaryString(ue2VarArr[i2].f), i2);
                    return;
                }
            }
        }
    }

    public static void b(String str, String str2, String str3, int i) {
        StringBuilder sbO = dr0.o("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        sbO.append(str3);
        sbO.append("' (track ");
        sbO.append(i);
        sbO.append(")");
        q40.m("TrackGroup", "", new IllegalStateException(sbO.toString()));
    }

    public final int a(ue2 ue2Var) {
        int i = 0;
        while (true) {
            ue2[] ue2VarArr = this.d;
            if (i >= ue2VarArr.length) {
                return -1;
            }
            if (ue2Var == ue2VarArr[i]) {
                return i;
            }
            i++;
        }
    }

    public final Bundle c() {
        Bundle bundle = new Bundle();
        ue2[] ue2VarArr = this.d;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(ue2VarArr.length);
        for (ue2 ue2Var : ue2VarArr) {
            List list = ue2Var.q;
            Bundle bundle2 = new Bundle();
            bundle2.putString(ue2.R, ue2Var.a);
            bundle2.putString(ue2.S, ue2Var.b);
            String str = ue2.w0;
            e33<fo3> e33Var = ue2Var.c;
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(e33Var.size());
            for (fo3 fo3Var : e33Var) {
                fo3Var.getClass();
                Bundle bundle3 = new Bundle();
                String str2 = fo3Var.a;
                if (str2 != null) {
                    bundle3.putString(fo3.c, str2);
                }
                bundle3.putString(fo3.d, fo3Var.b);
                arrayList2.add(bundle3);
            }
            bundle2.putParcelableArrayList(str, arrayList2);
            bundle2.putString(ue2.T, ue2Var.d);
            bundle2.putInt(ue2.U, ue2Var.e);
            bundle2.putInt(ue2.V, ue2Var.f);
            int i = ue2Var.g;
            if (i != ue2.Q.g) {
                bundle2.putInt(ue2.x0, i);
            }
            bundle2.putInt(ue2.W, ue2Var.h);
            bundle2.putInt(ue2.X, ue2Var.i);
            bundle2.putString(ue2.Y, ue2Var.k);
            bundle2.putString(ue2.Z, ue2Var.m);
            bundle2.putString(ue2.a0, ue2Var.n);
            bundle2.putInt(ue2.b0, ue2Var.o);
            for (int i2 = 0; i2 < list.size(); i2++) {
                bundle2.putByteArray(ue2.c0 + "_" + Integer.toString(i2, 36), (byte[]) list.get(i2));
            }
            bundle2.putParcelable(ue2.d0, ue2Var.r);
            bundle2.putLong(ue2.e0, ue2Var.s);
            bundle2.putInt(ue2.f0, ue2Var.u);
            bundle2.putInt(ue2.g0, ue2Var.v);
            bundle2.putInt(ue2.z0, ue2Var.w);
            bundle2.putInt(ue2.A0, ue2Var.x);
            bundle2.putFloat(ue2.h0, ue2Var.y);
            bundle2.putInt(ue2.i0, ue2Var.z);
            bundle2.putFloat(ue2.j0, ue2Var.A);
            bundle2.putByteArray(ue2.k0, ue2Var.B);
            bundle2.putInt(ue2.l0, ue2Var.C);
            sl0 sl0Var = ue2Var.D;
            if (sl0Var != null) {
                String str3 = ue2.m0;
                Bundle bundle4 = new Bundle();
                bundle4.putInt(sl0.i, sl0Var.a);
                bundle4.putInt(sl0.j, sl0Var.b);
                bundle4.putInt(sl0.k, sl0Var.c);
                bundle4.putByteArray(sl0.l, sl0Var.d);
                bundle4.putInt(sl0.m, sl0Var.e);
                bundle4.putInt(sl0.n, sl0Var.f);
                bundle2.putBundle(str3, bundle4);
            }
            bundle2.putInt(ue2.y0, ue2Var.E);
            bundle2.putInt(ue2.n0, ue2Var.F);
            bundle2.putInt(ue2.o0, ue2Var.G);
            bundle2.putInt(ue2.p0, ue2Var.H);
            bundle2.putInt(ue2.q0, ue2Var.I);
            bundle2.putInt(ue2.r0, ue2Var.J);
            bundle2.putInt(ue2.s0, ue2Var.K);
            bundle2.putInt(ue2.u0, ue2Var.M);
            bundle2.putInt(ue2.v0, ue2Var.N);
            bundle2.putInt(ue2.t0, ue2Var.O);
            arrayList.add(bundle2);
        }
        bundle.putParcelableArrayList(f, arrayList);
        bundle.putString(g, this.b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && md7.class == obj.getClass()) {
            md7 md7Var = (md7) obj;
            if (this.b.equals(md7Var.b) && Arrays.equals(this.d, md7Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.e == 0) {
            this.e = Arrays.hashCode(this.d) + dr0.c(527, 31, this.b);
        }
        return this.e;
    }

    public final String toString() {
        return this.b + ": " + Arrays.toString(this.d);
    }
}
