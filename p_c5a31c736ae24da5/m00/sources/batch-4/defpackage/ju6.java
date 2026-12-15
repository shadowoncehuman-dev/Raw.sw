package defpackage;

import android.os.Bundle;
import android.speech.tts.UtteranceProgressListener;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ju6 extends UtteranceProgressListener {
    public final /* synthetic */ ku6 a;

    public ju6(ku6 ku6Var) {
        this.a = ku6Var;
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public final void onDone(String str) {
        str.getClass();
        this.a.sendEvent("Exponent.speakingDone", ku6.c(str));
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public final void onError(String str) {
        str.getClass();
        this.a.sendEvent("Exponent.speakingError", ku6.c(str));
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public final void onRangeStart(String str, int i, int i2, int i3) {
        str.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("id", str);
        bundle.putInt("charIndex", i);
        bundle.putInt("charLength", i2 - i);
        this.a.sendEvent("Exponent.speakingWillSayNextString", bundle);
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public final void onStart(String str) {
        str.getClass();
        this.a.sendEvent("Exponent.speakingStarted", ku6.c(str));
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public final void onStop(String str, boolean z) {
        str.getClass();
        this.a.sendEvent("Exponent.speakingStopped", ku6.c(str));
    }
}
