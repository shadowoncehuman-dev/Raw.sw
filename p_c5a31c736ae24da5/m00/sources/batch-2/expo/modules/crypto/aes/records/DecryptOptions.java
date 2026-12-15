package expo.modules.crypto.aes.records;

import expo.modules.crypto.aes.enums.DataFormat;
import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import expo.modules.kotlin.types.Either;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0017B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R \u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010\n\u0012\u0004\b\r\u0010\u0004\u001a\u0004\b\u000b\u0010\fR4\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000ej\u0004\u0018\u0001`\u00118\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u0012\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lexpo/modules/crypto/aes/records/DecryptOptions;", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "<init>", "()V", "Lzy4;", "getIntrospectionData", "()Lzy4;", "Lexpo/modules/crypto/aes/enums/DataFormat;", "output", "Lexpo/modules/crypto/aes/enums/DataFormat;", "getOutput", "()Lexpo/modules/crypto/aes/enums/DataFormat;", "getOutput$annotations", "Lexpo/modules/kotlin/types/Either;", "", "", "Lexpo/modules/crypto/aes/BinaryInput;", "additionalData", "Lexpo/modules/kotlin/types/Either;", "getAdditionalData", "()Lexpo/modules/kotlin/types/Either;", "getAdditionalData$annotations", "o61", "expo-crypto_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DecryptOptions implements Record, az4 {
    public Either<byte[], String> additionalData;
    public DataFormat output = DataFormat.BYTES;

    public final Either<byte[], String> getAdditionalData() {
        return this.additionalData;
    }

    public zy4 getIntrospectionData() {
        return o61.a;
    }

    public final DataFormat getOutput() {
        return this.output;
    }

    @Field
    public static /* synthetic */ void getAdditionalData$annotations() {
    }

    @Field
    public static /* synthetic */ void getOutput$annotations() {
    }
}
