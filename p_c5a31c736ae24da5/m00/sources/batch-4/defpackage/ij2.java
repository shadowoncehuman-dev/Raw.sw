package defpackage;

import android.provider.Settings;
import android.view.OrientationEventListener;
import expo.modules.video.FullscreenPlayerActivity;
import expo.modules.video.records.FullscreenOptions;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ij2 extends OrientationEventListener {
    public final /* synthetic */ jj2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ij2(jj2 jj2Var, FullscreenPlayerActivity fullscreenPlayerActivity) {
        super(fullscreenPlayerActivity, 3);
        this.a = jj2Var;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0017 */
    /* JADX WARN: Code duplicated, block: B:15:0x0021 */
    @Override // android.view.OrientationEventListener
    public final void onOrientationChanged(int i) {
        char c;
        jj2 jj2Var = this.a;
        boolean z = jj2Var.c;
        boolean z2 = jj2Var.b;
        boolean z3 = false;
        if ((i >= 0 && i <= 10) || (i >= 350 && i < 360)) {
            c = 1;
        } else if (i >= 80 && i <= 100) {
            c = 2;
        } else if (i >= 170 && i <= 190) {
            c = 1;
        } else if (i < 260 || i > 280) {
            c = 0;
        } else {
            c = 2;
        }
        if (((FullscreenOptions) jj2Var.e).getAutoExitOnRotate()) {
            boolean z4 = c == 1 && z2 && jj2Var.a;
            if ((c == 2 && z && jj2Var.a) || z4) {
                try {
                    if (Settings.System.getInt(((FullscreenPlayerActivity) jj2Var.d).getContentResolver(), "accelerometer_rotation", 0) != 1) {
                        return;
                    }
                    ((mj2) jj2Var.g).invoke();
                    ((ij2) ((z47) jj2Var.h).getValue()).disable();
                } catch (Exception unused) {
                    return;
                }
            }
            boolean z5 = c == 1 && z && !jj2Var.a;
            if (c == 2 && z2 && !jj2Var.a) {
                z3 = true;
            }
            if (z5 || z3) {
                jj2Var.a = true;
            }
        }
    }
}
