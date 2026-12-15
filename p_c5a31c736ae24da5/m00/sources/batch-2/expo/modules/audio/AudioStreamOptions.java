package expo.modules.audio;

import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u001cB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R(\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\t\u0010\n\u0012\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR(\u0010\u0010\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0010\u0010\n\u0012\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR(\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0015\u0010\u0016\u0012\u0004\b\u001b\u0010\u0004\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lexpo/modules/audio/AudioStreamOptions;", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "<init>", "()V", "Lzy4;", "getIntrospectionData", "()Lzy4;", "", "sampleRate", "I", "getSampleRate", "()I", "setSampleRate", "(I)V", "getSampleRate$annotations", "channels", "getChannels", "setChannels", "getChannels$annotations", "Lexpo/modules/audio/AudioStreamEncoding;", "encoding", "Lexpo/modules/audio/AudioStreamEncoding;", "getEncoding", "()Lexpo/modules/audio/AudioStreamEncoding;", "setEncoding", "(Lexpo/modules/audio/AudioStreamEncoding;)V", "getEncoding$annotations", "vr", "expo-audio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AudioStreamOptions implements Record, az4 {
    public int sampleRate = 48000;
    public int channels = 1;
    public AudioStreamEncoding encoding = AudioStreamEncoding.FLOAT32;

    public final int getChannels() {
        return this.channels;
    }

    public final AudioStreamEncoding getEncoding() {
        return this.encoding;
    }

    public zy4 getIntrospectionData() {
        return vr.a;
    }

    public final int getSampleRate() {
        return this.sampleRate;
    }

    public final void setChannels(int i) {
        this.channels = i;
    }

    public final void setEncoding(AudioStreamEncoding audioStreamEncoding) {
        audioStreamEncoding.getClass();
        this.encoding = audioStreamEncoding;
    }

    public final void setSampleRate(int i) {
        this.sampleRate = i;
    }

    @Field
    public static /* synthetic */ void getChannels$annotations() {
    }

    @Field
    public static /* synthetic */ void getEncoding$annotations() {
    }

    @Field
    public static /* synthetic */ void getSampleRate$annotations() {
    }
}
