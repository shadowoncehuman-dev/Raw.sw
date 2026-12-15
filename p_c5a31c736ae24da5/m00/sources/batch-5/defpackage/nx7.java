package defpackage;

import android.content.Context;
import com.facebook.react.bridge.ColorPropConverter;
import java.lang.reflect.Method;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nx7 extends rx7 {
    public final /* synthetic */ int e;
    public final int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nx7(ls5 ls5Var, Method method, int i, int i2) {
        super(ls5Var, "mixed", method);
        this.e = i2;
        switch (i2) {
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                super(ls5Var, "number", method);
                this.f = i;
                break;
            default:
                this.f = i;
                break;
        }
    }

    public final Object a(Object obj, Context context) {
        int i = this.e;
        int iDoubleValue = this.f;
        switch (i) {
            case 0:
                return obj == null ? Integer.valueOf(iDoubleValue) : ColorPropConverter.getColor(obj, context);
            default:
                if (obj != null) {
                    iDoubleValue = (int) ((Double) obj).doubleValue();
                }
                return Integer.valueOf(iDoubleValue);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nx7(ms5 ms5Var, Method method, int i, int i2, int i3) {
        super(ms5Var, "mixed", method, i);
        this.e = i3;
        switch (i3) {
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                super(ms5Var, "number", method, i);
                this.f = i2;
                break;
            default:
                this.f = i2;
                break;
        }
    }
}
