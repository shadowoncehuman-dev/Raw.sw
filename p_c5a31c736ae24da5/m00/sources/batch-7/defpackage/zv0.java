package defpackage;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zv0 extends if2 {
    public final long x;
    public final Function2 y;
    public long z;

    public zv0(p60 p60Var, long j, Function2 function2) {
        super(p60Var);
        this.x = j;
        this.y = function2;
    }

    public final void write(v50 v50Var, long j) {
        v50Var.getClass();
        super.write(v50Var, j);
        long j2 = this.z + j;
        this.z = j2;
        this.y.invoke(Long.valueOf(j2), Long.valueOf(this.x));
    }
}
