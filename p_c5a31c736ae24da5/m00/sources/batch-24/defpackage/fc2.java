package defpackage;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class fc2 extends tt0 {
    public final /* synthetic */ fk1 A;
    public Object B;
    public fk1 x;
    public /* synthetic */ Object y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fc2(fk1 fk1Var, rt0 rt0Var) {
        super(rt0Var);
        this.A = fk1Var;
    }

    @Override // defpackage.bx
    public final Object invokeSuspend(Object obj) {
        this.y = obj;
        this.z |= Integer.MIN_VALUE;
        return this.A.d(null, this);
    }
}
