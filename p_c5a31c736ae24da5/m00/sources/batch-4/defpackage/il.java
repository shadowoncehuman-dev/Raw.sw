package defpackage;

import androidx.media3.ui.AspectRatioFrameLayout;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class il implements Runnable {
    public final /* synthetic */ int x = 0;
    public boolean y;
    public final /* synthetic */ Object z;

    public il(fl8 fl8Var, boolean z) {
        this.y = z;
        Objects.requireNonNull(fl8Var);
        this.z = fl8Var;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055 */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z = false;
        switch (this.x) {
            case 0:
                this.y = false;
                int i = AspectRatioFrameLayout.A;
                break;
            case 1:
                km4 km4Var = (km4) this.z;
                boolean z2 = this.y;
                hl0.g();
                cj2 cj2Var = (cj2) km4Var.b;
                boolean z3 = cj2Var.y;
                cj2Var.y = z2;
                if (z3 != z2) {
                    ((vq6) cj2Var.z).a(z2);
                }
                break;
            default:
                fl8 fl8Var = (fl8) this.z;
                ni8 ni8Var = (ni8) ((ko8) fl8Var).y;
                boolean zA = ni8Var.a();
                boolean z4 = ni8Var.V != null && ni8Var.V.booleanValue();
                boolean z5 = this.y;
                ni8Var.V = Boolean.valueOf(z5);
                if (z4 == z5) {
                    yg8 yg8Var = ni8Var.C;
                    ni8.g(yg8Var);
                    yg8Var.L.c(Boolean.valueOf(z5), "Default data collection state already set to");
                }
                if (ni8Var.a() != zA) {
                    boolean zA2 = ni8Var.a();
                    if (ni8Var.V != null && ni8Var.V.booleanValue()) {
                        z = true;
                    }
                    if (zA2 != z) {
                        yg8 yg8Var2 = ni8Var.C;
                        ni8.g(yg8Var2);
                        yg8Var2.I.d(Boolean.valueOf(z5), Boolean.valueOf(zA), "Default data collection is different than actual status");
                    }
                } else {
                    yg8 yg8Var3 = ni8Var.C;
                    ni8.g(yg8Var3);
                    yg8Var3.I.d(Boolean.valueOf(z5), Boolean.valueOf(zA), "Default data collection is different than actual status");
                }
                fl8Var.y1();
                break;
        }
    }

    public il(km4 km4Var, boolean z) {
        this.z = km4Var;
        this.y = z;
    }

    public il(AspectRatioFrameLayout aspectRatioFrameLayout) {
        this.z = aspectRatioFrameLayout;
    }
}
