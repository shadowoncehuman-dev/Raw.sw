package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b15 extends IOException {
    public final boolean x;
    public final int y;

    public b15(String str, Throwable th, boolean z, int i) {
        super(str, th);
        this.x = z;
        this.y = i;
    }

    public static b15 a(RuntimeException runtimeException, String str) {
        return new b15(str, runtimeException, true, 1);
    }

    public static b15 b(String str, Exception exc) {
        return new b15(str, exc, true, 4);
    }

    public static b15 c(String str) {
        return new b15(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        StringBuilder sb = new StringBuilder();
        sb.append(message != null ? message.concat(" ") : "");
        sb.append("{contentIsMalformed=");
        sb.append(this.x);
        sb.append(", dataType=");
        return dr0.l(sb, this.y, "}");
    }
}
