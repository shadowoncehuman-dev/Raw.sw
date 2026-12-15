package defpackage;

import expo.modules.fetch.NativeResponse;
import expo.modules.kotlin.jni.NativeArrayBuffer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ry1 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ NativeResponse y;
    public final /* synthetic */ cd5 z;

    public /* synthetic */ ry1(NativeResponse nativeResponse, cd5 cd5Var, int i) {
        this.x = i;
        this.y = nativeResponse;
        this.z = cd5Var;
    }

    public final Object invoke(Object obj) {
        int i = this.x;
        cd5 cd5Var = this.z;
        NativeResponse nativeResponse = this.y;
        switch (i) {
            case 0:
                ((u46) obj).getClass();
                cd5Var.resolve(new NativeArrayBuffer(nativeResponse.A.b(true)));
                break;
            default:
                ((u46) obj).getClass();
                byte[] bArrArray = nativeResponse.A.b(false).array();
                bArrArray.getClass();
                cd5Var.resolve(new String(bArrArray, qf0.a));
                break;
        }
        return Unit.INSTANCE;
    }
}
