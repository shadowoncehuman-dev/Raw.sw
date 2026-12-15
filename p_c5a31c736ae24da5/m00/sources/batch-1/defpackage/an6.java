package defpackage;

import expo.modules.kotlin.records.Field;
import expo.modules.sharing.SharePayload;
import expo.modules.sharing.ShareType;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class an6 implements dz4 {
    public static final zy4 a;

    static {
        an6 an6Var = new an6();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.i;
        mz4 mz4Var = mz4.x;
        a = new zy4(SharePayload.class, s58VarArr, new cz4[]{new cz4("value", mz4Var, s58VarArr2, fz4Var, 0, an6Var), new cz4("shareType", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(ShareType.class, false, null), 1, an6Var), new cz4("mimeType", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 2, an6Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((SharePayload) obj).getValue();
        }
        if (i == 1) {
            obj.getClass();
            return ((SharePayload) obj).getShareType();
        }
        if (i == 2) {
            obj.getClass();
            return ((SharePayload) obj).getMimeType();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((SharePayload) obj).setValue((String) obj2);
        } else if (i == 1) {
            obj2.getClass();
            ((SharePayload) obj).setShareType((ShareType) obj2);
        } else if (i != 2) {
            jf4.k(String.valueOf(i));
        } else {
            obj2.getClass();
            ((SharePayload) obj).setMimeType((String) obj2);
        }
    }
}
