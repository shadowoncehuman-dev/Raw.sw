package defpackage;

import android.widget.FrameLayout;
import expo.modules.notifications.service.NotificationsService;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fi2 implements Runnable {
    public final /* synthetic */ Object A;
    public final /* synthetic */ int x;
    public boolean y;
    public int z;

    public fi2(gi2 gi2Var, int i, boolean z) {
        this.x = 0;
        this.A = gi2Var;
        this.z = i;
        this.y = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        eg6 eg6Var = eg6.C;
        Object obj = this.A;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                gi2 gi2Var = (gi2) obj;
                gi2Var.m();
                try {
                    gi2Var.i = this.z;
                    ByteBuffer byteBuffer = gi2Var.a.x;
                    byteBuffer.position(0);
                    gi2Var.k(gi2Var.p(gi2Var.h(new j18(byteBuffer))));
                    if (this.y) {
                        gi2Var.l();
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                    return;
                }
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                po5 po5Var = (po5) obj;
                if (!po5Var.H) {
                    ht5.n(po5Var);
                    int i2 = this.z + 1;
                    this.z = i2;
                    if (i2 < 3) {
                        if (po5Var.L && !this.y) {
                            this.y = true;
                            po5Var.e(0);
                        }
                        po5Var.postOnAnimationDelayed(this, 20L);
                    } else {
                        po5Var.M = null;
                        if (po5Var.N) {
                            ht5.c(po5Var, eg6Var, 0.0f, 0.0f, false);
                        }
                        ht5.i(po5Var);
                    }
                } else {
                    po5Var.H = false;
                    this.z = 0;
                    po5Var.postOnAnimationDelayed(this, 20L);
                }
                break;
            case 2:
                vr5 vr5Var = (vr5) obj;
                if (!vr5Var.w0) {
                    ht5.n(vr5Var);
                    int i3 = this.z + 1;
                    this.z = i3;
                    if (i3 < 3) {
                        if (vr5Var.A0 && !this.y) {
                            this.y = true;
                            vr5Var.D(0);
                        }
                        vr5Var.postOnAnimationDelayed(this, 20L);
                    } else {
                        vr5Var.B0 = null;
                        if (vr5Var.C0) {
                            ht5.c(vr5Var, eg6Var, 0.0f, 0.0f, false);
                        }
                        ht5.i(vr5Var);
                    }
                } else {
                    vr5Var.w0 = false;
                    this.z = 0;
                    vr5Var.postOnAnimationDelayed(this, 20L);
                }
                break;
            default:
                us5 us5Var = (us5) obj;
                if (!us5Var.O) {
                    ht5.n(us5Var);
                    int i4 = this.z + 1;
                    this.z = i4;
                    if (i4 < 3) {
                        if (us5Var.S && !this.y) {
                            this.y = true;
                            us5Var.e(0);
                        }
                        us5Var.postOnAnimationDelayed(this, 20L);
                    } else {
                        us5Var.T = null;
                        if (us5Var.U) {
                            ht5.c(us5Var, eg6Var, 0.0f, 0.0f, false);
                        }
                        ht5.i(us5Var);
                    }
                } else {
                    us5Var.O = false;
                    this.z = 0;
                    us5Var.postOnAnimationDelayed(this, 20L);
                }
                break;
        }
    }

    public /* synthetic */ fi2(FrameLayout frameLayout, int i) {
        this.x = i;
        this.A = frameLayout;
    }
}
