package defpackage;

import android.content.Context;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x81 implements qr2, rr2 {
    public final ro3 a;
    public final Context b;
    public final wg5 c;
    public final Set d;
    public final Executor e;

    public x81(Context context, String str, Set set, wg5 wg5Var, Executor executor) {
        this.a = new ro3(new ao0(context, 1, str));
        this.d = set;
        this.e = executor;
        this.c = wg5Var;
        this.b = context;
    }

    public final or8 a() {
        return !xq7.C(this.b) ? q23.r("") : q23.g(new w81(this, 0), this.e);
    }

    public final void b() {
        if (this.d.size() <= 0) {
            q23.r(null);
        } else if (xq7.C(this.b)) {
            q23.g(new w81(this, 1), this.e);
        } else {
            q23.r(null);
        }
    }
}
