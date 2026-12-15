package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class km0 {
    public jk6 a;
    public a33 f;
    public Object g;
    public final int c = 0;
    public final Bundle d = Bundle.EMPTY;
    public int b = -1;
    public final boolean e = true;

    /* JADX WARN: Code duplicated, block: B:30:0x003a */
    public final lm0 a() {
        int i = 1;
        t78.r("Exactly one of sessionCommand and playerCommand should be set", (this.a == null) != (this.b == -1));
        if (this.f == null) {
            int i2 = this.b;
            if (i2 != 1) {
                if (i2 == 11 || i2 == 7) {
                    i = 2;
                } else {
                    i = 6;
                    if (i2 == 6) {
                        i = 2;
                    } else if (i2 == 12 || i2 == 9 || i2 == 8) {
                        i = 3;
                    }
                }
            }
            this.f = new a33(new int[]{i});
        }
        return new lm0(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
    }
}
