package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b75 extends hm5 {
    public final vd7 e;

    public b75(vd7 vd7Var) {
        vd7Var.getClass();
        this.e = vd7Var;
    }

    @Override // defpackage.hm5
    public final boolean S() {
        return false;
    }

    @Override // defpackage.hm5
    public final String V() {
        return "trackSelectionParametersChange";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b75) && t73.d(this.e, ((b75) obj).e);
    }

    public final int hashCode() {
        return this.e.hashCode();
    }

    public final String toString() {
        return "TrackSelectionParametersChanged(trackSelectionParameters=" + this.e + ")";
    }
}
