package defpackage;

import expo.modules.updates.UpdatesModule;
import java.io.File;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lo7 extends i47 implements dk2 {
    public final /* synthetic */ UpdatesModule A;
    public final /* synthetic */ int x;
    public int y;
    public /* synthetic */ Object[] z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lo7(rt0 rt0Var, UpdatesModule updatesModule, int i) {
        super(3, rt0Var);
        this.x = i;
        this.A = updatesModule;
    }

    public final Object g(Object obj, Object obj2, Object obj3) {
        int i = this.x;
        UpdatesModule updatesModule = this.A;
        Object[] objArr = (Object[]) obj2;
        rt0 rt0Var = (rt0) obj3;
        switch (i) {
            case 0:
                lo7 lo7Var = new lo7(rt0Var, updatesModule, 0);
                lo7Var.z = objArr;
                return lo7Var.invokeSuspend(Unit.INSTANCE);
            default:
                lo7 lo7Var2 = new lo7(rt0Var, updatesModule, 1);
                lo7Var2.z = objArr;
                return lo7Var2.invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.x;
        UpdatesModule updatesModule = this.A;
        ov0 ov0Var = ov0.x;
        switch (i) {
            case 0:
                Object[] objArr = this.z;
                int i2 = this.y;
                if (i2 != 0) {
                    if (i2 == 1) {
                        tn2.C(obj);
                        return obj;
                    }
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tn2.C(obj);
                long jLongValue = ((Number) objArr[0]).longValue();
                File filesDir = updatesModule.a().getFilesDir();
                filesDir.getClass();
                this.z = null;
                this.y = 1;
                ra1 ra1Var = xj1.a;
                Object objF = qj8.F(m91.x, new tu0(filesDir, jLongValue, null, 2), this);
                return objF == ov0Var ? ov0Var : objF;
            default:
                Object[] objArr2 = this.z;
                int i3 = this.y;
                if (i3 == 0) {
                    tn2.C(obj);
                    Object obj2 = objArr2[0];
                    String str = (String) objArr2[1];
                    String str2 = (String) obj2;
                    File filesDir2 = updatesModule.a().getFilesDir();
                    filesDir2.getClass();
                    lx3 lx3Var = new lx3(hl0.T(new k93[]{new k93("dev.expo.updates"), new k93(filesDir2)}));
                    String strL = pa3.l("Called setExtraParamAsync with key = ", str2, ", value = ", str);
                    ho7 ho7Var = ho7.y;
                    ix3 ix3Var = ix3.Debug;
                    lx3Var.b(ix3Var, ax5.e(strL, ho7Var, ix3Var, null, null, null), null);
                    fy2 fy2VarK = eo7.k();
                    this.z = null;
                    this.y = 1;
                    if (fy2VarK.o(str2, str, this) == ov0Var) {
                        return ov0Var;
                    }
                } else {
                    if (i3 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                return Unit.INSTANCE;
        }
    }
}
