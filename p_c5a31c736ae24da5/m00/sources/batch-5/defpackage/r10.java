package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import com.facebook.common.time.RealtimeSinceBootClock;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r10 implements ja0 {
    public final String a;
    public final k36 b;
    public final u66 c;
    public final hz2 d;
    public final ja0 e;
    public final String f;
    public final int g;

    public r10(String str, k36 k36Var, u66 u66Var, hz2 hz2Var, ja0 ja0Var, String str2) {
        str.getClass();
        u66Var.getClass();
        hz2Var.getClass();
        this.a = str;
        this.b = k36Var;
        this.c = u66Var;
        this.d = hz2Var;
        this.e = ja0Var;
        this.f = str2;
        this.g = ((((hz2Var.hashCode() + ((u66Var.hashCode() + (((str.hashCode() * 31) + (k36Var != null ? k36Var.hashCode() : 0)) * 31)) * 31)) * 31) + (ja0Var != null ? ja0Var.hashCode() : 0)) * 31) + (str2 != null ? str2.hashCode() : 0);
        RealtimeSinceBootClock.get().getClass();
        SystemClock.elapsedRealtime();
    }

    public final boolean a(Uri uri) {
        uri.getClass();
        String string = uri.toString();
        string.getClass();
        return m17.j0(this.a, string, false);
    }

    public final boolean b() {
        return false;
    }

    public final String c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!r10.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        r10 r10Var = (r10) obj;
        return t73.d(this.a, r10Var.a) && t73.d(this.b, r10Var.b) && t73.d(this.c, r10Var.c) && t73.d(this.d, r10Var.d) && t73.d(this.e, r10Var.e) && t73.d(this.f, r10Var.f);
    }

    public final int hashCode() {
        return this.g;
    }

    public final String toString() {
        return "BitmapMemoryCacheKey(sourceString=" + this.a + ", resizeOptions=" + this.b + ", rotationOptions=" + this.c + ", imageDecodeOptions=" + this.d + ", postprocessorCacheKey=" + this.e + ", postprocessorName=" + this.f + ")";
    }
}
