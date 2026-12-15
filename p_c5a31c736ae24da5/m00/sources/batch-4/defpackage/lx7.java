package defpackage;

import android.content.Context;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lx7 extends rx7 {
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lx7(ls5 ls5Var, String str, Method method, int i) {
        super(ls5Var, str, method);
        this.e = i;
    }

    @Override // defpackage.rx7
    public final Object a(Object obj, Context context) {
        switch (this.e) {
            case 0:
                return (ReadableArray) obj;
            case 1:
                if (obj != null) {
                    return ((Boolean) obj).booleanValue() ? Boolean.TRUE : Boolean.FALSE;
                }
                return null;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                if (obj != null) {
                    return ColorPropConverter.getColor(obj, context);
                }
                return null;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                if (obj != null) {
                    return Float.valueOf(obj instanceof Double ? (float) ((Number) obj).doubleValue() : ((Float) obj).floatValue());
                }
                return null;
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                if (obj != null) {
                    return Integer.valueOf(obj instanceof Double ? (int) ((Number) obj).doubleValue() : ((Integer) obj).intValue());
                }
                return null;
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                return obj instanceof Dynamic ? (Dynamic) obj : new DynamicFromObject(obj);
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                return (ReadableMap) obj;
            default:
                return (String) obj;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lx7(ms5 ms5Var, String str, Method method, int i, int i2) {
        super(ms5Var, str, method, i);
        this.e = i2;
    }
}
