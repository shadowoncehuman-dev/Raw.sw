package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a9 implements w21 {
    public CipherInputStream A;
    public final w21 x;
    public final byte[] y;
    public final byte[] z;

    public a9(w21 w21Var, byte[] bArr, byte[] bArr2) {
        this.x = w21Var;
        this.y = bArr;
        this.z = bArr2;
    }

    @Override // defpackage.w21
    public final Uri b() {
        return this.x.b();
    }

    @Override // defpackage.w21
    public final void close() {
        if (this.A != null) {
            this.A = null;
            this.x.close();
        }
    }

    @Override // defpackage.w21
    public final long e(f31 f31Var) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                cipher.init(2, new SecretKeySpec(this.y, "AES"), new IvParameterSpec(this.z));
                a31 a31Var = new a31(this.x, f31Var);
                this.A = new CipherInputStream(a31Var, cipher);
                a31Var.e();
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                c82.o(e);
                return 0L;
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
            c82.o(e2);
            return 0L;
        }
    }

    @Override // defpackage.w21
    public final Map q() {
        return this.x.q();
    }

    @Override // defpackage.o21
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        this.A.getClass();
        int i3 = this.A.read(bArr, i, i2);
        if (i3 < 0) {
            return -1;
        }
        return i3;
    }

    @Override // defpackage.w21
    public final void w(h71 h71Var) {
        h71Var.getClass();
        this.x.w(h71Var);
    }
}
