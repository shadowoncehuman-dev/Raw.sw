package defpackage;

import expo.modules.kotlin.records.Field;
import expo.modules.video.records.ButtonOptions;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r70 implements dz4 {
    public static final zy4 a;

    static {
        r70 r70Var = new r70();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.k;
        mz4 mz4Var = mz4.x;
        a = new zy4(ButtonOptions.class, s58VarArr, new cz4[]{new cz4("showNext", mz4Var, s58VarArr2, fz4Var, 0, r70Var), new cz4("showPrevious", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 1, r70Var), new cz4("showSeekForward", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 2, r70Var), new cz4("showSeekBackward", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 3, r70Var), new cz4("showSubtitles", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.l, 4, r70Var), new cz4("showSettings", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 5, r70Var), new cz4("showPlayPause", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 6, r70Var), new cz4("showBottomBar", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 7, r70Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        switch (i) {
            case 0:
                obj.getClass();
                return Boolean.valueOf(((ButtonOptions) obj).getShowNext());
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                obj.getClass();
                return Boolean.valueOf(((ButtonOptions) obj).getShowPrevious());
            case 2:
                obj.getClass();
                return Boolean.valueOf(((ButtonOptions) obj).getShowSeekForward());
            case 3:
                obj.getClass();
                return Boolean.valueOf(((ButtonOptions) obj).getShowSeekBackward());
            case 4:
                obj.getClass();
                return ((ButtonOptions) obj).getShowSubtitles();
            case 5:
                obj.getClass();
                return Boolean.valueOf(((ButtonOptions) obj).getShowSettings());
            case 6:
                obj.getClass();
                return Boolean.valueOf(((ButtonOptions) obj).getShowPlayPause());
            case 7:
                obj.getClass();
                return Boolean.valueOf(((ButtonOptions) obj).getShowBottomBar());
            default:
                jf4.k(String.valueOf(i));
                return null;
        }
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        switch (i) {
            case 0:
                obj2.getClass();
                ((ButtonOptions) obj).showNext = ((Boolean) obj2).booleanValue();
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                obj2.getClass();
                ((ButtonOptions) obj).showPrevious = ((Boolean) obj2).booleanValue();
                break;
            case 2:
                obj2.getClass();
                ((ButtonOptions) obj).showSeekForward = ((Boolean) obj2).booleanValue();
                break;
            case 3:
                obj2.getClass();
                ((ButtonOptions) obj).showSeekBackward = ((Boolean) obj2).booleanValue();
                break;
            case 4:
                ((ButtonOptions) obj).showSubtitles = (Boolean) obj2;
                break;
            case 5:
                obj2.getClass();
                ((ButtonOptions) obj).showSettings = ((Boolean) obj2).booleanValue();
                break;
            case 6:
                obj2.getClass();
                ((ButtonOptions) obj).showPlayPause = ((Boolean) obj2).booleanValue();
                break;
            case 7:
                obj2.getClass();
                ((ButtonOptions) obj).showBottomBar = ((Boolean) obj2).booleanValue();
                break;
            default:
                jf4.k(String.valueOf(i));
                break;
        }
    }
}
