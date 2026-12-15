package defpackage;

import com.facebook.react.modules.blob.BlobModule;
import expo.modules.fetch.NativeRequest;
import expo.modules.fetch.NativeResponse;
import kotlin.jvm.functions.Function1;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ty1 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ wy1 y;

    public /* synthetic */ ty1(wy1 wy1Var, int i) {
        this.x = i;
        this.y = wy1Var;
    }

    public final Object invoke(Object obj) throws x22 {
        int i = this.x;
        wy1 wy1Var = this.y;
        switch (i) {
            case 0:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                byte[] bArr = (byte[]) objArr[0];
                BlobModule blobModule = (BlobModule) wy1Var.a().getNativeModule(BlobModule.class);
                if (blobModule != null) {
                    return blobModule.store(bArr);
                }
                throw new x22();
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                ((Object[]) obj).getClass();
                return new NativeResponse(wy1Var.getAppContext(), (nv0) wy1Var.d.getValue());
            default:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                return new NativeRequest(wy1Var.getAppContext(), (NativeResponse) objArr2[0]);
        }
    }
}
