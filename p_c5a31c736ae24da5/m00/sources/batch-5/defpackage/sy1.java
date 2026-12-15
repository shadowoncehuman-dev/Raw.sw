package defpackage;

import com.facebook.react.modules.blob.BlobModule;
import expo.modules.fetch.NativeRequest;
import expo.modules.fetch.NativeRequestCredentials;
import expo.modules.fetch.NativeRequestInit;
import expo.modules.fetch.NativeRequestRedirect;
import expo.modules.fetch.NativeResponse;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sy1 implements Function2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ wy1 y;

    public /* synthetic */ sy1(wy1 wy1Var, int i) {
        this.x = i;
        this.y = wy1Var;
    }

    public final Object invoke(Object obj, Object obj2) throws x22 {
        t94 t94VarM;
        int i = this.x;
        wy1 wy1Var = this.y;
        switch (i) {
            case 0:
                Object obj3 = (cd5) obj2;
                ((Object[]) obj).getClass();
                obj3.getClass();
                byte[] bArr = (byte[]) obj3;
                BlobModule blobModule = (BlobModule) wy1Var.a().getNativeModule(BlobModule.class);
                if (blobModule == null) {
                    throw new x22();
                }
                blobModule.store(bArr);
                return Unit.INSTANCE;
            default:
                Object[] objArr = (Object[]) obj;
                cd5 cd5Var = (cd5) obj2;
                objArr.getClass();
                cd5Var.getClass();
                Object obj4 = objArr[0];
                Object obj5 = objArr[1];
                Object obj6 = objArr[2];
                byte[] bArr2 = (byte[]) objArr[3];
                NativeRequestInit nativeRequestInit = (NativeRequestInit) obj6;
                URL url = (URL) obj5;
                NativeRequest nativeRequest = (NativeRequest) obj4;
                yv4 yv4Var = (yv4) wy1Var.a.getValue();
                NativeResponse nativeResponse = nativeRequest.z;
                yv4Var.getClass();
                url.getClass();
                nativeRequestInit.getClass();
                xv4 xv4VarA = yv4Var.a();
                if (nativeRequestInit.getCredentials() != NativeRequestCredentials.INCLUDE) {
                    xv4VarA.j = du0.e;
                }
                if (nativeRequestInit.getRedirect() != NativeRequestRedirect.FOLLOW) {
                    xv4VarA.h = false;
                    xv4VarA.i = false;
                }
                yv4 yv4Var2 = new yv4(xv4VarA);
                nativeResponse.F = nativeRequestInit.getRedirect();
                List<Pair> headers = nativeRequestInit.getHeaders();
                headers.getClass();
                ArrayList arrayList = new ArrayList(20);
                for (Pair pair : headers) {
                    String str = (String) pair.x;
                    String str2 = (String) pair.y;
                    str.getClass();
                    str2.getClass();
                    un2.h(str);
                    un2.i(str2, str);
                    arrayList.add(str);
                    arrayList.add(m17.O0(str2).toString());
                }
                fr2 fr2Var = new fr2((String[]) arrayList.toArray(new String[0]));
                String strA = fr2Var.a("Content-Type");
                i26 i26VarD = null;
                if (strA != null) {
                    Pattern pattern = t94.d;
                    try {
                        t94VarM = ej2.m(strA);
                    } catch (IllegalArgumentException unused) {
                        t94VarM = null;
                    }
                    break;
                } else {
                    t94VarM = null;
                }
                String method = nativeRequestInit.getMethod();
                method.getClass();
                if (bArr2 != null) {
                    i26VarD = j26.d(k26.Companion, bArr2, t94VarM, 0, 6);
                } else if (zk.R(method, ml6.e)) {
                    i26VarD = j26.d(k26.Companion, new byte[0], t94VarM, 0, 6);
                }
                nc1 nc1Var = new nc1(5);
                nc1Var.A = fr2Var.c();
                nc1Var.m(nativeRequestInit.getMethod(), i26VarD);
                if (t73.d(url.getProtocol(), "file")) {
                    url = new URL(dr0.i("http://filesystem.local", url.getPath()));
                }
                nc1Var.s(url);
                sa6 sa6VarC = nc1Var.c();
                nativeRequest.A.a = sa6VarC;
                qv5 qv5Var = new qv5(yv4Var2, sa6VarC, false);
                nativeRequest.B = qv5Var;
                qv5Var.d(nativeResponse);
                if (!nativeResponse.F0(new u46[]{u46.y})) {
                    nativeResponse.G0(u46.z);
                }
                nativeRequest.z.I0(hl0.T(new u46[]{u46.A, u46.E}), new l4(cd5Var, 5, nativeRequest));
                return Unit.INSTANCE;
        }
    }
}
