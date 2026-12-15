package defpackage;

import android.app.ActivityManager;
import android.os.Build;
import android.provider.Settings;
import com.facebook.imageutils.JfifUtil;
import com.facebook.react.bridge.ReactApplicationContext;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ah1 implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ bh1 y;

    public /* synthetic */ ah1(bh1 bh1Var, int i) {
        this.x = i;
        this.y = bh1Var;
    }

    public final Object invoke() {
        switch (this.x) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                int i = Build.VERSION.SDK_INT;
                bh1 bh1Var = this.y;
                return i <= 31 ? Settings.Secure.getString(bh1Var.a().getContentResolver(), "bluetooth_name") : Settings.Global.getString(bh1Var.a().getContentResolver(), "device_name");
            case 1:
                ReactApplicationContext reactApplicationContextA = this.y.a();
                if (lq7.b == null) {
                    synchronized (lq7.class) {
                        try {
                            if (lq7.b == null) {
                                lq7.b = Integer.valueOf(lq7.e(reactApplicationContextA));
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                Integer num = lq7.b;
                num.getClass();
                return num;
            case 2:
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                Object systemService = this.y.a().getSystemService("activity");
                systemService.getClass();
                ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
                return Long.valueOf(memoryInfo.totalMem);
            default:
                return Integer.valueOf(lp1.l(this.y.a()).x);
        }
    }
}
