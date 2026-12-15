package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.view.Display;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import expo.modules.image.ExpoImageViewWrapper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dr6 {
    public static Integer d;
    public final WeakReference a;
    public final ArrayList b = new ArrayList();
    public ju0 c;

    public dr6(WeakReference weakReference) {
        this.a = weakReference;
    }

    public final void a() {
        ExpoImageViewWrapper expoImageViewWrapper = (ExpoImageViewWrapper) this.a.get();
        ViewTreeObserver viewTreeObserver = expoImageViewWrapper != null ? expoImageViewWrapper.getViewTreeObserver() : null;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(this.c);
        }
        this.c = null;
        this.b.clear();
    }

    public final int b(int i, int i2, int i3) {
        ExpoImageViewWrapper expoImageViewWrapper = (ExpoImageViewWrapper) this.a.get();
        if (expoImageViewWrapper == null) {
            return Integer.MIN_VALUE;
        }
        int i4 = i2 - i3;
        if (i4 > 0) {
            return i4;
        }
        int i5 = i - i3;
        if (i5 > 0) {
            return i5;
        }
        if (expoImageViewWrapper.isLayoutRequested() || i2 != -2) {
            return 0;
        }
        Context context = expoImageViewWrapper.getContext();
        context.getClass();
        if (d == null) {
            Object systemService = context.getSystemService("window");
            systemService.getClass();
            Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getSize(point);
            d = Integer.valueOf(Math.max(point.x, point.y));
        }
        Integer num = d;
        num.getClass();
        return num.intValue();
    }

    public final int c() {
        ExpoImageViewWrapper expoImageViewWrapper = (ExpoImageViewWrapper) this.a.get();
        if (expoImageViewWrapper == null) {
            return Integer.MIN_VALUE;
        }
        int paddingBottom = expoImageViewWrapper.getPaddingBottom() + expoImageViewWrapper.getPaddingTop();
        ViewGroup.LayoutParams layoutParams = expoImageViewWrapper.getLayoutParams();
        return b(expoImageViewWrapper.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingBottom);
    }

    public final int d() {
        ExpoImageViewWrapper expoImageViewWrapper = (ExpoImageViewWrapper) this.a.get();
        if (expoImageViewWrapper == null) {
            return Integer.MIN_VALUE;
        }
        int paddingRight = expoImageViewWrapper.getPaddingRight() + expoImageViewWrapper.getPaddingLeft();
        ViewGroup.LayoutParams layoutParams = expoImageViewWrapper.getLayoutParams();
        return b(expoImageViewWrapper.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
    }
}
