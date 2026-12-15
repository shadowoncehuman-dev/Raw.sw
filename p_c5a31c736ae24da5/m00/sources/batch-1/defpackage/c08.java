package defpackage;

import expo.modules.kotlin.records.Field;
import expo.modules.speech.VoiceQuality;
import expo.modules.speech.VoiceRecord;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c08 implements dz4 {
    public static final zy4 a;

    static {
        c08 c08Var = new c08();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.i;
        mz4 mz4Var = mz4.x;
        a = new zy4(VoiceRecord.class, s58VarArr, new cz4[]{new cz4("identifier", mz4Var, s58VarArr2, fz4Var, 0, c08Var), new cz4("name", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 1, c08Var), new cz4("quality", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(VoiceQuality.class, false, null), 2, c08Var), new cz4("language", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 3, c08Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((VoiceRecord) obj).getIdentifier();
        }
        if (i == 1) {
            obj.getClass();
            return ((VoiceRecord) obj).getName();
        }
        if (i == 2) {
            obj.getClass();
            return ((VoiceRecord) obj).getQuality();
        }
        if (i == 3) {
            obj.getClass();
            return ((VoiceRecord) obj).getLanguage();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((VoiceRecord) obj).identifier = (String) obj2;
            return;
        }
        if (i == 1) {
            obj2.getClass();
            ((VoiceRecord) obj).name = (String) obj2;
        } else if (i == 2) {
            obj2.getClass();
            ((VoiceRecord) obj).quality = (VoiceQuality) obj2;
        } else {
            if (i != 3) {
                jf4.k(String.valueOf(i));
                return;
            }
            obj2.getClass();
            ((VoiceRecord) obj).language = (String) obj2;
        }
    }
}
