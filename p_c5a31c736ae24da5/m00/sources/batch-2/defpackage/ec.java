package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.profileinstaller.ProfileInstallerInitializer;
import com.swmansion.reanimated.css.CSSPlatformTransitionsManager;
import java.util.ArrayDeque;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ec implements Choreographer.FrameCallback {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;

    public /* synthetic */ ec(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
        this.x = 2;
        this.y = context;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case 0:
                ((Runnable) obj).run();
                return;
            case 1:
                CSSPlatformTransitionsManager.scheduleRetry$lambda$2((CSSPlatformTransitionsManager) obj, j);
                return;
            case 2:
                (Build.VERSION.SDK_INT >= 28 ? l10.j(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new ze((Context) obj, 2), new Random().nextInt(Math.max(1000, 1)) + 5000);
                return;
            case 3:
                jn5 jn5Var = (jn5) obj;
                synchronized (jn5Var.b) {
                    try {
                        jn5Var.d = false;
                        int length = jn5Var.b.length;
                        for (int i2 = 0; i2 < length; i2++) {
                            ArrayDeque arrayDeque = jn5Var.b[i2];
                            int size = arrayDeque.size();
                            for (int i3 = 0; i3 < size; i3++) {
                                Choreographer.FrameCallback frameCallback = (Choreographer.FrameCallback) arrayDeque.pollFirst();
                                if (frameCallback != null) {
                                    frameCallback.doFrame(j);
                                    jn5Var.c--;
                                } else {
                                    g12.g("ReactNative", "Tried to execute non-existent frame callback");
                                }
                            }
                        }
                        jn5Var.a();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            default:
                zp0 zp0Var = (zp0) obj;
                zp0Var.y = false;
                ((sw4) zp0Var.A).invoke();
                return;
        }
    }

    public /* synthetic */ ec(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }
}
