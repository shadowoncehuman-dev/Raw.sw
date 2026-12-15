package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class vd7 {
    public static final vd7 J = new vd7(new ud7());
    public static final String K;
    public static final String L;
    public static final String M;
    public static final String N;
    public static final String O;
    public static final String P;
    public static final String Q;
    public static final String R;
    public static final String S;
    public static final String T;
    public static final String U;
    public static final String V;
    public static final String W;
    public static final String X;
    public static final String Y;
    public static final String Z;
    public static final String a0;
    public static final String b0;
    public static final String c0;
    public static final String d0;
    public static final String e0;
    public static final String f0;
    public static final String g0;
    public static final String h0;
    public static final String i0;
    public static final String j0;
    public static final String k0;
    public static final String l0;
    public static final String m0;
    public static final String n0;
    public static final String o0;
    public static final String p0;
    public static final String q0;
    public static final String r0;
    public static final String s0;
    public static final String t0;
    public static final String u0;
    public static final String v0;
    public final int A;
    public final boolean B;
    public final int C;
    public final boolean D;
    public final boolean E;
    public final boolean F;
    public final boolean G;
    public final i33 H;
    public final s33 I;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final boolean k;
    public final boolean l;
    public final e33 m;
    public final e33 n;
    public final e33 o;
    public final int p;
    public final e33 q;
    public final e33 r;
    public final int s;
    public final int t;
    public final int u;
    public final e33 v;
    public final td7 w;
    public final boolean x;
    public final e33 y;
    public final e33 z;

    static {
        String str = sq7.a;
        K = Integer.toString(1, 36);
        L = Integer.toString(2, 36);
        M = Integer.toString(3, 36);
        N = Integer.toString(4, 36);
        O = Integer.toString(5, 36);
        P = Integer.toString(6, 36);
        Q = Integer.toString(7, 36);
        R = Integer.toString(8, 36);
        S = Integer.toString(9, 36);
        T = Integer.toString(10, 36);
        U = Integer.toString(11, 36);
        V = Integer.toString(12, 36);
        W = Integer.toString(13, 36);
        X = Integer.toString(14, 36);
        Y = Integer.toString(15, 36);
        Z = Integer.toString(16, 36);
        a0 = Integer.toString(17, 36);
        b0 = Integer.toString(18, 36);
        c0 = Integer.toString(19, 36);
        d0 = Integer.toString(20, 36);
        e0 = Integer.toString(21, 36);
        f0 = Integer.toString(22, 36);
        g0 = Integer.toString(23, 36);
        h0 = Integer.toString(24, 36);
        i0 = Integer.toString(25, 36);
        j0 = Integer.toString(26, 36);
        k0 = Integer.toString(27, 36);
        l0 = Integer.toString(28, 36);
        m0 = Integer.toString(29, 36);
        n0 = Integer.toString(30, 36);
        o0 = Integer.toString(31, 36);
        p0 = Integer.toString(32, 36);
        q0 = Integer.toString(33, 36);
        r0 = Integer.toString(34, 36);
        s0 = Integer.toString(35, 36);
        t0 = Integer.toString(36, 36);
        u0 = Integer.toString(37, 36);
        v0 = Integer.toString(38, 36);
    }

    public vd7(ud7 ud7Var) {
        this.a = ud7Var.a;
        this.b = ud7Var.b;
        this.c = ud7Var.c;
        this.d = ud7Var.d;
        this.e = ud7Var.e;
        this.f = ud7Var.f;
        this.g = ud7Var.g;
        this.h = ud7Var.h;
        this.i = ud7Var.i;
        this.j = ud7Var.j;
        this.k = ud7Var.k;
        this.l = ud7Var.l;
        this.m = ud7Var.m;
        this.n = ud7Var.n;
        this.o = ud7Var.o;
        this.p = ud7Var.p;
        this.q = ud7Var.q;
        this.s = ud7Var.s;
        this.t = ud7Var.t;
        this.r = ud7Var.r;
        this.u = ud7Var.u;
        this.v = ud7Var.v;
        this.w = ud7Var.w;
        this.x = ud7Var.x;
        this.y = ud7Var.y;
        this.A = ud7Var.z;
        this.B = ud7Var.A;
        this.z = ud7Var.B;
        this.C = ud7Var.C;
        this.D = ud7Var.D;
        this.E = ud7Var.E;
        this.F = ud7Var.F;
        this.G = ud7Var.G;
        this.H = i33.a(ud7Var.H);
        this.I = s33.k(ud7Var.I);
    }

    public static vd7 b(Bundle bundle) {
        td7 td7Var;
        ud7 ud7Var = new ud7();
        vd7 vd7Var = J;
        ud7Var.a = bundle.getInt(P, vd7Var.a);
        ud7Var.b = bundle.getInt(Q, vd7Var.b);
        ud7Var.c = bundle.getInt(R, vd7Var.c);
        ud7Var.d = bundle.getInt(S, vd7Var.d);
        ud7Var.e = bundle.getInt(T, vd7Var.e);
        ud7Var.f = bundle.getInt(U, vd7Var.f);
        ud7Var.g = bundle.getInt(V, vd7Var.g);
        ud7Var.h = bundle.getInt(W, vd7Var.h);
        ud7Var.i = bundle.getInt(X, vd7Var.i);
        int i = bundle.getInt(Y, vd7Var.j);
        ud7Var.j = i;
        ud7Var.k = ud7Var.i == Integer.MAX_VALUE && i == Integer.MAX_VALUE && bundle.getBoolean(q0, vd7Var.k);
        ud7Var.l = bundle.getBoolean(Z, vd7Var.l);
        String[] stringArray = bundle.getStringArray(a0);
        String[] strArr = new String[0];
        if (stringArray == null) {
            stringArray = strArr;
        }
        ud7Var.m = e33.l(stringArray);
        String[] stringArray2 = bundle.getStringArray(t0);
        String[] strArr2 = new String[0];
        if (stringArray2 == null) {
            stringArray2 = strArr2;
        }
        ud7Var.n = e33.l(stringArray2);
        String[] stringArray3 = bundle.getStringArray(p0);
        String[] strArr3 = new String[0];
        if (stringArray3 == null) {
            stringArray3 = strArr3;
        }
        ud7Var.o = e33.l(stringArray3);
        ud7Var.p = bundle.getInt(i0, vd7Var.p);
        String[] stringArray4 = bundle.getStringArray(K);
        String[] strArr4 = new String[0];
        if (stringArray4 == null) {
            stringArray4 = strArr4;
        }
        ud7Var.q = ud7.f(stringArray4);
        String[] stringArray5 = bundle.getStringArray(u0);
        String[] strArr5 = new String[0];
        if (stringArray5 == null) {
            stringArray5 = strArr5;
        }
        ud7Var.r = e33.l(stringArray5);
        ud7Var.s = bundle.getInt(L, vd7Var.s);
        ud7Var.t = bundle.getInt(b0, vd7Var.t);
        ud7Var.u = bundle.getInt(c0, vd7Var.u);
        String[] stringArray6 = bundle.getStringArray(d0);
        String[] strArr6 = new String[0];
        if (stringArray6 == null) {
            stringArray6 = strArr6;
        }
        ud7Var.v = e33.l(stringArray6);
        Bundle bundle2 = bundle.getBundle(n0);
        if (bundle2 != null) {
            sd7 sd7Var = new sd7();
            String str = td7.e;
            td7 td7Var2 = td7.d;
            sd7Var.a = bundle2.getInt(str, td7Var2.a);
            sd7Var.b = bundle2.getBoolean(td7.f, td7Var2.b);
            sd7Var.c = bundle2.getBoolean(td7.g, td7Var2.c);
            td7Var = new td7(sd7Var);
        } else {
            sd7 sd7Var2 = new sd7();
            td7 td7Var3 = td7.d;
            sd7Var2.a = bundle.getInt(k0, td7Var3.a);
            sd7Var2.b = bundle.getBoolean(l0, td7Var3.b);
            sd7Var2.c = bundle.getBoolean(m0, td7Var3.c);
            td7Var = new td7(sd7Var2);
        }
        ud7Var.w = td7Var;
        ud7Var.x = bundle.getBoolean(s0, vd7Var.x);
        String[] stringArray7 = bundle.getStringArray(M);
        String[] strArr7 = new String[0];
        if (stringArray7 == null) {
            stringArray7 = strArr7;
        }
        ud7Var.y = ud7.f(stringArray7);
        ud7Var.z = bundle.getInt(N, vd7Var.A);
        ud7Var.A = ud7Var.y.isEmpty() && ud7Var.z == 0 && bundle.getBoolean(r0, vd7Var.B);
        ud7Var.C = bundle.getInt(j0, vd7Var.C);
        String[] stringArray8 = bundle.getStringArray(v0);
        String[] strArr8 = new String[0];
        if (stringArray8 == null) {
            stringArray8 = strArr8;
        }
        ud7Var.B = e33.l(stringArray8);
        ud7Var.D = bundle.getBoolean(O, vd7Var.D);
        ud7Var.E = bundle.getBoolean(o0, vd7Var.E);
        ud7Var.F = bundle.getBoolean(e0, vd7Var.F);
        ud7Var.G = bundle.getBoolean(f0, vd7Var.G);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(g0);
        g06 g06VarL = parcelableArrayList == null ? g06.B : l70.l(new a66(21), parcelableArrayList);
        ud7Var.H = new HashMap();
        for (int i2 = 0; i2 < g06VarL.A; i2++) {
            rd7 rd7Var = (rd7) g06VarL.get(i2);
            ud7Var.H.put(rd7Var.a, rd7Var);
        }
        int[] intArray = bundle.getIntArray(h0);
        int[] iArr = new int[0];
        if (intArray == null) {
            intArray = iArr;
        }
        ud7Var.I = new HashSet();
        for (int i3 : intArray) {
            ud7Var.I.add(Integer.valueOf(i3));
        }
        return new vd7(ud7Var);
    }

    public ud7 a() {
        ud7 ud7Var = new ud7();
        ud7Var.e(this);
        return ud7Var;
    }

    public Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(P, this.a);
        bundle.putInt(Q, this.b);
        bundle.putInt(R, this.c);
        bundle.putInt(S, this.d);
        bundle.putInt(T, this.e);
        bundle.putInt(U, this.f);
        bundle.putInt(V, this.g);
        bundle.putInt(W, this.h);
        bundle.putInt(X, this.i);
        bundle.putInt(Y, this.j);
        bundle.putBoolean(q0, this.k);
        bundle.putBoolean(Z, this.l);
        bundle.putStringArray(a0, (String[]) this.m.toArray(new String[0]));
        bundle.putStringArray(p0, (String[]) this.o.toArray(new String[0]));
        bundle.putStringArray(t0, (String[]) this.n.toArray(new String[0]));
        bundle.putInt(i0, this.p);
        bundle.putStringArray(K, (String[]) this.q.toArray(new String[0]));
        bundle.putInt(L, this.s);
        bundle.putInt(b0, this.t);
        bundle.putInt(c0, this.u);
        bundle.putStringArray(u0, (String[]) this.r.toArray(new String[0]));
        bundle.putStringArray(d0, (String[]) this.v.toArray(new String[0]));
        bundle.putBoolean(s0, this.x);
        bundle.putStringArray(M, (String[]) this.y.toArray(new String[0]));
        bundle.putInt(N, this.A);
        bundle.putBoolean(r0, this.B);
        bundle.putStringArray(v0, (String[]) this.z.toArray(new String[0]));
        bundle.putInt(j0, this.C);
        bundle.putBoolean(O, this.D);
        td7 td7Var = this.w;
        bundle.putInt(k0, td7Var.a);
        boolean z = td7Var.b;
        bundle.putBoolean(l0, z);
        boolean z2 = td7Var.c;
        bundle.putBoolean(m0, z2);
        Bundle bundle2 = new Bundle();
        bundle2.putInt(td7.e, td7Var.a);
        bundle2.putBoolean(td7.f, z);
        bundle2.putBoolean(td7.g, z2);
        bundle.putBundle(n0, bundle2);
        bundle.putBoolean(o0, this.E);
        bundle.putBoolean(e0, this.F);
        bundle.putBoolean(f0, this.G);
        y23<rd7> y23VarE = this.H.e();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(y23VarE.size());
        for (rd7 rd7Var : y23VarE) {
            rd7Var.getClass();
            Bundle bundle3 = new Bundle();
            bundle3.putBundle(rd7.c, rd7Var.a.c());
            bundle3.putIntArray(rd7.d, ml6.P(rd7Var.b));
            arrayList.add(bundle3);
        }
        bundle.putParcelableArrayList(g0, arrayList);
        bundle.putIntArray(h0, ml6.P(this.I));
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            vd7 vd7Var = (vd7) obj;
            if (this.a == vd7Var.a && this.b == vd7Var.b && this.c == vd7Var.c && this.d == vd7Var.d && this.e == vd7Var.e && this.f == vd7Var.f && this.g == vd7Var.g && this.h == vd7Var.h && this.l == vd7Var.l && this.i == vd7Var.i && this.j == vd7Var.j && this.k == vd7Var.k && this.m.equals(vd7Var.m) && this.n.equals(vd7Var.n) && this.o.equals(vd7Var.o) && this.p == vd7Var.p && this.q.equals(vd7Var.q) && this.s == vd7Var.s && this.t == vd7Var.t && this.r.equals(vd7Var.r) && this.u == vd7Var.u && this.v.equals(vd7Var.v) && this.w.equals(vd7Var.w) && this.x == vd7Var.x && this.z.equals(vd7Var.z) && this.y.equals(vd7Var.y) && this.A == vd7Var.A && this.B == vd7Var.B && this.C == vd7Var.C && this.D == vd7Var.D && this.E == vd7Var.E && this.F == vd7Var.F && this.G == vd7Var.G) {
                i33 i33Var = vd7Var.H;
                i33 i33Var2 = this.H;
                i33Var2.getClass();
                if (lq7.v(i33Var2, i33Var) && this.I.equals(vd7Var.I)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return this.I.hashCode() + ((this.H.hashCode() + ((((((((((((this.z.hashCode() + ((((((this.y.hashCode() + ((((this.w.hashCode() + ((this.v.hashCode() + ((((this.r.hashCode() + ((((((this.q.hashCode() + ((((this.o.hashCode() + ((this.n.hashCode() + ((this.m.hashCode() + ((((((((((((((((((((((((this.a + 31) * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + (this.l ? 1 : 0)) * 31) + this.i) * 31) + this.j) * 31) + (this.k ? 1 : 0)) * 31)) * 31)) * 31)) * 31) + this.p) * 31)) * 31) + this.s) * 31) + this.t) * 31)) * 31) + this.u) * 31)) * 31)) * 31) + (this.x ? 1 : 0)) * 31)) * 31) + this.A) * 31) + (this.B ? 1 : 0)) * 31)) * 31) + this.C) * 31) + (this.D ? 1 : 0)) * 31) + (this.E ? 1 : 0)) * 31) + (this.F ? 1 : 0)) * 31) + (this.G ? 1 : 0)) * 31)) * 31);
    }
}
