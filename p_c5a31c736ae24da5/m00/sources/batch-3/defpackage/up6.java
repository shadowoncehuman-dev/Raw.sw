package defpackage;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class up6 implements e61 {
    public final i93 a;
    public final i61[] e;
    public final j61[] f;
    public int g;
    public int h;
    public i61 i;
    public g61 j;
    public boolean k;
    public boolean l;
    public final Object b = new Object();
    public long m = -9223372036854775807L;
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();

    public up6(i61[] i61VarArr, j61[] j61VarArr) {
        this.e = i61VarArr;
        this.g = i61VarArr.length;
        for (int i = 0; i < this.g; i++) {
            this.e[i] = g();
        }
        this.f = j61VarArr;
        this.h = j61VarArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            this.f[i2] = h();
        }
        i93 i93Var = new i93(this);
        this.a = i93Var;
        i93Var.start();
    }

    public final void a() {
        synchronized (this.b) {
            this.l = true;
            this.b.notify();
        }
        try {
            this.a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    public final void b(long j) {
        synchronized (this.b) {
            try {
                t78.s(this.g == this.e.length || this.k);
                this.m = j;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Object e() {
        i61 i61Var;
        synchronized (this.b) {
            try {
                g61 g61Var = this.j;
                if (g61Var != null) {
                    throw g61Var;
                }
                t78.s(this.i == null);
                int i = this.g;
                if (i == 0) {
                    i61Var = null;
                } else {
                    i61[] i61VarArr = this.e;
                    int i2 = i - 1;
                    this.g = i2;
                    i61Var = i61VarArr[i2];
                }
                this.i = i61Var;
            } catch (Throwable th) {
                throw th;
            }
        }
        return i61Var;
    }

    public final void flush() {
        synchronized (this.b) {
            try {
                this.k = true;
                i61 i61Var = this.i;
                if (i61Var != null) {
                    i61Var.x();
                    i61[] i61VarArr = this.e;
                    int i = this.g;
                    this.g = i + 1;
                    i61VarArr[i] = i61Var;
                    this.i = null;
                }
                while (!this.c.isEmpty()) {
                    i61 i61Var2 = (i61) this.c.removeFirst();
                    i61Var2.x();
                    i61[] i61VarArr2 = this.e;
                    int i2 = this.g;
                    this.g = i2 + 1;
                    i61VarArr2[i2] = i61Var2;
                }
                while (!this.d.isEmpty()) {
                    ((j61) this.d.removeFirst()).y();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract i61 g();

    public abstract j61 h();

    public abstract g61 i(Throwable th);

    public abstract g61 j(i61 i61Var, j61 j61Var, boolean z);

    public final boolean k() {
        boolean z;
        g61 g61VarI;
        synchronized (this.b) {
            while (!this.l) {
                try {
                    if (!this.c.isEmpty() && this.h > 0) {
                        break;
                    }
                    this.b.wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.l) {
                return false;
            }
            i61 i61Var = (i61) this.c.removeFirst();
            j61[] j61VarArr = this.f;
            int i = this.h - 1;
            this.h = i;
            j61 j61Var = j61VarArr[i];
            boolean z2 = this.k;
            this.k = false;
            if (i61Var.i(4)) {
                j61Var.a(4);
            } else {
                j61Var.z = i61Var.D;
                if (i61Var.i(134217728)) {
                    j61Var.a(134217728);
                }
                long j = i61Var.D;
                synchronized (this.b) {
                    long j2 = this.m;
                    z = j2 == -9223372036854775807L || j >= j2;
                }
                if (!z) {
                    j61Var.A = true;
                }
                try {
                    g61VarI = j(i61Var, j61Var, z2);
                } catch (OutOfMemoryError e) {
                    g61VarI = i(e);
                } catch (RuntimeException e2) {
                    g61VarI = i(e2);
                }
                if (g61VarI != null) {
                    synchronized (this.b) {
                        this.j = g61VarI;
                    }
                    return false;
                }
            }
            synchronized (this.b) {
                try {
                    if (this.k || j61Var.A) {
                        j61Var.y();
                    } else {
                        this.d.addLast(j61Var);
                    }
                    i61Var.x();
                    i61[] i61VarArr = this.e;
                    int i2 = this.g;
                    this.g = i2 + 1;
                    i61VarArr[i2] = i61Var;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: l, reason: from bridge method before code generation */
    public final j61 d() {
        synchronized (this.b) {
            try {
                g61 g61Var = this.j;
                if (g61Var != null) {
                    throw g61Var;
                }
                if (this.d.isEmpty()) {
                    return null;
                }
                return (j61) this.d.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: m, reason: from bridge method before code generation */
    public final void f(i61 i61Var) {
        synchronized (this.b) {
            try {
                g61 g61Var = this.j;
                if (g61Var != null) {
                    throw g61Var;
                }
                t78.g(i61Var == this.i);
                this.c.addLast(i61Var);
                if (!this.c.isEmpty() && this.h > 0) {
                    this.b.notify();
                }
                this.i = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void n(j61 j61Var) {
        synchronized (this.b) {
            j61Var.x();
            j61[] j61VarArr = this.f;
            int i = this.h;
            this.h = i + 1;
            j61VarArr[i] = j61Var;
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
        }
    }
}
