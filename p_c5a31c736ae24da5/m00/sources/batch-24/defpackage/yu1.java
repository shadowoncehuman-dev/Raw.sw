package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class yu1 extends hv0 {
    public static final /* synthetic */ int A = 0;
    public long x;
    public boolean y;
    public dk z;

    public final boolean D0() {
        dk dkVar = this.z;
        if (dkVar == null) {
            return false;
        }
        vj1 vj1Var = (vj1) (dkVar.isEmpty() ? null : dkVar.removeFirst());
        if (vj1Var == null) {
            return false;
        }
        vj1Var.run();
        return true;
    }

    @Override // defpackage.hv0
    public final hv0 limitedParallelism(int i, String str) {
        u53.g(i);
        return str != null ? new yi4(this, str) : this;
    }

    public final void o0(boolean z) {
        long j = this.x - (z ? 4294967296L : 1L);
        this.x = j;
        if (j <= 0 && this.y) {
            shutdown();
        }
    }

    public final void q0(vj1 vj1Var) {
        dk dkVar = this.z;
        if (dkVar == null) {
            dkVar = new dk();
            this.z = dkVar;
        }
        dkVar.addLast(vj1Var);
    }

    public abstract void shutdown();

    public final void u0(boolean z) {
        this.x = (z ? 4294967296L : 1L) + this.x;
        if (z) {
            return;
        }
        this.y = true;
    }

    public abstract long x0();
}
