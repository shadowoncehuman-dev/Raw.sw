package defpackage;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ac2 extends tt0 {
    public bc2 A;
    public ub2 B;
    public ac6 C;
    public /* synthetic */ Object x;
    public int y;
    public final /* synthetic */ bc2 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ac2(bc2 bc2Var, rt0 rt0Var) {
        super(rt0Var);
        this.z = bc2Var;
    }

    @Override // defpackage.bx
    public final Object invokeSuspend(Object obj) {
        this.x = obj;
        this.y |= Integer.MIN_VALUE;
        return this.z.b(null, this);
    }
}
