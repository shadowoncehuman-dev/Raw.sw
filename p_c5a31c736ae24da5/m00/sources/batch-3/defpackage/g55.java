package defpackage;

import android.content.Context;
import android.util.Range;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g55 {
    public final Context a;
    public final zt7 b;
    public j55 c;
    public boolean d;
    public j57 e;
    public boolean f;
    public long g = 15000L;
    public final au7 h;

    public g55(Context context, zt7 zt7Var) {
        this.a = context.getApplicationContext();
        this.b = zt7Var;
        au7 au7Var = new au7();
        Range range = new Range(Double.valueOf(0.0d), Double.valueOf(1.0d));
        au7Var.d = range;
        au7Var.c = ((Double) range.getUpper()).doubleValue();
        au7Var.a = -9223372036854775807L;
        au7Var.b = -9223372036854775807L;
        this.h = au7Var;
        this.e = j57.a;
    }
}
