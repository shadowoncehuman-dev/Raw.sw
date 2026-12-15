package defpackage;

import expo.modules.kotlin.records.Field;
import expo.modules.updates.reloadscreen.ImageResizeMode;
import expo.modules.updates.reloadscreen.ReloadScreenImageSource;
import expo.modules.updates.reloadscreen.ReloadScreenOptions;
import expo.modules.updates.reloadscreen.SpinnerOptions;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x06 implements dz4 {
    public static final zy4 a;

    static {
        x06 x06Var = new x06();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.j;
        mz4 mz4Var = mz4.x;
        cz4 cz4Var = new cz4("backgroundColor", mz4Var, s58VarArr2, fz4Var, 0, x06Var);
        cz4 cz4Var2 = new cz4("image", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(ReloadScreenImageSource.class, true, null), 1, x06Var);
        cz4 cz4Var3 = new cz4("imageResizeMode", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(ImageResizeMode.class, true, null), 2, x06Var);
        s58[] s58VarArr3 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var2 = kz4.l;
        a = new zy4(ReloadScreenOptions.class, s58VarArr, new cz4[]{cz4Var, cz4Var2, cz4Var3, new cz4("imageFullScreen", mz4Var, s58VarArr3, fz4Var2, 3, x06Var), new cz4("fade", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var2, 4, x06Var), new cz4("spinner", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(SpinnerOptions.class, true, null), 5, x06Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((ReloadScreenOptions) obj).getBackgroundColor();
        }
        if (i == 1) {
            obj.getClass();
            return ((ReloadScreenOptions) obj).getImage();
        }
        if (i == 2) {
            obj.getClass();
            return ((ReloadScreenOptions) obj).getImageResizeMode();
        }
        if (i == 3) {
            obj.getClass();
            return ((ReloadScreenOptions) obj).getImageFullScreen();
        }
        if (i == 4) {
            obj.getClass();
            return ((ReloadScreenOptions) obj).getFade();
        }
        if (i == 5) {
            obj.getClass();
            return ((ReloadScreenOptions) obj).getSpinner();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            ((ReloadScreenOptions) obj).backgroundColor = (String) obj2;
            return;
        }
        if (i == 1) {
            ((ReloadScreenOptions) obj).image = (ReloadScreenImageSource) obj2;
            return;
        }
        if (i == 2) {
            ((ReloadScreenOptions) obj).imageResizeMode = (ImageResizeMode) obj2;
            return;
        }
        if (i == 3) {
            ((ReloadScreenOptions) obj).imageFullScreen = (Boolean) obj2;
        } else if (i == 4) {
            ((ReloadScreenOptions) obj).fade = (Boolean) obj2;
        } else if (i != 5) {
            jf4.k(String.valueOf(i));
        } else {
            ((ReloadScreenOptions) obj).spinner = (SpinnerOptions) obj2;
        }
    }
}
