package defpackage;

import android.net.Uri;
import expo.modules.kotlin.records.Field;
import expo.modules.video.enums.ContentType;
import expo.modules.video.records.DRMOptions;
import expo.modules.video.records.VideoMetadata;
import expo.modules.video.records.VideoSource;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ov7 implements dz4 {
    public static final zy4 a;

    static {
        ov7 ov7Var = new ov7();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(ay4.class, 24, er1Var), new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4VarA = kz4.a(Uri.class, true, null);
        mz4 mz4Var = mz4.x;
        cz4 cz4Var = new cz4("uri", mz4Var, s58VarArr2, fz4VarA, 0, ov7Var);
        cz4 cz4Var2 = new cz4("drm", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(DRMOptions.class, true, j11.a), 1, ov7Var);
        cz4 cz4Var3 = new cz4("metadata", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(VideoMetadata.class, true, iu7.a), 2, ov7Var);
        s58[] s58VarArr3 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.i;
        a = new zy4(VideoSource.class, s58VarArr, new cz4[]{cz4Var, cz4Var2, cz4Var3, new cz4("headers", mz4Var, s58VarArr3, kz4.b(Map.class, true, hl0.T(new hz4[]{fz4Var, fz4Var})), 3, ov7Var), new cz4("useCaching", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.k, 4, ov7Var), new cz4("contentType", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(ContentType.class, false, null), 5, ov7Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((VideoSource) obj).getUri();
        }
        if (i == 1) {
            obj.getClass();
            return ((VideoSource) obj).getDrm();
        }
        if (i == 2) {
            obj.getClass();
            return ((VideoSource) obj).getMetadata();
        }
        if (i == 3) {
            obj.getClass();
            return ((VideoSource) obj).getHeaders();
        }
        if (i == 4) {
            obj.getClass();
            return Boolean.valueOf(((VideoSource) obj).getUseCaching());
        }
        if (i == 5) {
            obj.getClass();
            return ((VideoSource) obj).getContentType();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            ((VideoSource) obj).setUri((Uri) obj2);
            return;
        }
        if (i == 1) {
            ((VideoSource) obj).setDrm((DRMOptions) obj2);
            return;
        }
        if (i == 2) {
            ((VideoSource) obj).setMetadata((VideoMetadata) obj2);
            return;
        }
        if (i == 3) {
            ((VideoSource) obj).setHeaders((Map) obj2);
            return;
        }
        if (i == 4) {
            obj2.getClass();
            ((VideoSource) obj).setUseCaching(((Boolean) obj2).booleanValue());
        } else {
            if (i != 5) {
                jf4.k(String.valueOf(i));
                return;
            }
            obj2.getClass();
            ((VideoSource) obj).contentType = (ContentType) obj2;
        }
    }
}
