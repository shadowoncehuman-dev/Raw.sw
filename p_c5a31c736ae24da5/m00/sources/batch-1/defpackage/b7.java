package defpackage;

import com.facebook.imageutils.JfifUtil;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b7 implements ThreadFactory {
    public final /* synthetic */ int a;

    public /* synthetic */ b7(int i) {
        this.a = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.a) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return new Thread(new a7(0, runnable), "glide-active-resources");
            case 1:
                return new tm(runnable);
            default:
                return new q26(runnable);
        }
    }
}
