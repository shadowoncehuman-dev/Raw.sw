package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class go2 implements rk3 {
    public final hr2 b;
    public final URL c;
    public final String d;
    public String e;
    public URL f;
    public volatile byte[] g;
    public int h;

    public go2(String str, hr2 hr2Var) {
        this.c = null;
        if (TextUtils.isEmpty(str)) {
            p70.s("Must not be null or empty");
            throw null;
        }
        this.d = str;
        xq7.j(hr2Var, "Argument must not be null");
        this.b = hr2Var;
    }

    public final void b(MessageDigest messageDigest) {
        if (this.g == null) {
            this.g = c().getBytes(rk3.a);
        }
        messageDigest.update(this.g);
    }

    public String c() {
        String str = this.d;
        if (str != null) {
            return str;
        }
        URL url = this.c;
        xq7.j(url, "Argument must not be null");
        return url.toString();
    }

    public final String d() {
        if (TextUtils.isEmpty(this.e)) {
            String string = this.d;
            if (TextUtils.isEmpty(string)) {
                URL url = this.c;
                xq7.j(url, "Argument must not be null");
                string = url.toString();
            }
            this.e = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$[]");
        }
        return this.e;
    }

    public boolean equals(Object obj) {
        if (obj instanceof go2) {
            go2 go2Var = (go2) obj;
            if (c().equals(go2Var.c()) && this.b.equals(go2Var.b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.h == 0) {
            int iHashCode = c().hashCode();
            this.h = iHashCode;
            this.h = this.b.hashCode() + (iHashCode * 31);
        }
        return this.h;
    }

    public final String toString() {
        return c();
    }

    public go2(String str) {
        this(str, hr2.a);
    }

    public go2(URL url) {
        wo3 wo3Var = hr2.a;
        xq7.j(url, "Argument must not be null");
        this.c = url;
        this.d = null;
        xq7.j(wo3Var, "Argument must not be null");
        this.b = wo3Var;
    }
}
