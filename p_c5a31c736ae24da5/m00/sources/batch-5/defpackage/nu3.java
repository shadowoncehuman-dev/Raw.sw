package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nu3 extends tt0 {
    public Iterator A;
    public boolean B;
    public /* synthetic */ Object C;
    public final /* synthetic */ ru3 D;
    public int E;
    public mn7 x;
    public mn7 y;
    public List z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nu3(ru3 ru3Var, tt0 tt0Var) {
        super(tt0Var);
        this.D = ru3Var;
    }

    public final Object invokeSuspend(Object obj) {
        this.C = obj;
        this.E |= Integer.MIN_VALUE;
        return this.D.a(null, false, this);
    }
}
