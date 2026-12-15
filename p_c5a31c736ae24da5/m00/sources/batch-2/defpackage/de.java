package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class de {
    public final int a;
    public final s58 b;
    public final td c;
    public final String d;

    public de(s58 s58Var, td tdVar, String str) {
        this.b = s58Var;
        this.c = tdVar;
        this.d = str;
        this.a = Arrays.hashCode(new Object[]{s58Var, tdVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof de)) {
            return false;
        }
        de deVar = (de) obj;
        return ek8.n(this.b, deVar.b) && ek8.n(this.c, deVar.c) && ek8.n(this.d, deVar.d);
    }

    public final int hashCode() {
        return this.a;
    }
}
