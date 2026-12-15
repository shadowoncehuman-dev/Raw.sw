package defpackage;

import expo.modules.audio.AudioLockScreenOptions;
import expo.modules.kotlin.records.Field;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class so implements dz4 {
    public static final zy4 a;

    static {
        so soVar = new so();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.k;
        mz4 mz4Var = mz4.x;
        a = new zy4(AudioLockScreenOptions.class, s58VarArr, new cz4[]{new cz4("showSeekForward", mz4Var, s58VarArr2, fz4Var, 0, soVar), new cz4("showSeekBackward", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 1, soVar), new cz4("showNextTrack", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 2, soVar), new cz4("showPreviousTrack", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 3, soVar), new cz4("isLiveStream", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.l, 4, soVar)}, un2.c);
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return Boolean.valueOf(((AudioLockScreenOptions) obj).getShowSeekForward());
        }
        if (i == 1) {
            obj.getClass();
            return Boolean.valueOf(((AudioLockScreenOptions) obj).getShowSeekBackward());
        }
        if (i == 2) {
            obj.getClass();
            return Boolean.valueOf(((AudioLockScreenOptions) obj).getShowNextTrack());
        }
        if (i == 3) {
            obj.getClass();
            return Boolean.valueOf(((AudioLockScreenOptions) obj).getShowPreviousTrack());
        }
        if (i == 4) {
            obj.getClass();
            return ((AudioLockScreenOptions) obj).isLiveStream();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((AudioLockScreenOptions) obj).showSeekForward = ((Boolean) obj2).booleanValue();
            return;
        }
        if (i == 1) {
            obj2.getClass();
            ((AudioLockScreenOptions) obj).showSeekBackward = ((Boolean) obj2).booleanValue();
            return;
        }
        if (i == 2) {
            obj2.getClass();
            ((AudioLockScreenOptions) obj).showNextTrack = ((Boolean) obj2).booleanValue();
        } else if (i == 3) {
            obj2.getClass();
            ((AudioLockScreenOptions) obj).showPreviousTrack = ((Boolean) obj2).booleanValue();
        } else if (i != 4) {
            jf4.k(String.valueOf(i));
        } else {
            ((AudioLockScreenOptions) obj).isLiveStream = (Boolean) obj2;
        }
    }
}
