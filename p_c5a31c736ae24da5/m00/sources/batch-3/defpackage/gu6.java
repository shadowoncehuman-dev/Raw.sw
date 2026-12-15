package defpackage;

import expo.modules.speech.SpeechOptions;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gu6 {
    public final String a;
    public final String b;
    public final SpeechOptions c;

    public gu6(String str, String str2, SpeechOptions speechOptions) {
        str.getClass();
        speechOptions.getClass();
        this.a = str;
        this.b = str2;
        this.c = speechOptions;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gu6)) {
            return false;
        }
        gu6 gu6Var = (gu6) obj;
        return t73.d(this.a, gu6Var.a) && this.b.equals(gu6Var.b) && t73.d(this.c, gu6Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + dr0.c(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbO = dr0.o("Utterance(id=", this.a, ", text=", this.b, ", options=");
        sbO.append(this.c);
        sbO.append(")");
        return sbO.toString();
    }
}
