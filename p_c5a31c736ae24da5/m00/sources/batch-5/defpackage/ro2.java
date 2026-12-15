package defpackage;

import com.facebook.react.bridge.ReadableMap;
import com.horcrux.svg.g;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ro2 {
    public double[] A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public final float M;
    public final float N;
    public final float O;
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public final ArrayList d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList g;
    public final ArrayList h;
    public final ArrayList i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public final ArrayList m;
    public final ArrayList n;
    public final ArrayList o;
    public final ArrayList p;
    public double q;
    public rc2 r;
    public double s;
    public double t;
    public double u;
    public double v;
    public ua6[] w;
    public ua6[] x;
    public ua6[] y;
    public ua6[] z;

    public ro2(float f, float f2, float f3) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.b = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.c = arrayList3;
        ArrayList arrayList4 = new ArrayList();
        this.d = arrayList4;
        ArrayList arrayList5 = new ArrayList();
        this.e = arrayList5;
        ArrayList arrayList6 = new ArrayList();
        this.f = arrayList6;
        ArrayList arrayList7 = new ArrayList();
        this.g = arrayList7;
        ArrayList arrayList8 = new ArrayList();
        this.h = arrayList8;
        ArrayList arrayList9 = new ArrayList();
        this.i = arrayList9;
        ArrayList arrayList10 = new ArrayList();
        this.j = arrayList10;
        ArrayList arrayList11 = new ArrayList();
        this.k = arrayList11;
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.n = new ArrayList();
        this.o = new ArrayList();
        this.p = new ArrayList();
        this.q = 12.0d;
        this.r = rc2.p;
        ua6[] ua6VarArr = new ua6[0];
        this.w = ua6VarArr;
        this.x = new ua6[0];
        this.y = new ua6[0];
        this.z = new ua6[0];
        this.A = new double[]{0.0d};
        this.G = -1;
        this.H = -1;
        this.I = -1;
        this.J = -1;
        this.K = -1;
        this.M = f;
        this.N = f2;
        this.O = f3;
        arrayList2.add(ua6VarArr);
        arrayList3.add(this.x);
        arrayList4.add(this.y);
        arrayList5.add(this.z);
        arrayList6.add(this.A);
        arrayList7.add(Integer.valueOf(this.G));
        arrayList8.add(Integer.valueOf(this.H));
        arrayList9.add(Integer.valueOf(this.I));
        arrayList10.add(Integer.valueOf(this.J));
        arrayList11.add(Integer.valueOf(this.K));
        arrayList.add(this.r);
        e();
    }

    public static ua6[] a(ArrayList arrayList) {
        int size = arrayList.size();
        ua6[] ua6VarArr = new ua6[size];
        for (int i = 0; i < size; i++) {
            ua6VarArr[i] = (ua6) arrayList.get(i);
        }
        return ua6VarArr;
    }

    public static void b(int i, ArrayList arrayList) {
        while (i >= 0) {
            arrayList.set(i, Integer.valueOf(((Integer) arrayList.get(i)).intValue() + 1));
            i--;
        }
    }

    public final double c(double d) {
        b(this.B, this.g);
        int i = this.G + 1;
        ua6[] ua6VarArr = this.w;
        if (i < ua6VarArr.length) {
            this.u = 0.0d;
            this.G = i;
            this.s = to.i(ua6VarArr[i], this.N, this.M, this.q);
        }
        double d2 = this.s + d;
        this.s = d2;
        return d2;
    }

    public final double d() {
        b(this.C, this.h);
        int i = this.H + 1;
        ua6[] ua6VarArr = this.x;
        if (i < ua6VarArr.length) {
            this.v = 0.0d;
            this.H = i;
            this.t = to.i(ua6VarArr[i], this.O, this.M, this.q);
        }
        return this.t;
    }

    public final void e() {
        this.l.add(Integer.valueOf(this.B));
        this.m.add(Integer.valueOf(this.C));
        this.n.add(Integer.valueOf(this.D));
        this.o.add(Integer.valueOf(this.E));
        this.p.add(Integer.valueOf(this.F));
    }

    public final void f(g gVar, ReadableMap readableMap) {
        rc2 rc2Var;
        if (this.L > 0) {
            rc2Var = this.r;
        } else {
            g parentTextRoot = gVar.getParentTextRoot();
            while (true) {
                if (parentTextRoot == null) {
                    rc2Var = rc2.p;
                    break;
                }
                rc2 rc2Var2 = parentTextRoot.y.r;
                if (rc2Var2 != rc2.p) {
                    rc2Var = rc2Var2;
                    break;
                }
                parentTextRoot = parentTextRoot.getParentTextRoot();
            }
        }
        this.L++;
        ArrayList arrayList = this.a;
        if (readableMap == null) {
            arrayList.add(rc2Var);
            return;
        }
        rc2 rc2Var3 = new rc2(readableMap, rc2Var, this.M);
        this.q = rc2Var3.a;
        arrayList.add(rc2Var3);
        this.r = rc2Var3;
    }
}
