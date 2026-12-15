package expo.modules.audio;

import android.os.Build;
import expo.modules.kotlin.types.Enumerable;
import kotlin.enums.EnumEntries;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0000\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u0011\u001a\u00020\u0012R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0013"}, d2 = {"Lexpo/modules/audio/AndroidOutputFormat;", "Lexpo/modules/kotlin/types/Enumerable;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "DEFAULT", "THREE_GP", "MPEG_4", "AMR_NB", "AMR_WB", "AAC_ADTS", "MPEG2TS", "WEBM", "toMediaOutputFormat", "", "expo-audio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum AndroidOutputFormat implements Enumerable {
    DEFAULT("default"),
    THREE_GP("3gp"),
    MPEG_4("mpeg4"),
    AMR_NB("amrnb"),
    AMR_WB("amrwb"),
    AAC_ADTS("aac_adts"),
    MPEG2TS("mpeg2ts"),
    WEBM("webm");

    private static final /* synthetic */ EnumEntries $ENTRIES = lq7.u(values());
    private final String value;

    AndroidOutputFormat(String str) {
        this.value = str;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public final int toMediaOutputFormat() {
        if (Build.VERSION.SDK_INT >= 26 && this == MPEG2TS) {
            return 8;
        }
        switch (oa.a[ordinal()]) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 6;
            case 7:
                return 9;
            default:
                return 0;
        }
    }
}
