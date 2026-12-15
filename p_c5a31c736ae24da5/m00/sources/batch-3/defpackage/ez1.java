package defpackage;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.DisplayMetrics;
import com.bumptech.glide.a;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.image.Image;
import expo.modules.kotlin.sharedobjects.SharedRef;
import expo.modules.notifications.service.NotificationsService;
import java.io.File;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ez1 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ kz1 y;

    public /* synthetic */ ez1(kz1 kz1Var, int i) {
        this.x = i;
        this.y = kz1Var;
    }

    public final Object invoke(Object obj) {
        Resources resources;
        DisplayMetrics displayMetrics;
        boolean z = true;
        switch (this.x) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                ((Object[]) obj).getClass();
                Activity activityD = this.y.getAppContext().d();
                if (activityD == null) {
                    z = false;
                } else {
                    a aVarA = a.a(activityD);
                    aVarA.getClass();
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        p70.s("You must call this method on a background thread");
                        return null;
                    }
                    aVarA.x.f.a().clear();
                }
                return Boolean.valueOf(z);
            case NotificationsService.ERROR_CODE /* 1 */:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                String str = (String) objArr[0];
                ReactApplicationContext reactApplicationContextF = this.y.getAppContext().b.f();
                if (reactApplicationContextF == null) {
                    return null;
                }
                try {
                    return ((File) ((n26) a.c(reactApplicationContextF).h().z(new go2(str)).h()).A(Integer.MIN_VALUE, Integer.MIN_VALUE).get()).getAbsolutePath();
                } catch (Exception unused) {
                    return null;
                }
            case 2:
                ((Object[]) obj).getClass();
                Activity activityD2 = this.y.getAppContext().d();
                if (activityD2 == null) {
                    return Boolean.FALSE;
                }
                a aVarA2 = a.a(activityD2);
                aVarA2.getClass();
                hl0.g();
                aVarA2.z.f(0L);
                aVarA2.y.k();
                c71 c71Var = aVarA2.B;
                synchronized (c71Var) {
                    c71Var.d(0);
                }
                return Boolean.TRUE;
            default:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                Image image = (Image) objArr2[0];
                ReactApplicationContext reactApplicationContextF2 = this.y.getAppContext().b.f();
                float f = (reactApplicationContextF2 == null || (resources = reactApplicationContextF2.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? 1.0f : displayMetrics.density;
                Drawable drawable = (Drawable) ((SharedRef) image).z;
                Bitmap bitmapK = ((drawable instanceof BitmapDrawable) && ((BitmapDrawable) drawable).getBitmap() == null) ? null : t73.K(drawable, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                return Float.valueOf((bitmapK != null ? bitmapK.getDensity() : 1) / (f * 160.0f));
        }
    }
}
