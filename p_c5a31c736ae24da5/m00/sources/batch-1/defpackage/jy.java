package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.facebook.imagepipeline.nativecode.Bitmaps;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class jy implements g95 {
    public static final Bitmap.Config a = Bitmap.Config.ARGB_8888;
    public static Method b;

    @Override // defpackage.g95
    public s71 a(Bitmap bitmap, k45 k45Var) {
        Bitmap.Config config = bitmap.getConfig();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (config == null) {
            config = a;
        }
        s71 s71VarA = k45Var.a(width, height, config);
        try {
            d((Bitmap) s71VarA.J(), bitmap);
            return s71VarA.e();
        } finally {
            s71VarA.close();
        }
    }

    @Override // defpackage.g95
    public ja0 b() {
        return null;
    }

    public final void d(Bitmap bitmap, Bitmap bitmap2) {
        if (bitmap.getConfig() == bitmap2.getConfig()) {
            try {
                if (b == null) {
                    int i = Bitmaps.a;
                    b = Bitmaps.class.getDeclaredMethod("copyBitmap", Bitmap.class, Bitmap.class);
                }
                b.invoke(null, bitmap, bitmap2);
            } catch (ClassNotFoundException e) {
                a66.h("Wrong Native code setup, reflection failed.", e);
                return;
            } catch (IllegalAccessException e2) {
                a66.h("Wrong Native code setup, reflection failed.", e2);
                return;
            } catch (NoSuchMethodException e3) {
                a66.h("Wrong Native code setup, reflection failed.", e3);
                return;
            } catch (InvocationTargetException e4) {
                a66.h("Wrong Native code setup, reflection failed.", e4);
                return;
            }
        } else {
            new Canvas(bitmap).drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
        }
        c(bitmap);
    }

    @Override // defpackage.g95
    public final String getName() {
        return "Unknown postprocessor";
    }

    public void c(Bitmap bitmap) {
    }
}
