package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mp6 extends i47 implements Function2 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ int x;
    public int y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mp6(Object obj, Object obj2, rt0 rt0Var, int i) {
        super(2, rt0Var);
        this.x = i;
        this.z = obj;
        this.A = obj2;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        int i = this.x;
        Object obj2 = this.A;
        switch (i) {
            case 0:
                return new mp6(0, rt0Var, (r57) obj2);
            case 1:
                return new mp6((g16) this.z, (hz6) obj2, rt0Var, 1);
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                return new mp6(2, rt0Var, (k71) obj2);
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                return new mp6((xf7) this.z, (pj2) obj2, rt0Var, 3);
            default:
                mp6 mp6Var = new mp6(4, rt0Var, (ub2) obj2);
                mp6Var.z = obj;
                return mp6Var;
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        switch (this.x) {
            case 0:
                return ((mp6) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((mp6) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                return ((mp6) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                return ((mp6) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((mp6) create(obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:? */
    /* JADX WARN: Code duplicated, block: B:115:? */
    /* JADX WARN: Code duplicated, block: B:97:0x018a */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00ae -> B:39:0x008d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:93:0x0179 -> B:95:0x017c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: oOooOO00oo0 in pass: RegionMakerVisitor
        ooo0oOOo0o0Oo.oOooOO00oo0: Regions count limit reached at block B:81:0x0129
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o0o0oOO0O00O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:52)
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:9)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            Method dump skipped, instruction units count: 416
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mp6.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mp6(int i, rt0 rt0Var, Object obj) {
        super(2, rt0Var);
        this.x = i;
        this.A = obj;
    }
}
