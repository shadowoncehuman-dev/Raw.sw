package defpackage;

import expo.modules.image.enums.ImageTransitionCacheSkip;
import expo.modules.image.records.ImageTransition;
import expo.modules.kotlin.records.Field;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o23 implements dz4 {
    public static final zy4 a;

    static {
        o23 o23Var = new o23();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.a;
        mz4 mz4Var = mz4.x;
        a = new zy4(ImageTransition.class, s58VarArr, new cz4[]{new cz4("duration", mz4Var, s58VarArr2, fz4Var, 0, o23Var), new cz4("skipOnCacheHit", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(ImageTransitionCacheSkip.class, false, null), 1, o23Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return Integer.valueOf(((ImageTransition) obj).getDuration());
        }
        if (i == 1) {
            obj.getClass();
            return ((ImageTransition) obj).getSkipOnCacheHit();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((ImageTransition) obj).duration = ((Integer) obj2).intValue();
        } else {
            if (i != 1) {
                jf4.k(String.valueOf(i));
                return;
            }
            obj2.getClass();
            ((ImageTransition) obj).skipOnCacheHit = (ImageTransitionCacheSkip) obj2;
        }
    }
}
