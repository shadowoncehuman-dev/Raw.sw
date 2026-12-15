package expo.modules.audio;

import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u001cB7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\u000e\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R \u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u000e\u0012\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0013\u0010\u0010R \u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010\u000e\u0012\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0015\u0010\u0010R \u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\u000e\u0012\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0017\u0010\u0010R\"\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0019\u0012\u0004\b\u001b\u0010\u0012\u001a\u0004\b\b\u0010\u001a¨\u0006\u001d"}, d2 = {"Lexpo/modules/audio/AudioLockScreenOptions;", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "", "showSeekForward", "showSeekBackward", "showNextTrack", "showPreviousTrack", "isLiveStream", "<init>", "(ZZZZLjava/lang/Boolean;)V", "Lzy4;", "getIntrospectionData", "()Lzy4;", "Z", "getShowSeekForward", "()Z", "getShowSeekForward$annotations", "()V", "getShowSeekBackward", "getShowSeekBackward$annotations", "getShowNextTrack", "getShowNextTrack$annotations", "getShowPreviousTrack", "getShowPreviousTrack$annotations", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "isLiveStream$annotations", "so", "expo-audio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AudioLockScreenOptions implements Record, az4 {
    public Boolean isLiveStream;
    public boolean showNextTrack;
    public boolean showPreviousTrack;
    public boolean showSeekBackward;
    public boolean showSeekForward;

    public /* synthetic */ AudioLockScreenOptions(boolean z, boolean z2, boolean z3, boolean z4, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, z2, (i & 4) != 0 ? false : z3, (i & 8) != 0 ? false : z4, (i & 16) != 0 ? null : bool);
    }

    public zy4 getIntrospectionData() {
        return so.a;
    }

    public final boolean getShowNextTrack() {
        return this.showNextTrack;
    }

    public final boolean getShowPreviousTrack() {
        return this.showPreviousTrack;
    }

    public final boolean getShowSeekBackward() {
        return this.showSeekBackward;
    }

    public final boolean getShowSeekForward() {
        return this.showSeekForward;
    }

    /* JADX INFO: renamed from: isLiveStream, reason: from getter */
    public final Boolean getIsLiveStream() {
        return this.isLiveStream;
    }

    public AudioLockScreenOptions(boolean z, boolean z2, boolean z3, boolean z4, Boolean bool) {
        this.showSeekForward = z;
        this.showSeekBackward = z2;
        this.showNextTrack = z3;
        this.showPreviousTrack = z4;
        this.isLiveStream = bool;
    }

    @Field
    public static /* synthetic */ void getShowNextTrack$annotations() {
    }

    @Field
    public static /* synthetic */ void getShowPreviousTrack$annotations() {
    }

    @Field
    public static /* synthetic */ void getShowSeekBackward$annotations() {
    }

    @Field
    public static /* synthetic */ void getShowSeekForward$annotations() {
    }

    @Field
    public static /* synthetic */ void isLiveStream$annotations() {
    }
}
