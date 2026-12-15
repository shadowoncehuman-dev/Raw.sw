package expo.modules.video.records;

import defpackage.u45;
import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import expo.modules.notifications.service.NotificationsService;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u00142\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u0015\u0016B\u0013\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u0013\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0005\u0010\u000e\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0007¨\u0006\u0017"}, d2 = {"Lexpo/modules/video/records/PlaybackError;", "Lexpo/modules/kotlin/records/Record;", "Ljava/io/Serializable;", "Laz4;", "", "message", "<init>", "(Ljava/lang/String;)V", "Lu45;", NotificationsService.EXCEPTION_KEY, "(Lu45;)V", "Lzy4;", "getIntrospectionData", "()Lzy4;", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "setMessage", "getMessage$annotations", "()V", "Companion", "s45", "t45", "expo-video_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class PlaybackError implements Record, Serializable, az4 {
    public static final s45 Companion = new s45();
    public String message;

    /* JADX WARN: Illegal instructions before constructor call */
    public PlaybackError(u45 u45Var) {
        String localizedMessage;
        u45Var.getClass();
        Companion.getClass();
        String localizedMessage2 = u45Var.getLocalizedMessage();
        Throwable cause = u45Var.getCause();
        this("A playback exception has occurred: ".concat(localizedMessage2 + " " + ((cause == null || (localizedMessage = cause.getLocalizedMessage()) == null) ? "" : localizedMessage)));
    }

    public zy4 getIntrospectionData() {
        return t45.a;
    }

    public final String getMessage() {
        return this.message;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    @Field
    public static /* synthetic */ void getMessage$annotations() {
    }

    public PlaybackError(String str) {
        this.message = str;
    }

    public /* synthetic */ PlaybackError(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }

    public PlaybackError() {
        this(null, 1, null);
    }
}
