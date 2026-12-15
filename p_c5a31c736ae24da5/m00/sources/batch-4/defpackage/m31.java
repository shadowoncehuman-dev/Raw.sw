package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m31 extends i47 implements Function2 {
    public final /* synthetic */ int x;
    public int y;
    public final /* synthetic */ c41 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m31(c41 c41Var, rt0 rt0Var, int i) {
        super(2, rt0Var);
        this.x = i;
        this.z = c41Var;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        int i = this.x;
        c41 c41Var = this.z;
        switch (i) {
            case 0:
                return new m31(c41Var, rt0Var, 0);
            case 1:
                return new m31(c41Var, rt0Var, 1);
            default:
                return new m31(c41Var, rt0Var, 2);
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        switch (this.x) {
            case 0:
                return ((m31) create((ub2) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((m31) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((m31) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0044, code lost:
    
        if (r10 == r5) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a5, code lost:
    
        if (r10.b(r0, r9) == r5) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m31.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
