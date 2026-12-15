package defpackage;

import expo.modules.audio.AudioStreamFileRecordingStartResult;
import expo.modules.kotlin.records.Field;
import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sr implements dz4 {
    public static final zy4 a;

    static {
        sr srVar = new sr();
        er1 er1Var = er1.x;
        a = new zy4(AudioStreamFileRecordingStartResult.class, new s58[]{new s58(by4.class, 24, er1Var)}, new cz4[]{new cz4("uri", mz4.x, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(URL.class, true, null), 0, srVar)}, un2.c);
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((AudioStreamFileRecordingStartResult) obj).getUri();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            ((AudioStreamFileRecordingStartResult) obj).setUri((URL) obj2);
        } else {
            jf4.k(String.valueOf(i));
        }
    }
}
