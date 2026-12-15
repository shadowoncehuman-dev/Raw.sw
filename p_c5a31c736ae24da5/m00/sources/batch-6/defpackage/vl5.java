package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vl5 extends tt0 {
    public int A;
    public File x;
    public /* synthetic */ Object y;
    public final /* synthetic */ ra4 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vl5(ra4 ra4Var, tt0 tt0Var) {
        super(tt0Var);
        this.z = ra4Var;
    }

    public final Object invokeSuspend(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.c(null, null, null, this);
    }
}
