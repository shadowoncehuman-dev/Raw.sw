package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class dn0 {
    public final Object a;
    public final qc0 b;
    public final dk2 c;
    public final Object d;
    public final Throwable e;

    public /* synthetic */ dn0(Object obj, qc0 qc0Var, dk2 dk2Var, Throwable th, int i) {
        this(obj, (i & 2) != 0 ? null : qc0Var, (i & 4) != 0 ? null : dk2Var, (Object) null, (i & 16) != 0 ? null : th);
    }

    public static dn0 a(dn0 dn0Var, qc0 qc0Var, Throwable th, int i) {
        Object obj = dn0Var.a;
        if ((i & 2) != 0) {
            qc0Var = dn0Var.b;
        }
        qc0 qc0Var2 = qc0Var;
        dk2 dk2Var = dn0Var.c;
        Object obj2 = dn0Var.d;
        if ((i & 16) != 0) {
            th = dn0Var.e;
        }
        return new dn0(obj, qc0Var2, dk2Var, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dn0)) {
            return false;
        }
        dn0 dn0Var = (dn0) obj;
        return t73.d(this.a, dn0Var.a) && t73.d(this.b, dn0Var.b) && t73.d(this.c, dn0Var.c) && t73.d(this.d, dn0Var.d) && t73.d(this.e, dn0Var.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        qc0 qc0Var = this.b;
        int iHashCode2 = (iHashCode + (qc0Var == null ? 0 : qc0Var.hashCode())) * 31;
        dk2 dk2Var = this.c;
        int iHashCode3 = (iHashCode2 + (dk2Var == null ? 0 : dk2Var.hashCode())) * 31;
        Object obj2 = this.d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public dn0(Object obj, qc0 qc0Var, dk2 dk2Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = qc0Var;
        this.c = dk2Var;
        this.d = obj2;
        this.e = th;
    }
}
