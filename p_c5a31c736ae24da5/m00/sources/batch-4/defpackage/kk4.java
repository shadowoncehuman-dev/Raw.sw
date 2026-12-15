package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kk4 extends i47 implements Function2 {
    public final /* synthetic */ byte[] A;
    public final /* synthetic */ int x;
    public final /* synthetic */ pk4 y;
    public final /* synthetic */ xj4 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kk4(int i, rt0 rt0Var, xj4 xj4Var, pk4 pk4Var, byte[] bArr) {
        super(2, rt0Var);
        this.x = i;
        this.y = pk4Var;
        this.z = xj4Var;
        this.A = bArr;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        switch (this.x) {
            case 0:
                return new kk4(0, rt0Var, this.z, this.y, this.A);
            default:
                return new kk4(1, rt0Var, this.z, this.y, this.A);
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        nv0 nv0Var = (nv0) obj;
        rt0 rt0Var = (rt0) obj2;
        switch (this.x) {
            case 0:
                break;
        }
        return ((kk4) create(nv0Var, rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.x;
        byte[] bArr = this.A;
        xj4 xj4Var = this.z;
        pk4 pk4Var = this.y;
        switch (i) {
            case 0:
                tn2.C(obj);
                pk4.access$applyChangeset(pk4Var, xj4Var.getConnection(), bArr);
                return Unit.INSTANCE;
            default:
                tn2.C(obj);
                return pk4.access$invertChangeset(pk4Var, xj4Var.getConnection(), bArr);
        }
    }
}
