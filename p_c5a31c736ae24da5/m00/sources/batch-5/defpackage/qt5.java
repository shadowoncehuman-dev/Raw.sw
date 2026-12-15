package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.NativeMap;
import com.facebook.react.fabric.SurfaceHandlerBinding;
import com.facebook.react.runtime.ReactHostImpl;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qt5 implements pt5 {
    public final SurfaceHandlerBinding a;
    public Context b;
    public final AtomicReference c;
    public final AtomicReference d;

    public qt5(Context context, String str, Bundle bundle) {
        context.getClass();
        str.getClass();
        SurfaceHandlerBinding surfaceHandlerBinding = new SurfaceHandlerBinding(str);
        this.a = surfaceHandlerBinding;
        this.b = context;
        NativeMap nativeMap = null;
        this.c = new AtomicReference(null);
        this.d = new AtomicReference(null);
        if (bundle != null) {
            Object objFromBundle = Arguments.fromBundle(bundle);
            objFromBundle.getClass();
            nativeMap = (NativeMap) objFromBundle;
        }
        surfaceHandlerBinding.setProps(nativeMap);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        surfaceHandlerBinding.setLayoutConstraints(View.MeasureSpec.makeMeasureSpec(displayMetrics.widthPixels, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(displayMetrics.heightPixels, Integer.MIN_VALUE), 0, 0, context.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).getBoolean("RCTI18nUtil_makeRTLFlipLeftAndRightStyles", true), qs5.x(context), displayMetrics.density, ak4.c.enableFontScaleChangesUpdatingLayout() ? context.getResources().getConfiguration().fontScale : 1.0f);
    }

    public final ReactHostImpl a() {
        return (ReactHostImpl) this.d.get();
    }

    public final synchronized void b(int i, int i2, int i3, int i4) {
        SurfaceHandlerBinding surfaceHandlerBinding = this.a;
        Context context = this.b;
        context.getClass();
        surfaceHandlerBinding.setLayoutConstraints(i, i2, i3, i4, context.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).getBoolean("RCTI18nUtil_makeRTLFlipLeftAndRightStyles", true), qs5.x(this.b), this.b.getResources().getDisplayMetrics().density, ak4.c.enableFontScaleChangesUpdatingLayout() ? this.b.getResources().getConfiguration().fontScale : 1.0f);
    }
}
