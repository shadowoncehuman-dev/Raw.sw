package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wn2 extends ContextWrapper {
    public static final gm2 j;
    public final c71 a;
    public final ep2 b;
    public final uo4 c;
    public final List d;
    public final ok e;
    public final hs1 f;
    public final jm4 g;
    public final int h;
    public c36 i;

    static {
        gm2 gm2Var = new gm2();
        gm2Var.x = bp4.a;
        j = gm2Var;
    }

    public wn2(Context context, c71 c71Var, cj2 cj2Var, uo4 uo4Var, ok okVar, List list, hs1 hs1Var, jm4 jm4Var, int i) {
        super(context.getApplicationContext());
        this.a = c71Var;
        this.c = uo4Var;
        this.d = list;
        this.e = okVar;
        this.f = hs1Var;
        this.g = jm4Var;
        this.h = i;
        this.b = new ep2(cj2Var);
    }

    public final e06 a() {
        return (e06) this.b.get();
    }
}
