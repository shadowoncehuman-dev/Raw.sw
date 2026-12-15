package defpackage;

import expo.modules.image.records.ContentPosition;
import expo.modules.kotlin.records.Field;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zs0 implements dz4 {
    public static final zy4 a;

    static {
        zs0 zs0Var = new zs0();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4VarA = kz4.a(Object.class, true, null);
        mz4 mz4Var = mz4.x;
        a = new zy4(ContentPosition.class, s58VarArr, new cz4[]{new cz4("top", mz4Var, s58VarArr2, fz4VarA, 0, zs0Var), new cz4("bottom", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(Object.class, true, null), 1, zs0Var), new cz4("right", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(Object.class, true, null), 2, zs0Var), new cz4("left", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(Object.class, true, null), 3, zs0Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((ContentPosition) obj).getTop();
        }
        if (i == 1) {
            obj.getClass();
            return ((ContentPosition) obj).getBottom();
        }
        if (i == 2) {
            obj.getClass();
            return ((ContentPosition) obj).getRight();
        }
        if (i == 3) {
            obj.getClass();
            return ((ContentPosition) obj).getLeft();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            ((ContentPosition) obj).top = obj2;
            return;
        }
        if (i == 1) {
            ((ContentPosition) obj).bottom = obj2;
            return;
        }
        if (i == 2) {
            ((ContentPosition) obj).right = obj2;
        } else if (i == 3) {
            ((ContentPosition) obj).left = obj2;
        } else {
            jf4.k(String.valueOf(i));
        }
    }
}
