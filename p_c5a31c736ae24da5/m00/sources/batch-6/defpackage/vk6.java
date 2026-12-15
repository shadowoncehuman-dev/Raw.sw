package defpackage;

import android.os.Bundle;
import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vk6 {
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public final int a;
    public final Bundle b;
    public final long c;
    public final nk6 d;

    static {
        String str = sq7.a;
        e = Integer.toString(0, 36);
        f = Integer.toString(1, 36);
        g = Integer.toString(2, 36);
        h = Integer.toString(3, 36);
    }

    public vk6(int i, Bundle bundle, long j, nk6 nk6Var) {
        t78.g(nk6Var == null || i < 0);
        this.a = i;
        this.b = new Bundle(bundle);
        this.c = j;
        if (nk6Var == null && i < 0) {
            nk6Var = new nk6(i);
        }
        this.d = nk6Var;
    }

    public static vk6 a(Bundle bundle) {
        nk6 nk6Var;
        int i = bundle.getInt(e, -1);
        Bundle bundleN = sq7.n(bundle.getBundle(f));
        long j = bundle.getLong(g, SystemClock.elapsedRealtime());
        Bundle bundle2 = bundle.getBundle(h);
        if (bundle2 != null) {
            int i2 = bundle2.getInt(nk6.d, 1000);
            String string = bundle2.getString(nk6.e, "");
            Bundle bundleN2 = sq7.n(bundle2.getBundle(nk6.f));
            if (bundleN2 == null) {
                bundleN2 = Bundle.EMPTY;
            }
            nk6Var = new nk6(string, bundleN2, i2);
        } else {
            nk6Var = i != 0 ? new nk6(i) : null;
        }
        nk6 nk6Var2 = nk6Var;
        if (bundleN == null) {
            bundleN = Bundle.EMPTY;
        }
        return new vk6(i, bundleN, j, nk6Var2);
    }

    public vk6(int i) {
        this(i, Bundle.EMPTY, SystemClock.elapsedRealtime(), null);
    }
}
