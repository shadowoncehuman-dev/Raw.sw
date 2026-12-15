package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y8 {
    public final /* synthetic */ int a;
    public final boolean b;
    public final String c;

    public /* synthetic */ y8(String str, boolean z, int i) {
        this.a = i;
        this.c = str;
        this.b = z;
    }

    public String toString() {
        switch (this.a) {
            case 0:
                String str = this.c;
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 7);
                sb.append("{");
                sb.append(str);
                sb.append("}");
                sb.append(this.b);
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ y8(boolean z, String str, int i) {
        this.a = i;
        this.b = z;
        this.c = str;
    }
}
