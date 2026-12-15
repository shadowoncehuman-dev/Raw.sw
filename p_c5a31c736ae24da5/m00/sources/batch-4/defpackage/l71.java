package defpackage;

import android.app.ActivityManager;
import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l71 implements i37 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ l71(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final Object get() {
        int i;
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                int iMin = Math.min(((ActivityManager) obj).getMemoryClass() * 1048576, Integer.MAX_VALUE);
                if (iMin < 33554432) {
                    i = 4194304;
                } else {
                    i = iMin < 67108864 ? 6291456 : iMin / 4;
                }
                return new na4(i, 256, Integer.MAX_VALUE, Integer.MAX_VALUE);
            case 1:
                Context context = ((mi1) obj).j;
                context.getClass();
                return context.getApplicationContext().getCacheDir();
            default:
                return obj;
        }
    }
}
