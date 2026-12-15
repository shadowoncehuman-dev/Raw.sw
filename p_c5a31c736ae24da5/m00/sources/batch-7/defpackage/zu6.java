package defpackage;

import expo.modules.kotlin.records.Field;
import expo.modules.splashscreen.SplashScreenOptions;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zu6 implements dz4 {
    public static final zy4 a;

    static {
        zu6 zu6Var = new zu6();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.c;
        mz4 mz4Var = mz4.x;
        a = new zy4(SplashScreenOptions.class, s58VarArr, new cz4[]{new cz4("duration", mz4Var, s58VarArr2, fz4Var, 0, zu6Var), new cz4("fade", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.k, 1, zu6Var)}, un2.c);
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return Long.valueOf(((SplashScreenOptions) obj).getDuration());
        }
        if (i == 1) {
            obj.getClass();
            return Boolean.valueOf(((SplashScreenOptions) obj).getFade());
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((SplashScreenOptions) obj).duration = ((Long) obj2).longValue();
        } else if (i != 1) {
            jf4.k(String.valueOf(i));
        } else {
            obj2.getClass();
            ((SplashScreenOptions) obj).setFade(((Boolean) obj2).booleanValue());
        }
    }
}
