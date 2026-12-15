package expo.modules.audio;

import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001 B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\r\u001a\u0006\u0012\u0002\b\u00030\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\u000f\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0014\u0012\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\u0018\u0012\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u0019\u0010\u001aR \u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u000f\u0012\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u001c\u0010\u0011R \u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010\u000f\u0012\u0004\b\u001f\u0010\u0013\u001a\u0004\b\u001e\u0010\u0011¨\u0006!"}, d2 = {"Lexpo/modules/audio/AudioMode;", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "", "shouldPlayInBackground", "shouldRouteThroughEarpiece", "Lexpo/modules/audio/InterruptionMode;", "interruptionMode", "allowsBackgroundRecording", "playsInSilentMode", "<init>", "(ZLjava/lang/Boolean;Lexpo/modules/audio/InterruptionMode;ZZ)V", "Lzy4;", "getIntrospectionData", "()Lzy4;", "Z", "getShouldPlayInBackground", "()Z", "getShouldPlayInBackground$annotations", "()V", "Ljava/lang/Boolean;", "getShouldRouteThroughEarpiece", "()Ljava/lang/Boolean;", "getShouldRouteThroughEarpiece$annotations", "Lexpo/modules/audio/InterruptionMode;",
    "getInterruptionMode", "()Lexpo/modules/audio/InterruptionMode;", "getInterruptionMode$annotations", "getAllowsBackgroundRecording", "getAllowsBackgroundRecording$annotations", "getPlaysInSilentMode", "getPlaysInSilentMode$annotations", "vo", "expo-audio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AudioMode implements Record, az4 {
    public boolean allowsBackgroundRecording;
    public InterruptionMode interruptionMode;
    public boolean playsInSilentMode;
    public boolean shouldPlayInBackground;
    public Boolean shouldRouteThroughEarpiece;

    public /* synthetic */ AudioMode(boolean z, Boolean bool, InterruptionMode interruptionMode, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, bool, interruptionMode, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? true : z3);
    }

    public final boolean getAllowsBackgroundRecording() {
        return this.allowsBackgroundRecording;
    }

    public final InterruptionMode getInterruptionMode() {
        return this.interruptionMode;
    }

    public zy4 getIntrospectionData() {
        return vo.a;
    }

    public final boolean getPlaysInSilentMode() {
        return this.playsInSilentMode;
    }

    public final boolean getShouldPlayInBackground() {
        return this.shouldPlayInBackground;
    }

    public final Boolean getShouldRouteThroughEarpiece() {
        return this.shouldRouteThroughEarpiece;
    }

    public AudioMode(boolean z, Boolean bool, InterruptionMode interruptionMode, boolean z2, boolean z3) {
        this.shouldPlayInBackground = z;
        this.shouldRouteThroughEarpiece = bool;
        this.interruptionMode = interruptionMode;
        this.allowsBackgroundRecording = z2;
        this.playsInSilentMode = z3;
    }

    @Field
    public static /* synthetic */ void getAllowsBackgroundRecording$annotations() {
    }

    @Field
    public static /* synthetic */ void getInterruptionMode$annotations() {
    }

    @Field
    public static /* synthetic */ void getPlaysInSilentMode$annotations() {
    }

    @Field
    public static /* synthetic */ void getShouldPlayInBackground$annotations() {
    }

    @Field
    public static /* synthetic */ void getShouldRouteThroughEarpiece$annotations() {
    }
}
