package expo.modules.updates.reloadscreen;

import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import expo.modules.notifications.service.NotificationsService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0001(B+\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J4\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0011J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\u001e\u0012\u0004\b \u0010!\u001a\u0004\b\u001f\u0010\u000fR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010\"\u0012\u0004\b$\u0010!\u001a\u0004\b#\u0010\u0011R\"\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010%\u0012\u0004\b'\u0010!\u001a\u0004\b&\u0010\u0013¨\u0006)"}, d2 = {"Lexpo/modules/updates/reloadscreen/SpinnerOptions;", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "", "enabled", "", "color", "Lexpo/modules/updates/reloadscreen/SpinnerSize;",
    "size", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Lexpo/modules/updates/reloadscreen/SpinnerSize;)V", "Lzy4;", "getIntrospectionData", "()Lzy4;", "component1", "()Ljava/lang/Boolean;", "component2", "()Ljava/lang/String;", "component3", "()Lexpo/modules/updates/reloadscreen/SpinnerSize;", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Lexpo/modules/updates/reloadscreen/SpinnerSize;)Lexpo/modules/updates/reloadscreen/SpinnerOptions;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "getEnabled", "getEnabled$annotations", "()V", "Ljava/lang/String;", "getColor", "getColor$annotations", "Lexpo/modules/updates/reloadscreen/SpinnerSize;", "getSize", "getSize$annotations", "qu6", "expo-updates_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final /* data */ class SpinnerOptions implements Record, az4 {
    public String color;
    public Boolean enabled;
    public SpinnerSize size;

    public /* synthetic */ SpinnerOptions(Boolean bool, String str, SpinnerSize spinnerSize, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : spinnerSize);
    }

    public static /* synthetic */ SpinnerOptions copy$default(SpinnerOptions spinnerOptions, Boolean bool, String str, SpinnerSize spinnerSize, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = spinnerOptions.enabled;
        }
        if ((i & 2) != 0) {
            str = spinnerOptions.color;
        }
        if ((i & 4) != 0) {
            spinnerSize = spinnerOptions.size;
        }
        return spinnerOptions.copy(bool, str, spinnerSize);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SpinnerSize getSize() {
        return this.size;
    }

    public final SpinnerOptions copy(Boolean enabled, String color, SpinnerSize size) {
        return new SpinnerOptions(enabled, color, size);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpinnerOptions)) {
            return false;
        }
        SpinnerOptions spinnerOptions = (SpinnerOptions) other;
        return t73.d(this.enabled, spinnerOptions.enabled) && t73.d(this.color, spinnerOptions.color) && this.size == spinnerOptions.size;
    }

    public final String getColor() {
        return this.color;
    }

    public final Boolean getEnabled() {
        return this.enabled;
    }

    public zy4 getIntrospectionData() {
        return qu6.a;
    }

    public final SpinnerSize getSize() {
        return this.size;
    }

    public int hashCode() {
        Boolean bool = this.enabled;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.color;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        SpinnerSize spinnerSize = this.size;
        return iHashCode2 + (spinnerSize != null ? spinnerSize.hashCode() : 0);
    }

    public String toString() {
        return "SpinnerOptions(enabled=" + this.enabled + ", color=" + this.color + ", size=" + this.size + ")";
    }

    public SpinnerOptions(Boolean bool, String str, SpinnerSize spinnerSize) {
        this.enabled = bool;
        this.color = str;
        this.size = spinnerSize;
    }

    @Field
    public static /* synthetic */ void getColor$annotations() {
    }

    @Field
    public static /* synthetic */ void getEnabled$annotations() {
    }

    @Field
    public static /* synthetic */ void getSize$annotations() {
    }

    public SpinnerOptions() {
        this(null, null, null, 7, null);
    }
}
