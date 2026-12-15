package defpackage;

import expo.modules.filesystem.FileInfo;
import expo.modules.kotlin.records.Field;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k42 implements dz4 {
    public static final zy4 a;

    static {
        k42 k42Var = new k42();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.k;
        mz4 mz4Var = mz4.x;
        cz4 cz4Var = new cz4("exists", mz4Var, s58VarArr2, fz4Var, 0, k42Var);
        s58[] s58VarArr3 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var2 = kz4.j;
        cz4 cz4Var2 = new cz4("uri", mz4Var, s58VarArr3, fz4Var2, 1, k42Var);
        cz4 cz4Var3 = new cz4("md5", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var2, 2, k42Var);
        s58[] s58VarArr4 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var3 = kz4.d;
        a = new zy4(FileInfo.class, s58VarArr, new cz4[]{cz4Var, cz4Var2, cz4Var3, new cz4("size", mz4Var, s58VarArr4, fz4Var3, 3, k42Var), new cz4("modificationTime", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var3, 4, k42Var), new cz4("creationTime", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var3, 5, k42Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return Boolean.valueOf(((FileInfo) obj).getExists());
        }
        if (i == 1) {
            obj.getClass();
            return ((FileInfo) obj).getUri();
        }
        if (i == 2) {
            obj.getClass();
            return ((FileInfo) obj).getMd5();
        }
        if (i == 3) {
            obj.getClass();
            return ((FileInfo) obj).getSize();
        }
        if (i == 4) {
            obj.getClass();
            return ((FileInfo) obj).getModificationTime();
        }
        if (i == 5) {
            obj.getClass();
            return ((FileInfo) obj).getCreationTime();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((FileInfo) obj).setExists(((Boolean) obj2).booleanValue());
            return;
        }
        if (i == 1) {
            ((FileInfo) obj).setUri((String) obj2);
            return;
        }
        if (i == 2) {
            ((FileInfo) obj).setMd5((String) obj2);
            return;
        }
        if (i == 3) {
            ((FileInfo) obj).setSize((Long) obj2);
            return;
        }
        if (i == 4) {
            ((FileInfo) obj).setModificationTime((Long) obj2);
        } else if (i == 5) {
            ((FileInfo) obj).setCreationTime((Long) obj2);
        } else {
            jf4.k(String.valueOf(i));
        }
    }
}
