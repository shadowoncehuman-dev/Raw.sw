package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.os.Build;
import android.util.SparseArray;
import android.util.TypedValue;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ko5 {
    public static final String[] c = {"", "_bold", "_italic", "_bold_italic"};
    public static final String[] d = {".ttf", ".otf"};
    public static final ko5 e = new ko5();
    public final LinkedHashMap a = new LinkedHashMap();
    public final LinkedHashMap b = new LinkedHashMap();

    public final void a(int i, Context context, String str) {
        ThreadLocal threadLocal = i46.a;
        Typeface typefaceA = context.isRestricted() ? null : i46.a(context, i, new TypedValue(), 0, null, false, false);
        if (typefaceA != null) {
            this.b.put(str, typefaceA);
        }
    }

    public final Typeface b(String str, jo5 jo5Var, AssetManager assetManager) {
        Typeface typefaceCreate;
        int i = jo5Var.b;
        boolean z = jo5Var.a;
        str.getClass();
        LinkedHashMap linkedHashMap = this.b;
        int i2 = 3;
        if (linkedHashMap.containsKey(str)) {
            Typeface typeface = (Typeface) linkedHashMap.get(str);
            if (Build.VERSION.SDK_INT >= 28) {
                Typeface typefaceE = vv3.e(typeface, i, z);
                typefaceE.getClass();
                return typefaceE;
            }
            if (i < 700) {
                i2 = z ? 2 : 0;
            } else if (!z) {
                i2 = 1;
            }
            Typeface typefaceCreate2 = Typeface.create(typeface, i2);
            typefaceCreate2.getClass();
            return typefaceCreate2;
        }
        LinkedHashMap linkedHashMap2 = this.a;
        Object io5Var = linkedHashMap2.get(str);
        if (io5Var == null) {
            io5Var = new io5();
            linkedHashMap2.put(str, io5Var);
        }
        SparseArray sparseArray = ((io5) io5Var).a;
        if (i < 700) {
            i2 = z ? 2 : 0;
        } else if (!z) {
            i2 = 1;
        }
        Typeface typeface2 = (Typeface) sparseArray.get(i2);
        if (typeface2 != null) {
            return typeface2;
        }
        if (assetManager != null) {
            String str2 = c[i2];
            for (int i3 = 0; i3 < 2; i3++) {
                try {
                    typefaceCreate = Typeface.createFromAsset(assetManager, pa3.l("fonts/", str, str2, d[i3]));
                    typefaceCreate.getClass();
                } catch (RuntimeException unused) {
                }
            }
            typefaceCreate = Typeface.create(str, i2);
            typefaceCreate.getClass();
        } else {
            typefaceCreate = Typeface.create(str, i2);
            typefaceCreate.getClass();
        }
        sparseArray.put(i2, typefaceCreate);
        return typefaceCreate;
    }
}
