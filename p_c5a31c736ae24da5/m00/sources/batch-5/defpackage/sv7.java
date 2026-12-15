package defpackage;

import android.net.Uri;
import expo.modules.kotlin.records.Field;
import expo.modules.video.records.VideoRange;
import expo.modules.video.records.VideoSize;
import expo.modules.video.records.VideoTrack;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sv7 implements dz4 {
    public static final zy4 a;

    static {
        sv7 sv7Var = new sv7();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(ay4.class, 24, er1Var), new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.i;
        mz4 mz4Var = mz4.x;
        cz4 cz4Var = new cz4("id", mz4Var, s58VarArr2, fz4Var, 0, sv7Var);
        cz4 cz4Var2 = new cz4("url", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(Uri.class, true, null), 1, sv7Var);
        cz4 cz4Var3 = new cz4("size", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(VideoSize.class, false, null), 2, sv7Var);
        cz4 cz4Var4 = new cz4("mimeType", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.j, 3, sv7Var);
        cz4 cz4Var5 = new cz4("isSupported", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.k, 4, sv7Var);
        s58[] s58VarArr3 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var2 = kz4.b;
        a = new zy4(VideoTrack.class, s58VarArr, new cz4[]{cz4Var, cz4Var2, cz4Var3, cz4Var4, cz4Var5, new cz4("bitrate", mz4Var, s58VarArr3, fz4Var2, 5, sv7Var), new cz4("averageBitrate", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var2, 6, sv7Var), new cz4("peakBitrate", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var2, 7, sv7Var), new cz4("frameRate", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.f, 8, sv7Var), new cz4("videoRange", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(VideoRange.class, false, null), 9, sv7Var), new cz4("format", mz4Var, un2.b, kz4.a(ue2.class, true, null), 10, sv7Var)}, un2.c);
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        switch (i) {
            case 0:
                obj.getClass();
                return ((VideoTrack) obj).getId();
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                obj.getClass();
                return ((VideoTrack) obj).getUrl();
            case 2:
                obj.getClass();
                return ((VideoTrack) obj).getSize();
            case 3:
                obj.getClass();
                return ((VideoTrack) obj).getMimeType();
            case 4:
                obj.getClass();
                return Boolean.valueOf(((VideoTrack) obj).isSupported());
            case 5:
                obj.getClass();
                return ((VideoTrack) obj).getBitrate();
            case 6:
                obj.getClass();
                return ((VideoTrack) obj).getAverageBitrate();
            case 7:
                obj.getClass();
                return ((VideoTrack) obj).getPeakBitrate();
            case 8:
                obj.getClass();
                return ((VideoTrack) obj).getFrameRate();
            case 9:
                obj.getClass();
                return ((VideoTrack) obj).getVideoRange();
            case 10:
                obj.getClass();
                return ((VideoTrack) obj).getFormat();
            default:
                jf4.k(String.valueOf(i));
                return null;
        }
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        switch (i) {
            case 0:
                obj2.getClass();
                ((VideoTrack) obj).id = (String) obj2;
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                ((VideoTrack) obj).url = (Uri) obj2;
                break;
            case 2:
                obj2.getClass();
                ((VideoTrack) obj).size = (VideoSize) obj2;
                break;
            case 3:
                ((VideoTrack) obj).mimeType = (String) obj2;
                break;
            case 4:
                obj2.getClass();
                ((VideoTrack) obj).isSupported = ((Boolean) obj2).booleanValue();
                break;
            case 5:
                ((VideoTrack) obj).bitrate = (Integer) obj2;
                break;
            case 6:
                ((VideoTrack) obj).averageBitrate = (Integer) obj2;
                break;
            case 7:
                ((VideoTrack) obj).peakBitrate = (Integer) obj2;
                break;
            case 8:
                ((VideoTrack) obj).frameRate = (Float) obj2;
                break;
            case 9:
                obj2.getClass();
                ((VideoTrack) obj).videoRange = (VideoRange) obj2;
                break;
            case 10:
                ((VideoTrack) obj).setFormat((ue2) obj2);
                break;
            default:
                jf4.k(String.valueOf(i));
                break;
        }
    }
}
