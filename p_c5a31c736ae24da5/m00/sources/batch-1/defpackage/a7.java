package defpackage;

import android.os.Process;
import com.facebook.imageutils.JfifUtil;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a7 implements Runnable {
    public final /* synthetic */ int x;
    public final Runnable y;

    public /* synthetic */ a7(int i, Runnable runnable) {
        this.x = i;
        this.y = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        Runnable runnable = this.y;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                Process.setThreadPriority(10);
                runnable.run();
                break;
            case 1:
                try {
                    runnable.run();
                } catch (Exception e) {
                    f66.l("Executor", "Background execution failure.", e);
                    return;
                }
                break;
            case 2:
                runnable.run();
                break;
            default:
                Process.setThreadPriority(0);
                runnable.run();
                break;
        }
    }

    public String toString() {
        switch (this.x) {
            case 2:
                return this.y.toString();
            default:
                return super.toString();
        }
    }
}
