package defpackage;

import android.os.Build;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bo {
    public static final bo d;
    public final int a;
    public final int b;
    public final s33 c;

    static {
        bo boVar;
        if (Build.VERSION.SDK_INT >= 33) {
            r33 r33Var = new r33(4);
            for (int i = 1; i <= 10; i++) {
                r33Var.c(Integer.valueOf(sq7.s(i)));
            }
            boVar = new bo(2, r33Var.g());
        } else {
            boVar = new bo(2, 10);
        }
        d = boVar;
    }

    public bo(int i, Set set) {
        this.a = i;
        s33 s33VarK = s33.k(set);
        this.c = s33VarK;
        em7 em7VarH = s33VarK.h();
        int iMax = 0;
        while (em7VarH.hasNext()) {
            iMax = Math.max(iMax, Integer.bitCount(((Integer) em7VarH.next()).intValue()));
        }
        this.b = iMax;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bo)) {
            return false;
        }
        bo boVar = (bo) obj;
        return this.a == boVar.a && this.b == boVar.b && Objects.equals(this.c, boVar.c);
    }

    public final int hashCode() {
        int i = ((this.a * 31) + this.b) * 31;
        s33 s33Var = this.c;
        return i + (s33Var == null ? 0 : s33Var.hashCode());
    }

    public final String toString() {
        return "AudioProfile[format=" + this.a + ", maxChannelCount=" + this.b + ", channelMasks=" + this.c + "]";
    }

    public bo(int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = null;
    }
}
