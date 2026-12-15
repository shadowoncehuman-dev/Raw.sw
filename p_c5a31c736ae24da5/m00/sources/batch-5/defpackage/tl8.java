package defpackage;

import java.util.Objects;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tl8 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ wl8 y;

    public tl8(wl8 wl8Var, int i) {
        this.x = i;
        switch (i) {
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                Objects.requireNonNull(wl8Var);
                this.y = wl8Var;
                break;
            default:
                Objects.requireNonNull(wl8Var);
                this.y = wl8Var;
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        wl8 wl8Var = this.y;
        switch (i) {
            case 0:
                wl8Var.C = wl8Var.H;
                break;
            default:
                wl8Var.H = null;
                break;
        }
    }
}
