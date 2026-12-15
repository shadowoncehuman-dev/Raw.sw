package defpackage;

import expo.modules.kotlin.records.Field;
import expo.modules.video.records.SubtitleTrack;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x27 implements dz4 {
    public static final zy4 a;

    static {
        x27 x27Var = new x27();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.i;
        mz4 mz4Var = mz4.x;
        cz4 cz4Var = new cz4("id", mz4Var, s58VarArr2, fz4Var, 0, x27Var);
        s58[] s58VarArr3 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var2 = kz4.j;
        cz4 cz4Var2 = new cz4("language", mz4Var, s58VarArr3, fz4Var2, 1, x27Var);
        cz4 cz4Var3 = new cz4("label", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var2, 2, x27Var);
        cz4 cz4Var4 = new cz4("name", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var2, 3, x27Var);
        s58[] s58VarArr4 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var3 = kz4.k;
        a = new zy4(SubtitleTrack.class, s58VarArr, new cz4[]{cz4Var, cz4Var2, cz4Var3, cz4Var4, new cz4("isDefault", mz4Var, s58VarArr4, fz4Var3, 4, x27Var), new cz4("autoSelect", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var3, 5, x27Var)}, un2.c);
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((SubtitleTrack) obj).getId();
        }
        if (i == 1) {
            obj.getClass();
            return ((SubtitleTrack) obj).getLanguage();
        }
        if (i == 2) {
            obj.getClass();
            return ((SubtitleTrack) obj).getLabel();
        }
        if (i == 3) {
            obj.getClass();
            return ((SubtitleTrack) obj).getName();
        }
        if (i == 4) {
            obj.getClass();
            return Boolean.valueOf(((SubtitleTrack) obj).isDefault());
        }
        if (i == 5) {
            obj.getClass();
            return Boolean.valueOf(((SubtitleTrack) obj).getAutoSelect());
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((SubtitleTrack) obj).id = (String) obj2;
            return;
        }
        if (i == 1) {
            ((SubtitleTrack) obj).language = (String) obj2;
            return;
        }
        if (i == 2) {
            ((SubtitleTrack) obj).label = (String) obj2;
            return;
        }
        if (i == 3) {
            ((SubtitleTrack) obj).name = (String) obj2;
            return;
        }
        if (i == 4) {
            obj2.getClass();
            ((SubtitleTrack) obj).isDefault = ((Boolean) obj2).booleanValue();
        } else {
            if (i != 5) {
                jf4.k(String.valueOf(i));
                return;
            }
            obj2.getClass();
            ((SubtitleTrack) obj).autoSelect = ((Boolean) obj2).booleanValue();
        }
    }
}
