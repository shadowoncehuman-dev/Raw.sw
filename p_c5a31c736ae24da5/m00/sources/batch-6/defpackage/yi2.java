package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yi2 implements v37 {
    public final boolean A;
    public final boolean B;
    public final z47 C;
    public boolean D;
    public final Context x;
    public final String y;
    public final w50 z;

    public yi2(Context context, String str, w50 w50Var, boolean z, boolean z2) {
        context.getClass();
        w50Var.getClass();
        this.x = context;
        this.y = str;
        this.z = w50Var;
        this.A = z;
        this.B = z2;
        this.C = new z47(new jd(24, this));
    }

    public final ti2 V() {
        return ((xi2) this.C.getValue()).e(true);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        z47 z47Var = this.C;
        if (z47Var.b()) {
            ((xi2) z47Var.getValue()).close();
        }
    }

    public final String getDatabaseName() {
        return this.y;
    }

    public final void setWriteAheadLoggingEnabled(boolean z) {
        z47 z47Var = this.C;
        if (z47Var.b()) {
            ((xi2) z47Var.getValue()).setWriteAheadLoggingEnabled(z);
        }
        this.D = z;
    }
}
