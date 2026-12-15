package defpackage;

import expo.modules.kotlin.records.Field;
import expo.modules.video.enums.FullscreenOrientation;
import expo.modules.video.records.FullscreenOptions;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kj2 implements dz4 {
    public static final zy4 a;

    static {
        kj2 kj2Var = new kj2();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.k;
        mz4 mz4Var = mz4.x;
        a = new zy4(FullscreenOptions.class, s58VarArr, new cz4[]{new cz4("enable", mz4Var, s58VarArr2, fz4Var, 0, kj2Var), new cz4("orientation", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(FullscreenOrientation.class, false, null), 1, kj2Var), new cz4("autoExitOnRotate", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 2, kj2Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return Boolean.valueOf(((FullscreenOptions) obj).getEnable());
        }
        if (i == 1) {
            obj.getClass();
            return ((FullscreenOptions) obj).getOrientation();
        }
        if (i == 2) {
            obj.getClass();
            return Boolean.valueOf(((FullscreenOptions) obj).getAutoExitOnRotate());
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((FullscreenOptions) obj).enable = ((Boolean) obj2).booleanValue();
        } else if (i == 1) {
            obj2.getClass();
            ((FullscreenOptions) obj).orientation = (FullscreenOrientation) obj2;
        } else {
            if (i != 2) {
                jf4.k(String.valueOf(i));
                return;
            }
            obj2.getClass();
            ((FullscreenOptions) obj).autoExitOnRotate = ((Boolean) obj2).booleanValue();
        }
    }
}
