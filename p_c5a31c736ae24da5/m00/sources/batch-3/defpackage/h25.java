package defpackage;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h25 extends sl5 {
    public static final String c;
    public final float b;

    static {
        String str = sq7.a;
        c = Integer.toString(1, 36);
    }

    public h25(float f) {
        t78.f("percent must be in the range of [0, 100]", f >= 0.0f && f <= 100.0f);
        this.b = f;
    }

    @Override // defpackage.sl5
    public final boolean b() {
        return this.b != -1.0f;
    }

    @Override // defpackage.sl5
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(sl5.a, 1);
        bundle.putFloat(c, this.b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h25) {
            return this.b == ((h25) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Float.valueOf(this.b));
    }

    public h25() {
        this.b = -1.0f;
    }
}
