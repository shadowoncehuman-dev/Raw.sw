package defpackage;

import expo.modules.kotlin.records.Field;
import expo.modules.sharing.ContentType;
import expo.modules.sharing.ResolvedSharePayload;
import expo.modules.sharing.ShareType;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o36 implements dz4 {
    public static final zy4 a;

    static {
        o36 o36Var = new o36();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.i;
        mz4 mz4Var = mz4.x;
        cz4 cz4Var = new cz4("value", mz4Var, s58VarArr2, fz4Var, 0, o36Var);
        cz4 cz4Var2 = new cz4("shareType", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(ShareType.class, false, null), 1, o36Var);
        cz4 cz4Var3 = new cz4("mimeType", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 2, o36Var);
        s58[] s58VarArr3 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var2 = kz4.j;
        a = new zy4(ResolvedSharePayload.class, s58VarArr, new cz4[]{cz4Var, cz4Var2, cz4Var3, new cz4("contentUri", mz4Var, s58VarArr3, fz4Var2, 3, o36Var), new cz4("contentType", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(ContentType.class, true, null), 4, o36Var), new cz4("contentSize", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.d, 5, o36Var), new cz4("contentMimeType", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var2, 6, o36Var), new cz4("originalName", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var2, 7, o36Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        switch (i) {
            case 0:
                obj.getClass();
                return ((ResolvedSharePayload) obj).getValue();
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                obj.getClass();
                return ((ResolvedSharePayload) obj).getShareType();
            case 2:
                obj.getClass();
                return ((ResolvedSharePayload) obj).getMimeType();
            case 3:
                obj.getClass();
                return ((ResolvedSharePayload) obj).getContentUri();
            case 4:
                obj.getClass();
                return ((ResolvedSharePayload) obj).getContentType();
            case 5:
                obj.getClass();
                return ((ResolvedSharePayload) obj).getContentSize();
            case 6:
                obj.getClass();
                return ((ResolvedSharePayload) obj).getContentMimeType();
            case 7:
                obj.getClass();
                return ((ResolvedSharePayload) obj).getOriginalName();
            default:
                jf4.k(String.valueOf(i));
                return null;
        }
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        switch (i) {
            case 0:
                obj2.getClass();
                ((ResolvedSharePayload) obj).setValue((String) obj2);
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                obj2.getClass();
                ((ResolvedSharePayload) obj).setShareType((ShareType) obj2);
                break;
            case 2:
                obj2.getClass();
                ((ResolvedSharePayload) obj).setMimeType((String) obj2);
                break;
            case 3:
                ((ResolvedSharePayload) obj).setContentUri((String) obj2);
                break;
            case 4:
                ((ResolvedSharePayload) obj).setContentType((ContentType) obj2);
                break;
            case 5:
                ((ResolvedSharePayload) obj).setContentSize((Long) obj2);
                break;
            case 6:
                ((ResolvedSharePayload) obj).setContentMimeType((String) obj2);
                break;
            case 7:
                ((ResolvedSharePayload) obj).setOriginalName((String) obj2);
                break;
            default:
                jf4.k(String.valueOf(i));
                break;
        }
    }
}
