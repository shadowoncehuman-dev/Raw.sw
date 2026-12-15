package defpackage;

import expo.modules.kotlin.records.Field;
import expo.modules.video.enums.VideoChangeFrameRateStrategy;
import expo.modules.video.records.PlayerBuilderOptions;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r55 implements dz4 {
    public static final zy4 a;

    static {
        r55 r55Var = new r55();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(dn7.class, 24, er1Var), new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4VarA = kz4.a(yn1.class, true, null);
        mz4 mz4Var = mz4.x;
        a = new zy4(PlayerBuilderOptions.class, s58VarArr, new cz4[]{new cz4("seekBackwardIncrement", mz4Var, s58VarArr2, fz4VarA, 0, r55Var), new cz4("seekForwardIncrement", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(yn1.class, true, null), 1, r55Var), new cz4("videoChangeFrameRateStrategy", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(VideoChangeFrameRateStrategy.class, true, null), 2, r55Var)}, un2.c);
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((PlayerBuilderOptions) obj).getSeekBackwardIncrement-FghU774();
        }
        if (i == 1) {
            obj.getClass();
            return ((PlayerBuilderOptions) obj).getSeekForwardIncrement-FghU774();
        }
        if (i == 2) {
            obj.getClass();
            return ((PlayerBuilderOptions) obj).getVideoChangeFrameRateStrategy();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            ((PlayerBuilderOptions) obj).setSeekBackwardIncrement-BwNAW2A((yn1) obj2);
            return;
        }
        if (i == 1) {
            ((PlayerBuilderOptions) obj).setSeekForwardIncrement-BwNAW2A((yn1) obj2);
        } else if (i == 2) {
            ((PlayerBuilderOptions) obj).setVideoChangeFrameRateStrategy((VideoChangeFrameRateStrategy) obj2);
        } else {
            jf4.k(String.valueOf(i));
        }
    }
}
