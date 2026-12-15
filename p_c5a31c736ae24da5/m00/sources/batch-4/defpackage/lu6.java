package defpackage;

import expo.modules.kotlin.records.Field;
import expo.modules.speech.SpeechOptions;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lu6 implements dz4 {
    public static final zy4 a;

    static {
        lu6 lu6Var = new lu6();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.j;
        mz4 mz4Var = mz4.x;
        cz4 cz4Var = new cz4("language", mz4Var, s58VarArr2, fz4Var, 0, lu6Var);
        s58[] s58VarArr3 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var2 = kz4.f;
        a = new zy4(SpeechOptions.class, s58VarArr, new cz4[]{cz4Var, new cz4("pitch", mz4Var, s58VarArr3, fz4Var2, 1, lu6Var), new cz4("rate", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var2, 2, lu6Var), new cz4("voice", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 3, lu6Var), new cz4("volume", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var2, 4, lu6Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((SpeechOptions) obj).getLanguage();
        }
        if (i == 1) {
            obj.getClass();
            return ((SpeechOptions) obj).getPitch();
        }
        if (i == 2) {
            obj.getClass();
            return ((SpeechOptions) obj).getRate();
        }
        if (i == 3) {
            obj.getClass();
            return ((SpeechOptions) obj).getVoice();
        }
        if (i == 4) {
            obj.getClass();
            return ((SpeechOptions) obj).getVolume();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            ((SpeechOptions) obj).language = (String) obj2;
            return;
        }
        if (i == 1) {
            ((SpeechOptions) obj).pitch = (Float) obj2;
            return;
        }
        if (i == 2) {
            ((SpeechOptions) obj).rate = (Float) obj2;
        } else if (i == 3) {
            ((SpeechOptions) obj).voice = (String) obj2;
        } else if (i != 4) {
            jf4.k(String.valueOf(i));
        } else {
            ((SpeechOptions) obj).volume = (Float) obj2;
        }
    }
}
