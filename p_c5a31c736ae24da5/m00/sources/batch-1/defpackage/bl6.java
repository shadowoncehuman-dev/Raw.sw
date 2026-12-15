package defpackage;

import android.media.session.MediaSession;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bl6 {
    public static final String b;
    public static final String c;
    public final cl6 a;

    static {
        z54.a("media3.session");
        String str = sq7.a;
        b = Integer.toString(0, 36);
        c = Integer.toString(1, 36);
    }

    public bl6(int i, String str, x84 x84Var, Bundle bundle, MediaSession.Token token) {
        this.a = new cl6(i, str, x84Var, bundle, token);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof bl6) {
            return this.a.equals(((bl6) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
