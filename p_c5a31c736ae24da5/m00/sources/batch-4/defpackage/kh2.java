package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.PackageManager;
import android.os.Bundle;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kh2 implements ar2, fd6, zx7 {
    public ir3 A = null;
    public ba5 B = null;
    public final uf2 x;
    public final yx7 y;
    public final lt1 z;

    public kh2(uf2 uf2Var, yx7 yx7Var, lt1 lt1Var) {
        this.x = uf2Var;
        this.y = yx7Var;
        this.z = lt1Var;
    }

    public final void b(uq3 uq3Var) {
        this.A.d(uq3Var);
    }

    public final void c() throws NoSuchAlgorithmException, SignatureException, PackageManager.NameNotFoundException, x12, IOException, InvalidKeyException, CertificateException, NoSuchProviderException {
        if (this.A == null) {
            this.A = new ir3(this);
            jj2 jj2Var = new jj2(this, new gf4(8, this));
            this.B = new ba5(jj2Var);
            jj2Var.a();
            this.z.run();
        }
    }

    public final ei4 d() {
        Application application;
        uf2 uf2Var = this.x;
        Context applicationContext = uf2Var.V().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        ei4 ei4Var = new ei4(0);
        LinkedHashMap linkedHashMap = ((cx0) ei4Var).a;
        if (application != null) {
            linkedHashMap.put(vx7.d, application);
        }
        linkedHashMap.put(hm5.b, uf2Var);
        linkedHashMap.put(hm5.c, this);
        Bundle bundle = uf2Var.C;
        if (bundle != null) {
            linkedHashMap.put(hm5.d, bundle);
        }
        return ei4Var;
    }

    public final yx7 e() throws NoSuchAlgorithmException, SignatureException, PackageManager.NameNotFoundException, x12, IOException, InvalidKeyException, CertificateException, NoSuchProviderException {
        c();
        return this.y;
    }

    public final d74 h() throws NoSuchAlgorithmException, SignatureException, PackageManager.NameNotFoundException, x12, IOException, InvalidKeyException, CertificateException, NoSuchProviderException {
        c();
        return (d74) this.B.y;
    }

    public final ir3 j() throws NoSuchAlgorithmException, SignatureException, PackageManager.NameNotFoundException, x12, IOException, InvalidKeyException, CertificateException, NoSuchProviderException {
        c();
        return this.A;
    }
}
