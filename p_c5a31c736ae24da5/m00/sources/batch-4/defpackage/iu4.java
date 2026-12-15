package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@xj6
public final class iu4 {
    public static final hu4 Companion = new hu4();
    public final String a;

    public /* synthetic */ iu4(int i, String str) {
        if (1 == (i & 1)) {
            this.a = str;
        } else {
            f66.C(i, 1, gu4.a.d());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof iu4) && t73.d(this.a, ((iu4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return dr0.j("OTStringValue(stringValue=", this.a, ")");
    }

    public iu4(String str) {
        this.a = str;
    }
}
