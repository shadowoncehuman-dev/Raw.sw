package defpackage;

import expo.modules.kotlin.records.Field;
import expo.modules.video.records.BufferOptions;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b60 implements dz4 {
    public static final zy4 a;

    static {
        b60 b60Var = new b60();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(dn7.class, 24, er1Var), new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.h;
        mz4 mz4Var = mz4.x;
        a = new zy4(BufferOptions.class, s58VarArr, new cz4[]{new cz4("preferredForwardBufferDuration", mz4Var, s58VarArr2, fz4Var, 0, b60Var), new cz4("maxBufferBytes", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.c, 1, b60Var), new cz4("prioritizeTimeOverSizeThreshold", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.k, 2, b60Var), new cz4("minBufferForPlayback", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.g, 3, b60Var)}, un2.c);
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((BufferOptions) obj).getPreferredForwardBufferDuration();
        }
        if (i == 1) {
            obj.getClass();
            return Long.valueOf(((BufferOptions) obj).getMaxBufferBytes());
        }
        if (i == 2) {
            obj.getClass();
            return Boolean.valueOf(((BufferOptions) obj).getPrioritizeTimeOverSizeThreshold());
        }
        if (i == 3) {
            obj.getClass();
            return Double.valueOf(((BufferOptions) obj).getMinBufferForPlayback());
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            ((BufferOptions) obj).setPreferredForwardBufferDuration((Double) obj2);
            return;
        }
        if (i == 1) {
            obj2.getClass();
            ((BufferOptions) obj).setMaxBufferBytes(((Long) obj2).longValue());
        } else if (i == 2) {
            obj2.getClass();
            ((BufferOptions) obj).setPrioritizeTimeOverSizeThreshold(((Boolean) obj2).booleanValue());
        } else if (i != 3) {
            jf4.k(String.valueOf(i));
        } else {
            obj2.getClass();
            ((BufferOptions) obj).setMinBufferForPlayback(((Double) obj2).doubleValue());
        }
    }
}
