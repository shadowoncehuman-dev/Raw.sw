package expo.modules.fetch;

import defpackage.qs5;
import expo.modules.kotlin.sharedobjects.SharedObject;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lexpo/modules/fetch/NativeRequest;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "expo_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NativeRequest extends SharedObject {
    public final u26 A;
    public qv5 B;
    public final NativeResponse z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeRequest(mh mhVar, NativeResponse nativeResponse) {
        super(mhVar.b);
        mhVar.getClass();
        nativeResponse.getClass();
        this.z = nativeResponse;
        u26 u26Var = new u26();
        u26Var.a = null;
        this.A = u26Var;
    }

    public final void D0() {
        qv5 qv5Var = this.B;
        if (qv5Var == null) {
            return;
        }
        qv5Var.cancel();
        NativeResponse nativeResponse = this.z;
        nativeResponse.getClass();
        a32 a32Var = new a32("Fetch request has been canceled", null);
        nativeResponse.E = a32Var;
        if (nativeResponse.E0() == u46.C) {
            nativeResponse.m0("didFailWithError", qs5.A(a32Var));
        }
        nativeResponse.G0(u46.E);
    }
}
