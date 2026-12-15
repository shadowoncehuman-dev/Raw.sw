package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rl extends y46 implements Function2 {
    public int A;
    public int B;
    public int C;
    public /* synthetic */ Object D;
    public Object[] E;
    public ol7 F;
    public final /* synthetic */ ol7 G;
    public final /* synthetic */ int y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rl(ol7 ol7Var, rt0 rt0Var, int i) {
        super(2, rt0Var);
        this.y = i;
        this.G = ol7Var;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        int i = this.y;
        ol7 ol7Var = this.G;
        switch (i) {
            case 0:
                rl rlVar = new rl((sl) ol7Var, rt0Var, 0);
                rlVar.D = obj;
                return rlVar;
            default:
                rl rlVar2 = new rl((u76) ol7Var, rt0Var, 1);
                rlVar2.D = obj;
                return rlVar2;
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        ej6 ej6Var = (ej6) obj;
        rt0 rt0Var = (rt0) obj2;
        switch (this.y) {
            case 0:
                break;
        }
        return ((rl) create(ej6Var, rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00e1 */
    /* JADX WARN: Code duplicated, block: B:42:0x00ec */
    /* JADX WARN: Code duplicated, block: B:46:0x0133 */
    /* JADX WARN: Code duplicated, block: B:49:0x0139 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x008a -> B:23:0x008b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x0139 -> B:50:0x013a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: oOooOO00oo0 in pass: RegionMakerVisitor
        ooo0oOOo0o0Oo.oOooOO00oo0: Regions stack size limit reached
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o0o0oOO0O00O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:52)
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:9)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
