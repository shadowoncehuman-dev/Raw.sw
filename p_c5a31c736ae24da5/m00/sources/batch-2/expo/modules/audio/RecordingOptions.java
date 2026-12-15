package expo.modules.audio;

import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u0000\n\u0002\b#\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0001UBu\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b \u0010\u001eJ\u0012\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b)\u0010*J\u0012\u0010+\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b+\u0010,J\u0012\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b-\u0010\u001cJ\u0090\u0001\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b" +
    "\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b0\u0010\u001cJ\u0010\u00101\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b1\u00102J\u001a\u00105\u001a\u00020\u000f2\b\u00104\u001a\u0004\u0018\u000103HÖ\u0003¢\u0006\u0004\b5\u00106R \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u00107\u0012\u0004\b9\u0010:\u001a\u0004\b8\u0010\u001cR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010;\u0012\u0004\b=\u0010:\u001a\u0004\b<\u0010\u001eR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010;\u0012\u0004\b?\u0010:\u001a\u0004\b>\u0010\u001eR\"\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010;\u0012\u0004\bA\u0010:\u001a\u0004\b@\u0010\u001eR\"\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010B\u0012\u0004\bD\u0010:\u001a\u0004\bC\u0010\"R\"\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010E\u0012\u0004\bG\u0010:\u001a\u0004\bF\u0010$R\"\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010H\u0012\u0004\bJ\u0010:\u001a\u0004\bI\u0010&R \u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010K\u0012\u0004\bL\u0010:\u001a\u0004\b\u0010\u0010(R\"\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010M\u0012\u0004\bO\u0010:\u001a\u0004\bN\u0010*R\"" +
    "\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010P\u0012\u0004\bR\u0010:\u001a\u0004\bQ\u0010,R\"\u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u00107\u0012\u0004\bT\u0010:\u001a\u0004\bS\u0010\u001c¨\u0006V"}, d2 = {"Lexpo/modules/audio/RecordingOptions;", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "", "extension", "", "sampleRate", "numberOfChannels", "bitRate", "Lexpo/modules/audio/AndroidOutputFormat;", "outputFormat", "Lexpo/modules/audio/AndroidAudioEncoder;", "audioEncoder", "", "maxFileSize", "", "isMeteringEnabled", "Lexpo/modules/audio/RecordingSource;", "audioSource", "Lexpo/modules/audio/RecordingDirectory;", "directory", "fileName", "<init>", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lexpo/modules/audio/AndroidOutputFormat;Lexpo/modules/audio/AndroidAudioEncoder;Ljava/lang/Integer;ZLexpo/modules/audio/RecordingSource;Lexpo/modules/audio/RecordingDirectory;Ljava/lang/String;)V", "Lzy4;", "getIntrospectionData", "()Lzy4;", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Double;", "component3", "component4", "component5", "()Lexpo/modules/audio/AndroidOutputFormat;", "component6", "()Lexpo/modules/audio/AndroidAudioEncoder;", "component7", "()Ljava/lang/Integer;", "component8", "()Z", "component9", "()Lexpo/modules/audio/RecordingSource;", "component10", "()Lexpo/modules/audio/RecordingDirectory;", "component11", "copy", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lexpo/modules/audio/AndroidOutputFormat;Lexpo/modules/audio/AndroidAudioEncoder;Ljava/lang/Integer;ZLexpo/modules/audio/RecordingSource;Lexpo/modules/audio/RecordingDirectory;Ljava/lang/String;)Lexpo/modules/audio/RecordingOptions;", "toString", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getExtension", "getExtension$annotations", "()V", "Ljava/lang/Double;", "getSampleRate", "getSampleRate$annotations", "getNumberOfChannels",
    "getNumberOfChannels$annotations", "getBitRate", "getBitRate$annotations", "Lexpo/modules/audio/AndroidOutputFormat;", "getOutputFormat", "getOutputFormat$annotations", "Lexpo/modules/audio/AndroidAudioEncoder;", "getAudioEncoder", "getAudioEncoder$annotations", "Ljava/lang/Integer;", "getMaxFileSize", "getMaxFileSize$annotations", "Z", "isMeteringEnabled$annotations", "Lexpo/modules/audio/RecordingSource;", "getAudioSource", "getAudioSource$annotations", "Lexpo/modules/audio/RecordingDirectory;", "getDirectory", "getDirectory$annotations", "getFileName", "getFileName$annotations", "gw5", "expo-audio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecordingOptions implements Record, az4 {
    public AndroidAudioEncoder audioEncoder;
    public RecordingSource audioSource;
    public Double bitRate;
    public RecordingDirectory directory;
    public String extension;
    public String fileName;
    public boolean isMeteringEnabled;
    public Integer maxFileSize;
    public Double numberOfChannels;
    public AndroidOutputFormat outputFormat;
    public Double sampleRate;

    public /* synthetic */ RecordingOptions(String str, Double d, Double d2, Double d3, AndroidOutputFormat androidOutputFormat, AndroidAudioEncoder androidAudioEncoder, Integer num, boolean z, RecordingSource recordingSource, RecordingDirectory recordingDirectory, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, d, d2, d3, androidOutputFormat, androidAudioEncoder, num, (i & 128) != 0 ? false : z, recordingSource, recordingDirectory, (i & 1024) != 0 ? null : str2);
    }

    public static /* synthetic */ RecordingOptions copy$default(RecordingOptions recordingOptions, String str, Double d, Double d2, Double d3, AndroidOutputFormat androidOutputFormat, AndroidAudioEncoder androidAudioEncoder, Integer num, boolean z, RecordingSource recordingSource, RecordingDirectory recordingDirectory, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = recordingOptions.extension;
        }
        if ((i & 2) != 0) {
            d = recordingOptions.sampleRate;
        }
        if ((i & 4) != 0) {
            d2 = recordingOptions.numberOfChannels;
        }
        if ((i & 8) != 0) {
            d3 = recordingOptions.bitRate;
        }
        if ((i & 16) != 0) {
            androidOutputFormat = recordingOptions.outputFormat;
        }
        if ((i & 32) != 0) {
            androidAudioEncoder = recordingOptions.audioEncoder;
        }
        if ((i & 64) != 0) {
            num = recordingOptions.maxFileSize;
        }
        if ((i & 128) != 0) {
            z = recordingOptions.isMeteringEnabled;
        }
        if ((i & 256) != 0) {
            recordingSource = recordingOptions.audioSource;
        }
        if ((i & 512) != 0) {
            recordingDirectory = recordingOptions.directory;
        }
        if ((i & 1024) != 0) {
            str2 = recordingOptions.fileName;
        }
        RecordingDirectory recordingDirectory2 = recordingDirectory;
        String str3 = str2;
        boolean z2 = z;
        RecordingSource recordingSource2 = recordingSource;
        AndroidAudioEncoder androidAudioEncoder2 = androidAudioEncoder;
        Integer num2 = num;
        AndroidOutputFormat androidOutputFormat2 = androidOutputFormat;
        Double d4 = d2;
        return recordingOptions.copy(str, d, d4, d3, androidOutputFormat2, androidAudioEncoder2, num2, z2, recordingSource2, recordingDirectory2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getExtension() {
        return this.extension;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final RecordingDirectory getDirectory() {
        return this.directory;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getSampleRate() {
        return this.sampleRate;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getNumberOfChannels() {
        return this.numberOfChannels;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getBitRate() {
        return this.bitRate;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final AndroidOutputFormat getOutputFormat() {
        return this.outputFormat;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AndroidAudioEncoder getAudioEncoder() {
        return this.audioEncoder;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getMaxFileSize() {
        return this.maxFileSize;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsMeteringEnabled() {
        return this.isMeteringEnabled;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final RecordingSource getAudioSource() {
        return this.audioSource;
    }

    public final RecordingOptions copy(String extension, Double sampleRate, Double numberOfChannels, Double bitRate, AndroidOutputFormat outputFormat, AndroidAudioEncoder audioEncoder, Integer maxFileSize, boolean isMeteringEnabled, RecordingSource audioSource, RecordingDirectory directory, String fileName) {
        extension.getClass();
        return new RecordingOptions(extension, sampleRate, numberOfChannels, bitRate, outputFormat, audioEncoder, maxFileSize, isMeteringEnabled, audioSource, directory, fileName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecordingOptions)) {
            return false;
        }
        RecordingOptions recordingOptions = (RecordingOptions) other;
        return t73.d(this.extension, recordingOptions.extension) && t73.d(this.sampleRate, recordingOptions.sampleRate) && t73.d(this.numberOfChannels, recordingOptions.numberOfChannels) && t73.d(this.bitRate, recordingOptions.bitRate) && this.outputFormat == recordingOptions.outputFormat && this.audioEncoder == recordingOptions.audioEncoder && t73.d(this.maxFileSize, recordingOptions.maxFileSize) && this.isMeteringEnabled == recordingOptions.isMeteringEnabled && this.audioSource == recordingOptions.audioSource && this.directory == recordingOptions.directory && t73.d(this.fileName, recordingOptions.fileName);
    }

    public final AndroidAudioEncoder getAudioEncoder() {
        return this.audioEncoder;
    }

    public final RecordingSource getAudioSource() {
        return this.audioSource;
    }

    public final Double getBitRate() {
        return this.bitRate;
    }

    public final RecordingDirectory getDirectory() {
        return this.directory;
    }

    public final String getExtension() {
        return this.extension;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public zy4 getIntrospectionData() {
        return gw5.a;
    }

    public final Integer getMaxFileSize() {
        return this.maxFileSize;
    }

    public final Double getNumberOfChannels() {
        return this.numberOfChannels;
    }

    public final AndroidOutputFormat getOutputFormat() {
        return this.outputFormat;
    }

    public final Double getSampleRate() {
        return this.sampleRate;
    }

    public int hashCode() {
        int iHashCode = this.extension.hashCode() * 31;
        Double d = this.sampleRate;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.numberOfChannels;
        int iHashCode3 = (iHashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.bitRate;
        int iHashCode4 = (iHashCode3 + (d3 == null ? 0 : d3.hashCode())) * 31;
        AndroidOutputFormat androidOutputFormat = this.outputFormat;
        int iHashCode5 = (iHashCode4 + (androidOutputFormat == null ? 0 : androidOutputFormat.hashCode())) * 31;
        AndroidAudioEncoder androidAudioEncoder = this.audioEncoder;
        int iHashCode6 = (iHashCode5 + (androidAudioEncoder == null ? 0 : androidAudioEncoder.hashCode())) * 31;
        Integer num = this.maxFileSize;
        int iC = bv0.c((iHashCode6 + (num == null ? 0 : num.hashCode())) * 31, 31, this.isMeteringEnabled);
        RecordingSource recordingSource = this.audioSource;
        int iHashCode7 = (iC + (recordingSource == null ? 0 : recordingSource.hashCode())) * 31;
        RecordingDirectory recordingDirectory = this.directory;
        int iHashCode8 = (iHashCode7 + (recordingDirectory == null ? 0 : recordingDirectory.hashCode())) * 31;
        String str = this.fileName;
        return iHashCode8 + (str != null ? str.hashCode() : 0);
    }

    public final boolean isMeteringEnabled() {
        return this.isMeteringEnabled;
    }

    public String toString() {
        String str = this.extension;
        Double d = this.sampleRate;
        Double d2 = this.numberOfChannels;
        Double d3 = this.bitRate;
        AndroidOutputFormat androidOutputFormat = this.outputFormat;
        AndroidAudioEncoder androidAudioEncoder = this.audioEncoder;
        Integer num = this.maxFileSize;
        boolean z = this.isMeteringEnabled;
        RecordingSource recordingSource = this.audioSource;
        RecordingDirectory recordingDirectory = this.directory;
        String str2 = this.fileName;
        StringBuilder sb = new StringBuilder("RecordingOptions(extension=");
        sb.append(str);
        sb.append(", sampleRate=");
        sb.append(d);
        sb.append(", numberOfChannels=");
        sb.append(d2);
        sb.append(", bitRate=");
        sb.append(d3);
        sb.append(", outputFormat=");
        sb.append(androidOutputFormat);
        sb.append(", audioEncoder=");
        sb.append(androidAudioEncoder);
        sb.append(", maxFileSize=");
        sb.append(num);
        sb.append(", isMeteringEnabled=");
        sb.append(z);
        sb.append(", audioSource=");
        sb.append(recordingSource);
        sb.append(", directory=");
        sb.append(recordingDirectory);
        sb.append(", fileName=");
        return bv0.j(sb, str2, ")");
    }

    @Field
    public static /* synthetic */ void getAudioEncoder$annotations() {
    }

    @Field
    public static /* synthetic */ void getAudioSource$annotations() {
    }

    @Field
    public static /* synthetic */ void getBitRate$annotations() {
    }

    @Field
    public static /* synthetic */ void getDirectory$annotations() {
    }

    @Field
    public static /* synthetic */ void getExtension$annotations() {
    }

    @Field
    public static /* synthetic */ void getFileName$annotations() {
    }

    @Field
    public static /* synthetic */ void getMaxFileSize$annotations() {
    }

    @Field
    public static /* synthetic */ void getNumberOfChannels$annotations() {
    }

    @Field
    public static /* synthetic */ void getOutputFormat$annotations() {
    }

    @Field
    public static /* synthetic */ void getSampleRate$annotations() {
    }

    @Field
    public static /* synthetic */ void isMeteringEnabled$annotations() {
    }

    public RecordingOptions(String str, Double d, Double d2, Double d3, AndroidOutputFormat androidOutputFormat, AndroidAudioEncoder androidAudioEncoder, Integer num, boolean z, RecordingSource recordingSource, RecordingDirectory recordingDirectory, String str2) {
        str.getClass();
        this.extension = str;
        this.sampleRate = d;
        this.numberOfChannels = d2;
        this.bitRate = d3;
        this.outputFormat = androidOutputFormat;
        this.audioEncoder = androidAudioEncoder;
        this.maxFileSize = num;
        this.isMeteringEnabled = z;
        this.audioSource = recordingSource;
        this.directory = recordingDirectory;
        this.fileName = str2;
    }
}
