package defpackage;

import android.speech.tts.TextToSpeech;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class eu6 implements TextToSpeech.OnInitListener {
    public final /* synthetic */ ku6 a;

    public /* synthetic */ eu6(ku6 ku6Var) {
        this.a = ku6Var;
    }

    @Override // android.speech.tts.TextToSpeech.OnInitListener
    public final void onInit(int i) {
        ku6 ku6Var = this.a;
        if (i != 0) {
            synchronized (ku6Var) {
                try {
                    ku6Var.c = fu6.z;
                    Iterator it = ku6Var.b.iterator();
                    while (it.hasNext()) {
                        ((cd5) it.next()).f(dr1.x);
                    }
                    Iterator it2 = ku6Var.a.iterator();
                    while (it2.hasNext()) {
                        ku6Var.sendEvent("Exponent.speakingError", ku6.c(((gu6) it2.next()).a));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        synchronized (ku6Var) {
            try {
                ku6Var.c = fu6.y;
                TextToSpeech textToSpeech = ku6Var.e;
                textToSpeech.getClass();
                textToSpeech.setOnUtteranceProgressListener(new ju6(ku6Var));
                for (gu6 gu6Var : ku6Var.a) {
                    ku6Var.d(gu6Var.a, gu6Var.b, gu6Var.c);
                }
                Iterator it3 = ku6Var.b.iterator();
                while (it3.hasNext()) {
                    ((cd5) it3.next()).f(ku6Var.b());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
