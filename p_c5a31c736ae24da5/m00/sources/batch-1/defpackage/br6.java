package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class br6 implements o85 {
    public final c04 a;
    public int b;
    public Bitmap.Config c;

    public br6(c04 c04Var) {
        this.a = c04Var;
    }

    @Override // defpackage.o85
    public final void a() {
        this.a.V0(this);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof br6) {
            br6 br6Var = (br6) obj;
            if (this.b == br6Var.b && hl0.h(this.c, br6Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.b * 31;
        Bitmap.Config config = this.c;
        return i + (config != null ? config.hashCode() : 0);
    }

    public final String toString() {
        return cr6.c(this.b, this.c);
    }
}
