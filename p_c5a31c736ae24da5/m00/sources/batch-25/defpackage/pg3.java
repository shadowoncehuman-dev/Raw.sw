package defpackage;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class pg3 {
    public final /* synthetic */ int a;

    static {
        int i = q02.b;
    }

    public /* synthetic */ pg3(int i) {
        this.a = i;
    }

    public final s3 a(ByteArrayInputStream byteArrayInputStream, q02 q02Var) throws l83 {
        s3 s3Var;
        try {
            int i = byteArrayInputStream.read();
            if (i == -1) {
                s3Var = null;
            } else {
                if ((i & 128) != 0) {
                    i &= 127;
                    int i2 = 7;
                    while (true) {
                        if (i2 < 32) {
                            int i3 = byteArrayInputStream.read();
                            if (i3 == -1) {
                                throw l83.b();
                            }
                            i |= (i3 & 127) << i2;
                            if ((i3 & 128) == 0) {
                                break;
                            }
                            i2 += 7;
                        } else {
                            while (true) {
                                if (i2 >= 64) {
                                    throw new l83("CodedInputStream encountered a malformed varint.");
                                }
                                int i4 = byteArrayInputStream.read();
                                if (i4 == -1) {
                                    throw l83.b();
                                }
                                if ((i4 & 128) == 0) {
                                    break;
                                }
                                i2 += 7;
                            }
                        }
                    }
                }
                rk0 rk0Var = new rk0(new r3(byteArrayInputStream, i));
                s3Var = (s3) b(rk0Var, q02Var);
                try {
                    rk0Var.a(0);
                } catch (l83 e) {
                    e.x = s3Var;
                    throw e;
                }
            }
            if (s3Var == null || s3Var.b()) {
                return s3Var;
            }
            l83 l83Var = new l83(new pl7().getMessage());
            l83Var.x = s3Var;
            throw l83Var;
        } catch (IOException e2) {
            throw new l83(e2.getMessage());
        }
    }

    public final Object b(rk0 rk0Var, q02 q02Var) {
        switch (this.a) {
            case 0:
                return new rg3(rk0Var);
            case 1:
                return new sg3(rk0Var);
            case 2:
                return new ug3(rk0Var, q02Var);
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                return new zg3(rk0Var, q02Var);
            case 4:
                return new yg3(rk0Var);
            case 5:
                return new he5(rk0Var, q02Var);
            case 6:
                return new fe5(rk0Var, q02Var);
            case 7:
                return new ee5(rk0Var, q02Var);
            case 8:
                return new ke5(rk0Var, q02Var);
            case 9:
                return new le5(rk0Var);
            case 10:
                return new ne5(rk0Var, q02Var);
            case 11:
                return new pe5(rk0Var, q02Var);
            case 12:
                return new te5(rk0Var, q02Var);
            case 13:
                return new ve5(rk0Var, q02Var);
            case 14:
                return new ye5(rk0Var, q02Var);
            case 15:
                return new af5(rk0Var, q02Var);
            case 16:
                return new ef5(rk0Var, q02Var);
            case 17:
                return new gf5(rk0Var, q02Var);
            case 18:
                return new if5(rk0Var, q02Var);
            case 19:
                return new mf5(rk0Var, q02Var);
            case 20:
                return new lf5(rk0Var);
            case 21:
                return new nf5(rk0Var);
            case 22:
                return new sf5(rk0Var, q02Var);
            case 23:
                return new qf5(rk0Var, q02Var);
            case 24:
                return new uf5(rk0Var, q02Var);
            case 25:
                return new xf5(rk0Var, q02Var);
            case 26:
                return new yf5(rk0Var, q02Var);
            case 27:
                return new ag5(rk0Var, q02Var);
            case 28:
                return new eg5(rk0Var);
            default:
                return new fg5(rk0Var, q02Var);
        }
    }
}
