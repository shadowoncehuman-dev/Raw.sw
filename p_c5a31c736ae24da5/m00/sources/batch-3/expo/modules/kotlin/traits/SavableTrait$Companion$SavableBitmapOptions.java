package expo.modules.kotlin.traits;

import expo.modules.kotlin.records.Record;
import expo.modules.notifications.service.NotificationsService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u001aB\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001b"}, d2 = {"expo/modules/kotlin/traits/SavableTrait$Companion$SavableBitmapOptions", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "", "compression", "<init>", "(I)V", "Lzy4;", "getIntrospectionData", "()Lzy4;", "component1", "()I", "Lexpo/modules/kotlin/traits/SavableTrait$Companion$SavableBitmapOptions;", "copy", "(I)Lexpo/modules/kotlin/traits/SavableTrait$Companion$SavableBitmapOptions;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getCompression", "wc6", "expo-modules-core_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final /* data */ class SavableTrait$Companion$SavableBitmapOptions implements Record, az4 {
    public int compression;

    public /* synthetic */ SavableTrait$Companion$SavableBitmapOptions(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 100 : i);
    }

    public static /* synthetic */ SavableTrait$Companion$SavableBitmapOptions copy$default(SavableTrait$Companion$SavableBitmapOptions savableTrait$Companion$SavableBitmapOptions, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = savableTrait$Companion$SavableBitmapOptions.compression;
        }
        return savableTrait$Companion$SavableBitmapOptions.copy(i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCompression() {
        return this.compression;
    }

    public final SavableTrait$Companion$SavableBitmapOptions copy(int compression) {
        return new SavableTrait$Companion$SavableBitmapOptions(compression);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SavableTrait$Companion$SavableBitmapOptions) && this.compression == ((SavableTrait$Companion$SavableBitmapOptions) other).compression;
    }

    public final int getCompression() {
        return this.compression;
    }

    public zy4 getIntrospectionData() {
        return wc6.a;
    }

    public int hashCode() {
        return Integer.hashCode(this.compression);
    }

    public String toString() {
        return bv0.g("SavableBitmapOptions(compression=", this.compression, ")");
    }

    public SavableTrait$Companion$SavableBitmapOptions(int i) {
        this.compression = i;
    }

    public SavableTrait$Companion$SavableBitmapOptions() {
        this(0, 1, null);
    }
}
