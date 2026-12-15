package expo.modules.crypto.aes.objects;

import expo.modules.crypto.aes.enums.KeySize;
import expo.modules.kotlin.sharedobjects.SharedObject;
import java.security.NoSuchAlgorithmException;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lexpo/modules/crypto/aes/objects/EncryptionKey;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "expo-crypto_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EncryptionKey extends SharedObject {
    public final SecretKey A;
    public final KeySize z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EncryptionKey(byte[] bArr) throws f83 {
        super(null);
        Object obj = null;
        al3 al3Var = KeySize.Companion;
        int length = bArr.length;
        al3Var.getClass();
        for (Object obj2 : KeySize.getEntries()) {
            if (((KeySize) obj2).getByteSize() == length) {
                obj = obj2;
                break;
            }
        }
        KeySize keySize = (KeySize) obj;
        if (keySize == null) {
            throw new f83(bv0.g("EncryptionKey cannot be created from bytes of length '", length, "'"));
        }
        this.z = keySize;
        this.A = new SecretKeySpec(bArr, "AES");
    }

    @Override // expo.modules.kotlin.sharedobjects.SharedObject
    public final int q0() {
        return this.z.getByteSize();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EncryptionKey(KeySize keySize) throws NoSuchAlgorithmException {
        super(null);
        keySize.getClass();
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
        keyGenerator.init(keySize.getBitSize());
        this.z = keySize;
        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
        secretKeyGenerateKey.getClass();
        this.A = secretKeyGenerateKey;
    }
}
