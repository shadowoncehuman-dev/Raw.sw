package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class hm0 extends i47 implements Function2 {
    public int A;
    public int B;
    public /* synthetic */ Object C;
    public final /* synthetic */ sb2[] D;
    public final /* synthetic */ h52 E;
    public final /* synthetic */ vl F;
    public final /* synthetic */ ub2 G;
    public re0 x;
    public byte[] y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hm0(sb2[] sb2VarArr, h52 h52Var, vl vlVar, ub2 ub2Var, rt0 rt0Var) {
        super(2, rt0Var);
        this.D = sb2VarArr;
        this.E = h52Var;
        this.F = vlVar;
        this.G = ub2Var;
    }

    @Override // defpackage.bx
    public final rt0 create(Object obj, rt0 rt0Var) {
        hm0 hm0Var = new hm0(this.D, this.E, this.F, this.G, rt0Var);
        hm0Var.C = obj;
        return hm0Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((hm0) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a5 */
    /* JADX WARN: Code duplicated, block: B:37:0x00ab */
    /* JADX WARN: Code duplicated, block: B:40:0x00b7 */
    /* JADX WARN: Code duplicated, block: B:43:0x00bc */
    /* JADX WARN: Code duplicated, block: B:44:0x00be */
    /* JADX WARN: Code duplicated, block: B:48:0x00bc */
    /* JADX WARN: Code duplicated, block: B:49:? */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00e0 -> B:21:0x0079). Please report as a decompilation issue!!! */
    /*  JADX ERROR: oOooOO00oo0 in pass: RegionMakerVisitor
        ooo0oOOo0o0Oo.oOooOO00oo0: Regions stack size limit reached
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o0o0oOO0O00O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:52)
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:9)
        */
    @Override // defpackage.bx
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 227
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hm0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
