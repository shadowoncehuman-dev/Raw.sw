package defpackage;

import android.os.Build;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class oi2 {
    public static final boolean c;
    public final UUID a;
    public final byte[] b;

    /* JADX WARN: Code duplicated, block: B:9:0x001e */
    static {
        boolean z;
        if ("Amazon".equals(Build.MANUFACTURER)) {
            String str = Build.MODEL;
            if ("AFTM".equals(str) || "AFTB".equals(str)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        c = z;
    }

    public oi2(UUID uuid, byte[] bArr) {
        this.a = uuid;
        this.b = bArr;
    }
}
