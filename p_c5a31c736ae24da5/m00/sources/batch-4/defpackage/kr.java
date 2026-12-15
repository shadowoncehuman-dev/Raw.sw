package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kr extends Exception {
    public final boolean x;

    /* JADX WARN: Illegal instructions before constructor call */
    public kr(int i, int i2, int i3, int i4, ue2 ue2Var, boolean z, jq jqVar) {
        StringBuilder sbN = dr0.n(i, "AudioTrack init failed 0 Config(", i2, ", ", ", ");
        dr0.r(sbN, i3, ", ", i4, ") ");
        sbN.append(ue2Var);
        sbN.append(z ? " (recoverable)" : "");
        super(sbN.toString(), jqVar);
        this.x = z;
    }
}
