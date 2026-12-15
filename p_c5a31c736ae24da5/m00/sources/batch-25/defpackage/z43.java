package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class z43 extends qr7 {
    public final vi4 a;
    public final u56 b;

    public z43(vi4 vi4Var, u56 u56Var) {
        u56Var.getClass();
        this.a = vi4Var;
        this.b = u56Var;
    }

    @Override // defpackage.qr7
    public final boolean a(vi4 vi4Var) {
        return this.a.equals(vi4Var);
    }

    public final String toString() {
        return "InlineClassRepresentation(underlyingPropertyName=" + this.a + ", underlyingType=" + this.b + ')';
    }
}
