package defpackage;

import android.os.Build;
import android.window.BackEvent;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nv {
    public final float a;
    public final float b;
    public final float c;
    public final int d;
    public final long e;

    public nv(BackEvent backEvent) {
        backEvent.getClass();
        float fK = s5.k(backEvent);
        float fL = s5.l(backEvent);
        float fH = s5.h(backEvent);
        int iJ = s5.j(backEvent);
        long jB = Build.VERSION.SDK_INT >= 36 ? t5.b(backEvent) : 0L;
        this.a = fK;
        this.b = fL;
        this.c = fH;
        this.d = iJ;
        this.e = jB;
    }

    public final String toString() {
        return "BackEventCompat{touchX=" + this.a + ", touchY=" + this.b + ", progress=" + this.c + ", swipeEdge=" + this.d + ", frameTimeMillis=" + this.e + '}';
    }
}
