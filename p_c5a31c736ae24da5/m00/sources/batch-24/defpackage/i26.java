package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class i26 extends k26 {
    public final /* synthetic */ t94 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ int d;

    public i26(t94 t94Var, byte[] bArr, int i, int i2) {
        this.a = t94Var;
        this.b = i;
        this.c = bArr;
        this.d = i2;
    }

    @Override // defpackage.k26
    public final long contentLength() {
        return this.b;
    }

    @Override // defpackage.k26
    public final t94 contentType() {
        return this.a;
    }

    @Override // defpackage.k26
    public final void writeTo(p60 p60Var) {
        p60Var.write(this.c, this.d, this.b);
    }
}
