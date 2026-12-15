package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class yu2 extends z21 {
    public final int y;

    /* JADX WARN: Illegal instructions before constructor call */
    public yu2(int i, int i2, IOException iOException) {
        if (i == 2000 && i2 == 1) {
            i = 2001;
        }
        super(iOException, i);
        this.y = i2;
    }

    public static yu2 a(int i, IOException iOException) {
        int i2;
        String message = iOException.getMessage();
        if (iOException instanceof SocketTimeoutException) {
            i2 = 2002;
        } else if (iOException instanceof InterruptedIOException) {
            i2 = 1004;
        } else {
            i2 = (message == null || !ml6.Q(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
        }
        return i2 == 2007 ? new xu2(2007, iOException, "Cleartext HTTP traffic not permitted. See https://developer.android.com/guide/topics/media/issues/cleartext-not-permitted") : new yu2(i2, i, iOException);
    }

    public yu2(String str, int i) {
        super(str, i == 2000 ? 2001 : i);
        this.y = 1;
    }

    public yu2(int i) {
        super(i == 2000 ? 2001 : i);
        this.y = 1;
    }

    public yu2(int i, IOException iOException, String str) {
        super(str, iOException, i == 2000 ? 2001 : i);
        this.y = 1;
    }
}
