package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ic5 extends k26 {
    public final k26 a;
    public final ud0 b;
    public long c;

    public ic5(k26 k26Var, ud0 ud0Var) {
        this.a = k26Var;
        this.b = ud0Var;
    }

    public final long contentLength() {
        if (this.c == 0) {
            this.c = this.a.contentLength();
        }
        return this.c;
    }

    public final t94 contentType() {
        return this.a.contentType();
    }

    public final void writeTo(p60 p60Var) {
        lv5 lv5Var = new lv5(new um(new hc5(this, p60Var.z0()), 1, new nb7()));
        contentLength();
        this.a.writeTo(lv5Var);
        lv5Var.flush();
    }
}
