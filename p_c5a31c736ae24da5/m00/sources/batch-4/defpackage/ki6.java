package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ki6 extends ji6 {
    public final List j;

    public ki6(rl5 rl5Var, long j, long j2, long j3, long j4, List list, long j5, List list2, long j6, long j7) {
        super(rl5Var, j, j2, j3, j4, list, j5, j6, j7);
        this.j = list2;
    }

    @Override // defpackage.ji6
    public final long d(long j) {
        return this.j.size();
    }

    @Override // defpackage.ji6
    public final rl5 h(e26 e26Var, long j) {
        return (rl5) this.j.get((int) (j - this.d));
    }

    @Override // defpackage.ji6
    public final boolean i() {
        return true;
    }
}
