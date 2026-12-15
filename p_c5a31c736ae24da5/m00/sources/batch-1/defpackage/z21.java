package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class z21 extends IOException {
    public final int x;

    public z21(int i) {
        this.x = i;
    }

    public z21(Exception exc, int i) {
        super(exc);
        this.x = i;
    }

    public z21(String str, int i) {
        super(str);
        this.x = i;
    }

    public z21(String str, Exception exc, int i) {
        super(str, exc);
        this.x = i;
    }
}
