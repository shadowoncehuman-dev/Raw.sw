package defpackage;

import expo.modules.kotlin.records.Field;
import expo.modules.video.records.ScrubbingModeOptions;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class og6 implements dz4 {
    public static final zy4 a;

    static {
        og6 og6Var = new og6();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(dn7.class, 24, er1Var), new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.k;
        mz4 mz4Var = mz4.x;
        a = new zy4(ScrubbingModeOptions.class, s58VarArr, new cz4[]{new cz4("scrubbingModeEnabled", mz4Var, s58VarArr2, fz4Var, 0, og6Var), new cz4("increaseCodecOperatingRate", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 1, og6Var), new cz4("enableDynamicScheduling", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 2, og6Var), new cz4("useDecodeOnlyFlag", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 3, og6Var), new cz4("allowSkippingMediaCodecFlush", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 4, og6Var)}, new ta4[]{new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return Boolean.valueOf(((ScrubbingModeOptions) obj).getScrubbingModeEnabled());
        }
        if (i == 1) {
            obj.getClass();
            return Boolean.valueOf(((ScrubbingModeOptions) obj).getIncreaseCodecOperatingRate());
        }
        if (i == 2) {
            obj.getClass();
            return Boolean.valueOf(((ScrubbingModeOptions) obj).getEnableDynamicScheduling());
        }
        if (i == 3) {
            obj.getClass();
            return Boolean.valueOf(((ScrubbingModeOptions) obj).getUseDecodeOnlyFlag());
        }
        if (i == 4) {
            obj.getClass();
            return Boolean.valueOf(((ScrubbingModeOptions) obj).getAllowSkippingMediaCodecFlush());
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((ScrubbingModeOptions) obj).setScrubbingModeEnabled(((Boolean) obj2).booleanValue());
            return;
        }
        if (i == 1) {
            obj2.getClass();
            ((ScrubbingModeOptions) obj).setIncreaseCodecOperatingRate(((Boolean) obj2).booleanValue());
            return;
        }
        if (i == 2) {
            obj2.getClass();
            ((ScrubbingModeOptions) obj).setEnableDynamicScheduling(((Boolean) obj2).booleanValue());
        } else if (i == 3) {
            obj2.getClass();
            ((ScrubbingModeOptions) obj).setUseDecodeOnlyFlag(((Boolean) obj2).booleanValue());
        } else if (i != 4) {
            jf4.k(String.valueOf(i));
        } else {
            obj2.getClass();
            ((ScrubbingModeOptions) obj).setAllowSkippingMediaCodecFlush(((Boolean) obj2).booleanValue());
        }
    }
}
