package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rp extends i47 implements dk2 {
    public rp() {
        super(3, null);
    }

    public final Object g(Object obj, Object obj2, Object obj3) {
        return new rp(3, (rt0) obj3).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        tn2.C(obj);
        rq.a.clear();
        return Unit.INSTANCE;
    }
}
