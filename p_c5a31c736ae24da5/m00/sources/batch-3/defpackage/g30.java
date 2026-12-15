package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g30 extends o46 {
    public final AtomicBoolean A;
    public final z47 B;
    public final o46 y;
    public final fn4 z;

    public g30(o46 o46Var, fn4 fn4Var) {
        o46Var.getClass();
        this.y = o46Var;
        this.z = fn4Var;
        this.A = new AtomicBoolean(false);
        this.B = new z47(new jd(7, this));
    }

    public final q60 B() {
        return (q60) this.B.getValue();
    }

    public final long q() {
        return this.y.q();
    }

    public final t94 w() {
        return this.y.w();
    }
}
