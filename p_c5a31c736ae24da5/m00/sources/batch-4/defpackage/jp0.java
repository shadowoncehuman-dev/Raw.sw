package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jp0 extends g60 {
    public final c60 M;

    public jp0(int i, c60 c60Var) {
        super(i);
        this.M = c60Var;
        if (c60Var == c60.x) {
            a66.c(iz5.a.b(g60.class).j(), " instead", "This implementation does not support suspension for senders, use ");
            throw null;
        }
        if (i >= 1) {
            return;
        }
        p70.q(bv0.g("Buffered channel capacity must be at least 1, but ", i, " was specified"));
        throw null;
    }

    public final boolean B() {
        return this.M == c60.y;
    }

    public final Object Q(Object obj, boolean z) {
        if (this.M != c60.z) {
            return M(obj);
        }
        Object objB = super.b(obj);
        return (!(objB instanceof we0) || (objB instanceof ve0)) ? objB : Unit.INSTANCE;
    }

    public final Object b(Object obj) {
        return Q(obj, false);
    }

    public final Object c(rt0 rt0Var, Object obj) throws Throwable {
        if (Q(obj, true) instanceof ve0) {
            throw s();
        }
        return Unit.INSTANCE;
    }
}
