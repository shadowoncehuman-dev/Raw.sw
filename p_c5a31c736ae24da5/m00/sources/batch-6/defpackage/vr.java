package defpackage;

import expo.modules.audio.AudioStreamEncoding;
import expo.modules.audio.AudioStreamOptions;
import expo.modules.kotlin.records.Field;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vr implements dz4 {
    public static final zy4 a;

    static {
        vr vrVar = new vr();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.a;
        mz4 mz4Var = mz4.x;
        a = new zy4(AudioStreamOptions.class, s58VarArr, new cz4[]{new cz4("sampleRate", mz4Var, s58VarArr2, fz4Var, 0, vrVar), new cz4("channels", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 1, vrVar), new cz4("encoding", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(AudioStreamEncoding.class, false, null), 2, vrVar)}, un2.c);
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return Integer.valueOf(((AudioStreamOptions) obj).getSampleRate());
        }
        if (i == 1) {
            obj.getClass();
            return Integer.valueOf(((AudioStreamOptions) obj).getChannels());
        }
        if (i == 2) {
            obj.getClass();
            return ((AudioStreamOptions) obj).getEncoding();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((AudioStreamOptions) obj).setSampleRate(((Integer) obj2).intValue());
        } else if (i == 1) {
            obj2.getClass();
            ((AudioStreamOptions) obj).setChannels(((Integer) obj2).intValue());
        } else if (i != 2) {
            jf4.k(String.valueOf(i));
        } else {
            obj2.getClass();
            ((AudioStreamOptions) obj).setEncoding((AudioStreamEncoding) obj2);
        }
    }
}
