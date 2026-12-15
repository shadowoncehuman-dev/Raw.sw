package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xz2 implements wz2 {
    public final int x;
    public final int y;
    public final Map z;

    public xz2(int i, int i2, Map map) {
        this.x = i;
        this.y = i2;
        this.z = map;
    }

    public final Map getExtras() {
        return this.z;
    }

    public final int getHeight() {
        return this.y;
    }

    public final int getWidth() {
        return this.x;
    }
}
