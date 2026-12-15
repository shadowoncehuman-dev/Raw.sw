package expo.modules.speech;

import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import expo.modules.notifications.service.NotificationsService;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0001.B9\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\r\u001a\u0006\u0012\u0002\b\u00030\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0010J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0012JL\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0010J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010!\u0012\u0004\b#\u0010$\u001a\u0004\b\"\u0010\u0010R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010%\u0012\u0004\b'\u0010$\u001a\u0004\b&\u0010\u0012R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010%\u0012\u0004\b)\u0010$\u001a\u0004\b(\u0010\u0012R\"\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010!\u0012\u0004\b+\u0010$\u001a\u0004\b*\u0010\u0010R\"\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010%\u0012\u0004\b-\u0010$\u001a\u0004\b,\u0010\u0012¨\u0006/"},
    d2 = {"Lexpo/modules/speech/SpeechOptions;", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "", "language", "", "pitch", "rate", "voice", "volume", "<init>", "(Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;)V", "Lzy4;", "getIntrospectionData", "()Lzy4;", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Float;", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;)Lexpo/modules/speech/SpeechOptions;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLanguage", "getLanguage$annotations", "()V", "Ljava/lang/Float;", "getPitch", "getPitch$annotations", "getRate", "getRate$annotations", "getVoice", "getVoice$annotations", "getVolume", "getVolume$annotations", "lu6", "expo-speech_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final /* data */ class SpeechOptions implements Record, az4 {
    public String language;
    public Float pitch;
    public Float rate;
    public String voice;
    public Float volume;

    public SpeechOptions(String str, Float f, Float f2, String str2, Float f3) {
        this.language = str;
        this.pitch = f;
        this.rate = f2;
        this.voice = str2;
        this.volume = f3;
    }

    public static /* synthetic */ SpeechOptions copy$default(SpeechOptions speechOptions, String str, Float f, Float f2, String str2, Float f3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = speechOptions.language;
        }
        if ((i & 2) != 0) {
            f = speechOptions.pitch;
        }
        if ((i & 4) != 0) {
            f2 = speechOptions.rate;
        }
        if ((i & 8) != 0) {
            str2 = speechOptions.voice;
        }
        if ((i & 16) != 0) {
            f3 = speechOptions.volume;
        }
        Float f4 = f3;
        Float f5 = f2;
        return speechOptions.copy(str, f, f5, str2, f4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Float getPitch() {
        return this.pitch;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Float getRate() {
        return this.rate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getVoice() {
        return this.voice;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Float getVolume() {
        return this.volume;
    }

    public final SpeechOptions copy(String language, Float pitch, Float rate, String voice, Float volume) {
        return new SpeechOptions(language, pitch, rate, voice, volume);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpeechOptions)) {
            return false;
        }
        SpeechOptions speechOptions = (SpeechOptions) other;
        return t73.d(this.language, speechOptions.language) && t73.d(this.pitch, speechOptions.pitch) && t73.d(this.rate, speechOptions.rate) && t73.d(this.voice, speechOptions.voice) && t73.d(this.volume, speechOptions.volume);
    }

    public zy4 getIntrospectionData() {
        return lu6.a;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final Float getPitch() {
        return this.pitch;
    }

    public final Float getRate() {
        return this.rate;
    }

    public final String getVoice() {
        return this.voice;
    }

    public final Float getVolume() {
        return this.volume;
    }

    public int hashCode() {
        String str = this.language;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Float f = this.pitch;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.rate;
        int iHashCode3 = (iHashCode2 + (f2 == null ? 0 : f2.hashCode())) * 31;
        String str2 = this.voice;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f3 = this.volume;
        return iHashCode4 + (f3 != null ? f3.hashCode() : 0);
    }

    public String toString() {
        return "SpeechOptions(language=" + this.language + ", pitch=" + this.pitch + ", rate=" + this.rate + ", voice=" + this.voice + ", volume=" + this.volume + ")";
    }

    @Field
    public static /* synthetic */ void getLanguage$annotations() {
    }

    @Field
    public static /* synthetic */ void getPitch$annotations() {
    }

    @Field
    public static /* synthetic */ void getRate$annotations() {
    }

    @Field
    public static /* synthetic */ void getVoice$annotations() {
    }

    @Field
    public static /* synthetic */ void getVolume$annotations() {
    }
}
