package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vs {
    public final String a;
    public final boolean b;
    public final boolean c;

    public vs(String str, boolean z, boolean z2) {
        str.getClass();
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vs)) {
            return false;
        }
        vs vsVar = (vs) obj;
        return t73.d(this.a, vsVar.a) && this.b == vsVar.b && this.c == vsVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + bv0.c(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AuthenticationPromptOptions(authenticationPrompt=");
        sb.append(this.a);
        sb.append(", requireAuthentication=");
        sb.append(this.b);
        sb.append(", requireConfirmation=");
        return bv0.k(sb, this.c, ")");
    }
}
