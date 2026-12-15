package defpackage;

import android.os.RemoteException;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j74 implements o55 {
    public final WeakReference x;
    public final WeakReference y;

    public j74(l74 l74Var, p75 p75Var) {
        this.x = new WeakReference(l74Var);
        this.y = new WeakReference(p75Var);
    }

    public final void A(zd7 zd7Var) {
        l74 l74VarH = h();
        if (l74VarH == null) {
            return;
        }
        l74VarH.u();
        if (((p75) this.y.get()) == null) {
            return;
        }
        l74VarH.s = l74VarH.s.a(zd7Var);
        l74VarH.c.a(true, false);
        l74VarH.d(new du3(23));
    }

    public final void C(int i, p55 p55Var, p55 p55Var2) {
        l74 l74VarH = h();
        if (l74VarH == null) {
            return;
        }
        l74VarH.u();
        if (((p75) this.y.get()) == null) {
            return;
        }
        i75 i75Var = l74VarH.s;
        u45 u45Var = i75Var.a;
        int i2 = i75Var.b;
        uk6 uk6Var = i75Var.c;
        b55 b55Var = i75Var.g;
        int i3 = i75Var.h;
        boolean z = i75Var.i;
        kb7 kb7Var = i75Var.j;
        int i4 = i75Var.k;
        nv7 nv7Var = i75Var.l;
        d64 d64Var = i75Var.m;
        float f = i75Var.n;
        float f2 = i75Var.o;
        int i5 = i75Var.p;
        yn ynVar = i75Var.q;
        my0 my0Var = i75Var.r;
        vg1 vg1Var = i75Var.s;
        int i6 = i75Var.t;
        boolean z2 = i75Var.u;
        boolean z3 = i75Var.v;
        int i7 = i75Var.w;
        boolean z4 = i75Var.x;
        boolean z5 = i75Var.y;
        int i8 = i75Var.z;
        int i9 = i75Var.A;
        d64 d64Var2 = i75Var.B;
        long j = i75Var.C;
        long j2 = i75Var.D;
        long j3 = i75Var.E;
        zd7 zd7Var = i75Var.F;
        vd7 vd7Var = i75Var.G;
        t78.s(kb7Var.p() || uk6Var.a.b < kb7Var.o());
        l74VarH.s = new i75(u45Var, i2, uk6Var, p55Var, p55Var2, i, b55Var, i3, z, nv7Var, kb7Var, i4, d64Var, f, f2, ynVar, i5, my0Var, vg1Var, i6, z2, z3, i7, i8, i9, z4, z5, d64Var2, j, j2, j3, zd7Var, vd7Var);
        l74VarH.c.a(true, true);
        try {
            x74 x74Var = (x74) l74VarH.h.i.B;
            x74Var.M(x74Var.g.t);
        } catch (RemoteException e) {
            q40.m("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final void D(d64 d64Var) {
        l74 l74VarH = h();
        if (l74VarH == null) {
            return;
        }
        l74VarH.u();
        if (((p75) this.y.get()) == null) {
            return;
        }
        i75 i75Var = l74VarH.s;
        u45 u45Var = i75Var.a;
        int i = i75Var.b;
        uk6 uk6Var = i75Var.c;
        p55 p55Var = i75Var.d;
        p55 p55Var2 = i75Var.e;
        int i2 = i75Var.f;
        b55 b55Var = i75Var.g;
        int i3 = i75Var.h;
        boolean z = i75Var.i;
        kb7 kb7Var = i75Var.j;
        int i4 = i75Var.k;
        nv7 nv7Var = i75Var.l;
        d64 d64Var2 = i75Var.m;
        float f = i75Var.n;
        float f2 = i75Var.o;
        int i5 = i75Var.p;
        yn ynVar = i75Var.q;
        my0 my0Var = i75Var.r;
        vg1 vg1Var = i75Var.s;
        int i6 = i75Var.t;
        boolean z2 = i75Var.u;
        boolean z3 = i75Var.v;
        int i7 = i75Var.w;
        boolean z4 = i75Var.x;
        boolean z5 = i75Var.y;
        int i8 = i75Var.z;
        int i9 = i75Var.A;
        long j = i75Var.C;
        long j2 = i75Var.D;
        long j3 = i75Var.E;
        zd7 zd7Var = i75Var.F;
        vd7 vd7Var = i75Var.G;
        t78.s(kb7Var.p() || uk6Var.a.b < kb7Var.o());
        l74VarH.s = new i75(u45Var, i, uk6Var, p55Var, p55Var2, i2, b55Var, i3, z, nv7Var, kb7Var, i4, d64Var2, f, f2, ynVar, i5, my0Var, vg1Var, i6, z2, z3, i7, i8, i9, z4, z5, d64Var, j, j2, j3, zd7Var, vd7Var);
        l74VarH.c.a(true, true);
        try {
            l74VarH.h.i.s();
        } catch (RemoteException e) {
            q40.m("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final void E(d64 d64Var) {
        l74 l74VarH = h();
        if (l74VarH == null) {
            return;
        }
        l74VarH.u();
        i75 i75Var = l74VarH.s;
        u45 u45Var = i75Var.a;
        int i = i75Var.b;
        uk6 uk6Var = i75Var.c;
        p55 p55Var = i75Var.d;
        p55 p55Var2 = i75Var.e;
        int i2 = i75Var.f;
        b55 b55Var = i75Var.g;
        int i3 = i75Var.h;
        boolean z = i75Var.i;
        kb7 kb7Var = i75Var.j;
        int i4 = i75Var.k;
        nv7 nv7Var = i75Var.l;
        float f = i75Var.n;
        float f2 = i75Var.o;
        int i5 = i75Var.p;
        yn ynVar = i75Var.q;
        my0 my0Var = i75Var.r;
        vg1 vg1Var = i75Var.s;
        int i6 = i75Var.t;
        boolean z2 = i75Var.u;
        boolean z3 = i75Var.v;
        int i7 = i75Var.w;
        boolean z4 = i75Var.x;
        boolean z5 = i75Var.y;
        int i8 = i75Var.z;
        int i9 = i75Var.A;
        d64 d64Var2 = i75Var.B;
        long j = i75Var.C;
        long j2 = i75Var.D;
        long j3 = i75Var.E;
        zd7 zd7Var = i75Var.F;
        vd7 vd7Var = i75Var.G;
        t78.s(kb7Var.p() || uk6Var.a.b < kb7Var.o());
        l74VarH.s = new i75(u45Var, i, uk6Var, p55Var, p55Var2, i2, b55Var, i3, z, nv7Var, kb7Var, i4, d64Var, f, f2, ynVar, i5, my0Var, vg1Var, i6, z2, z3, i7, i8, i9, z4, z5, d64Var2, j, j2, j3, zd7Var, vd7Var);
        l74VarH.c.a(true, true);
        try {
            l74VarH.h.i.o(d64Var);
        } catch (RemoteException e) {
            q40.m("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final void F(kb7 kb7Var, int i) {
        l74 l74VarH = h();
        if (l74VarH == null) {
            return;
        }
        l74VarH.u();
        p75 p75Var = (p75) this.y.get();
        if (p75Var == null) {
            return;
        }
        l74VarH.s = l74VarH.s.c(kb7Var, p75Var.U0(), i);
        l74VarH.c.a(false, true);
        try {
            l74VarH.h.i.r(kb7Var);
        } catch (RemoteException e) {
            q40.m("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final void G() {
        l74 l74VarH = h();
        if (l74VarH == null) {
            return;
        }
        l74VarH.u();
        r57 r57Var = l74VarH.g.h;
        e33 e33VarT = r57Var.t();
        for (int i = 0; i < e33VarT.size(); i++) {
            r64 r64Var = (r64) e33VarT.get(i);
            r57Var.B(r64Var);
            l74VarH.c(r64Var, new du3(24));
        }
    }

    public final void L(b55 b55Var) {
        l74 l74VarH = h();
        if (l74VarH == null) {
            return;
        }
        l74VarH.u();
        if (((p75) this.y.get()) == null) {
            return;
        }
        i75 i75Var = l74VarH.s;
        u45 u45Var = i75Var.a;
        int i = i75Var.b;
        uk6 uk6Var = i75Var.c;
        p55 p55Var = i75Var.d;
        p55 p55Var2 = i75Var.e;
        int i2 = i75Var.f;
        int i3 = i75Var.h;
        boolean z = i75Var.i;
        kb7 kb7Var = i75Var.j;
        int i4 = i75Var.k;
        nv7 nv7Var = i75Var.l;
        d64 d64Var = i75Var.m;
        float f = i75Var.n;
        float f2 = i75Var.o;
        int i5 = i75Var.p;
        yn ynVar = i75Var.q;
        my0 my0Var = i75Var.r;
        vg1 vg1Var = i75Var.s;
        int i6 = i75Var.t;
        boolean z2 = i75Var.u;
        boolean z3 = i75Var.v;
        int i7 = i75Var.w;
        boolean z4 = i75Var.x;
        boolean z5 = i75Var.y;
        int i8 = i75Var.z;
        int i9 = i75Var.A;
        d64 d64Var2 = i75Var.B;
        long j = i75Var.C;
        long j2 = i75Var.D;
        long j3 = i75Var.E;
        zd7 zd7Var = i75Var.F;
        vd7 vd7Var = i75Var.G;
        t78.s(kb7Var.p() || uk6Var.a.b < kb7Var.o());
        l74VarH.s = new i75(u45Var, i, uk6Var, p55Var, p55Var2, i2, b55Var, i3, z, nv7Var, kb7Var, i4, d64Var, f, f2, ynVar, i5, my0Var, vg1Var, i6, z2, z3, i7, i8, i9, z4, z5, d64Var2, j, j2, j3, zd7Var, vd7Var);
        l74VarH.c.a(true, true);
        try {
            x74 x74Var = (x74) l74VarH.h.i.B;
            x74Var.M(x74Var.g.t);
        } catch (RemoteException e) {
            q40.m("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final void M(m55 m55Var) {
        l74 l74VarH = h();
        if (l74VarH == null) {
            return;
        }
        l74VarH.u();
        if (((p75) this.y.get()) == null) {
            return;
        }
        l74VarH.f(m55Var);
    }

    public final void O(int i, int i2) {
        l74 l74VarH = h();
        if (l74VarH == null) {
            return;
        }
        l74VarH.u();
        if (((p75) this.y.get()) == null) {
            return;
        }
        l74VarH.d(new mx1(i, i2, 1));
    }

    public final void Q(boolean z) {
        l74 l74VarH = h();
        if (l74VarH == null) {
            return;
        }
        l74VarH.u();
        if (((p75) this.y.get()) == null) {
            return;
        }
        i75 i75Var = l74VarH.s;
        u45 u45Var = i75Var.a;
        int i = i75Var.b;
        uk6 uk6Var = i75Var.c;
        p55 p55Var = i75Var.d;
        p55 p55Var2 = i75Var.e;
        int i2 = i75Var.f;
        b55 b55Var = i75Var.g;
        int i3 = i75Var.h;
        boolean z2 = i75Var.i;
        kb7 kb7Var = i75Var.j;
        int i4 = i75Var.k;
        nv7 nv7Var = i75Var.l;
        d64 d64Var = i75Var.m;
        float f = i75Var.n;
        float f2 = i75Var.o;
        int i5 = i75Var.p;
        yn ynVar = i75Var.q;
        my0 my0Var = i75Var.r;
        vg1 vg1Var = i75Var.s;
        int i6 = i75Var.t;
        boolean z3 = i75Var.u;
        boolean z4 = i75Var.v;
        int i7 = i75Var.w;
        boolean z5 = i75Var.y;
        int i8 = i75Var.z;
        int i9 = i75Var.A;
        d64 d64Var2 = i75Var.B;
        long j = i75Var.C;
        long j2 = i75Var.D;
        long j3 = i75Var.E;
        zd7 zd7Var = i75Var.F;
        vd7 vd7Var = i75Var.G;
        t78.s(kb7Var.p() || uk6Var.a.b < kb7Var.o());
        l74VarH.s = new i75(u45Var, i, uk6Var, p55Var, p55Var2, i2, b55Var, i3, z2, nv7Var, kb7Var, i4, d64Var, f, f2, ynVar, i5, my0Var, vg1Var, i6, z3, z4, i7, i8, i9, z, z5, d64Var2, j, j2, j3, zd7Var, vd7Var);
        l74VarH.c.a(true, true);
        try {
            x74 x74Var = (x74) l74VarH.h.i.B;
            x74Var.M(x74Var.g.t);
        } catch (RemoteException e) {
            q40.m("MediaSessionImpl", "Exception in using media1 API", e);
        }
        l74VarH.t();
    }

    public final void a(nv7 nv7Var) {
        l74 l74VarH = h();
        if (l74VarH == null) {
            return;
        }
        l74VarH.u();
        i75 i75Var = l74VarH.s;
        u45 u45Var = i75Var.a;
        int i = i75Var.b;
        uk6 uk6Var = i75Var.c;
        p55 p55Var = i75Var.d;
        p55 p55Var2 = i75Var.e;
        int i2 = i75Var.f;
        b55 b55Var = i75Var.g;
        int i3 = i75Var.h;
        boolean z = i75Var.i;
        kb7 kb7Var = i75Var.j;
        int i4 = i75Var.k;
        d64 d64Var = i75Var.m;
        float f = i75Var.n;
        float f2 = i75Var.o;
        int i5 = i75Var.p;
        yn ynVar = i75Var.q;
        my0 my0Var = i75Var.r;
        vg1 vg1Var = i75Var.s;
        int i6 = i75Var.t;
        boolean z2 = i75Var.u;
        boolean z3 = i75Var.v;
        int i7 = i75Var.w;
        boolean z4 = i75Var.x;
        boolean z5 = i75Var.y;
        int i8 = i75Var.z;
        int i9 = i75Var.A;
        d64 d64Var2 = i75Var.B;
        long j = i75Var.C;
        long j2 = i75Var.D;
        long j3 = i75Var.E;
        zd7 zd7Var = i75Var.F;
        vd7 vd7Var = i75Var.G;
        t78.s(kb7Var.p() || uk6Var.a.b < kb7Var.o());
        l74VarH.s = new i75(u45Var, i, uk6Var, p55Var, p55Var2, i2, b55Var, i3, z, nv7Var, kb7Var, i4, d64Var, f, f2, ynVar, i5, my0Var, vg1Var, i6, z2, z3, i7, i8, i9, z4, z5, d64Var2, j, j2, j3, zd7Var, vd7Var);
        l74VarH.c.a(true, true);
        try {
            l74VarH.h.i.getClass();
        } catch (RemoteException e) {
            q40.m("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final void c(u45 u45Var) {
        l74 l74VarH = h();
        if (l74VarH == null) {
            return;
        }
        l74VarH.u();
        if (((p75) this.y.get()) == null) {
            return;
        }
        i75 i75Var = l74VarH.s;
        int i = i75Var.b;
        uk6 uk6Var = i75Var.c;
        p55 p55Var = i75Var.d;
        p55 p55Var2 = i75Var.e;
        int i2 = i75Var.f;
        b55 b55Var = i75Var.g;
        int i3 = i75Var.h;
        boolean z = i75Var.i;
        kb7 kb7Var = i75Var.j;
        int i4 = i75Var.k;
        nv7 nv7Var = i75Var.l;
        d64 d64Var = i75Var.m;
        float f = i75Var.n;
        float f2 = i75Var.o;
        int i5 = i75Var.p;
        yn ynVar = i75Var.q;
        my0 my0Var = i75Var.r;
        vg1 vg1Var = i75Var.s;
        int i6 = i75Var.t;
        boolean z2 = i75Var.u;
        boolean z3 = i75Var.v;
        int i7 = i75Var.w;
        boolean z4 = i75Var.x;
        boolean z5 = i75Var.y;
        int i8 = i75Var.z;
        int i9 = i75Var.A;
        d64 d64Var2 = i75Var.B;
        long j = i75Var.C;
        long j2 = i75Var.D;
        long j3 = i75Var.E;
        zd7 zd7Var = i75Var.F;
        vd7 vd7Var = i75Var.G;
        t78.s(kb7Var.p() || uk6Var.a.b < kb7Var.o());
        l74VarH.s = new i75(u45Var, i, uk6Var, p55Var, p55Var2, i2, b55Var, i3, z, nv7Var, kb7Var, i4, d64Var, f, f2, ynVar, i5, my0Var, vg1Var, i6, z2, z3, i7, i8, i9, z4, z5, d64Var2, j, j2, j3, zd7Var, vd7Var);
        l74VarH.c.a(true, true);
        try {
            x74 x74Var = (x74) l74VarH.h.i.B;
            x74Var.M(x74Var.g.t);
        } catch (RemoteException e) {
            q40.m("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final void d(int i) {
        l74 l74VarH = h();
        if (l74VarH == null) {
            return;
        }
        l74VarH.u();
        if (((p75) this.y.get()) == null) {
            return;
        }
        i75 i75Var = l74VarH.s;
        u45 u45Var = i75Var.a;
        int i2 = i75Var.b;
        uk6 uk6Var = i75Var.c;
        p55 p55Var = i75Var.d;
        p55 p55Var2 = i75Var.e;
        int i3 = i75Var.f;
        b55 b55Var = i75Var.g;
        boolean z = i75Var.i;
        kb7 kb7Var = i75Var.j;
        int i4 = i75Var.k;
        nv7 nv7Var = i75Var.l;
        d64 d64Var = i75Var.m;
        float f = i75Var.n;
        float f2 = i75Var.o;
        int i5 = i75Var.p;
        yn ynVar = i75Var.q;
        my0 my0Var = i75Var.r;
        vg1 vg1Var = i75Var.s;
        int i6 = i75Var.t;
        boolean z2 = i75Var.u;
        boolean z3 = i75Var.v;
        int i7 = i75Var.w;
        boolean z4 = i75Var.x;
        boolean z5 = i75Var.y;
        int i8 = i75Var.z;
        int i9 = i75Var.A;
        d64 d64Var2 = i75Var.B;
        long j = i75Var.C;
        long j2 = i75Var.D;
        long j3 = i75Var.E;
        zd7 zd7Var = i75Var.F;
        vd7 vd7Var = i75Var.G;
        t78.s(kb7Var.p() || uk6Var.a.b < kb7Var.o());
        l74VarH.s = new i75(u45Var, i2, uk6Var, p55Var, p55Var2, i3, b55Var, i, z, nv7Var, kb7Var, i4, d64Var, f, f2, ynVar, i5, my0Var, vg1Var, i6, z2, z3, i7, i8, i9, z4, z5, d64Var2, j, j2, j3, zd7Var, vd7Var);
        l74VarH.c.a(true, true);
        try {
            l74VarH.h.i.p(i);
        } catch (RemoteException e) {
            q40.m("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final void e(int i) {
        l74 l74VarH = h();
        if (l74VarH == null) {
            return;
        }
        l74VarH.u();
        if (((p75) this.y.get()) == null) {
            return;
        }
        i75 i75Var = l74VarH.s;
        l74VarH.s = i75Var.b(i75Var.w, i, i75Var.v);
        l74VarH.c.a(true, true);
        try {
            x74 x74Var = (x74) l74VarH.h.i.B;
            x74Var.M(x74Var.g.t);
        } catch (RemoteException e) {
            q40.m("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final l74 h() {
        return (l74) this.x.get();
    }

    public final void k(yn ynVar) {
        l74 l74VarH = h();
        if (l74VarH == null) {
            return;
        }
        l74VarH.u();
        if (((p75) this.y.get()) == null) {
            return;
        }
        i75 i75Var = l74VarH.s;
        u45 u45Var = i75Var.a;
        int i = i75Var.b;
        uk6 uk6Var = i75Var.c;
        p55 p55Var = i75Var.d;
        p55 p55Var2 = i75Var.e;
        int i2 = i75Var.f;
        b55 b55Var = i75Var.g;
        int i3 = i75Var.h;
        boolean z = i75Var.i;
        kb7 kb7Var = i75Var.j;
        int i4 = i75Var.k;
        nv7 nv7Var = i75Var.l;
        d64 d64Var = i75Var.m;
        float f = i75Var.n;
        float f2 = i75Var.o;
        int i5 = i75Var.p;
        my0 my0Var = i75Var.r;
        vg1 vg1Var = i75Var.s;
        int i6 = i75Var.t;
        boolean z2 = i75Var.u;
        boolean z3 = i75Var.v;
        int i7 = i75Var.w;
        boolean z4 = i75Var.x;
        boolean z5 = i75Var.y;
        int i8 = i75Var.z;
        int i9 = i75Var.A;
        d64 d64Var2 = i75Var.B;
        long j = i75Var.C;
        long j2 = i75Var.D;
        long j3 = i75Var.E;
        zd7 zd7Var = i75Var.F;
        vd7 vd7Var = i75Var.G;
        t78.s(kb7Var.p() || uk6Var.a.b < kb7Var.o());
        l74VarH.s = new i75(u45Var, i, uk6Var, p55Var, p55Var2, i2, b55Var, i3, z, nv7Var, kb7Var, i4, d64Var, f, f2, ynVar, i5, my0Var, vg1Var, i6, z2, z3, i7, i8, i9, z4, z5, d64Var2, j, j2, j3, zd7Var, vd7Var);
        l74VarH.c.a(true, true);
        try {
            x74 x74Var = (x74) l74VarH.h.i.B;
            x74Var.g.t.C().getClass();
            ((y64) x74Var.k.y).a.setPlaybackToLocal(ynVar.b());
        } catch (RemoteException e) {
            q40.m("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final void l(vd7 vd7Var) {
        l74 l74VarH = h();
        if (l74VarH == null) {
            return;
        }
        l74VarH.u();
        if (((p75) this.y.get()) == null) {
            return;
        }
        l74VarH.s = l74VarH.s.d(vd7Var);
        l74VarH.c.a(true, true);
        l74VarH.d(new du3(22));
    }

    public final void n(boolean z) {
        l74 l74VarH = h();
        if (l74VarH == null) {
            return;
        }
        l74VarH.u();
        if (((p75) this.y.get()) == null) {
            return;
        }
        i75 i75Var = l74VarH.s;
        u45 u45Var = i75Var.a;
        int i = i75Var.b;
        uk6 uk6Var = i75Var.c;
        p55 p55Var = i75Var.d;
        p55 p55Var2 = i75Var.e;
        int i2 = i75Var.f;
        b55 b55Var = i75Var.g;
        int i3 = i75Var.h;
        boolean z2 = i75Var.i;
        kb7 kb7Var = i75Var.j;
        int i4 = i75Var.k;
        nv7 nv7Var = i75Var.l;
        d64 d64Var = i75Var.m;
        float f = i75Var.n;
        float f2 = i75Var.o;
        int i5 = i75Var.p;
        yn ynVar = i75Var.q;
        my0 my0Var = i75Var.r;
        vg1 vg1Var = i75Var.s;
        int i6 = i75Var.t;
        boolean z3 = i75Var.u;
        boolean z4 = i75Var.v;
        int i7 = i75Var.w;
        boolean z5 = i75Var.x;
        int i8 = i75Var.z;
        int i9 = i75Var.A;
        d64 d64Var2 = i75Var.B;
        long j = i75Var.C;
        long j2 = i75Var.D;
        long j3 = i75Var.E;
        zd7 zd7Var = i75Var.F;
        vd7 vd7Var = i75Var.G;
        t78.s(kb7Var.p() || uk6Var.a.b < kb7Var.o());
        l74VarH.s = new i75(u45Var, i, uk6Var, p55Var, p55Var2, i2, b55Var, i3, z2, nv7Var, kb7Var, i4, d64Var, f, f2, ynVar, i5, my0Var, vg1Var, i6, z3, z4, i7, i8, i9, z5, z, d64Var2, j, j2, j3, zd7Var, vd7Var);
        l74VarH.c.a(true, true);
        try {
            l74VarH.h.i.getClass();
        } catch (RemoteException e) {
            q40.m("MediaSessionImpl", "Exception in using media1 API", e);
        }
        l74VarH.t();
    }

    public final void o(int i, boolean z) {
        l74 l74VarH = h();
        if (l74VarH == null) {
            return;
        }
        l74VarH.u();
        if (((p75) this.y.get()) == null) {
            return;
        }
        i75 i75Var = l74VarH.s;
        l74VarH.s = i75Var.b(i, i75Var.z, z);
        l74VarH.c.a(true, true);
        try {
            x74 x74Var = (x74) l74VarH.h.i.B;
            x74Var.M(x74Var.g.t);
        } catch (RemoteException e) {
            q40.m("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final void p(float f) {
        l74 l74VarH = h();
        if (l74VarH == null) {
            return;
        }
        l74VarH.u();
        i75 i75Var = l74VarH.s;
        u45 u45Var = i75Var.a;
        int i = i75Var.b;
        uk6 uk6Var = i75Var.c;
        p55 p55Var = i75Var.d;
        p55 p55Var2 = i75Var.e;
        int i2 = i75Var.f;
        b55 b55Var = i75Var.g;
        int i3 = i75Var.h;
        boolean z = i75Var.i;
        kb7 kb7Var = i75Var.j;
        int i4 = i75Var.k;
        nv7 nv7Var = i75Var.l;
        d64 d64Var = i75Var.m;
        float f2 = i75Var.n;
        int i5 = i75Var.p;
        yn ynVar = i75Var.q;
        my0 my0Var = i75Var.r;
        vg1 vg1Var = i75Var.s;
        int i6 = i75Var.t;
        boolean z2 = i75Var.u;
        boolean z3 = i75Var.v;
        int i7 = i75Var.w;
        boolean z4 = i75Var.x;
        boolean z5 = i75Var.y;
        int i8 = i75Var.z;
        int i9 = i75Var.A;
        d64 d64Var2 = i75Var.B;
        long j = i75Var.C;
        long j2 = i75Var.D;
        long j3 = i75Var.E;
        zd7 zd7Var = i75Var.F;
        vd7 vd7Var = i75Var.G;
        if (f != 0.0f) {
            f2 = f;
        }
        t78.s(kb7Var.p() || uk6Var.a.b < kb7Var.o());
        l74VarH.s = new i75(u45Var, i, uk6Var, p55Var, p55Var2, i2, b55Var, i3, z, nv7Var, kb7Var, i4, d64Var, f, f2, ynVar, i5, my0Var, vg1Var, i6, z2, z3, i7, i8, i9, z4, z5, d64Var2, j, j2, j3, zd7Var, vd7Var);
        l74VarH.c.a(true, true);
        try {
            l74VarH.h.i.getClass();
        } catch (RemoteException e) {
            q40.m("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final void q(int i, y54 y54Var) {
        l74 l74VarH = h();
        if (l74VarH == null) {
            return;
        }
        l74VarH.u();
        if (((p75) this.y.get()) == null) {
            return;
        }
        i75 i75Var = l74VarH.s;
        u45 u45Var = i75Var.a;
        uk6 uk6Var = i75Var.c;
        p55 p55Var = i75Var.d;
        p55 p55Var2 = i75Var.e;
        int i2 = i75Var.f;
        b55 b55Var = i75Var.g;
        int i3 = i75Var.h;
        boolean z = i75Var.i;
        kb7 kb7Var = i75Var.j;
        int i4 = i75Var.k;
        nv7 nv7Var = i75Var.l;
        d64 d64Var = i75Var.m;
        float f = i75Var.n;
        float f2 = i75Var.o;
        int i5 = i75Var.p;
        yn ynVar = i75Var.q;
        my0 my0Var = i75Var.r;
        vg1 vg1Var = i75Var.s;
        int i6 = i75Var.t;
        boolean z2 = i75Var.u;
        boolean z3 = i75Var.v;
        int i7 = i75Var.w;
        boolean z4 = i75Var.x;
        boolean z5 = i75Var.y;
        int i8 = i75Var.z;
        int i9 = i75Var.A;
        d64 d64Var2 = i75Var.B;
        long j = i75Var.C;
        long j2 = i75Var.D;
        long j3 = i75Var.E;
        zd7 zd7Var = i75Var.F;
        vd7 vd7Var = i75Var.G;
        t78.s(kb7Var.p() || uk6Var.a.b < kb7Var.o());
        l74VarH.s = new i75(u45Var, i, uk6Var, p55Var, p55Var2, i2, b55Var, i3, z, nv7Var, kb7Var, i4, d64Var, f, f2, ynVar, i5, my0Var, vg1Var, i6, z2, z3, i7, i8, i9, z4, z5, d64Var2, j, j2, j3, zd7Var, vd7Var);
        l74VarH.c.a(true, true);
        try {
            l74VarH.h.i.m(y54Var);
        } catch (RemoteException e) {
            q40.m("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final void s(int i) {
        l74 l74VarH = h();
        if (l74VarH == null) {
            return;
        }
        l74VarH.u();
        if (((p75) this.y.get()) == null) {
            return;
        }
        i75 i75Var = l74VarH.s;
        u45 u45Var = i75Var.a;
        int i2 = i75Var.b;
        uk6 uk6Var = i75Var.c;
        p55 p55Var = i75Var.d;
        p55 p55Var2 = i75Var.e;
        int i3 = i75Var.f;
        b55 b55Var = i75Var.g;
        int i4 = i75Var.h;
        boolean z = i75Var.i;
        kb7 kb7Var = i75Var.j;
        int i5 = i75Var.k;
        nv7 nv7Var = i75Var.l;
        d64 d64Var = i75Var.m;
        float f = i75Var.n;
        float f2 = i75Var.o;
        yn ynVar = i75Var.q;
        my0 my0Var = i75Var.r;
        vg1 vg1Var = i75Var.s;
        int i6 = i75Var.t;
        boolean z2 = i75Var.u;
        boolean z3 = i75Var.v;
        int i7 = i75Var.w;
        boolean z4 = i75Var.x;
        boolean z5 = i75Var.y;
        int i8 = i75Var.z;
        int i9 = i75Var.A;
        d64 d64Var2 = i75Var.B;
        long j = i75Var.C;
        long j2 = i75Var.D;
        long j3 = i75Var.E;
        zd7 zd7Var = i75Var.F;
        vd7 vd7Var = i75Var.G;
        t78.s(kb7Var.p() || uk6Var.a.b < kb7Var.o());
        l74VarH.s = new i75(u45Var, i2, uk6Var, p55Var, p55Var2, i3, b55Var, i4, z, nv7Var, kb7Var, i5, d64Var, f, f2, ynVar, i, my0Var, vg1Var, i6, z2, z3, i7, i8, i9, z4, z5, d64Var2, j, j2, j3, zd7Var, vd7Var);
        l74VarH.c.a(true, true);
        try {
            l74VarH.h.i.getClass();
        } catch (RemoteException e) {
            q40.m("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final void u(int i) {
        l74 l74VarH = h();
        if (l74VarH == null) {
            return;
        }
        l74VarH.u();
        p75 p75Var = (p75) this.y.get();
        if (p75Var == null) {
            return;
        }
        i75 i75Var = l74VarH.s;
        u45 u45VarR = p75Var.R();
        int i2 = i75Var.b;
        uk6 uk6Var = i75Var.c;
        p55 p55Var = i75Var.d;
        p55 p55Var2 = i75Var.e;
        int i3 = i75Var.f;
        b55 b55Var = i75Var.g;
        int i4 = i75Var.h;
        boolean z = i75Var.i;
        kb7 kb7Var = i75Var.j;
        int i5 = i75Var.k;
        nv7 nv7Var = i75Var.l;
        d64 d64Var = i75Var.m;
        float f = i75Var.n;
        float f2 = i75Var.o;
        int i6 = i75Var.p;
        yn ynVar = i75Var.q;
        my0 my0Var = i75Var.r;
        vg1 vg1Var = i75Var.s;
        int i7 = i75Var.t;
        boolean z2 = i75Var.u;
        boolean z3 = i75Var.v;
        int i8 = i75Var.w;
        boolean z4 = i75Var.y;
        int i9 = i75Var.z;
        d64 d64Var2 = i75Var.B;
        long j = i75Var.C;
        long j2 = i75Var.D;
        long j3 = i75Var.E;
        zd7 zd7Var = i75Var.F;
        vd7 vd7Var = i75Var.G;
        boolean z5 = false;
        if (i == 3 && z3 && i9 == 0) {
            z5 = true;
        }
        t78.s(kb7Var.p() || uk6Var.a.b < kb7Var.o());
        l74VarH.s = new i75(u45VarR, i2, uk6Var, p55Var, p55Var2, i3, b55Var, i4, z, nv7Var, kb7Var, i5, d64Var, f, f2, ynVar, i6, my0Var, vg1Var, i7, z2, z3, i8, i9, i, z5, z4, d64Var2, j, j2, j3, zd7Var, vd7Var);
        l74VarH.c.a(true, true);
        try {
            gj1 gj1Var = l74VarH.h.i;
            p75Var.R();
            x74 x74Var = (x74) gj1Var.B;
            x74Var.M(x74Var.g.t);
        } catch (RemoteException e) {
            q40.m("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final void w(boolean z) {
        l74 l74VarH = h();
        if (l74VarH == null) {
            return;
        }
        l74VarH.u();
        if (((p75) this.y.get()) == null) {
            return;
        }
        i75 i75Var = l74VarH.s;
        u45 u45Var = i75Var.a;
        int i = i75Var.b;
        uk6 uk6Var = i75Var.c;
        p55 p55Var = i75Var.d;
        p55 p55Var2 = i75Var.e;
        int i2 = i75Var.f;
        b55 b55Var = i75Var.g;
        int i3 = i75Var.h;
        kb7 kb7Var = i75Var.j;
        int i4 = i75Var.k;
        nv7 nv7Var = i75Var.l;
        d64 d64Var = i75Var.m;
        float f = i75Var.n;
        float f2 = i75Var.o;
        int i5 = i75Var.p;
        yn ynVar = i75Var.q;
        my0 my0Var = i75Var.r;
        vg1 vg1Var = i75Var.s;
        int i6 = i75Var.t;
        boolean z2 = i75Var.u;
        boolean z3 = i75Var.v;
        int i7 = i75Var.w;
        boolean z4 = i75Var.x;
        boolean z5 = i75Var.y;
        int i8 = i75Var.z;
        int i9 = i75Var.A;
        d64 d64Var2 = i75Var.B;
        long j = i75Var.C;
        long j2 = i75Var.D;
        long j3 = i75Var.E;
        zd7 zd7Var = i75Var.F;
        vd7 vd7Var = i75Var.G;
        t78.s(kb7Var.p() || uk6Var.a.b < kb7Var.o());
        l74VarH.s = new i75(u45Var, i, uk6Var, p55Var, p55Var2, i2, b55Var, i3, z, nv7Var, kb7Var, i4, d64Var, f, f2, ynVar, i5, my0Var, vg1Var, i6, z2, z3, i7, i8, i9, z4, z5, d64Var2, j, j2, j3, zd7Var, vd7Var);
        l74VarH.c.a(true, true);
        try {
            l74VarH.h.i.q(z);
        } catch (RemoteException e) {
            q40.m("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final void y(my0 my0Var) {
        l74 l74VarH = h();
        if (l74VarH == null) {
            return;
        }
        l74VarH.u();
        if (((p75) this.y.get()) == null) {
            return;
        }
        i75 i75Var = l74VarH.s;
        u45 u45Var = i75Var.a;
        int i = i75Var.b;
        uk6 uk6Var = i75Var.c;
        p55 p55Var = i75Var.d;
        p55 p55Var2 = i75Var.e;
        int i2 = i75Var.f;
        b55 b55Var = i75Var.g;
        int i3 = i75Var.h;
        boolean z = i75Var.i;
        kb7 kb7Var = i75Var.j;
        int i4 = i75Var.k;
        nv7 nv7Var = i75Var.l;
        d64 d64Var = i75Var.m;
        float f = i75Var.n;
        float f2 = i75Var.o;
        int i5 = i75Var.p;
        yn ynVar = i75Var.q;
        vg1 vg1Var = i75Var.s;
        int i6 = i75Var.t;
        boolean z2 = i75Var.u;
        boolean z3 = i75Var.v;
        int i7 = i75Var.w;
        boolean z4 = i75Var.x;
        boolean z5 = i75Var.y;
        int i8 = i75Var.z;
        int i9 = i75Var.A;
        d64 d64Var2 = i75Var.B;
        long j = i75Var.C;
        long j2 = i75Var.D;
        long j3 = i75Var.E;
        zd7 zd7Var = i75Var.F;
        vd7 vd7Var = i75Var.G;
        t78.s(kb7Var.p() || uk6Var.a.b < kb7Var.o());
        l74VarH.s = new i75(u45Var, i, uk6Var, p55Var, p55Var2, i2, b55Var, i3, z, nv7Var, kb7Var, i4, d64Var, f, f2, ynVar, i5, my0Var, vg1Var, i6, z2, z3, i7, i8, i9, z4, z5, d64Var2, j, j2, j3, zd7Var, vd7Var);
        l74VarH.c.a(true, true);
    }
}
