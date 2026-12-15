package defpackage;

import expo.modules.kotlin.exception.CodedException;
import expo.modules.securestore.SecureStoreOptions;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rh6 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ wh6 y;

    public /* synthetic */ rh6(wh6 wh6Var, int i) {
        this.x = i;
        this.y = wh6Var;
    }

    public final Object invoke(Object obj) throws Throwable {
        int i = this.x;
        wh6 wh6Var = this.y;
        boolean z = false;
        switch (i) {
            case 0:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                Object obj2 = objArr[0];
                SecureStoreOptions secureStoreOptions = (SecureStoreOptions) objArr[1];
                String str = (String) obj2;
                try {
                    wh6Var.c(str, secureStoreOptions);
                    return Unit.INSTANCE;
                } catch (CodedException e) {
                    throw e;
                } catch (Exception e2) {
                    throw new od1(e2.getMessage(), str, secureStoreOptions.getKeychainService(), e2);
                }
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                Object obj3 = objArr2[0];
                Object obj4 = objArr2[1];
                SecureStoreOptions secureStoreOptions2 = (SecureStoreOptions) objArr2[2];
                String str2 = (String) obj4;
                String str3 = (String) obj3;
                if (str2 == null) {
                    throw new rq4();
                }
                qj8.y(ar1.x, new t62(this.y, str2, str3, secureStoreOptions2, (rt0) null));
                return Unit.INSTANCE;
            case 2:
                Object[] objArr3 = (Object[]) obj;
                objArr3.getClass();
                Object obj5 = objArr3[0];
                return (String) qj8.y(ar1.x, new xl(this.y, (String) obj5, (SecureStoreOptions) objArr3[1], null, 16));
            default:
                ((Object[]) obj).getClass();
                try {
                    wq6 wq6Var = wh6Var.d;
                    if (wq6Var == null) {
                        t73.J("authenticationHelper");
                        throw null;
                    }
                    wq6Var.a();
                    z = true;
                    return Boolean.valueOf(z);
                } catch (rs unused) {
                }
                break;
        }
    }
}
