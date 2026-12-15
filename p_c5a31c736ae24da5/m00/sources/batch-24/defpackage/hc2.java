package defpackage;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class hc2 extends tt0 {
    public Object A;
    public ub2 B;
    public /* synthetic */ Object x;
    public int y;
    public final /* synthetic */ fk1 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hc2(fk1 fk1Var, rt0 rt0Var) {
        super(rt0Var);
        this.z = fk1Var;
    }

    @Override // defpackage.bx
    public final Object invokeSuspend(Object obj) {
        this.x = obj;
        this.y |= Integer.MIN_VALUE;
        return this.z.d(null, this);
    }
}
