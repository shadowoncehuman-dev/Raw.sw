package defpackage;

import android.util.Base64;
import android.util.Log;
import java.security.Signature;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kk0 {
    public final String a;
    public final Map b;
    public final boolean c;
    public final boolean d;
    public final z47 e;
    public final z47 f;

    public kk0(String str, Map map, boolean z, boolean z2) {
        str.getClass();
        this.a = str;
        this.b = map;
        this.c = z;
        this.d = z2;
        final int i = 0;
        this.e = new z47(new pj2(this) { // from class: jk0
            public final /* synthetic */ kk0 y;

            {
                this.y = this;
            }

            public final Object invoke() throws Exception {
                String str2;
                int i2 = i;
                kk0 kk0Var = this.y;
                switch (i2) {
                    case 0:
                        Map map2 = kk0Var.b;
                        String str3 = map2 != null ? (String) map2.get("alg") : null;
                        ik0.x.getClass();
                        if (t73.d(str3, "rsa-v1_5-sha256") || str3 == null) {
                            return ik0.y;
                        }
                        throw new Exception("Invalid code signing algorithm name: ".concat(str3));
                    default:
                        Map map3 = kk0Var.b;
                        return (map3 == null || (str2 = (String) map3.get("keyid")) == null) ? "root" : str2;
                }
            }
        });
        final int i2 = 1;
        this.f = new z47(new pj2(this) { // from class: jk0
            public final /* synthetic */ kk0 y;

            {
                this.y = this;
            }

            public final Object invoke() throws Exception {
                String str2;
                int i3 = i2;
                kk0 kk0Var = this.y;
                switch (i3) {
                    case 0:
                        Map map2 = kk0Var.b;
                        String str3 = map2 != null ? (String) map2.get("alg") : null;
                        ik0.x.getClass();
                        if (t73.d(str3, "rsa-v1_5-sha256") || str3 == null) {
                            return ik0.y;
                        }
                        throw new Exception("Invalid code signing algorithm name: ".concat(str3));
                    default:
                        Map map3 = kk0Var.b;
                        return (map3 == null || (str2 = (String) map3.get("keyid")) == null) ? "root" : str2;
                }
            }
        });
    }

    public final jp6 a(byte[] bArr, String str, String str2) throws Exception {
        d68 d68Var;
        if (str == null) {
            if (this.d) {
                return new jp6(kr7.z, null);
            }
            throw new Exception("No expo-signature header specified");
        }
        Map map = (Map) new d68(str).E().y;
        ps3 ps3Var = (ps3) map.get("sig");
        ps3 ps3Var2 = (ps3) map.get("keyid");
        ps3 ps3Var3 = (ps3) map.get("alg");
        if (!(ps3Var instanceof c17)) {
            throw new Exception("Structured field sig not found in expo-signature header");
        }
        String str3 = ((c17) ps3Var).x;
        String str4 = ps3Var2 instanceof c17 ? ((c17) ps3Var2).x : "root";
        String str5 = ps3Var3 instanceof c17 ? ((c17) ps3Var3).x : null;
        str3.getClass();
        str4.getClass();
        ik0.x.getClass();
        if (!t73.d(str5, "rsa-v1_5-sha256") && str5 != null) {
            throw new Exception("Invalid code signing algorithm name: ".concat(str5));
        }
        boolean z = this.c;
        String str6 = this.a;
        if (z) {
            if (str2 == null) {
                str2 = "";
            }
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (true) {
                int iQ0 = m17.q0(str2, "-----BEGIN CERTIFICATE-----", i, false, 4);
                int iQ1 = m17.q0(str2, "-----END CERTIFICATE-----", i, false, 4);
                if (iQ0 == -1 || iQ1 == -1) {
                    break;
                }
                i = iQ1 + 25;
                arrayList.add(str2.substring(iQ0, i));
            }
            d68Var = new d68(gl0.O0(arrayList, str6));
        } else {
            if (!str4.equals((String) this.f.getValue())) {
                throw new Exception(dr0.j("Key with keyid=", str4, " from signature not found in client configuration"));
            }
            ik0 ik0Var = (ik0) this.e.getValue();
            ik0 ik0Var2 = ik0.y;
            if (ik0Var2 != ik0Var) {
                Log.i("CodeSigning", "Key with alg=" + ik0Var2 + " from signature does not match client configuration algorithm, continuing");
            }
            d68Var = new d68(hl0.S(str6));
        }
        z47 z47Var = (z47) d68Var.z;
        Signature signature = Signature.getInstance("SHA256withRSA");
        signature.initVerify(((X509Certificate) z47Var.getValue()).getPublicKey());
        signature.update(bArr);
        return new jp6(signature.verify(Base64.decode(str3, 0)) ? kr7.x : kr7.y, zj4.r((X509Certificate) z47Var.getValue()));
    }
}
