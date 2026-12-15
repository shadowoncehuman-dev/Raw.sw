package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tz1 {
    public final ge3 a;

    public /* synthetic */ tz1(ge3 ge3Var) {
        this.a = ge3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [ge3] */
    /* JADX WARN: Type inference failed for: r3v1, types: [md3] */
    /* JADX WARN: Type inference failed for: r3v5, types: [md3] */
    public static final md3 a(ge3 ge3Var, String str) {
        for (String str2 : m17.D0(str, new String[]{"."}, 6)) {
            ge3 ge3Var2 = ge3Var instanceof ge3 ? (ge3) ge3Var : null;
            if (ge3Var2 == null || (ge3Var = (md3) ge3Var2.get(str2)) == 0) {
                return null;
            }
        }
        return ge3Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tz1) {
            return this.a.equals(((tz1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.x.hashCode();
    }

    public final String toString() {
        return "ExpoManifest(rawManifest=" + this.a + ")";
    }
}
