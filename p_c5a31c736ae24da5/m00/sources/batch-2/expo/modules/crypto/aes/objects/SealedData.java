package expo.modules.crypto.aes.objects;

import expo.modules.crypto.aes.records.SealedDataConfig;
import expo.modules.kotlin.sharedobjects.SharedObject;
import java.nio.ByteBuffer;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lexpo/modules/crypto/aes/objects/SealedData;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "expo-crypto_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SealedData extends SharedObject {
    public final byte[] A;
    public final SealedDataConfig z;

    public SealedData(SealedDataConfig sealedDataConfig, byte[] bArr) throws p83 {
        super(null);
        this.z = sealedDataConfig;
        this.A = bArr;
        if (bArr.length < sealedDataConfig.getTagLength() + sealedDataConfig.getIvLength()) {
            throw new p83("Invalid SealedData config");
        }
    }

    public final ByteBuffer D0() {
        SealedDataConfig sealedDataConfig = this.z;
        int ivLength = sealedDataConfig.getIvLength();
        byte[] bArr = this.A;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, ivLength, sealedDataConfig.getTagLength() + ((bArr.length - sealedDataConfig.getIvLength()) - sealedDataConfig.getTagLength()));
        byteBufferWrap.getClass();
        return byteBufferWrap;
    }

    @Override // expo.modules.kotlin.sharedobjects.SharedObject
    public final int q0() {
        return this.A.length;
    }

    public SealedData(int i, byte[] bArr, byte[] bArr2) {
        this(new SealedDataConfig(bArr.length, i), zk.n0(bArr, bArr2));
    }
}
