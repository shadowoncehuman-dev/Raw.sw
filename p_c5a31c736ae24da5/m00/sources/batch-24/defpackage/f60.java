package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f60 extends tt0 {
    public /* synthetic */ Object x;
    public final /* synthetic */ g60 y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f60(g60 g60Var, tt0 tt0Var) {
        super(tt0Var);
        this.y = g60Var;
    }

    @Override // defpackage.bx
    public final Object invokeSuspend(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        Object objH = this.y.H(null, 0, 0L, this);
        return objH == ov0.x ? objH : new xe0(objH);
    }
}
