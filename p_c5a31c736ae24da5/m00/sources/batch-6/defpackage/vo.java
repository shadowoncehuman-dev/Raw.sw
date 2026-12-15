package defpackage;

import expo.modules.audio.AudioMode;
import expo.modules.audio.InterruptionMode;
import expo.modules.kotlin.records.Field;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vo implements dz4 {
    public static final zy4 a;

    static {
        vo voVar = new vo();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.k;
        mz4 mz4Var = mz4.x;
        a = new zy4(AudioMode.class, s58VarArr, new cz4[]{new cz4("shouldPlayInBackground", mz4Var, s58VarArr2, fz4Var, 0, voVar), new cz4("shouldRouteThroughEarpiece", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.l, 1, voVar), new cz4("interruptionMode", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(InterruptionMode.class, true, null), 2, voVar), new cz4("allowsBackgroundRecording", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 3, voVar), new cz4("playsInSilentMode", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 4, voVar)}, un2.c);
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return Boolean.valueOf(((AudioMode) obj).getShouldPlayInBackground());
        }
        if (i == 1) {
            obj.getClass();
            return ((AudioMode) obj).getShouldRouteThroughEarpiece();
        }
        if (i == 2) {
            obj.getClass();
            return ((AudioMode) obj).getInterruptionMode();
        }
        if (i == 3) {
            obj.getClass();
            return Boolean.valueOf(((AudioMode) obj).getAllowsBackgroundRecording());
        }
        if (i == 4) {
            obj.getClass();
            return Boolean.valueOf(((AudioMode) obj).getPlaysInSilentMode());
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((AudioMode) obj).shouldPlayInBackground = ((Boolean) obj2).booleanValue();
            return;
        }
        if (i == 1) {
            ((AudioMode) obj).shouldRouteThroughEarpiece = (Boolean) obj2;
            return;
        }
        if (i == 2) {
            ((AudioMode) obj).interruptionMode = (InterruptionMode) obj2;
            return;
        }
        if (i == 3) {
            obj2.getClass();
            ((AudioMode) obj).allowsBackgroundRecording = ((Boolean) obj2).booleanValue();
        } else {
            if (i != 4) {
                jf4.k(String.valueOf(i));
                return;
            }
            obj2.getClass();
            ((AudioMode) obj).playsInSilentMode = ((Boolean) obj2).booleanValue();
        }
    }
}
