package defpackage;

import android.graphics.Path;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fm6 implements ws0 {
    public final boolean a;
    public final Path.FillType b;
    public final String c;
    public final xa d;
    public final xa e;
    public final boolean f;

    public fm6(String str, boolean z, Path.FillType fillType, xa xaVar, xa xaVar2, boolean z2) {
        this.c = str;
        this.a = z;
        this.b = fillType;
        this.d = xaVar;
        this.e = xaVar2;
        this.f = z2;
    }

    public final hs0 a(oz3 oz3Var, zy3 zy3Var, ux uxVar) {
        return new m82(oz3Var, uxVar, this);
    }

    public final String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.a + '}';
    }
}
