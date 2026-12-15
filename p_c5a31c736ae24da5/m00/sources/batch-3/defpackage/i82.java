package defpackage;

import java.io.FileOutputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i82 extends tt0 {
    public final /* synthetic */ j82 A;
    public int B;
    public FileOutputStream x;
    public FileOutputStream y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i82(j82 j82Var, tt0 tt0Var) {
        super(tt0Var);
        this.A = j82Var;
    }

    public final Object invokeSuspend(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.b(null, this);
    }
}
