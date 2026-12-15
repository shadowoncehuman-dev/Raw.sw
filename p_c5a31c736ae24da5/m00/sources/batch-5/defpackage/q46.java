package defpackage;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class q46 {
    public static final /* synthetic */ int g = 0;
    public final String a;
    public final String b;
    public final String c;
    public final Integer d;
    public final z47 e;
    public final z47 f;

    public q46(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str != null ? Integer.valueOf(str) : null;
        final int i = 0;
        this.e = new z47(new pj2(this) { // from class: p46
            public final /* synthetic */ q46 y;

            {
                this.y = this;
            }

            public final Object invoke() {
                int i2 = i;
                q46 q46Var = this.y;
                switch (i2) {
                    case 0:
                        String str4 = q46Var.b;
                        if (str4 != null) {
                            return ej2.t(str4);
                        }
                        return null;
                    default:
                        String str5 = q46Var.c;
                        if (str5 != null) {
                            return ej2.t(str5);
                        }
                        return null;
                }
            }
        });
        final int i2 = 1;
        this.f = new z47(new pj2(this) { // from class: p46
            public final /* synthetic */ q46 y;

            {
                this.y = this;
            }

            public final Object invoke() {
                int i3 = i2;
                q46 q46Var = this.y;
                switch (i3) {
                    case 0:
                        String str4 = q46Var.b;
                        if (str4 != null) {
                            return ej2.t(str4);
                        }
                        return null;
                    default:
                        String str5 = q46Var.c;
                        if (str5 != null) {
                            return ej2.t(str5);
                        }
                        return null;
                }
            }
        });
    }

    public final JSONObject a() {
        return (JSONObject) this.f.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q46)) {
            return false;
        }
        q46 q46Var = (q46) obj;
        return t73.d(this.a, q46Var.a) && t73.d(this.b, q46Var.b) && t73.d(this.c, q46Var.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return bv0.j(dr0.o("ResponseHeaderData(protocolVersionRaw=", this.a, ", serverDefinedHeadersRaw=", this.b, ", manifestFiltersRaw="), this.c, ")");
    }
}
