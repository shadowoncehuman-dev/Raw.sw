package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wb5 {
    public final cm2 a;
    public final iz2 b;
    public final d66 c;
    public final il1 d;
    public final boolean e;
    public final qw1 f;
    public final ContentResolver g;
    public final Resources h;
    public final AssetManager i;
    public final be1 j;
    public final i37 k;
    public final ba5 l;
    public final ma4 m;
    public final o71 n;
    public final k45 o;
    public final jm4 p;
    public final int q;
    public final v13 r;

    public wb5(Context context, cm2 cm2Var, g91 g91Var, d66 d66Var, il1 il1Var, boolean z, r57 r57Var, be1 be1Var, ma4 ma4Var, ba5 ba5Var, wi1 wi1Var, o71 o71Var, k45 k45Var, jm4 jm4Var, v13 v13Var) {
        context.getClass();
        g91Var.getClass();
        d66Var.getClass();
        il1Var.getClass();
        r57Var.getClass();
        wi1Var.getClass();
        o71Var.getClass();
        jm4Var.getClass();
        v13Var.getClass();
        this.a = cm2Var;
        this.b = g91Var;
        this.c = d66Var;
        this.d = il1Var;
        this.e = z;
        this.f = r57Var;
        ContentResolver contentResolver = context.getApplicationContext().getContentResolver();
        contentResolver.getClass();
        this.g = contentResolver;
        Resources resources = context.getApplicationContext().getResources();
        resources.getClass();
        this.h = resources;
        AssetManager assets = context.getApplicationContext().getAssets();
        assets.getClass();
        this.i = assets;
        this.j = be1Var;
        this.m = ma4Var;
        this.l = ba5Var;
        this.k = wi1Var;
        this.n = o71Var;
        this.o = k45Var;
        new to4();
        new to4();
        this.q = 2048;
        this.p = jm4Var;
        this.r = v13Var;
    }

    public final i36 a(ub5 ub5Var, boolean z, m23 m23Var) {
        ExecutorService executorService = (ExecutorService) ((r57) this.f).A;
        m23Var.getClass();
        return new i36(executorService, this.j, ub5Var, z, m23Var);
    }
}
