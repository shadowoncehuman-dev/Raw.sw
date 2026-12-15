package defpackage;

import java.io.IOException;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class vu2 {
    public final int a;
    public final ou2 b;
    public long c;
    public long d;
    public long e;
    public long f;
    public final ArrayDeque g;
    public boolean h;
    public final tu2 i;
    public final su2 j;
    public final uu2 k;
    public final uu2 l;
    public int m;
    public IOException n;

    public vu2(int i, ou2 ou2Var, boolean z, boolean z2, fr2 fr2Var) {
        ou2Var.getClass();
        this.a = i;
        this.b = ou2Var;
        this.f = ou2Var.N.a();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.g = arrayDeque;
        this.i = new tu2(this, ou2Var.M.a(), z2);
        this.j = new su2(this, z);
        this.k = new uu2(this);
        this.l = new uu2(this);
        if (fr2Var == null) {
            if (g()) {
                return;
            }
            a66.m("remotely-initiated streams should have headers");
            throw null;
        }
        if (g()) {
            a66.m("locally-initiated streams shouldn't have headers yet");
            throw null;
        }
        arrayDeque.add(fr2Var);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001c */
    public final void a() {
        boolean z;
        boolean zH;
        byte[] bArr = rq7.a;
        synchronized (this) {
            try {
                tu2 tu2Var = this.i;
                if (tu2Var.y || !tu2Var.B) {
                    z = false;
                } else {
                    su2 su2Var = this.j;
                    if (su2Var.x || su2Var.z) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                zH = h();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            c(9, null);
        } else {
            if (zH) {
                return;
            }
            this.b.p(this.a);
        }
    }

    public final void b() throws IOException {
        su2 su2Var = this.j;
        if (su2Var.z) {
            c82.l("stream closed");
            return;
        }
        if (su2Var.x) {
            c82.l("stream finished");
            return;
        }
        int i = this.m;
        if (i != 0) {
            IOException iOException = this.n;
            if (iOException != null) {
                throw iOException;
            }
            if (i == 0) {
                throw null;
            }
            throw new v07(i);
        }
    }

    public final void c(int i, IOException iOException) {
        if (i == 0) {
            throw null;
        }
        if (d(i, iOException)) {
            ou2 ou2Var = this.b;
            ou2Var.getClass();
            ou2Var.T.G(this.a, i);
        }
    }

    public final boolean d(int i, IOException iOException) {
        byte[] bArr = rq7.a;
        synchronized (this) {
            if (this.m != 0) {
                return false;
            }
            this.m = i;
            this.n = iOException;
            notifyAll();
            if (this.i.y && this.j.x) {
                return false;
            }
            this.b.p(this.a);
            return true;
        }
    }

    public final void e(int i) {
        if (i == 0) {
            throw null;
        }
        if (d(i, null)) {
            this.b.G(this.a, i);
        }
    }

    public final su2 f() {
        synchronized (this) {
            if (!this.h && !g()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.j;
    }

    public final boolean g() {
        boolean z = (this.a & 1) == 1;
        this.b.getClass();
        return true == z;
    }

    public final synchronized boolean h() {
        try {
            if (this.m != 0) {
                return false;
            }
            tu2 tu2Var = this.i;
            if (tu2Var.y || tu2Var.B) {
                su2 su2Var = this.j;
                if ((su2Var.x || su2Var.z) && this.h) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void i(fr2 fr2Var, boolean z) {
        boolean zH;
        fr2Var.getClass();
        byte[] bArr = rq7.a;
        synchronized (this) {
            try {
                if (this.h && z) {
                    this.i.getClass();
                } else {
                    this.h = true;
                    this.g.add(fr2Var);
                }
                if (z) {
                    this.i.y = true;
                }
                zH = h();
                notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zH) {
            return;
        }
        this.b.p(this.a);
    }
}
