package expo.modules.crypto.aes.records;

import android.util.Base64;
import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import expo.modules.kotlin.types.Either;
import expo.modules.kotlin.types.EitherOfThree;
import java.security.SecureRandom;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0012\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001#B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR4\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u0012\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\u0017\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u0012\u0004\b\u001b\u0010\u0004\u001a\u0004\b\u0019\u0010\u001aR4\u0010\u001e\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u001cj\u0004\u0018\u0001`\u001d8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b\"\u0010\u0004\u001a\u0004\b \u0010!¨\u0006$"}, d2 = {"Lexpo/modules/crypto/aes/records/EncryptOptions;", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "<init>", "()V", "Ljava/security/SecureRandom;", "random", "Ljavax/crypto/spec/GCMParameterSpec;", "gcmParameterSpec$expo_crypto_release", "(Ljava/security/SecureRandom;)Ljavax/crypto/spec/GCMParameterSpec;", "gcmParameterSpec", "Lzy4;", "getIntrospectionData", "()Lzy4;", "Lexpo/modules/kotlin/types/EitherOfThree;", "", "", "", "nonce", "Lexpo/modules/kotlin/types/EitherOfThree;", "getNonce", "()Lexpo/modules/kotlin/types/EitherOfThree;", "getNonce$annotations", "tagLength", "Ljava/lang/Integer;", "getTagLength", "()Ljava/lang/Integer;", "getTagLength$annotations", "Lexpo/modules/kotlin/types/Either;",
    "Lexpo/modules/crypto/aes/BinaryInput;", "additionalData", "Lexpo/modules/kotlin/types/Either;", "getAdditionalData", "()Lexpo/modules/kotlin/types/Either;", "getAdditionalData$annotations", "bs1", "expo-crypto_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EncryptOptions implements Record, az4 {
    public Either<byte[], String> additionalData;
    public EitherOfThree<String, byte[], Integer> nonce;
    public Integer tagLength;

    public final GCMParameterSpec gcmParameterSpec$expo_crypto_release(SecureRandom random) {
        byte[] bArrDecode;
        random.getClass();
        EitherOfThree<String, byte[], Integer> eitherOfThree = this.nonce;
        if (eitherOfThree == null && this.tagLength == null) {
            return null;
        }
        if (eitherOfThree == null) {
            bArrDecode = new byte[12];
            random.nextBytes(bArrDecode);
        } else {
            jz5 jz5Var = iz5.a;
            Class cls = Integer.TYPE;
            jz5Var.b(cls);
            boolean zB = eitherOfThree.b(2);
            EitherOfThree<String, byte[], Integer> eitherOfThree2 = this.nonce;
            if (zB) {
                jz5Var.b(cls);
                eitherOfThree2.getClass();
                bArrDecode = new byte[((Number) eitherOfThree2.a(2)).intValue()];
                random.nextBytes(bArrDecode);
            } else {
                jz5Var.b(String.class);
                eitherOfThree2.getClass();
                boolean zB2 = eitherOfThree2.b(0);
                EitherOfThree<String, byte[], Integer> eitherOfThree3 = this.nonce;
                if (zB2) {
                    jz5Var.b(String.class);
                    eitherOfThree3.getClass();
                    bArrDecode = Base64.decode((String) eitherOfThree3.a(0), 2);
                } else {
                    jz5Var.b(byte[].class);
                    eitherOfThree3.getClass();
                    bArrDecode = (byte[]) eitherOfThree3.a(1);
                }
            }
        }
        Integer num = this.tagLength;
        return new GCMParameterSpec((num != null ? num.intValue() : 16) * 8, bArrDecode);
    }

    public final Either<byte[], String> getAdditionalData() {
        return this.additionalData;
    }

    public zy4 getIntrospectionData() {
        return bs1.a;
    }

    public final EitherOfThree<String, byte[], Integer> getNonce() {
        return this.nonce;
    }

    public final Integer getTagLength() {
        return this.tagLength;
    }

    @Field
    public static /* synthetic */ void getAdditionalData$annotations() {
    }

    @Field
    public static /* synthetic */ void getNonce$annotations() {
    }

    @Field
    public static /* synthetic */ void getTagLength$annotations() {
    }
}
