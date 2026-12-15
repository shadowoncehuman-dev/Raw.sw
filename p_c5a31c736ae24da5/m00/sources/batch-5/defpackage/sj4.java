package defpackage;

import expo.modules.sqlite.SQLiteErrorException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sj4 extends i47 implements Function2 {
    public final /* synthetic */ String A;
    public final /* synthetic */ int x;
    public final /* synthetic */ pk4 y;
    public final /* synthetic */ xj4 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sj4(rt0 rt0Var, pk4 pk4Var, xj4 xj4Var, String str, int i) {
        super(2, rt0Var);
        this.x = i;
        this.y = pk4Var;
        this.z = xj4Var;
        this.A = str;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        switch (this.x) {
            case 0:
                return new sj4(rt0Var, this.y, this.z, this.A, 0);
            default:
                return new sj4(rt0Var, this.y, this.z, this.A, 1);
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        nv0 nv0Var = (nv0) obj;
        rt0 rt0Var = (rt0) obj2;
        switch (this.x) {
            case 0:
                break;
        }
        return ((sj4) create(nv0Var, rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) throws SQLiteErrorException {
        int i = this.x;
        String str = this.A;
        xj4 xj4Var = this.z;
        pk4 pk4Var = this.y;
        switch (i) {
            case 0:
                tn2.C(obj);
                pk4Var.create(xj4Var.getConnection(), str);
                break;
            default:
                tn2.C(obj);
                pk4.access$attach(pk4Var, xj4Var.getConnection(), str);
                break;
        }
        return Unit.INSTANCE;
    }
}
