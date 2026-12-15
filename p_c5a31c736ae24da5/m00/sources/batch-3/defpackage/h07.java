package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h07 implements w21 {
    public Map A;
    public final w21 x;
    public long y;
    public Uri z;

    public h07(w21 w21Var) {
        w21Var.getClass();
        this.x = w21Var;
        this.z = Uri.EMPTY;
        this.A = Collections.EMPTY_MAP;
    }

    public final Uri b() {
        return this.x.b();
    }

    public final void close() {
        this.x.close();
    }

    public final long e(f31 f31Var) {
        w21 w21Var = this.x;
        this.z = f31Var.a;
        this.A = Collections.EMPTY_MAP;
        try {
            return w21Var.e(f31Var);
        } finally {
            Uri uriB = w21Var.b();
            if (uriB != null) {
                this.z = uriB;
            }
            this.A = w21Var.q();
        }
    }

    public final Map q() {
        return this.x.q();
    }

    public final int read(byte[] bArr, int i, int i2) {
        int i3 = this.x.read(bArr, i, i2);
        if (i3 != -1) {
            this.y += (long) i3;
        }
        return i3;
    }

    public final void w(h71 h71Var) {
        h71Var.getClass();
        this.x.w(h71Var);
    }
}
