package defpackage;

import expo.modules.audio.Metadata;
import expo.modules.kotlin.records.Field;
import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gd4 implements dz4 {
    public static final zy4 a;

    static {
        gd4 gd4Var = new gd4();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.j;
        mz4 mz4Var = mz4.x;
        a = new zy4(Metadata.class, s58VarArr, new cz4[]{new cz4("title", mz4Var, s58VarArr2, fz4Var, 0, gd4Var), new cz4("artist", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 1, gd4Var), new cz4("albumTitle", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 2, gd4Var), new cz4("artworkUrl", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(URL.class, true, null), 3, gd4Var)}, un2.c);
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((Metadata) obj).getTitle();
        }
        if (i == 1) {
            obj.getClass();
            return ((Metadata) obj).getArtist();
        }
        if (i == 2) {
            obj.getClass();
            return ((Metadata) obj).getAlbumTitle();
        }
        if (i == 3) {
            obj.getClass();
            return ((Metadata) obj).getArtworkUrl();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            ((Metadata) obj).title = (String) obj2;
            return;
        }
        if (i == 1) {
            ((Metadata) obj).artist = (String) obj2;
        } else if (i == 2) {
            ((Metadata) obj).albumTitle = (String) obj2;
        } else if (i != 3) {
            jf4.k(String.valueOf(i));
        } else {
            ((Metadata) obj).artworkUrl = (URL) obj2;
        }
    }
}
