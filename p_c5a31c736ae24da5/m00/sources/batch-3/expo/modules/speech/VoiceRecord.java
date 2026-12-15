package expo.modules.speech;

import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import expo.modules.notifications.service.NotificationsService;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0001*B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJ8\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000fJ\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\u001f\u0012\u0004\b!\u0010\"\u001a\u0004\b \u0010\u000fR \u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u001f\u0012\u0004\b$\u0010\"\u001a\u0004\b#\u0010\u000fR \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010%\u0012\u0004\b'\u0010\"\u001a\u0004\b&\u0010\u0012R \u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u001f\u0012\u0004\b)\u0010\"\u001a\u0004\b(\u0010\u000f¨\u0006+"}, d2 = {"Lexpo/modules/speech/VoiceRecord;",
    "Lexpo/modules/kotlin/records/Record;", "Laz4;", "", NotificationsService.IDENTIFIER_KEY, "name", "Lexpo/modules/speech/VoiceQuality;", "quality", "language", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lexpo/modules/speech/VoiceQuality;Ljava/lang/String;)V", "Lzy4;", "getIntrospectionData", "()Lzy4;", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lexpo/modules/speech/VoiceQuality;", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Lexpo/modules/speech/VoiceQuality;Ljava/lang/String;)Lexpo/modules/speech/VoiceRecord;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getIdentifier", "getIdentifier$annotations", "()V", "getName", "getName$annotations", "Lexpo/modules/speech/VoiceQuality;", "getQuality", "getQuality$annotations", "getLanguage", "getLanguage$annotations", "c08", "expo-speech_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final /* data */ class VoiceRecord implements Record, az4 {
    public String identifier;
    public String language;
    public String name;
    public VoiceQuality quality;

    public VoiceRecord(String str, String str2, VoiceQuality voiceQuality, String str3) {
        str.getClass();
        str2.getClass();
        voiceQuality.getClass();
        str3.getClass();
        this.identifier = str;
        this.name = str2;
        this.quality = voiceQuality;
        this.language = str3;
    }

    public static /* synthetic */ VoiceRecord copy$default(VoiceRecord voiceRecord, String str, String str2, VoiceQuality voiceQuality, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = voiceRecord.identifier;
        }
        if ((i & 2) != 0) {
            str2 = voiceRecord.name;
        }
        if ((i & 4) != 0) {
            voiceQuality = voiceRecord.quality;
        }
        if ((i & 8) != 0) {
            str3 = voiceRecord.language;
        }
        return voiceRecord.copy(str, str2, voiceQuality, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIdentifier() {
        return this.identifier;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final VoiceQuality getQuality() {
        return this.quality;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    public final VoiceRecord copy(String identifier, String name, VoiceQuality quality, String language) {
        identifier.getClass();
        name.getClass();
        quality.getClass();
        language.getClass();
        return new VoiceRecord(identifier, name, quality, language);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoiceRecord)) {
            return false;
        }
        VoiceRecord voiceRecord = (VoiceRecord) other;
        return t73.d(this.identifier, voiceRecord.identifier) && t73.d(this.name, voiceRecord.name) && this.quality == voiceRecord.quality && t73.d(this.language, voiceRecord.language);
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public zy4 getIntrospectionData() {
        return c08.a;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final String getName() {
        return this.name;
    }

    public final VoiceQuality getQuality() {
        return this.quality;
    }

    public int hashCode() {
        return this.language.hashCode() + ((this.quality.hashCode() + dr0.c(this.identifier.hashCode() * 31, 31, this.name)) * 31);
    }

    public String toString() {
        String str = this.identifier;
        String str2 = this.name;
        VoiceQuality voiceQuality = this.quality;
        String str3 = this.language;
        StringBuilder sbO = dr0.o("VoiceRecord(identifier=", str, ", name=", str2, ", quality=");
        sbO.append(voiceQuality);
        sbO.append(", language=");
        sbO.append(str3);
        sbO.append(")");
        return sbO.toString();
    }

    @Field
    public static /* synthetic */ void getIdentifier$annotations() {
    }

    @Field
    public static /* synthetic */ void getLanguage$annotations() {
    }

    @Field
    public static /* synthetic */ void getName$annotations() {
    }

    @Field
    public static /* synthetic */ void getQuality$annotations() {
    }
}
