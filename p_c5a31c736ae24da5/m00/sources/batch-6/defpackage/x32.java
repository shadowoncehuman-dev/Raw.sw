package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x32 extends o46 {
    public final Object A;
    public Serializable B;
    public final /* synthetic */ int y = 1;
    public final o46 z;

    public x32(o46 o46Var, i42 i42Var) {
        o46Var.getClass();
        i42Var.getClass();
        this.z = o46Var;
        this.A = i42Var;
        this.B = new z47(new jd(20, this));
    }

    public final q60 B() {
        switch (this.y) {
            case 0:
                return (q60) ((z47) this.B).getValue();
            default:
                return (mv5) this.A;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        switch (this.y) {
            case 1:
                this.z.close();
                break;
            default:
                super.close();
                break;
        }
    }

    public final long q() {
        switch (this.y) {
            case 0:
                break;
        }
        return this.z.q();
    }

    public final t94 w() {
        switch (this.y) {
            case 0:
                break;
        }
        return this.z.w();
    }

    public x32(o46 o46Var) {
        this.z = o46Var;
        this.A = new mv5(new f30(2, o46Var.B(), this));
    }
}
