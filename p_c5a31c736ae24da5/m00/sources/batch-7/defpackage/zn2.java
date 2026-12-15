package defpackage;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zn2 implements ThreadFactory {
    public final b7 a;
    public final String b;
    public final vo4 c;
    public final boolean d;
    public final AtomicInteger e;

    public zn2(b7 b7Var, String str, boolean z) {
        vo4 vo4Var = vo4.C;
        this.e = new AtomicInteger();
        this.a = b7Var;
        this.b = str;
        this.c = vo4Var;
        this.d = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        jl2 jl2Var = new jl2(this, runnable, 11, false);
        this.a.getClass();
        tm tmVar = new tm(jl2Var);
        tmVar.setName("glide-" + this.b + "-thread-" + this.e.getAndIncrement());
        return tmVar;
    }
}
