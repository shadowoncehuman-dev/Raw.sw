package defpackage;

import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x45 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ a55 y;

    public /* synthetic */ x45(a55 a55Var, int i) {
        this.x = i;
        this.y = a55Var;
    }

    /* JADX WARN: Type inference failed for: r4v5, types: [w45] */
    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        final a55 a55Var = this.y;
        switch (i) {
            case 0:
                if (!a55Var.c) {
                    a55Var.c = true;
                    if (Build.VERSION.SDK_INT >= 31) {
                        ?? r4 = new AudioManager.OnModeChangedListener() { // from class: w45
                            @Override // android.media.AudioManager.OnModeChangedListener
                            public final void onModeChanged(int i2) {
                                a55Var.b();
                            }
                        };
                        a55Var.f = r4;
                        AudioManager audioManager = a55Var.b;
                        if (audioManager != null) {
                            h64.o(audioManager, new vx1(2, a55Var), r4);
                        }
                        a55Var.b();
                    } else if (a55Var.d) {
                        a55Var.a.post(a55Var.g);
                    }
                    break;
                }
                break;
            case 1:
                a55.a(a55Var);
                break;
            case 2:
                a55.a(a55Var);
                a55Var.b = null;
                break;
            case 3:
                a55Var.d = false;
                a55Var.a.removeCallbacks(a55Var.g);
                break;
            case 4:
                x45 x45Var = a55Var.g;
                Handler handler = a55Var.a;
                a55Var.d = true;
                if (a55Var.c) {
                    a55Var.b();
                    if (Build.VERSION.SDK_INT < 31) {
                        handler.removeCallbacks(x45Var);
                        handler.post(x45Var);
                    }
                }
                break;
            default:
                if (a55Var.c && a55Var.d) {
                    a55Var.b();
                    a55Var.a.postDelayed(this, 250L);
                    break;
                }
                break;
        }
    }
}
