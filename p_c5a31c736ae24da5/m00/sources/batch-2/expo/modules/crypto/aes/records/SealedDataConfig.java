package expo.modules.crypto.aes.records;

import defpackage.dr0;
import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u001fB\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u0006\u0012\u0002\b\u00030\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ$\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0013\u0010\fJ\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\u0019\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001a\u0010\fR \u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0019\u0012\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001d\u0010\f¨\u0006 "}, d2 = {"Lexpo/modules/crypto/aes/records/SealedDataConfig;", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "", "ivLength", "tagLength", "<init>", "(II)V", "Lzy4;", "getIntrospectionData", "()Lzy4;", "component1", "()I", "component2", "copy", "(II)Lexpo/modules/crypto/aes/records/SealedDataConfig;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getIvLength", "getIvLength$annotations", "()V", "getTagLength", "getTagLength$annotations", "ug6", "expo-crypto_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SealedDataConfig implements Record, az4 {
    public int ivLength;
    public int tagLength;

    public /* synthetic */ SealedDataConfig(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 12 : i, (i3 & 2) != 0 ? 16 : i2);
    }

    public static /* synthetic */ SealedDataConfig copy$default(SealedDataConfig sealedDataConfig, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = sealedDataConfig.ivLength;
        }
        if ((i3 & 2) != 0) {
            i2 = sealedDataConfig.tagLength;
        }
        return sealedDataConfig.copy(i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIvLength() {
        return this.ivLength;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTagLength() {
        return this.tagLength;
    }

    public final SealedDataConfig copy(int ivLength, int tagLength) {
        return new SealedDataConfig(ivLength, tagLength);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SealedDataConfig)) {
            return false;
        }
        SealedDataConfig sealedDataConfig = (SealedDataConfig) other;
        return this.ivLength == sealedDataConfig.ivLength && this.tagLength == sealedDataConfig.tagLength;
    }

    public zy4 getIntrospectionData() {
        return ug6.a;
    }

    public final int getIvLength() {
        return this.ivLength;
    }

    public final int getTagLength() {
        return this.tagLength;
    }

    public int hashCode() {
        return Integer.hashCode(this.tagLength) + (Integer.hashCode(this.ivLength) * 31);
    }

    public String toString() {
        return dr0.f(this.ivLength, "SealedDataConfig(ivLength=", this.tagLength, ", tagLength=", ")");
    }

    public SealedDataConfig(int i, int i2) {
        this.ivLength = i;
        this.tagLength = i2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SealedDataConfig() {
        int i = 0;
        this(i, i, 3, null);
    }

    @Field
    public static /* synthetic */ void getIvLength$annotations() {
    }

    @Field
    public static /* synthetic */ void getTagLength$annotations() {
    }
}
