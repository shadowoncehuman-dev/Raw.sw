package expo.modules.audio;

import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u00014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R*\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\t\u0010\n\u0012\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR(\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0017\u0010\u0004\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R(\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0019\u0010\u001a\u0012\u0004\b\u001f\u0010\u0004\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR(\u0010!\u001a\u00020 8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b!\u0010\"\u0012\u0004\b'\u0010\u0004\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R(\u0010(\u001a\u00020 8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b(\u0010\"\u0012\u0004\b+\u0010\u0004\u001a\u0004\b)\u0010$\"\u0004\b*\u0010&R(\u0010-\u001a\u00020,8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b-\u0010.\u0012\u0004\b3\u0010\u0004\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u00065"}, d2 = {"Lexpo/modules/audio/AudioStreamFileRecordingResult;", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "<init>", "()V", "Lzy4;", "getIntrospectionData", "()Lzy4;", "Ljava/net/URL;", "uri", "Ljava/net/URL;", "getUri", "()Ljava/net/URL;", "setUri", "(Ljava/net/URL;)V", "getUri$annotations", "", "duration", "D", "getDuration", "()D", "setDuration", "(D)V", "getDuration$annotations", "", "size", "J", "getSize", "()J", "setSize", "(J)V", "getSize$annotations", "", "sampleRate", "I", "getSampleRate", "()I", "setSampleRate",
    "(I)V", "getSampleRate$annotations", "channels", "getChannels", "setChannels", "getChannels$annotations", "Lexpo/modules/audio/AudioStreamEncoding;", "encoding", "Lexpo/modules/audio/AudioStreamEncoding;", "getEncoding", "()Lexpo/modules/audio/AudioStreamEncoding;", "setEncoding", "(Lexpo/modules/audio/AudioStreamEncoding;)V", "getEncoding$annotations", "rr", "expo-audio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AudioStreamFileRecordingResult implements Record, az4 {
    public int channels;
    public double duration;
    public AudioStreamEncoding encoding = AudioStreamEncoding.FLOAT32;
    public int sampleRate;
    public long size;
    public URL uri;

    public final int getChannels() {
        return this.channels;
    }

    public final double getDuration() {
        return this.duration;
    }

    public final AudioStreamEncoding getEncoding() {
        return this.encoding;
    }

    public zy4 getIntrospectionData() {
        return rr.a;
    }

    public final int getSampleRate() {
        return this.sampleRate;
    }

    public final long getSize() {
        return this.size;
    }

    public final URL getUri() {
        return this.uri;
    }

    public final void setChannels(int i) {
        this.channels = i;
    }

    public final void setDuration(double d) {
        this.duration = d;
    }

    public final void setEncoding(AudioStreamEncoding audioStreamEncoding) {
        audioStreamEncoding.getClass();
        this.encoding = audioStreamEncoding;
    }

    public final void setSampleRate(int i) {
        this.sampleRate = i;
    }

    public final void setSize(long j) {
        this.size = j;
    }

    public final void setUri(URL url) {
        this.uri = url;
    }

    @Field
    public static /* synthetic */ void getChannels$annotations() {
    }

    @Field
    public static /* synthetic */ void getDuration$annotations() {
    }

    @Field
    public static /* synthetic */ void getEncoding$annotations() {
    }

    @Field
    public static /* synthetic */ void getSampleRate$annotations() {
    }

    @Field
    public static /* synthetic */ void getSize$annotations() {
    }

    @Field
    public static /* synthetic */ void getUri$annotations() {
    }
}
