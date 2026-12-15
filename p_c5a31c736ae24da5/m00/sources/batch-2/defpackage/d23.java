package defpackage;

import android.net.Uri;
import android.os.Build;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class d23 {
    public final b23 a;
    public final Uri b;
    public final int c;
    public File d;
    public final boolean e;
    public final boolean f;
    public final hz2 g;
    public final k36 h;
    public final u66 i;
    public final z80 j;
    public final gb5 k;
    public final c23 l;
    public final int m;
    public final boolean n;
    public final boolean o;
    public final g95 p;
    public final il1 q;
    public final Boolean r;

    public d23(f23 f23Var) {
        this.a = f23Var.g;
        Uri uri = f23Var.a;
        this.b = uri;
        int i = -1;
        if (uri != null) {
            if (dq7.c(uri)) {
                i = 0;
            } else if (uri.getPath() != null && "file".equals(dq7.b(uri))) {
                String strA = x94.a(uri.getPath());
                i = strA != null ? u17.h0(strA, "video/", false) : false ? 2 : 3;
            } else if ("content".equals(dq7.b(uri))) {
                i = 4;
            } else if ("asset".equals(dq7.b(uri))) {
                i = 5;
            } else if ("res".equals(dq7.b(uri))) {
                i = 6;
            } else if ("data".equals(dq7.b(uri))) {
                i = 7;
            } else if ("android.resource".equals(dq7.b(uri))) {
                i = 8;
            }
        }
        this.c = i;
        this.e = f23Var.h;
        this.f = f23Var.i;
        this.g = f23Var.f;
        this.h = f23Var.d;
        u66 u66Var = f23Var.e;
        this.i = u66Var == null ? u66.b : u66Var;
        this.j = f23Var.l;
        this.k = f23Var.j;
        this.l = f23Var.b;
        boolean z = (f23Var.c & 48) == 0 && (dq7.c(f23Var.a) || f23.c(f23Var.a));
        this.n = z;
        int i2 = f23Var.c;
        this.m = !z ? i2 | 48 : i2;
        this.o = (i2 & 15) == 0;
        this.p = f23Var.k;
        this.q = f23Var.m;
        this.r = f23Var.n;
    }

    public final boolean a() {
        return Build.VERSION.SDK_INT >= 29 && this.f;
    }

    public final synchronized File b() {
        try {
            if (this.d == null) {
                this.b.getPath().getClass();
                this.d = new File(this.b.getPath());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.d;
    }

    public final boolean c(int i) {
        return (this.m & i) == 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d23)) {
            return false;
        }
        d23 d23Var = (d23) obj;
        if (this.n != d23Var.n || this.o != d23Var.o || !hl0.F(this.b, d23Var.b) || !hl0.F(this.a, d23Var.a)) {
            return false;
        }
        if (!hl0.F(null, null) || !hl0.F(null, null) || !hl0.F(this.d, d23Var.d) || !hl0.F(this.j, d23Var.j) || !hl0.F(this.g, d23Var.g) || !hl0.F(this.h, d23Var.h) || !hl0.F(this.k, d23Var.k) || !hl0.F(this.l, d23Var.l) || !hl0.F(Integer.valueOf(this.m), Integer.valueOf(d23Var.m)) || !hl0.F(null, null) || !hl0.F(null, null) || !hl0.F(this.q, d23Var.q) || !hl0.F(this.i, d23Var.i) || this.f != d23Var.f || this.r != d23Var.r) {
            return false;
        }
        g95 g95Var = this.p;
        ja0 ja0VarB = g95Var != null ? g95Var.b() : null;
        g95 g95Var2 = d23Var.p;
        return hl0.F(ja0VarB, g95Var2 != null ? g95Var2.b() : null);
    }

    public final int hashCode() {
        g95 g95Var = this.p;
        return sn2.i(sn2.i(sn2.i(sn2.i(sn2.i(sn2.i(sn2.i(sn2.i(sn2.i(sn2.i(sn2.i(sn2.i(sn2.i(sn2.i(sn2.i(sn2.i(sn2.i(sn2.i(sn2.i(sn2.i(0, this.a), this.b), Boolean.FALSE), this.j), this.k), this.l), Integer.valueOf(this.m)), Boolean.valueOf(this.n)), Boolean.valueOf(this.o)), this.g), null), this.h), this.i), g95Var != null ? g95Var.b() : null), null), this.q), null), 0), Boolean.valueOf(this.f)), this.r);
    }

    public final String toString() {
        t58 t58VarE0 = hl0.e0(this);
        t58VarE0.p(this.b, "uri");
        t58VarE0.p(this.a, "cacheChoice");
        t58VarE0.p(this.g, "decodeOptions");
        t58VarE0.p(this.p, "postprocessor");
        t58VarE0.p(this.k, "priority");
        t58VarE0.p(this.h, "resizeOptions");
        t58VarE0.p(this.i, "rotationOptions");
        t58VarE0.p(this.j, "bytesRange");
        t58VarE0.p(null, "resizingAllowedOverride");
        t58VarE0.p(this.q, "downsampleOverride");
        t58VarE0.m("progressiveRenderingEnabled", this.e);
        t58VarE0.m("localThumbnailPreviewsEnabled", false);
        t58VarE0.m("loadThumbnailOnly", this.f);
        t58VarE0.p(this.l, "lowestPermittedRequestLevel");
        t58VarE0.k(this.m, "cachesDisabled");
        t58VarE0.m("isDiskCacheEnabled", this.n);
        t58VarE0.m("isMemoryCacheEnabled", this.o);
        t58VarE0.p(null, "decodePrefetches");
        t58VarE0.p(null, "customCacheKey");
        t58VarE0.k(0, "delayMs");
        t58VarE0.p(this.r, "isFirstFrameThumbnailEnabled");
        return t58VarE0.toString();
    }
}
