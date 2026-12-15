package expo.modules.video.records;

import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import expo.modules.notifications.service.NotificationsService;
import expo.modules.video.enums.FullscreenOrientation;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001(B%\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u001f\u0012\u0004\b!\u0010\"\u001a\u0004\b \u0010\u000fR \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010#\u0012\u0004\b%\u0010\"\u001a\u0004\b$\u0010\u0011R \u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u001f\u0012\u0004\b'\u0010\"\u001a\u0004\b&\u0010\u000f¨\u0006)"}, d2 = {"Lexpo/modules/video/records/FullscreenOptions;", "Lexpo/modules/kotlin/records/Record;", "Ljava/io/Serializable;", "Laz4;", "", "enable", "Lexpo/modules/video/enums/FullscreenOrientation;", "orientation", "autoExitOnRotate", "<init>", "(ZLexpo/modules/video/enums/FullscreenOrientation;Z)V",
    "Lzy4;", "getIntrospectionData", "()Lzy4;", "component1", "()Z", "component2", "()Lexpo/modules/video/enums/FullscreenOrientation;", "component3", "copy", "(ZLexpo/modules/video/enums/FullscreenOrientation;Z)Lexpo/modules/video/records/FullscreenOptions;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getEnable", "getEnable$annotations", "()V", "Lexpo/modules/video/enums/FullscreenOrientation;", "getOrientation", "getOrientation$annotations", "getAutoExitOnRotate", "getAutoExitOnRotate$annotations", "kj2", "expo-video_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final /* data */ class FullscreenOptions implements Record, Serializable, az4 {
    public boolean autoExitOnRotate;
    public boolean enable;
    public FullscreenOrientation orientation;

    public /* synthetic */ FullscreenOptions(boolean z, FullscreenOrientation fullscreenOrientation, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? FullscreenOrientation.DEFAULT : fullscreenOrientation, (i & 4) != 0 ? false : z2);
    }

    public static /* synthetic */ FullscreenOptions copy$default(FullscreenOptions fullscreenOptions, boolean z, FullscreenOrientation fullscreenOrientation, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = fullscreenOptions.enable;
        }
        if ((i & 2) != 0) {
            fullscreenOrientation = fullscreenOptions.orientation;
        }
        if ((i & 4) != 0) {
            z2 = fullscreenOptions.autoExitOnRotate;
        }
        return fullscreenOptions.copy(z, fullscreenOrientation, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnable() {
        return this.enable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FullscreenOrientation getOrientation() {
        return this.orientation;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getAutoExitOnRotate() {
        return this.autoExitOnRotate;
    }

    public final FullscreenOptions copy(boolean enable, FullscreenOrientation orientation, boolean autoExitOnRotate) {
        orientation.getClass();
        return new FullscreenOptions(enable, orientation, autoExitOnRotate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FullscreenOptions)) {
            return false;
        }
        FullscreenOptions fullscreenOptions = (FullscreenOptions) other;
        return this.enable == fullscreenOptions.enable && this.orientation == fullscreenOptions.orientation && this.autoExitOnRotate == fullscreenOptions.autoExitOnRotate;
    }

    public final boolean getAutoExitOnRotate() {
        return this.autoExitOnRotate;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public zy4 getIntrospectionData() {
        return kj2.a;
    }

    public final FullscreenOrientation getOrientation() {
        return this.orientation;
    }

    public int hashCode() {
        return Boolean.hashCode(this.autoExitOnRotate) + ((this.orientation.hashCode() + (Boolean.hashCode(this.enable) * 31)) * 31);
    }

    public String toString() {
        boolean z = this.enable;
        FullscreenOrientation fullscreenOrientation = this.orientation;
        boolean z2 = this.autoExitOnRotate;
        StringBuilder sb = new StringBuilder("FullscreenOptions(enable=");
        sb.append(z);
        sb.append(", orientation=");
        sb.append(fullscreenOrientation);
        sb.append(", autoExitOnRotate=");
        return bv0.k(sb, z2, ")");
    }

    public FullscreenOptions(boolean z, FullscreenOrientation fullscreenOrientation, boolean z2) {
        fullscreenOrientation.getClass();
        this.enable = z;
        this.orientation = fullscreenOrientation;
        this.autoExitOnRotate = z2;
    }

    @Field
    public static /* synthetic */ void getAutoExitOnRotate$annotations() {
    }

    @Field
    public static /* synthetic */ void getEnable$annotations() {
    }

    @Field
    public static /* synthetic */ void getOrientation$annotations() {
    }

    public FullscreenOptions() {
        this(false, null, false, 7, null);
    }
}
