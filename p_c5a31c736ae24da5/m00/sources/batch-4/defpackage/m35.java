package defpackage;

import android.net.Uri;
import expo.modules.filesystem.PickFileOptions;
import expo.modules.kotlin.records.Field;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m35 implements dz4 {
    public static final zy4 a;

    static {
        m35 m35Var = new m35();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4VarA = kz4.a(Uri.class, true, null);
        mz4 mz4Var = mz4.x;
        a = new zy4(PickFileOptions.class, s58VarArr, new cz4[]{new cz4("initialUri", mz4Var, s58VarArr2, fz4VarA, 0, m35Var), new cz4("mimeTypes", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.b(List.class, true, hl0.T(new hz4[]{kz4.i})), 1, m35Var), new cz4("multipleFiles", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.l, 2, m35Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((PickFileOptions) obj).getInitialUri();
        }
        if (i == 1) {
            obj.getClass();
            return ((PickFileOptions) obj).getMimeTypes();
        }
        if (i == 2) {
            obj.getClass();
            return ((PickFileOptions) obj).getMultipleFiles();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            ((PickFileOptions) obj).initialUri = (Uri) obj2;
        } else if (i == 1) {
            ((PickFileOptions) obj).mimeTypes = (List) obj2;
        } else if (i != 2) {
            jf4.k(String.valueOf(i));
        } else {
            ((PickFileOptions) obj).multipleFiles = (Boolean) obj2;
        }
    }
}
