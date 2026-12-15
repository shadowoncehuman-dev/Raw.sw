package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.react.bridge.DynamicFromMap;
import com.facebook.react.bridge.ReadableMap;
import com.swmansion.reanimated.pseudoSelectors.TouchHoverCoordinator;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class im0 implements Function2 {
    public final /* synthetic */ int x;

    public /* synthetic */ im0(int i) {
        this.x = i;
    }

    public final Object invoke(Object obj, Object obj2) throws IOException {
        jm0 jm0Var;
        switch (this.x) {
            case 0:
                String str = (String) obj;
                dv0 dv0Var = (dv0) obj2;
                str.getClass();
                dv0Var.getClass();
                if (str.length() == 0) {
                    return dv0Var.toString();
                }
                return str + ", " + dv0Var;
            case 1:
                fv0 fv0Var = (fv0) obj;
                dv0 dv0Var2 = (dv0) obj2;
                fv0Var.getClass();
                dv0Var2.getClass();
                fv0 fv0VarMinusKey = fv0Var.minusKey(dv0Var2.getKey());
                ar1 ar1Var = ar1.x;
                if (fv0VarMinusKey == ar1Var) {
                    return dv0Var2;
                }
                uo4 uo4Var = uo4.A;
                hv0 hv0Var = (hv0) fv0VarMinusKey.get(uo4Var);
                if (hv0Var == null) {
                    jm0Var = new jm0(dv0Var2, fv0VarMinusKey);
                } else {
                    fv0 fv0VarMinusKey2 = fv0VarMinusKey.minusKey(uo4Var);
                    if (fv0VarMinusKey2 == ar1Var) {
                        return new jm0(hv0Var, dv0Var2);
                    }
                    jm0Var = new jm0(hv0Var, new jm0(dv0Var2, fv0VarMinusKey2));
                }
                return jm0Var;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                return ((fv0) obj).plus((dv0) obj2);
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                return ((fv0) obj).plus((dv0) obj2);
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                ol7 ol7Var = (ol7) obj;
                ol7 ol7Var2 = (ol7) obj2;
                ol7Var.getClass();
                ol7Var2.getClass();
                Path path = ((ma3) ol7Var).toPath();
                path.getClass();
                Path path2 = ((ma3) ol7Var2).toPath();
                path2.getClass();
                Files.copy(path, path2, b02.m());
                return Unit.INSTANCE;
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                return DynamicFromMap.b((ReadableMap) obj, (String) obj2);
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                return Integer.valueOf(DynamicFromMap.g((ReadableMap) obj, (String) obj2));
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                return Boolean.valueOf(DynamicFromMap.c((ReadableMap) obj, (String) obj2));
            case 9:
                return DynamicFromMap.f((ReadableMap) obj, (String) obj2);
            case 10:
                return DynamicFromMap.d((ReadableMap) obj, (String) obj2);
            case 11:
                return DynamicFromMap.e((ReadableMap) obj, (String) obj2);
            case 12:
                return Boolean.valueOf(DynamicFromMap.a((ReadableMap) obj, (String) obj2));
            case 13:
                return Double.valueOf(DynamicFromMap.h((ReadableMap) obj, (String) obj2));
            case 14:
                return Integer.valueOf(Long.signum(((db3) obj).b - ((db3) obj2).b));
            case 15:
                View view = (View) obj;
                h48 h48Var = (h48) obj2;
                view.getClass();
                h48Var.getClass();
                n53 n53VarH = h48Var.a.h(647);
                n53VarH.getClass();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.getClass();
                ((FrameLayout.LayoutParams) layoutParams).setMargins(n53VarH.a, n53VarH.b, n53VarH.c, n53VarH.d);
                return h48.b;
            case 16:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 17:
                dv0 dv0Var3 = (dv0) obj2;
                if (!(dv0Var3 instanceof da7)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int iIntValue = num != null ? num.intValue() : 1;
                return iIntValue == 0 ? dv0Var3 : Integer.valueOf(iIntValue + 1);
            case 18:
                da7 da7Var = (da7) obj;
                dv0 dv0Var4 = (dv0) obj2;
                if (da7Var != null) {
                    return da7Var;
                }
                if (dv0Var4 instanceof da7) {
                    return (da7) dv0Var4;
                }
                return null;
            case 19:
                ha7 ha7Var = (ha7) obj;
                dv0 dv0Var5 = (dv0) obj2;
                if (dv0Var5 instanceof da7) {
                    da7 da7Var2 = (da7) dv0Var5;
                    fv0 fv0Var2 = ha7Var.a;
                    ThreadLocal threadLocal = da7Var2.y;
                    Object obj3 = threadLocal.get();
                    threadLocal.set(da7Var2.x);
                    Object[] objArr = ha7Var.b;
                    int i = ha7Var.d;
                    objArr[i] = obj3;
                    da7[] da7VarArr = ha7Var.c;
                    ha7Var.d = i + 1;
                    da7VarArr[i] = da7Var2;
                }
                return ha7Var;
            default:
                return TouchHoverCoordinator.a((ViewGroup) obj, (MotionEvent) obj2);
        }
    }
}
