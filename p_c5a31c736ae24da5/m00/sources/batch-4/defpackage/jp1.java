package defpackage;

import android.app.Activity;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.Window;
import com.facebook.react.views.view.WindowUtilKt;
import com.testranker.android.R;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jp1 implements dn5 {
    public final /* synthetic */ int a;

    public /* synthetic */ jp1(int i) {
        this.a = i;
    }

    public final void onCreate(Activity activity, Bundle bundle) {
        Object z46Var;
        qx4 j48Var;
        switch (this.a) {
            case 0:
                if (activity != null) {
                    try {
                        int i = WindowUtilKt.a;
                        Method declaredMethod = WindowUtilKt.class.getDeclaredMethod("updateEdgeToEdgeFeatureFlag", Activity.class);
                        declaredMethod.setAccessible(true);
                        z46Var = declaredMethod.invoke(null, activity);
                        break;
                    } catch (Throwable th) {
                        z46Var = new z46(th);
                    }
                    Throwable thA = a56.a(z46Var);
                    if (thA != null) {
                        Log.e("EdgeToEdgePackage", "Failed to invoke 'updateEdgeToEdgeFeatureFlag' on com.facebook.react.views.view.WindowUtilKt", thA);
                        return;
                    }
                    return;
                }
                return;
            default:
                activity.getClass();
                Resources.Theme theme = activity.getTheme();
                theme.getClass();
                TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(new int[]{R.attr.expoStatusBarHidden});
                typedArrayObtainStyledAttributes.getClass();
                try {
                    boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
                    typedArrayObtainStyledAttributes.recycle();
                    if (z) {
                        Window window = activity.getWindow();
                        d66 d66Var = new d66(window.getDecorView());
                        int i2 = Build.VERSION.SDK_INT;
                        if (i2 >= 35) {
                            j48Var = new l48(window, d66Var);
                        } else if (i2 >= 30) {
                            j48Var = new k48(window, d66Var);
                        } else {
                            j48Var = i2 >= 26 ? new j48(window, d66Var) : new i48(window, d66Var);
                        }
                        j48Var.F(1);
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    typedArrayObtainStyledAttributes.recycle();
                    throw th2;
                }
        }
    }
}
