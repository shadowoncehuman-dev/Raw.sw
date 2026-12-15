package expo.modules.audio;

import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0012B\u001b\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u0006\u0012\u0002\b\u00030\bH\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\u000b\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u000b\u0012\u0004\b\u0011\u0010\u000f\u001a\u0004\b\u0010\u0010\r¨\u0006\u0013"}, d2 = {"Lexpo/modules/audio/RecordOptions;", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "", "atTime", "forDuration", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;)V", "Lzy4;", "getIntrospectionData", "()Lzy4;", "Ljava/lang/Double;", "getAtTime", "()Ljava/lang/Double;", "getAtTime$annotations", "()V", "getForDuration", "getForDuration$annotations", "fw5", "expo-audio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecordOptions implements Record, az4 {
    public Double atTime;
    public Double forDuration;

    public RecordOptions(Double d, Double d2) {
        this.atTime = d;
        this.forDuration = d2;
    }

    public final Double getAtTime() {
        return this.atTime;
    }

    public final Double getForDuration() {
        return this.forDuration;
    }

    public zy4 getIntrospectionData() {
        return fw5.a;
    }

    @Field
    public static /* synthetic */ void getAtTime$annotations() {
    }

    @Field
    public static /* synthetic */ void getForDuration$annotations() {
    }
}
