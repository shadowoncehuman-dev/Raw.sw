package defpackage;

import com.facebook.react.bridge.ReactApplicationContext;
import java.io.IOException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.util.List;
import kotlin.Unit;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class th6 implements pj2 {
    public final /* synthetic */ int x;
    public final Object y;

    public /* synthetic */ th6(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    public final Object invoke() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case 0:
                wh6 wh6Var = (wh6) obj;
                ReactApplicationContext reactApplicationContextG = wh6Var.g();
                uf4 uf4Var = wh6Var.getAppContext().a;
                uf4Var.getClass();
                wq6 wq6Var = new wq6();
                wq6Var.y = reactApplicationContextG;
                wq6Var.z = uf4Var;
                wh6Var.d = wq6Var;
                wh6Var.g();
                to4 to4Var = wh6Var.a;
                to4Var.getClass();
                k66 k66Var = new k66();
                k66Var.x = to4Var;
                new SecureRandom();
                wh6Var.c = k66Var;
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                keyStore.load(null);
                wh6Var.b = keyStore;
                return Unit.INSTANCE;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                ((ku6) obj).a().shutdown();
                return Unit.INSTANCE;
            case 2:
                return lq7.K((ai7) ((xy6) obj).b);
            case 3:
                return new ji7(((ji7) obj).a);
            case 4:
                k27 k27Var = (k27) obj;
                return k27Var.i(l70.n(k27Var.b, null, 3));
            case 5:
                return au1.c(zt1.V, new String[]{((dz6) obj).toString()});
            default:
                return (List) ((as7) obj).J.getValue();
        }
    }
}
