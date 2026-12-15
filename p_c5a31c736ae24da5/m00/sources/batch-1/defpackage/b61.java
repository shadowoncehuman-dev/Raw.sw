package defpackage;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b61 implements co2 {
    public final Drawable a;

    public b61(Drawable drawable) {
        drawable.getClass();
        this.a = drawable;
    }

    @Override // defpackage.co2
    public final Object a() {
        return new a61(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b61) && t73.d(this.a, ((b61) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "DecodedModelProvider(drawable=" + this.a + ")";
    }
}
