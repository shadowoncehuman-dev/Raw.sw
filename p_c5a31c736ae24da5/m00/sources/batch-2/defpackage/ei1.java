package defpackage;

import expo.modules.filesystem.DirectoryInfo;
import expo.modules.kotlin.records.Field;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ei1 implements dz4 {
    public static final zy4 a;

    static {
        ei1 ei1Var = new ei1();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.k;
        mz4 mz4Var = mz4.x;
        cz4 cz4Var = new cz4("exists", mz4Var, s58VarArr2, fz4Var, 0, ei1Var);
        s58[] s58VarArr3 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var2 = kz4.j;
        cz4 cz4Var2 = new cz4("uri", mz4Var, s58VarArr3, fz4Var2, 1, ei1Var);
        cz4 cz4Var3 = new cz4("files", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.b(List.class, true, hl0.T(new hz4[]{kz4.i})), 2, ei1Var);
        cz4 cz4Var4 = new cz4("md5", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var2, 3, ei1Var);
        s58[] s58VarArr4 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var3 = kz4.d;
        a = new zy4(DirectoryInfo.class, s58VarArr, new cz4[]{cz4Var, cz4Var2, cz4Var3, cz4Var4, new cz4("size", mz4Var, s58VarArr4, fz4Var3, 4, ei1Var), new cz4("modificationTime", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var3, 5, ei1Var), new cz4("creationTime", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var3, 6, ei1Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        switch (i) {
            case 0:
                obj.getClass();
                return Boolean.valueOf(((DirectoryInfo) obj).getExists());
            case 1:
                obj.getClass();
                return ((DirectoryInfo) obj).getUri();
            case 2:
                obj.getClass();
                return ((DirectoryInfo) obj).getFiles();
            case 3:
                obj.getClass();
                return ((DirectoryInfo) obj).getMd5();
            case 4:
                obj.getClass();
                return ((DirectoryInfo) obj).getSize();
            case 5:
                obj.getClass();
                return ((DirectoryInfo) obj).getModificationTime();
            case 6:
                obj.getClass();
                return ((DirectoryInfo) obj).getCreationTime();
            default:
                jf4.k(String.valueOf(i));
                return null;
        }
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        switch (i) {
            case 0:
                obj2.getClass();
                ((DirectoryInfo) obj).setExists(((Boolean) obj2).booleanValue());
                break;
            case 1:
                ((DirectoryInfo) obj).setUri((String) obj2);
                break;
            case 2:
                ((DirectoryInfo) obj).setFiles((List) obj2);
                break;
            case 3:
                ((DirectoryInfo) obj).setMd5((String) obj2);
                break;
            case 4:
                ((DirectoryInfo) obj).setSize((Long) obj2);
                break;
            case 5:
                ((DirectoryInfo) obj).setModificationTime((Long) obj2);
                break;
            case 6:
                ((DirectoryInfo) obj).setCreationTime((Long) obj2);
                break;
            default:
                jf4.k(String.valueOf(i));
                break;
        }
    }
}
