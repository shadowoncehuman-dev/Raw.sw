package defpackage;

import android.media.session.MediaSession;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class cl6 {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public static final String o;
    public final int a;
    public final String b;
    public final x84 c;
    public final Bundle d;
    public final MediaSession.Token e;

    static {
        String str = sq7.a;
        f = Integer.toString(0, 36);
        g = Integer.toString(1, 36);
        h = Integer.toString(2, 36);
        i = Integer.toString(3, 36);
        j = Integer.toString(4, 36);
        k = Integer.toString(5, 36);
        l = Integer.toString(6, 36);
        m = Integer.toString(7, 36);
        n = Integer.toString(8, 36);
        o = Integer.toString(9, 36);
    }

    public cl6(int i2, String str, x84 x84Var, Bundle bundle, MediaSession.Token token) {
        str.getClass();
        bundle.getClass();
        this.a = i2;
        this.b = str;
        this.c = x84Var;
        this.d = bundle;
        this.e = token;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cl6) {
            cl6 cl6Var = (cl6) obj;
            if (this.a == cl6Var.a && TextUtils.equals(this.b, cl6Var.b) && TextUtils.equals("", "") && this.c == cl6Var.c && Objects.equals(this.e, cl6Var.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), 0, 1009001300, 8, this.b, "", null, this.c, this.e);
    }

    public final String toString() {
        return "SessionToken {pkg=" + this.b + " type=0 libraryVersion=1009001300 interfaceVersion=8 service= IMediaSession=" + this.c + " extras=" + this.d + "}";
    }
}
