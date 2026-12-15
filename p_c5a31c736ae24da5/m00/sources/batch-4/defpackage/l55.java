package defpackage;

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l55 {
    public static final wj q = new wj(1);
    public final Context a;
    public final j55 b;
    public final SparseArray c;
    public final boolean d;
    public final kc1 e;
    public final j57 f;
    public final CopyOnWriteArraySet g;
    public final long h;
    public final au7 i;
    public z40 j = new z40();
    public p57 k;
    public Pair l;
    public int m;
    public int n;
    public long o;
    public int p;

    public l55(g55 g55Var) {
        this.a = g55Var.a;
        j55 j55Var = g55Var.c;
        j55Var.getClass();
        this.b = j55Var;
        this.c = new SparseArray();
        c33 c33Var = e33.y;
        g06 g06Var = g06.B;
        this.d = g55Var.d;
        j57 j57Var = g55Var.e;
        this.f = j57Var;
        long j = g55Var.g;
        this.h = j != -9223372036854775807L ? -j : -9223372036854775807L;
        au7 au7Var = g55Var.h;
        this.i = au7Var;
        this.e = new kc1(g55Var.b, au7Var, j57Var);
        this.g = new CopyOnWriteArraySet();
        new ue2(new te2());
        this.o = -9223372036854775807L;
        this.p = -1;
        this.n = 0;
    }
}
