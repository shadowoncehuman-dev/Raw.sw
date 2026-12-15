package defpackage;

import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jw4 {
    public final int a;
    public final int b;
    public final Intent c;

    public jw4(int i, int i2, Intent intent) {
        this.a = i;
        this.b = i2;
        this.c = intent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jw4)) {
            return false;
        }
        jw4 jw4Var = (jw4) obj;
        return this.a == jw4Var.a && this.b == jw4Var.b && t73.d(this.c, jw4Var.c);
    }

    public final int hashCode() {
        int iD = d37.d(this.b, Integer.hashCode(this.a) * 31, 31);
        Intent intent = this.c;
        return iD + (intent == null ? 0 : intent.hashCode());
    }

    public final String toString() {
        StringBuilder sbN = dr0.n(this.a, "OnActivityResultPayload(requestCode=", this.b, ", resultCode=", ", data=");
        sbN.append(this.c);
        sbN.append(")");
        return sbN.toString();
    }
}
