package defpackage;

import expo.modules.updates.UpdatesModule;
import java.io.File;
import java.util.Date;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mo7 extends i47 implements dk2 {
    public final /* synthetic */ int x;
    public int y;
    public final /* synthetic */ UpdatesModule z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mo7(rt0 rt0Var, UpdatesModule updatesModule, int i) {
        super(3, rt0Var);
        this.x = i;
        this.z = updatesModule;
    }

    public final Object g(Object obj, Object obj2, Object obj3) {
        int i = this.x;
        UpdatesModule updatesModule = this.z;
        rt0 rt0Var = (rt0) obj3;
        switch (i) {
            case 0:
                return new mo7(rt0Var, updatesModule, 0).invokeSuspend(Unit.INSTANCE);
            default:
                return new mo7(rt0Var, updatesModule, 1).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.x;
        UpdatesModule updatesModule = this.z;
        ov0 ov0Var = ov0.x;
        switch (i) {
            case 0:
                int i2 = this.y;
                if (i2 == 0) {
                    tn2.C(obj);
                    File filesDir = updatesModule.a().getFilesDir();
                    filesDir.getClass();
                    st6 st6Var = st6.I;
                    this.y = 1;
                    new g36(filesDir).g(new Date(), st6Var);
                    if (Unit.INSTANCE == ov0Var) {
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
                File filesDir2 = updatesModule.a().getFilesDir();
                filesDir2.getClass();
                lx3 lx3Var = new lx3(hl0.T(new k93[]{new k93("dev.expo.updates"), new k93(filesDir2)}));
                ho7 ho7Var = ho7.y;
                ix3 ix3Var = ix3.Debug;
                lx3Var.b(ix3Var, ax5.e("Called getExtraParamsAsync", ho7Var, ix3Var, null, null, null), null);
                fy2 fy2VarK = eo7.k();
                this.y = 1;
                Object objQ = fy2VarK.q(this);
                return objQ == ov0Var ? ov0Var : objQ;
        }
    }
}
