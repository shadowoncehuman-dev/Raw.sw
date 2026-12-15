package defpackage;

import java.io.FileInputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c52 extends tt0 {
    public final /* synthetic */ d52 A;
    public int B;
    public Object x;
    public FileInputStream y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c52(d52 d52Var, tt0 tt0Var) {
        super(tt0Var);
        this.A = d52Var;
    }

    public final Object invokeSuspend(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return d52.a(this.A, this);
    }
}
