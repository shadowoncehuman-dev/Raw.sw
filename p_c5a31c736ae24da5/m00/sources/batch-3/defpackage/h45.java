package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h45 extends Surface {
    public static int A;
    public static boolean B;
    public final boolean x;
    public final g45 y;
    public boolean z;

    public h45(g45 g45Var, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.y = g45Var;
        this.x = z;
    }

    public static int a(Context context) {
        try {
            int i = Build.VERSION.SDK_INT;
            if (((i >= 26 || !("samsung".equals(Build.MANUFACTURER) || "XT1650".equals(Build.MODEL))) && (i >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance"))) ? ve2.p("EGL_EXT_protected_content") : false) {
                return ve2.p("EGL_KHR_surfaceless_context") ? 1 : 2;
            }
            return 0;
        } catch (qn2 e) {
            q40.l("PlaceholderSurface", "Failed to determine secure mode due to GL error: " + e.getMessage());
            return 0;
        }
    }

    public static synchronized boolean b(Context context) {
        try {
            if (!B) {
                A = a(context);
                B = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return A != 0;
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.y) {
            try {
                if (!this.z) {
                    g45 g45Var = this.y;
                    g45Var.y.getClass();
                    g45Var.y.sendEmptyMessage(2);
                    this.z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
