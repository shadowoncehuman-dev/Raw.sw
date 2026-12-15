package defpackage;

import android.graphics.fonts.Font;
import android.os.VibratorManager;
import android.view.View;
import android.view.ViewGroup;
import android.window.SplashScreenView;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract /* synthetic */ class y66 {
    public static /* synthetic */ Font.Builder e(Font font) {
        return new Font.Builder(font);
    }

    public static /* bridge */ /* synthetic */ VibratorManager j(Object obj) {
        return (VibratorManager) obj;
    }

    public static /* bridge */ /* synthetic */ SplashScreenView m(View view) {
        return (SplashScreenView) view;
    }

    public static /* bridge */ /* synthetic */ SplashScreenView n(ViewGroup viewGroup) {
        return (SplashScreenView) viewGroup;
    }

    public static /* bridge */ /* synthetic */ boolean t(View view) {
        return view instanceof SplashScreenView;
    }
}
