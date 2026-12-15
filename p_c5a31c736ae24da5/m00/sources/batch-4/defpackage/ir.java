package defpackage;

import android.app.Activity;
import com.facebook.react.modules.core.JavaTimerManager;
import com.facebook.react.modules.statusbar.StatusBarModule;
import com.swmansion.reanimated.keyboard.WindowsInsetsManager;
import com.swmansion.rnscreens.ScreenFragment;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ir implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ Object z;

    public /* synthetic */ ir(Object obj, boolean z, int i) {
        this.x = i;
        this.z = obj;
        this.y = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.x) {
            case 0:
                d74 d74Var = (d74) this.z;
                boolean z = this.y;
                rx1 rx1Var = (rx1) d74Var.z;
                String str = sq7.a;
                wx1 wx1Var = rx1Var.x;
                if (wx1Var.h0 == z) {
                    return;
                }
                wx1Var.h0 = z;
                wx1Var.n.f(23, new px1(1, z));
                return;
            case 1:
                JavaTimerManager javaTimerManager = (JavaTimerManager) this.z;
                boolean z2 = this.y;
                synchronized (javaTimerManager.C) {
                    boolean z3 = javaTimerManager.K;
                    try {
                        if (!z2) {
                            if (z3) {
                                javaTimerManager.z.d(in5.IDLE_EVENT, javaTimerManager.H);
                                javaTimerManager.K = false;
                            }
                        } else if (!z3) {
                            javaTimerManager.z.b(in5.IDLE_EVENT, javaTimerManager.H);
                            javaTimerManager.K = true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                pm4 pm4Var = (pm4) this.z;
                boolean z4 = this.y;
                xp5 xp5Var = (xp5) pm4Var.y;
                s06 s06Var = xp5Var.f;
                if (z4) {
                    s06Var.getClass();
                    return;
                } else {
                    s06Var.getClass();
                    xp5Var.c();
                    return;
                }
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                boolean z5 = this.y;
                ScreenFragment screenFragment = (ScreenFragment) this.z;
                if (z5) {
                    screenFragment.b0(ye6.x, screenFragment);
                    screenFragment.c0(false, 1.0f);
                    return;
                } else {
                    screenFragment.b0(ye6.y, screenFragment);
                    screenFragment.c0(false, 0.0f);
                    return;
                }
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                boolean z6 = this.y;
                o66 o66Var = (o66) this.z;
                if (z6) {
                    o66Var.c(1);
                    return;
                } else {
                    o66Var.g(1);
                    return;
                }
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                StatusBarModule.b((Activity) this.z, this.y);
                return;
            default:
                WindowsInsetsManager.a((WindowsInsetsManager) this.z, this.y);
                return;
        }
    }

    public /* synthetic */ ir(boolean z, Object obj, int i) {
        this.x = i;
        this.y = z;
        this.z = obj;
    }
}
