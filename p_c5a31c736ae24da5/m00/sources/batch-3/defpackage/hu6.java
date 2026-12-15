package defpackage;

import android.speech.tts.TextToSpeech;
import expo.modules.notifications.service.NotificationsService;
import expo.modules.speech.SpeechOptions;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hu6 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ ku6 y;

    public /* synthetic */ hu6(ku6 ku6Var, int i) {
        this.x = i;
        this.y = ku6Var;
    }

    public final Object invoke(Object obj) throws du6 {
        int i = this.x;
        ku6 ku6Var = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                ((Object[]) obj).getClass();
                return Boolean.valueOf(ku6Var.a().isSpeaking());
            case NotificationsService.ERROR_CODE /* 1 */:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                cd5 cd5Var = (cd5) objArr[0];
                int iOrdinal = ku6Var.c.ordinal();
                if (iOrdinal == 0) {
                    ku6Var.b.add(cd5Var);
                    return ku6Var.a();
                }
                if (iOrdinal == 1) {
                    cd5Var.f(ku6Var.b());
                    return Unit.INSTANCE;
                }
                if (iOrdinal == 2) {
                    cd5Var.f(dr1.x);
                    return Unit.INSTANCE;
                }
                c82.b();
                return null;
            case 2:
                ((Object[]) obj).getClass();
                ku6Var.a().stop();
                return Unit.INSTANCE;
            default:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                Object obj2 = objArr2[0];
                Object obj3 = objArr2[1];
                SpeechOptions speechOptions = (SpeechOptions) objArr2[2];
                String str = (String) obj3;
                String str2 = (String) obj2;
                if (str.length() > TextToSpeech.getMaxSpeechInputLength()) {
                    throw new du6(pa3.g(TextToSpeech.getMaxSpeechInputLength(), "Speech input text is too long! Limit of input length is: "), null);
                }
                int iOrdinal2 = ku6Var.c.ordinal();
                if (iOrdinal2 == 0) {
                    ku6Var.a.add(new gu6(str2, str, speechOptions));
                    ku6Var.a();
                } else if (iOrdinal2 == 1) {
                    ku6Var.d(str2, str, speechOptions);
                } else {
                    if (iOrdinal2 != 2) {
                        c82.b();
                        return null;
                    }
                    ku6Var.sendEvent("Exponent.speakingError", ku6.c(str2));
                }
                return Unit.INSTANCE;
        }
    }
}
