package expo.modules.audio;

import expo.modules.kotlin.types.Enumerable;
import kotlin.enums.EnumEntries;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u0010"}, d2 = {"Lexpo/modules/audio/InterruptionMode;", "Lexpo/modules/kotlin/types/Enumerable;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "DO_NOT_MIX", "DO_NOT_MIX_PERSISTENT", "DUCK_OTHERS", "MIX_WITH_OTHERS", "toAudioFocusGain", "", "()Ljava/lang/Integer;", "expo-audio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum InterruptionMode implements Enumerable {
    DO_NOT_MIX("doNotMix"),
    DO_NOT_MIX_PERSISTENT("doNotMixPersistent"),
    DUCK_OTHERS("duckOthers"),
    MIX_WITH_OTHERS("mixWithOthers");

    private static final /* synthetic */ EnumEntries $ENTRIES = lq7.u(values());
    private final String value;

    InterruptionMode(String str) {
        this.value = str;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public final Integer toAudioFocusGain() {
        int i = m73.a[ordinal()];
        if (i == 1) {
            return 1;
        }
        if (i == 2) {
            return 2;
        }
        if (i == 3) {
            return 3;
        }
        if (i == 4) {
            return null;
        }
        c82.b();
        return null;
    }
}
