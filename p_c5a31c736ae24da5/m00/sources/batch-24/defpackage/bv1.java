package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class bv1 implements Runnable, Comparable, ck1 {
    private volatile Object _heap;
    public long x;
    public int y = -1;

    public bv1(long j) {
        this.x = j;
    }

    public final int b(long j, cv1 cv1Var, dv1 dv1Var) {
        synchronized (this) {
            if (this._heap == hj7.a) {
                return 2;
            }
            synchronized (cv1Var) {
                try {
                    bv1[] bv1VarArr = cv1Var.a;
                    bv1 bv1Var = bv1VarArr != null ? bv1VarArr[0] : null;
                    if (dv1.D.get(dv1Var) == 1) {
                        return 1;
                    }
                    if (bv1Var == null) {
                        cv1Var.c = j;
                    } else {
                        long j2 = bv1Var.x;
                        if (j2 - j < 0) {
                            j = j2;
                        }
                        if (j - cv1Var.c > 0) {
                            cv1Var.c = j;
                        }
                    }
                    long j3 = this.x;
                    long j4 = cv1Var.c;
                    if (j3 - j4 < 0) {
                        this.x = j4;
                    }
                    cv1Var.a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // defpackage.ck1
    public final void c() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                ic3 ic3Var = hj7.a;
                if (obj == ic3Var) {
                    return;
                }
                cv1 cv1Var = obj instanceof cv1 ? (cv1) obj : null;
                if (cv1Var != null) {
                    synchronized (cv1Var) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof ga7 ? (ga7) obj2 : null) != null) {
                            cv1Var.b(this.y);
                        }
                    }
                }
                this._heap = ic3Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.x - ((bv1) obj).x;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    public final void d(cv1 cv1Var) {
        if (this._heap != hj7.a) {
            this._heap = cv1Var;
        } else {
            p70.s("Failed requirement.");
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.x + ']';
    }
}
