package defpackage;

import android.os.Bundle;
import expo.modules.kotlin.exception.CodedException;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class no7 extends i47 implements dk2 {
    public final /* synthetic */ int x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ no7(int i, rt0 rt0Var, int i2) {
        super(i, rt0Var);
        this.x = i2;
    }

    public final Object g(Object obj, Object obj2, Object obj3) {
        int i = 3;
        rt0 rt0Var = (rt0) obj3;
        switch (this.x) {
            case 0:
                return new no7(i, rt0Var, 0).invokeSuspend(Unit.INSTANCE);
            default:
                return new no7(i, rt0Var, 1).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Object invokeSuspend(Object obj) throws CodedException {
        int i = this.x;
        ov0 ov0Var = ov0.x;
        switch (i) {
            case 0:
                int i2 = this.y;
                if (i2 != 0) {
                    if (i2 == 1) {
                        tn2.C(obj);
                    } else {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                tn2.C(obj);
                fy2 fy2VarK = eo7.k();
                this.y = 1;
                obj = fy2VarK.v(this);
                if (obj == ov0Var) {
                    return ov0Var;
                }
                xx2 xx2Var = (xx2) obj;
                if (xx2Var instanceof tx2) {
                    Exception exc = ((tx2) xx2Var).a;
                    throw new CodedException("ERR_UPDATES_CHECK", "Failed to check for update: ".concat(qs5.A(exc)), exc);
                }
                if (xx2Var instanceof ux2) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("isRollBackToEmbedded", false);
                    bundle.putBoolean("isAvailable", false);
                    bundle.putString("reason", ((ux2) xx2Var).a.x);
                    return bundle;
                }
                if (xx2Var instanceof vx2) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putBoolean("isRollBackToEmbedded", true);
                    bundle2.putBoolean("isAvailable", false);
                    return bundle2;
                }
                if (!(xx2Var instanceof wx2)) {
                    c82.b();
                    return null;
                }
                Bundle bundle3 = new Bundle();
                bundle3.putBoolean("isRollBackToEmbedded", false);
                bundle3.putBoolean("isAvailable", true);
                bundle3.putString("manifestString", ((wx2) xx2Var).a.a().toString());
                return bundle3;
            default:
                int i3 = this.y;
                if (i3 != 0) {
                    if (i3 == 1) {
                        tn2.C(obj);
                    } else {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                tn2.C(obj);
                fy2 fy2VarK2 = eo7.k();
                this.y = 1;
                obj = fy2VarK2.k(this);
                if (obj == ov0Var) {
                    return ov0Var;
                }
                dy2 dy2Var = (dy2) obj;
                if (dy2Var instanceof yx2) {
                    Exception exc2 = ((yx2) dy2Var).a;
                    throw new CodedException("ERR_UPDATES_FETCH", "Failed to download new update: ".concat(qs5.A(exc2)), exc2);
                }
                if (dy2Var instanceof zx2) {
                    Bundle bundle4 = new Bundle();
                    bundle4.putBoolean("isRollBackToEmbedded", false);
                    bundle4.putBoolean("isNew", false);
                    return bundle4;
                }
                if (dy2Var instanceof ay2) {
                    Bundle bundle5 = new Bundle();
                    bundle5.putBoolean("isRollBackToEmbedded", true);
                    bundle5.putBoolean("isNew", false);
                    return bundle5;
                }
                if (!(dy2Var instanceof cy2)) {
                    c82.b();
                    return null;
                }
                Bundle bundle6 = new Bundle();
                bundle6.putBoolean("isRollBackToEmbedded", false);
                bundle6.putBoolean("isNew", true);
                bundle6.putString("manifestString", ((cy2) dy2Var).a.e.toString());
                return bundle6;
        }
    }
}
