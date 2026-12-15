package defpackage;

import expo.modules.audio.AudioStreamFileFormat;
import expo.modules.audio.AudioStreamFileRecordingOptions;
import expo.modules.audio.RecordingDirectory;
import expo.modules.kotlin.records.Field;
import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qr implements dz4 {
    public static final zy4 a;

    static {
        qr qrVar = new qr();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4VarA = kz4.a(URL.class, true, null);
        mz4 mz4Var = mz4.x;
        a = new zy4(AudioStreamFileRecordingOptions.class, s58VarArr, new cz4[]{new cz4("uri", mz4Var, s58VarArr2, fz4VarA, 0, qrVar), new cz4("directory", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(RecordingDirectory.class, true, null), 1, qrVar), new cz4("format", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(AudioStreamFileFormat.class, false, null), 2, qrVar)}, un2.c);
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((AudioStreamFileRecordingOptions) obj).getUri();
        }
        if (i == 1) {
            obj.getClass();
            return ((AudioStreamFileRecordingOptions) obj).getDirectory();
        }
        if (i == 2) {
            obj.getClass();
            return ((AudioStreamFileRecordingOptions) obj).getFormat();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            ((AudioStreamFileRecordingOptions) obj).setUri((URL) obj2);
            return;
        }
        if (i == 1) {
            ((AudioStreamFileRecordingOptions) obj).setDirectory((RecordingDirectory) obj2);
        } else if (i != 2) {
            jf4.k(String.valueOf(i));
        } else {
            obj2.getClass();
            ((AudioStreamFileRecordingOptions) obj).setFormat((AudioStreamFileFormat) obj2);
        }
    }
}
