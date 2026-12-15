package defpackage;

import expo.modules.filesystem.WatchEventPayload;
import expo.modules.filesystem.WatchEventType;
import expo.modules.kotlin.records.Field;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o08 implements dz4 {
    public static final zy4 a;

    static {
        o08 o08Var = new o08();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4VarA = kz4.a(WatchEventType.class, false, null);
        mz4 mz4Var = mz4.x;
        a = new zy4(WatchEventPayload.class, s58VarArr, new cz4[]{new cz4("type", mz4Var, s58VarArr2, fz4VarA, 0, o08Var), new cz4("path", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.i, 1, o08Var), new cz4("isDirectory", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.k, 2, o08Var), new cz4("nativeEventFlags", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a, 3, o08Var), new cz4("newPath", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.j, 4, o08Var), new cz4("newPathIsDirectory", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.l, 5, o08Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((WatchEventPayload) obj).getType();
        }
        if (i == 1) {
            obj.getClass();
            return ((WatchEventPayload) obj).getPath();
        }
        if (i == 2) {
            obj.getClass();
            return Boolean.valueOf(((WatchEventPayload) obj).isDirectory());
        }
        if (i == 3) {
            obj.getClass();
            return Integer.valueOf(((WatchEventPayload) obj).getNativeEventFlags());
        }
        if (i == 4) {
            obj.getClass();
            return ((WatchEventPayload) obj).getNewPath();
        }
        if (i == 5) {
            obj.getClass();
            return ((WatchEventPayload) obj).getNewPathIsDirectory();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((WatchEventPayload) obj).type = (WatchEventType) obj2;
            return;
        }
        if (i == 1) {
            obj2.getClass();
            ((WatchEventPayload) obj).path = (String) obj2;
            return;
        }
        if (i == 2) {
            obj2.getClass();
            ((WatchEventPayload) obj).isDirectory = ((Boolean) obj2).booleanValue();
        } else if (i == 3) {
            obj2.getClass();
            ((WatchEventPayload) obj).nativeEventFlags = ((Integer) obj2).intValue();
        } else if (i == 4) {
            ((WatchEventPayload) obj).newPath = (String) obj2;
        } else if (i != 5) {
            jf4.k(String.valueOf(i));
        } else {
            ((WatchEventPayload) obj).newPathIsDirectory = (Boolean) obj2;
        }
    }
}
