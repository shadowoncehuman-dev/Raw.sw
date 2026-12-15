package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bb implements fb {
    public final ya x;
    public final ya y;

    public bb(ya yaVar, ya yaVar2) {
        this.x = yaVar;
        this.y = yaVar2;
    }

    @Override // defpackage.fb
    public final tx k0() {
        return new hv6(this.x.h1(), this.y.h1());
    }

    @Override // defpackage.fb
    public final List r0() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // defpackage.fb
    public final boolean t0() {
        return this.x.t0() && this.y.t0();
    }
}
