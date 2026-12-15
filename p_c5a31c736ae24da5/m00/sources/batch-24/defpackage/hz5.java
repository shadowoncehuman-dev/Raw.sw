package defpackage;

import android.os.Build;
import io.github.expo.kolibri.binary.BinaryTag;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class hz5 extends kl4 {
    public final /* synthetic */ int K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hz5(int i) {
        super(4);
        this.K = i;
    }

    public String c(Method method, int i) {
        switch (this.K) {
            case 1:
                Parameter parameter = gu5.A(method)[i];
                if (!gu5.z(parameter)) {
                    return super.c(method, i);
                }
                return "parameter '" + gu5.g(parameter) + '\'';
            default:
                return super.c(method, i);
        }
    }

    public final Object h(Method method, Class cls, Object obj, Object[] objArr) {
        switch (this.K) {
            case BinaryTag.BOOLEAN /* 0 */:
                if (Build.VERSION.SDK_INT >= 26) {
                    return qj8.o(method, cls, obj, objArr);
                }
                c82.r("Calling default methods on API 24 and 25 is not supported");
                return null;
            default:
                return qj8.o(method, cls, obj, objArr);
        }
    }

    public final boolean i(Method method) {
        switch (this.K) {
            case BinaryTag.BOOLEAN /* 0 */:
                break;
        }
        return method.isDefault();
    }
}
