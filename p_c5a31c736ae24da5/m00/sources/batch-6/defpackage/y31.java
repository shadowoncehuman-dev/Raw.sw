package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y31 extends tt0 {
    public yx5 A;
    public boolean B;
    public int C;
    public /* synthetic */ Object D;
    public final /* synthetic */ c41 E;
    public int F;
    public Object x;
    public Object y;
    public Serializable z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y31(c41 c41Var, tt0 tt0Var) {
        super(tt0Var);
        this.E = c41Var;
    }

    public final Object invokeSuspend(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        return c41.e(this.E, false, this);
    }
}
