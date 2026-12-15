package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class yj3 extends mh3 implements ki3, jj3 {
    @Override // defpackage.ki3
    public final boolean isExternal() {
        return v().D;
    }

    @Override // defpackage.ki3
    public final boolean isInfix() {
        v();
        return false;
    }

    @Override // defpackage.ki3
    public final boolean isInline() {
        return v().G;
    }

    @Override // defpackage.ki3
    public final boolean isOperator() {
        v();
        return false;
    }

    @Override // defpackage.jh3
    public final boolean isSuspend() {
        v();
        return false;
    }

    @Override // defpackage.mh3
    public final hi3 p() {
        return w().D;
    }

    @Override // defpackage.mh3
    public final sb0 q() {
        return null;
    }

    @Override // defpackage.mh3
    public final boolean u() {
        return w().u();
    }

    public abstract ld5 v();

    public abstract dk3 w();
}
