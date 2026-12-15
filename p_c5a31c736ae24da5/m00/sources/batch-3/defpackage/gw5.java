package defpackage;

import expo.modules.audio.AndroidAudioEncoder;
import expo.modules.audio.AndroidOutputFormat;
import expo.modules.audio.RecordingDirectory;
import expo.modules.audio.RecordingOptions;
import expo.modules.audio.RecordingSource;
import expo.modules.kotlin.records.Field;
import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gw5 implements dz4 {
    public static final zy4 a;

    static {
        gw5 gw5Var = new gw5();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.i;
        mz4 mz4Var = mz4.x;
        cz4 cz4Var = new cz4("extension", mz4Var, s58VarArr2, fz4Var, 0, gw5Var);
        s58[] s58VarArr3 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var2 = kz4.h;
        a = new zy4(RecordingOptions.class, s58VarArr, new cz4[]{cz4Var, new cz4("sampleRate", mz4Var, s58VarArr3, fz4Var2, 1, gw5Var), new cz4("numberOfChannels", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var2, 2, gw5Var), new cz4("bitRate", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var2, 3, gw5Var), new cz4("outputFormat", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(AndroidOutputFormat.class, true, null), 4, gw5Var), new cz4("audioEncoder", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(AndroidAudioEncoder.class, true, null), 5, gw5Var), new cz4("maxFileSize", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.b, 6, gw5Var), new cz4("isMeteringEnabled", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.k, 7, gw5Var), new cz4("audioSource", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(RecordingSource.class, true, null), 8, gw5Var), new cz4("directory", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(RecordingDirectory.class, true, null), 9, gw5Var), new cz4("fileName", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.j, 10, gw5Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                obj.getClass();
                return ((RecordingOptions) obj).getExtension();
            case NotificationsService.ERROR_CODE /* 1 */:
                obj.getClass();
                return ((RecordingOptions) obj).getSampleRate();
            case 2:
                obj.getClass();
                return ((RecordingOptions) obj).getNumberOfChannels();
            case 3:
                obj.getClass();
                return ((RecordingOptions) obj).getBitRate();
            case 4:
                obj.getClass();
                return ((RecordingOptions) obj).getOutputFormat();
            case 5:
                obj.getClass();
                return ((RecordingOptions) obj).getAudioEncoder();
            case 6:
                obj.getClass();
                return ((RecordingOptions) obj).getMaxFileSize();
            case 7:
                obj.getClass();
                return Boolean.valueOf(((RecordingOptions) obj).isMeteringEnabled());
            case 8:
                obj.getClass();
                return ((RecordingOptions) obj).getAudioSource();
            case 9:
                obj.getClass();
                return ((RecordingOptions) obj).getDirectory();
            case 10:
                obj.getClass();
                return ((RecordingOptions) obj).getFileName();
            default:
                jf4.k(String.valueOf(i));
                return null;
        }
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                obj2.getClass();
                ((RecordingOptions) obj).extension = (String) obj2;
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                ((RecordingOptions) obj).sampleRate = (Double) obj2;
                break;
            case 2:
                ((RecordingOptions) obj).numberOfChannels = (Double) obj2;
                break;
            case 3:
                ((RecordingOptions) obj).bitRate = (Double) obj2;
                break;
            case 4:
                ((RecordingOptions) obj).outputFormat = (AndroidOutputFormat) obj2;
                break;
            case 5:
                ((RecordingOptions) obj).audioEncoder = (AndroidAudioEncoder) obj2;
                break;
            case 6:
                ((RecordingOptions) obj).maxFileSize = (Integer) obj2;
                break;
            case 7:
                obj2.getClass();
                ((RecordingOptions) obj).isMeteringEnabled = ((Boolean) obj2).booleanValue();
                break;
            case 8:
                ((RecordingOptions) obj).audioSource = (RecordingSource) obj2;
                break;
            case 9:
                ((RecordingOptions) obj).directory = (RecordingDirectory) obj2;
                break;
            case 10:
                ((RecordingOptions) obj).fileName = (String) obj2;
                break;
            default:
                jf4.k(String.valueOf(i));
                break;
        }
    }
}
