package defpackage;

import android.os.Bundle;
import android.os.Trace;
import android.speech.tts.TextToSpeech;
import android.speech.tts.Voice;
import expo.modules.speech.SpeechOptions;
import expo.modules.speech.VoiceQuality;
import expo.modules.speech.VoiceRecord;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.IllformedLocaleException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.MissingResourceException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0007\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lku6;", "Lhf4;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "gu6", "fu6", "expo-speech_release"}, k = 1, mv = {ma5.FLOAT_FIELD_NUMBER, ma5.FLOAT_FIELD_NUMBER, 0}, xi = 48)
public final class ku6 extends hf4 {
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b = new ArrayDeque();
    public fu6 c = fu6.x;
    public final z47 d = new z47(new gf4(14, this));
    public TextToSpeech e;

    public static Bundle c(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("id", str);
        return bundle;
    }

    public final TextToSpeech a() {
        return (TextToSpeech) this.d.getValue();
    }

    public final ArrayList b() throws mu6 {
        String strI;
        Locale locale;
        try {
            Set<Voice> voices = a().getVoices();
            voices.getClass();
            List<Voice> listB1 = gl0.b1(voices);
            ArrayList arrayList = new ArrayList(il0.j0(listB1, 10));
            for (Voice voice : listB1) {
                VoiceQuality voiceQuality = voice.getQuality() > 300 ? VoiceQuality.ENHANCED : VoiceQuality.DEFAULT;
                String name = voice.getName();
                name.getClass();
                String name2 = voice.getName();
                name2.getClass();
                z47 z47Var = io3.a;
                Locale locale2 = voice.getLocale();
                locale2.getClass();
                String country = null;
                try {
                    Locale locale3 = (Locale) ((Map) io3.b.getValue()).get(locale2.getISO3Language());
                    if (locale3 != null) {
                        strI = locale3.getLanguage();
                    } else {
                        strI = null;
                    }
                } catch (MissingResourceException unused) {
                }
                if (strI == null) {
                    strI = locale2.getLanguage();
                }
                try {
                    String iSO3Country = locale2.getISO3Country();
                    iSO3Country.getClass();
                    if (iSO3Country.length() <= 0) {
                        iSO3Country = null;
                    }
                    if (iSO3Country != null && (locale = (Locale) ((Map) io3.a.getValue()).get(iSO3Country)) != null) {
                        country = locale.getCountry();
                    }
                } catch (MissingResourceException unused2) {
                }
                if (country == null) {
                    country = locale2.getCountry();
                }
                country.getClass();
                if (country.length() > 0) {
                    strI = bv0.i(strI, "-", country);
                } else {
                    strI.getClass();
                }
                arrayList.add(new VoiceRecord(name, name2, voiceQuality, strI));
            }
            return arrayList;
        } catch (Exception e) {
            throw new mu6("Unable to get voices. Please check if TTS is initialized correctly.", e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0053 */
    public final void d(String str, String str2, SpeechOptions speechOptions) {
        Locale localeBuild;
        Set<Voice> voices;
        Object next;
        Float pitch = speechOptions.getPitch();
        if (pitch != null) {
            a().setPitch(pitch.floatValue());
        }
        Float rate = speechOptions.getRate();
        if (rate != null) {
            a().setSpeechRate(rate.floatValue());
        }
        TextToSpeech textToSpeechA = a();
        String language = speechOptions.getLanguage();
        if (language != null) {
            try {
                localeBuild = new Locale.Builder().setLanguage(language).build();
                int iIsLanguageAvailable = a().isLanguageAvailable(localeBuild);
                if (iIsLanguageAvailable == -1 || iIsLanguageAvailable == -2) {
                    localeBuild = Locale.getDefault();
                }
            } catch (IllformedLocaleException unused) {
                localeBuild = Locale.getDefault();
            }
            if (localeBuild == null) {
                localeBuild = Locale.getDefault();
            }
        } else {
            localeBuild = Locale.getDefault();
        }
        textToSpeechA.setLanguage(localeBuild);
        String voice = speechOptions.getVoice();
        if (voice != null && (voices = a().getVoices()) != null) {
            Iterator<T> it = voices.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!t73.d(((Voice) next).getName(), voice));
            Voice voice2 = (Voice) next;
            if (voice2 != null) {
                a().setVoice(voice2);
            }
        }
        Bundle bundle = new Bundle();
        Float volume = speechOptions.getVolume();
        if (volume != null) {
            float fFloatValue = volume.floatValue();
            if (fFloatValue < 0.0f) {
                fFloatValue = 0.0f;
            }
            if (fFloatValue > 1.0f) {
                fFloatValue = 1.0f;
            }
            bundle.putFloat("volume", fFloatValue);
        }
        a().speak(str2, 1, bundle, str);
    }

    public final mf4 definition() {
        Class cls;
        tw j30Var;
        Object obj;
        Object z46Var;
        String str;
        String str2;
        im imVar;
        j30 j30Var2;
        tw j30Var3;
        Object z46Var2;
        Object z46Var3;
        Object z46Var4;
        String str3;
        im imVar2;
        j30 j30Var4;
        Class cls2 = Integer.TYPE;
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", ku6.class);
        try {
            lf4 lf4Var = new lf4(this, false);
            LinkedHashMap linkedHashMap = lf4Var.f;
            ih7 ih7Var = lf4Var.a;
            lf4Var.l = "ExpoSpeech";
            lf4Var.b("Exponent.speakingStarted", "Exponent.speakingWillSayNextString", "Exponent.speakingDone", "Exponent.speakingStopped", "Exponent.speakingError");
            oq0 oq0Var = new oq0("maxSpeechInputLength");
            oq0Var.b = new tu7(28);
            lf4Var.i.put("maxSpeechInputLength", oq0Var);
            LinkedHashMap linkedHashMap2 = lf4Var.n;
            fv1 fv1Var = fv1.B;
            linkedHashMap2.put(fv1Var, new fz(fv1Var, new th6(1, this)));
            String str4 = "isSpeaking";
            kd[] kdVarArr = new kd[0];
            hu6 hu6Var = new hu6(this, 0);
            boolean zEquals = Boolean.class.equals(cls2);
            Class cls3 = Float.TYPE;
            Class cls4 = Double.TYPE;
            Class cls5 = Boolean.TYPE;
            if (zEquals) {
                cls = cls3;
                j30Var = new j30(str4, kdVarArr, hu6Var, false, 3);
            } else {
                cls = cls3;
                if (Boolean.class.equals(cls5)) {
                    j30Var = new j30(str4, kdVarArr, hu6Var, false, 0);
                } else if (Boolean.class.equals(cls4)) {
                    j30Var = new j30(str4, kdVarArr, hu6Var, false, 1);
                } else if (Boolean.class.equals(cls)) {
                    j30Var = new j30(str4, kdVarArr, hu6Var, false, 2);
                } else {
                    j30Var = Boolean.class.equals(String.class) ? new j30(str4, kdVarArr, hu6Var, false, 4) : new im("isSpeaking", kdVarArr, hu6Var, 1);
                }
            }
            linkedHashMap.put("isSpeaking", j30Var);
            if (cd5.class.equals(cd5.class)) {
                imVar = new im("getVoices", new kd[0], new nd2(this, 6), 0);
                str2 = "getVoices";
                obj = null;
            } else {
                Map map = od.a;
                kd kdVar = (kd) od.a.get(new Pair(iz5.a.b(cd5.class), Boolean.FALSE));
                if (kdVar != null) {
                    obj = null;
                } else {
                    obj = null;
                    try {
                        z46Var = new lh7(q40.H(kz4.a(cd5.class, false, null)), ld4.a0);
                    } catch (Throwable th) {
                        z46Var = new z46(th);
                    }
                    if (z46Var instanceof z46) {
                        z46Var = null;
                    }
                    lh7 lh7VarG = (lh7) z46Var;
                    if (lh7VarG == null) {
                        lh7VarG = x78.G(iz5.d(cd5.class));
                    }
                    kdVar = new kd(lh7VarG, ih7Var);
                }
                kd[] kdVarArr2 = {kdVar};
                hu6 hu6Var2 = new hu6(this, 1);
                if (Object.class.equals(cls2)) {
                    str = "getVoices";
                    j30Var2 = new j30(str, kdVarArr2, hu6Var2, false, 3);
                    imVar = j30Var2;
                    str2 = str;
                } else {
                    str = "getVoices";
                    if (Object.class.equals(cls5)) {
                        j30Var2 = new j30(str, kdVarArr2, hu6Var2, false, 0);
                        imVar = j30Var2;
                        str2 = str;
                    } else if (Object.class.equals(cls4)) {
                        j30Var2 = new j30(str, kdVarArr2, hu6Var2, false, 1);
                        imVar = j30Var2;
                        str2 = str;
                    } else if (Object.class.equals(cls)) {
                        j30Var2 = new j30(str, kdVarArr2, hu6Var2, false, 2);
                        imVar = j30Var2;
                        str2 = str;
                    } else if (Object.class.equals(String.class)) {
                        str2 = str;
                        imVar = new j30(str, kdVarArr2, hu6Var2, false, 4);
                    } else {
                        str2 = str;
                        imVar = new im(str2, kdVarArr2, hu6Var2, 1);
                    }
                }
            }
            linkedHashMap.put(str2, imVar);
            String str5 = "stop";
            kd[] kdVarArr3 = new kd[0];
            hu6 hu6Var3 = new hu6(this, 2);
            if (Unit.class.equals(cls2)) {
                j30Var3 = new j30(str5, kdVarArr3, hu6Var3, false, 3);
            } else if (Unit.class.equals(cls5)) {
                j30Var3 = new j30(str5, kdVarArr3, hu6Var3, false, 0);
            } else if (Unit.class.equals(cls4)) {
                j30Var3 = new j30(str5, kdVarArr3, hu6Var3, false, 1);
            } else if (Unit.class.equals(cls)) {
                j30Var3 = new j30(str5, kdVarArr3, hu6Var3, false, 2);
            } else {
                j30Var3 = Unit.class.equals(String.class) ? new j30(str5, kdVarArr3, hu6Var3, false, 4) : new im("stop", kdVarArr3, hu6Var3, 1);
            }
            linkedHashMap.put("stop", j30Var3);
            String str6 = "speak";
            Map map2 = od.a;
            kd kdVar2 = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.FALSE));
            if (kdVar2 == null) {
                try {
                    z46Var2 = new lh7(q40.H(kz4.i), ld4.b0);
                } catch (Throwable th2) {
                    z46Var2 = new z46(th2);
                }
                if (z46Var2 instanceof z46) {
                    z46Var2 = obj;
                }
                lh7 lh7VarG2 = (lh7) z46Var2;
                if (lh7VarG2 == null) {
                    lh7VarG2 = x78.G(iz5.d(String.class));
                }
                kdVar2 = new kd(lh7VarG2, ih7Var);
            }
            kd kdVar3 = kdVar2;
            Map map3 = od.a;
            kd kdVar4 = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.FALSE));
            if (kdVar4 == null) {
                try {
                    z46Var3 = new lh7(q40.H(kz4.i), iu6.y);
                } catch (Throwable th3) {
                    z46Var3 = new z46(th3);
                }
                if (z46Var3 instanceof z46) {
                    z46Var3 = obj;
                }
                lh7 lh7VarG3 = (lh7) z46Var3;
                if (lh7VarG3 == null) {
                    lh7VarG3 = x78.G(iz5.d(String.class));
                }
                kdVar4 = new kd(lh7VarG3, ih7Var);
            }
            kd kdVar5 = kdVar4;
            Map map4 = od.a;
            kd kdVar6 = (kd) od.a.get(new Pair(iz5.a.b(SpeechOptions.class), Boolean.FALSE));
            if (kdVar6 == null) {
                try {
                    z46Var4 = new lh7(q40.H(kz4.a(SpeechOptions.class, false, lu6.a)), iu6.z);
                } catch (Throwable th4) {
                    z46Var4 = new z46(th4);
                }
                if (!(z46Var4 instanceof z46)) {
                    obj = z46Var4;
                }
                lh7 lh7VarG4 = (lh7) obj;
                if (lh7VarG4 == null) {
                    lh7VarG4 = x78.G(iz5.d(SpeechOptions.class));
                }
                kdVar6 = new kd(lh7VarG4, ih7Var);
            }
            kd[] kdVarArr4 = {kdVar3, kdVar5, kdVar6};
            hu6 hu6Var4 = new hu6(this, 3);
            if (Unit.class.equals(cls2)) {
                j30Var4 = new j30(str6, kdVarArr4, hu6Var4, false, 3);
                imVar2 = j30Var4;
                str3 = "speak";
            } else if (Unit.class.equals(cls5)) {
                j30Var4 = new j30(str6, kdVarArr4, hu6Var4, false, 0);
                imVar2 = j30Var4;
                str3 = "speak";
            } else if (Unit.class.equals(cls4)) {
                j30Var4 = new j30(str6, kdVarArr4, hu6Var4, false, 1);
                imVar2 = j30Var4;
                str3 = "speak";
            } else if (Unit.class.equals(cls)) {
                j30Var4 = new j30(str6, kdVarArr4, hu6Var4, false, 2);
                imVar2 = j30Var4;
                str3 = "speak";
            } else if (Unit.class.equals(String.class)) {
                str3 = "speak";
                imVar2 = new j30(str6, kdVarArr4, hu6Var4, false, 4);
            } else {
                str3 = "speak";
                imVar2 = new im(str3, kdVarArr4, hu6Var4, 1);
            }
            linkedHashMap.put(str3, imVar2);
            mf4 mf4VarM = lf4Var.m();
            Trace.endSection();
            return mf4VarM;
        } catch (Throwable th5) {
            Trace.endSection();
            throw th5;
        }
    }
}
