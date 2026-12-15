package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c93 extends re7 {
    public final /* synthetic */ kk2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c93(Iterator it, kk2 kk2Var) {
        super(it);
        this.y = kk2Var;
    }

    @Override // defpackage.re7
    public final Object a(Object obj) {
        return this.y.apply(obj);
    }
}
