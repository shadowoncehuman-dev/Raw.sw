package defpackage;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zy6 extends sl5 {
    public static final String d;
    public static final String e;
    public final int b;
    public final float c;

    static {
        String str = sq7.a;
        d = Integer.toString(1, 36);
        e = Integer.toString(2, 36);
    }

    public zy6(float f, int i) {
        boolean z = false;
        t78.f("maxStars must be a positive integer", i > 0);
        if (f >= 0.0f && f <= i) {
            z = true;
        }
        t78.f("starRating is out of range [0, maxStars]", z);
        this.b = i;
        this.c = f;
    }

    public final boolean b() {
        return this.c != -1.0f;
    }

    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(sl5.a, 2);
        bundle.putInt(d, this.b);
        bundle.putFloat(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zy6)) {
            return false;
        }
        zy6 zy6Var = (zy6) obj;
        return this.b == zy6Var.b && this.c == zy6Var.c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.b), Float.valueOf(this.c));
    }

    public zy6(int i) {
        t78.f("maxStars must be a positive integer", i > 0);
        this.b = i;
        this.c = -1.0f;
    }
}
