package defpackage;

import androidx.core.util.Pools;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ww7 {
    public static final Pools.SimplePool d = new Pools.SimplePool(20);
    public int a;
    public jl b;
    public jl c;

    public static ww7 a() {
        ww7 ww7Var = (ww7) d.f();
        return ww7Var == null ? new ww7() : ww7Var;
    }
}
