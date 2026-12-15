package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public enum bn7 {
    /* JADX INFO: Fake field, exist only in values array */
    UBYTE(yh7.l("kotlin/UByte", false)),
    /* JADX INFO: Fake field, exist only in values array */
    USHORT(yh7.l("kotlin/UShort", false)),
    /* JADX INFO: Fake field, exist only in values array */
    UINT(yh7.l("kotlin/UInt", false)),
    /* JADX INFO: Fake field, exist only in values array */
    ULONG(yh7.l("kotlin/ULong", false));

    public final uh0 x;
    public final vi4 y;
    public final uh0 z;

    bn7(uh0 uh0Var) {
        this.x = uh0Var;
        vi4 vi4VarF = uh0Var.f();
        this.y = vi4VarF;
        this.z = new uh0(uh0Var.a, vi4.e(vi4VarF.b() + "Array"));
    }
}
