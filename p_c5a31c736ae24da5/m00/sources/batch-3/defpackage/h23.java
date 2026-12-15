package defpackage;

import android.os.Bundle;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h23 {
    public final String a;
    public final int b;
    public final int c;

    public h23(String str, int i, int i2) {
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public final Bundle a() {
        return vv.d(new Pair[]{new Pair("data", this.a), new Pair("size", vv.d(new Pair[]{new Pair("width", Integer.valueOf(this.b)), new Pair("height", Integer.valueOf(this.c))}))});
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h23)) {
            return false;
        }
        h23 h23Var = (h23) obj;
        return this.a.equals(h23Var.a) && this.b == h23Var.b && this.c == h23Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + d37.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImageResult(base64Image=");
        sb.append(this.a);
        sb.append(", width=");
        sb.append(this.b);
        sb.append(", height=");
        return dr0.l(sb, this.c, ")");
    }
}
