package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rl5 {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public rl5(long j, String str, long j2) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    public final rl5 a(rl5 rl5Var, String str) {
        String strN = eo7.N(str, this.c);
        if (rl5Var == null) {
            return null;
        }
        long j = rl5Var.b;
        if (!strN.equals(eo7.N(str, rl5Var.c))) {
            return null;
        }
        long j2 = this.b;
        if (j2 != -1) {
            long j3 = this.a;
            if (j3 + j2 == rl5Var.a) {
                return new rl5(j3, strN, j != -1 ? j2 + j : -1L);
            }
        }
        if (j == -1) {
            return null;
        }
        long j4 = rl5Var.a;
        if (j4 + j == this.a) {
            return new rl5(j4, strN, j2 != -1 ? j + j2 : -1L);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || rl5.class != obj.getClass()) {
            return false;
        }
        rl5 rl5Var = (rl5) obj;
        return this.a == rl5Var.a && this.b == rl5Var.b && this.c.equals(rl5Var.c);
    }

    public final int hashCode() {
        if (this.d == 0) {
            this.d = this.c.hashCode() + ((((527 + ((int) this.a)) * 31) + ((int) this.b)) * 31);
        }
        return this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RangedUri(referenceUri=");
        sb.append(this.c);
        sb.append(", start=");
        sb.append(this.a);
        sb.append(", length=");
        return pa3.m(sb, this.b, ")");
    }
}
