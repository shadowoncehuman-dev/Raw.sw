package defpackage;

import android.net.Uri;
import expo.modules.kotlin.records.Field;
import expo.modules.video.records.VideoMetadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class iu7 implements dz4 {
    public static final zy4 a;

    static {
        iu7 iu7Var = new iu7();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.j;
        mz4 mz4Var = mz4.x;
        a = new zy4(VideoMetadata.class, s58VarArr, new cz4[]{new cz4("title", mz4Var, s58VarArr2, fz4Var, 0, iu7Var), new cz4("artist", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 1, iu7Var), new cz4("artwork", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(Uri.class, true, null), 2, iu7Var)}, un2.c);
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((VideoMetadata) obj).getTitle();
        }
        if (i == 1) {
            obj.getClass();
            return ((VideoMetadata) obj).getArtist();
        }
        if (i == 2) {
            obj.getClass();
            return ((VideoMetadata) obj).getArtwork();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            ((VideoMetadata) obj).setTitle((String) obj2);
            return;
        }
        if (i == 1) {
            ((VideoMetadata) obj).setArtist((String) obj2);
        } else if (i == 2) {
            ((VideoMetadata) obj).setArtwork((Uri) obj2);
        } else {
            jf4.k(String.valueOf(i));
        }
    }
}
