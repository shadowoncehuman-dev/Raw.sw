package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class or8 extends p77 {
    public final Object a = new Object();
    public final dk8 b = new dk8(7);
    public boolean c;
    public volatile boolean d;
    public Object e;
    public Exception f;

    @Override // defpackage.p77
    public final or8 a(Executor executor, xw4 xw4Var) {
        this.b.e(new gh8(executor, xw4Var));
        p();
        return this;
    }

    @Override // defpackage.p77
    public final or8 b(Executor executor, bx4 bx4Var) {
        this.b.e(new gh8(executor, bx4Var));
        p();
        return this;
    }

    @Override // defpackage.p77
    public final or8 c(Executor executor, ix4 ix4Var) {
        this.b.e(new gh8(executor, ix4Var));
        p();
        return this;
    }

    @Override // defpackage.p77
    public final Exception d() {
        Exception exc;
        synchronized (this.a) {
            exc = this.f;
        }
        return exc;
    }

    @Override // defpackage.p77
    public final Object e() {
        Object obj;
        synchronized (this.a) {
            try {
                lq7.o("Task is not yet complete", this.c);
                if (this.d) {
                    throw new CancellationException("Task is already canceled.");
                }
                Exception exc = this.f;
                if (exc != null) {
                    throw new q76(exc);
                }
                obj = this.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // defpackage.p77
    public final boolean f() {
        boolean z;
        synchronized (this.a) {
            z = this.c;
        }
        return z;
    }

    @Override // defpackage.p77
    public final boolean g() {
        boolean z;
        synchronized (this.a) {
            try {
                z = false;
                if (this.c && !this.d && this.f == null) {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final or8 h(xw4 xw4Var) {
        this.b.e(new gh8(y77.a, xw4Var));
        p();
        return this;
    }

    public final or8 i(Executor executor, qt0 qt0Var) {
        or8 or8Var = new or8();
        this.b.e(new ge8(executor, qt0Var, or8Var, 0));
        p();
        return or8Var;
    }

    public final or8 j(Executor executor, qt0 qt0Var) {
        or8 or8Var = new or8();
        this.b.e(new ge8(executor, qt0Var, or8Var, 1));
        p();
        return or8Var;
    }

    public final or8 k(Executor executor, c37 c37Var) {
        or8 or8Var = new or8();
        this.b.e(new gh8(executor, c37Var, or8Var));
        p();
        return or8Var;
    }

    public final void l(Object obj) {
        synchronized (this.a) {
            o();
            this.c = true;
            this.e = obj;
        }
        this.b.g(this);
    }

    public final void m(Exception exc) {
        lq7.m(exc, "Exception must not be null");
        synchronized (this.a) {
            o();
            this.c = true;
            this.f = exc;
        }
        this.b.g(this);
    }

    public final void n() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    return;
                }
                this.c = true;
                this.d = true;
                this.b.g(this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o() {
        String strConcat;
        if (this.c) {
            if (!f()) {
                throw new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
            }
            Exception excD = d();
            if (excD != null) {
                strConcat = "failure";
            } else if (g()) {
                strConcat = "result ".concat(String.valueOf(e()));
            } else {
                strConcat = this.d ? "cancellation" : "unknown issue";
            }
        }
    }

    public final void p() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    this.b.g(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
