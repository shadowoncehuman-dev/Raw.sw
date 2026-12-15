package expo.modules.crypto.aes.records;

import expo.modules.crypto.aes.enums.DataFormat;
import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0001#B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ$\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\u001c\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001d\u0010\rR \u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010 \u0012\u0004\b\"\u0010\u001f\u001a\u0004\b!\u0010\u000f¨\u0006$"}, d2 = {"Lexpo/modules/crypto/aes/records/CiphertextOptions;", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "", "includeTag", "Lexpo/modules/crypto/aes/enums/DataFormat;", "outputFormat", "<init>", "(ZLexpo/modules/crypto/aes/enums/DataFormat;)V", "Lzy4;", "getIntrospectionData", "()Lzy4;", "component1", "()Z", "component2", "()Lexpo/modules/crypto/aes/enums/DataFormat;", "copy", "(ZLexpo/modules/crypto/aes/enums/DataFormat;)Lexpo/modules/crypto/aes/records/CiphertextOptions;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z",
    "getIncludeTag", "getIncludeTag$annotations", "()V", "Lexpo/modules/crypto/aes/enums/DataFormat;", "getOutputFormat", "getOutputFormat$annotations", "vg0", "expo-crypto_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CiphertextOptions implements Record, az4 {
    public boolean includeTag;
    public DataFormat outputFormat;

    public /* synthetic */ CiphertextOptions(boolean z, DataFormat dataFormat, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? DataFormat.BYTES : dataFormat);
    }

    public static /* synthetic */ CiphertextOptions copy$default(CiphertextOptions ciphertextOptions, boolean z, DataFormat dataFormat, int i, Object obj) {
        if ((i & 1) != 0) {
            z = ciphertextOptions.includeTag;
        }
        if ((i & 2) != 0) {
            dataFormat = ciphertextOptions.outputFormat;
        }
        return ciphertextOptions.copy(z, dataFormat);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIncludeTag() {
        return this.includeTag;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DataFormat getOutputFormat() {
        return this.outputFormat;
    }

    public final CiphertextOptions copy(boolean includeTag, DataFormat outputFormat) {
        outputFormat.getClass();
        return new CiphertextOptions(includeTag, outputFormat);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CiphertextOptions)) {
            return false;
        }
        CiphertextOptions ciphertextOptions = (CiphertextOptions) other;
        return this.includeTag == ciphertextOptions.includeTag && this.outputFormat == ciphertextOptions.outputFormat;
    }

    public final boolean getIncludeTag() {
        return this.includeTag;
    }

    public zy4 getIntrospectionData() {
        return vg0.a;
    }

    public final DataFormat getOutputFormat() {
        return this.outputFormat;
    }

    public int hashCode() {
        return this.outputFormat.hashCode() + (Boolean.hashCode(this.includeTag) * 31);
    }

    public String toString() {
        return "CiphertextOptions(includeTag=" + this.includeTag + ", outputFormat=" + this.outputFormat + ")";
    }

    public CiphertextOptions(boolean z, DataFormat dataFormat) {
        dataFormat.getClass();
        this.includeTag = z;
        this.outputFormat = dataFormat;
    }

    public CiphertextOptions() {
        this(false, null, 3, null);
    }

    @Field
    public static /* synthetic */ void getIncludeTag$annotations() {
    }

    @Field
    public static /* synthetic */ void getOutputFormat$annotations() {
    }
}
