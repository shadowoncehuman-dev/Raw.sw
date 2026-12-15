package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zm5 extends i47 implements Function2 {
    public final /* synthetic */ int x;
    public int y;
    public final /* synthetic */ bn5 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zm5(bn5 bn5Var, rt0 rt0Var, int i) {
        super(2, rt0Var);
        this.x = i;
        this.z = bn5Var;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        int i = this.x;
        bn5 bn5Var = this.z;
        switch (i) {
            case 0:
                return new zm5(bn5Var, rt0Var, 0);
            case 1:
                return new zm5(bn5Var, rt0Var, 1);
            case 2:
                return new zm5(bn5Var, rt0Var, 2);
            default:
                return new zm5(bn5Var, rt0Var, 3);
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        nv0 nv0Var = (nv0) obj;
        rt0 rt0Var = (rt0) obj2;
        switch (this.x) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((zm5) create(nv0Var, rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x0173, code lost:
    
        if (bn5.b(r4, r10, false, r9) == r3) goto L77;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException {
        /*
            Method dump skipped, instruction units count: 388
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zm5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
