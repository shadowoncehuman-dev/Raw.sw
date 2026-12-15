package defpackage;

import com.facebook.react.devsupport.LogBoxModule;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class rw3 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ LogBoxModule y;

    public /* synthetic */ rw3(LogBoxModule logBoxModule, int i) {
        this.x = i;
        this.y = logBoxModule;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        LogBoxModule logBoxModule = this.y;
        switch (i) {
            case 0:
                LogBoxModule.b(logBoxModule);
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                LogBoxModule.a(logBoxModule);
                break;
            default:
                LogBoxModule.c(logBoxModule);
                break;
        }
    }
}
