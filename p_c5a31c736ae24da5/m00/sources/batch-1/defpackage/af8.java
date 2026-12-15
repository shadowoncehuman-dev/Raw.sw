package defpackage;

import android.os.Handler;
import android.os.Looper;
import com.facebook.imageutils.JfifUtil;
import com.facebook.imageutils.TiffUtil;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class af8 implements Executor {
    public final /* synthetic */ int x;
    public static final /* synthetic */ af8 y = new af8(0);
    public static final /* synthetic */ af8 z = new af8(1);
    public static final /* synthetic */ af8 A = new af8(10);

    public /* synthetic */ af8(int i) {
        this.x = i;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.x) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                runnable.run();
                break;
            case 1:
                runnable.run();
                break;
            case 2:
                new Handler(Looper.getMainLooper()).post(runnable);
                break;
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                new Thread(runnable).start();
                break;
            case 4:
                hl0.N().post(runnable);
                break;
            case 5:
                runnable.run();
                break;
            case 6:
                runnable.getClass();
                runnable.run();
                break;
            case 7:
                runnable.getClass();
                UiThreadUtil.runOnUiThread(runnable);
                break;
            case 8:
                runnable.getClass();
                if (!UiThreadUtil.isOnUiThread()) {
                    UiThreadUtil.runOnUiThread(runnable);
                } else {
                    runnable.run();
                }
                break;
            case 9:
                runnable.run();
                break;
            case 10:
                runnable.run();
                break;
            default:
                runnable.run();
                break;
        }
    }
}
