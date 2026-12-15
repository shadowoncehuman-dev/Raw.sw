package defpackage;

import io.sentry.a2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c27 extends IllegalStateException {
    public final int x;
    public final int y;

    /* JADX WARN: Illegal instructions before constructor call */
    public c27(int i, int i2) {
        String strG;
        if (i == 0) {
            strG = bv0.g("Player stuck buffering and not loading for ", i2, " ms");
        } else if (i == 1) {
            strG = bv0.g("Player stuck buffering with no progress for ", i2, " ms");
        } else if (i == 2) {
            strG = bv0.g("Player stuck playing with no progress for ", i2, " ms");
        } else if (i == 3) {
            strG = bv0.g("Player stuck playing without ending for ", i2, " ms");
        } else {
            if (i != 4) {
                a2.f();
                throw null;
            }
            strG = bv0.g("Player stuck suppressed for ", i2, " ms");
        }
        super(strG);
        this.x = i;
        this.y = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c27.class != obj.getClass()) {
            return false;
        }
        c27 c27Var = (c27) obj;
        return this.x == c27Var.x && this.y == c27Var.y;
    }

    public final int hashCode() {
        return ((527 + this.x) * 31) + this.y;
    }
}
