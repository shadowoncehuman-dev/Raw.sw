package defpackage;

import android.net.Uri;
import expo.modules.kotlin.records.Field;
import expo.modules.updates.reloadscreen.ReloadScreenImageSource;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v06 implements dz4 {
    public static final zy4 a;

    static {
        v06 v06Var = new v06();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4VarA = kz4.a(Uri.class, true, null);
        mz4 mz4Var = mz4.x;
        cz4 cz4Var = new cz4("url", mz4Var, s58VarArr2, fz4VarA, 0, v06Var);
        s58[] s58VarArr3 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.h;
        a = new zy4(ReloadScreenImageSource.class, s58VarArr, new cz4[]{cz4Var, new cz4("width", mz4Var, s58VarArr3, fz4Var, 1, v06Var), new cz4("height", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 2, v06Var), new cz4("scale", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 3, v06Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((ReloadScreenImageSource) obj).getUrl();
        }
        if (i == 1) {
            obj.getClass();
            return ((ReloadScreenImageSource) obj).getWidth();
        }
        if (i == 2) {
            obj.getClass();
            return ((ReloadScreenImageSource) obj).getHeight();
        }
        if (i == 3) {
            obj.getClass();
            return ((ReloadScreenImageSource) obj).getScale();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            ((ReloadScreenImageSource) obj).url = (Uri) obj2;
            return;
        }
        if (i == 1) {
            ((ReloadScreenImageSource) obj).width = (Double) obj2;
        } else if (i == 2) {
            ((ReloadScreenImageSource) obj).height = (Double) obj2;
        } else if (i != 3) {
            jf4.k(String.valueOf(i));
        } else {
            ((ReloadScreenImageSource) obj).scale = (Double) obj2;
        }
    }
}
