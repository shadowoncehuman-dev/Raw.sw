package defpackage;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ud7 {
    public boolean A;
    public e33 B;
    public int C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public HashMap H;
    public HashSet I;
    public int e;
    public int f;
    public int g;
    public int h;
    public e33 m;
    public e33 n;
    public e33 o;
    public int p;
    public e33 q;
    public e33 r;
    public int s;
    public int t;
    public int u;
    public e33 v;
    public td7 w;
    public boolean x;
    public e33 y;
    public int z;
    public int a = Integer.MAX_VALUE;
    public int b = Integer.MAX_VALUE;
    public int c = Integer.MAX_VALUE;
    public int d = Integer.MAX_VALUE;
    public int i = Integer.MAX_VALUE;
    public int j = Integer.MAX_VALUE;
    public boolean k = true;
    public boolean l = true;

    public ud7() {
        c33 c33Var = e33.y;
        g06 g06Var = g06.B;
        this.m = g06Var;
        this.n = g06Var;
        this.o = g06Var;
        this.p = 0;
        this.q = g06Var;
        this.r = g06Var;
        this.s = 0;
        this.t = Integer.MAX_VALUE;
        this.u = Integer.MAX_VALUE;
        this.v = g06Var;
        this.w = td7.d;
        this.x = false;
        this.y = g06Var;
        this.z = 0;
        this.A = true;
        this.B = g06Var;
        this.C = 0;
        this.D = false;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = new HashMap();
        this.I = new HashSet();
    }

    public static g06 f(String[] strArr) {
        b33 b33VarJ = e33.j();
        for (String str : strArr) {
            str.getClass();
            b33VarJ.c(sq7.P(str));
        }
        return b33VarJ.g();
    }

    public ud7 a(rd7 rd7Var) {
        this.H.put(rd7Var.a, rd7Var);
        return this;
    }

    public vd7 b() {
        return new vd7(this);
    }

    public ud7 c() {
        this.H.clear();
        return this;
    }

    public ud7 d(int i) {
        Iterator it = this.H.values().iterator();
        while (it.hasNext()) {
            if (((rd7) it.next()).a.c == i) {
                it.remove();
            }
        }
        return this;
    }

    public final void e(vd7 vd7Var) {
        this.a = vd7Var.a;
        this.b = vd7Var.b;
        this.c = vd7Var.c;
        this.d = vd7Var.d;
        this.e = vd7Var.e;
        this.f = vd7Var.f;
        this.g = vd7Var.g;
        this.h = vd7Var.h;
        this.i = vd7Var.i;
        this.j = vd7Var.j;
        this.k = vd7Var.k;
        this.l = vd7Var.l;
        this.n = vd7Var.n;
        this.m = vd7Var.m;
        this.o = vd7Var.o;
        this.p = vd7Var.p;
        this.q = vd7Var.q;
        this.s = vd7Var.s;
        this.r = vd7Var.r;
        this.t = vd7Var.t;
        this.u = vd7Var.u;
        this.v = vd7Var.v;
        this.w = vd7Var.w;
        this.x = vd7Var.x;
        this.y = vd7Var.y;
        this.z = vd7Var.A;
        this.A = vd7Var.B;
        this.B = vd7Var.z;
        this.C = vd7Var.C;
        this.D = vd7Var.D;
        this.E = vd7Var.E;
        this.F = vd7Var.F;
        this.G = vd7Var.G;
        this.I = new HashSet(vd7Var.I);
        this.H = new HashMap(vd7Var.H);
    }

    public ud7 g() {
        this.C = -3;
        return this;
    }

    public ud7 h(int i, int i2) {
        this.a = i;
        this.b = i2;
        return this;
    }

    public ud7 i(rd7 rd7Var) {
        md7 md7Var = rd7Var.a;
        d(md7Var.c);
        this.H.put(md7Var, rd7Var);
        return this;
    }

    public ud7 j() {
        return k(new String[0]);
    }

    public ud7 k(String... strArr) {
        this.y = f(strArr);
        this.A = false;
        return this;
    }

    public ud7 l() {
        this.z = 0;
        this.A = false;
        return this;
    }

    public ud7 m(int i, boolean z) {
        HashSet hashSet = this.I;
        if (z) {
            hashSet.add(Integer.valueOf(i));
            return this;
        }
        hashSet.remove(Integer.valueOf(i));
        return this;
    }
}
