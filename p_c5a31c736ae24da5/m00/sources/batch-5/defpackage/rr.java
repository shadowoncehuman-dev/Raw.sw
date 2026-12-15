package defpackage;

import expo.modules.audio.AudioStreamEncoding;
import expo.modules.audio.AudioStreamFileRecordingResult;
import expo.modules.kotlin.records.Field;
import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rr implements dz4 {
    public static final zy4 a;

    static {
        rr rrVar = new rr();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4VarA = kz4.a(URL.class, true, null);
        mz4 mz4Var = mz4.x;
        cz4 cz4Var = new cz4("uri", mz4Var, s58VarArr2, fz4VarA, 0, rrVar);
        cz4 cz4Var2 = new cz4("duration", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.g, 1, rrVar);
        cz4 cz4Var3 = new cz4("size", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.c, 2, rrVar);
        s58[] s58VarArr3 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.a;
        a = new zy4(AudioStreamFileRecordingResult.class, s58VarArr, new cz4[]{cz4Var, cz4Var2, cz4Var3, new cz4("sampleRate", mz4Var, s58VarArr3, fz4Var, 3, rrVar), new cz4("channels", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 4, rrVar), new cz4("encoding", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(AudioStreamEncoding.class, false, null), 5, rrVar)}, un2.c);
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((AudioStreamFileRecordingResult) obj).getUri();
        }
        if (i == 1) {
            obj.getClass();
            return Double.valueOf(((AudioStreamFileRecordingResult) obj).getDuration());
        }
        if (i == 2) {
            obj.getClass();
            return Long.valueOf(((AudioStreamFileRecordingResult) obj).getSize());
        }
        if (i == 3) {
            obj.getClass();
            return Integer.valueOf(((AudioStreamFileRecordingResult) obj).getSampleRate());
        }
        if (i == 4) {
            obj.getClass();
            return Integer.valueOf(((AudioStreamFileRecordingResult) obj).getChannels());
        }
        if (i == 5) {
            obj.getClass();
            return ((AudioStreamFileRecordingResult) obj).getEncoding();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            ((AudioStreamFileRecordingResult) obj).setUri((URL) obj2);
            return;
        }
        if (i == 1) {
            obj2.getClass();
            ((AudioStreamFileRecordingResult) obj).setDuration(((Double) obj2).doubleValue());
            return;
        }
        if (i == 2) {
            obj2.getClass();
            ((AudioStreamFileRecordingResult) obj).setSize(((Long) obj2).longValue());
            return;
        }
        if (i == 3) {
            obj2.getClass();
            ((AudioStreamFileRecordingResult) obj).setSampleRate(((Integer) obj2).intValue());
        } else if (i == 4) {
            obj2.getClass();
            ((AudioStreamFileRecordingResult) obj).setChannels(((Integer) obj2).intValue());
        } else if (i != 5) {
            jf4.k(String.valueOf(i));
        } else {
            obj2.getClass();
            ((AudioStreamFileRecordingResult) obj).setEncoding((AudioStreamEncoding) obj2);
        }
    }
}
