package defpackage;

import expo.modules.application.ApplicationModule;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qj extends i47 implements Function1 {
    public final /* synthetic */ int x;
    public int y;
    public final /* synthetic */ ApplicationModule z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qj(ApplicationModule applicationModule, rt0 rt0Var, int i) {
        super(1, rt0Var);
        this.x = i;
        this.z = applicationModule;
    }

    public final rt0 create(rt0 rt0Var) {
        int i = this.x;
        ApplicationModule applicationModule = this.z;
        switch (i) {
            case 0:
                return new qj(applicationModule, rt0Var, 0);
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                return new qj(applicationModule, rt0Var, 1);
            default:
                return new qj(applicationModule, rt0Var, 2);
        }
    }

    public final Object invoke(Object obj) {
        rt0 rt0Var = (rt0) obj;
        switch (this.x) {
            case 0:
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                break;
        }
        return ((qj) create(rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.x;
        ApplicationModule applicationModule = this.z;
        ov0 ov0Var = ov0.x;
        switch (i) {
            case 0:
                int i2 = this.y;
                if (i2 == 0) {
                    tn2.C(obj);
                    this.y = 1;
                    Object installReferrerAsync = applicationModule.getInstallReferrerAsync(this);
                    return installReferrerAsync == ov0Var ? ov0Var : installReferrerAsync;
                }
                if (i2 == 1) {
                    tn2.C(obj);
                    return obj;
                }
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                int i3 = this.y;
                if (i3 == 0) {
                    tn2.C(obj);
                    this.y = 1;
                    Object installationTimeAsync = applicationModule.getInstallationTimeAsync(this);
                    return installationTimeAsync == ov0Var ? ov0Var : installationTimeAsync;
                }
                if (i3 == 1) {
                    tn2.C(obj);
                    return obj;
                }
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                int i4 = this.y;
                if (i4 == 0) {
                    tn2.C(obj);
                    this.y = 1;
                    Object lastUpdateTimeAsync = applicationModule.getLastUpdateTimeAsync(this);
                    return lastUpdateTimeAsync == ov0Var ? ov0Var : lastUpdateTimeAsync;
                }
                if (i4 == 1) {
                    tn2.C(obj);
                    return obj;
                }
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
