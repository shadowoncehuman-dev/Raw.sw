package defpackage;

import android.content.Context;
import android.net.Uri;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j23 {
    public final String a;
    public final fz2 b;
    public final Uri c;
    public final double d;
    public final boolean e;

    public j23(Context context, String str, double d, double d2, fz2 fz2Var) {
        Uri uriC;
        context.getClass();
        fz2Var.getClass();
        this.a = str;
        this.b = fz2Var;
        try {
            uriC = Uri.parse(str);
            if (uriC.getScheme() == null) {
                this.e = true;
                uriC = w36.c(context, str);
            }
        } catch (NullPointerException unused) {
            this.e = true;
            uriC = w36.c(context, this.a);
        }
        this.c = uriC;
        this.d = d * d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !j23.class.equals(obj.getClass())) {
            return false;
        }
        j23 j23Var = (j23) obj;
        return Double.compare(j23Var.d, this.d) == 0 && this.e == j23Var.e && t73.d(this.c, j23Var.c) && t73.d(this.a, j23Var.a) && this.b == j23Var.b;
    }

    public final int hashCode() {
        return Objects.hash(this.c, this.a, Double.valueOf(this.d), Boolean.valueOf(this.e), this.b);
    }

    public /* synthetic */ j23(Context context, String str, fz2 fz2Var, int i) {
        this(context, str, 0.0d, 0.0d, (i & 16) != 0 ? fz2.x : fz2Var);
    }
}
