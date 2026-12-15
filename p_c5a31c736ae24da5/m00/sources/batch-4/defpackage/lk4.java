package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lk4 extends i47 implements Function1 {
    public final /* synthetic */ xj4 A;
    public final /* synthetic */ byte[] B;
    public final /* synthetic */ int x;
    public int y;
    public final /* synthetic */ pk4 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lk4(int i, rt0 rt0Var, xj4 xj4Var, pk4 pk4Var, byte[] bArr) {
        super(1, rt0Var);
        this.x = i;
        this.z = pk4Var;
        this.A = xj4Var;
        this.B = bArr;
    }

    public final rt0 create(rt0 rt0Var) {
        switch (this.x) {
            case 0:
                return new lk4(0, rt0Var, this.A, this.z, this.B);
            default:
                return new lk4(1, rt0Var, this.A, this.z, this.B);
        }
    }

    public final Object invoke(Object obj) {
        rt0 rt0Var = (rt0) obj;
        switch (this.x) {
            case 0:
                break;
        }
        return ((lk4) create(rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.x;
        byte[] bArr = this.B;
        xj4 xj4Var = this.A;
        pk4 pk4Var = this.z;
        ov0 ov0Var = ov0.x;
        switch (i) {
            case 0:
                int i2 = this.y;
                if (i2 == 0) {
                    tn2.C(obj);
                    xj4Var.getClass();
                    bArr.getClass();
                    this.y = 1;
                    if (pk4Var.applyChangesetAsync(xj4Var, bArr, this) == ov0Var) {
                        return ov0Var;
                    }
                } else {
                    if (i2 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                return Unit.INSTANCE;
            default:
                int i3 = this.y;
                if (i3 != 0) {
                    if (i3 == 1) {
                        tn2.C(obj);
                        return obj;
                    }
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tn2.C(obj);
                xj4Var.getClass();
                bArr.getClass();
                this.y = 1;
                Object objInvertChangesetAsync = pk4Var.invertChangesetAsync(xj4Var, bArr, this);
                return objInvertChangesetAsync == ov0Var ? ov0Var : objInvertChangesetAsync;
        }
    }
}
