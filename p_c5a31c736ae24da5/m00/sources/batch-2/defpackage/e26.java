package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e26 extends g26 implements z11 {
    public final ji6 E;

    public e26(ue2 ue2Var, e33 e33Var, ji6 ji6Var, ArrayList arrayList, List list, List list2) {
        super(ue2Var, e33Var, ji6Var, arrayList, list, list2);
        this.E = ji6Var;
    }

    @Override // defpackage.z11
    public final boolean A() {
        return this.E.i();
    }

    @Override // defpackage.z11
    public final long D() {
        return this.E.d;
    }

    @Override // defpackage.z11
    public final long E(long j) {
        return this.E.d(j);
    }

    @Override // defpackage.z11
    public final long F(long j, long j2) {
        return this.E.b(j, j2);
    }

    @Override // defpackage.g26
    public final String a() {
        return null;
    }

    @Override // defpackage.z11
    public final long c(long j) {
        return this.E.g(j);
    }

    @Override // defpackage.g26
    public final rl5 d() {
        return null;
    }

    @Override // defpackage.z11
    public final long g(long j, long j2) {
        return this.E.e(j, j2);
    }

    @Override // defpackage.z11
    public final long j(long j, long j2) {
        return this.E.c(j, j2);
    }

    @Override // defpackage.z11
    public final long l(long j, long j2) {
        ji6 ji6Var = this.E;
        if (ji6Var.f != null) {
            return -9223372036854775807L;
        }
        long jB = ji6Var.b(j, j2) + ji6Var.c(j, j2);
        return (ji6Var.e(jB, j) + ji6Var.g(jB)) - ji6Var.i;
    }

    @Override // defpackage.z11
    public final rl5 m(long j) {
        return this.E.h(this, j);
    }

    @Override // defpackage.z11
    public final long s(long j, long j2) {
        return this.E.f(j, j2);
    }

    @Override // defpackage.g26
    public final z11 b() {
        return this;
    }
}
