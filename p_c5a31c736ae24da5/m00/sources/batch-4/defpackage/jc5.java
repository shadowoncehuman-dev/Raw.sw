package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jc5 extends o46 {
    public mv5 A;
    public long B;
    public final o46 y;
    public final gc5 z;

    public jc5(o46 o46Var, gc5 gc5Var) {
        o46Var.getClass();
        this.y = o46Var;
        this.z = gc5Var;
    }

    public final q60 B() {
        if (this.A == null) {
            this.A = new mv5(new f30(this.y.B(), this, 3));
        }
        mv5 mv5Var = this.A;
        if (mv5Var != null) {
            return mv5Var;
        }
        t73.J("bufferedSource");
        throw null;
    }

    public final long q() {
        return this.y.q();
    }

    public final t94 w() {
        return this.y.w();
    }
}
