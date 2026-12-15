package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.TypedValue;
import java.io.IOException;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class i46 {
    public static final ThreadLocal a = new ThreadLocal();
    public static final WeakHashMap b = new WeakHashMap(0);
    public static final Object c = new Object();

    /* JADX WARN: Code duplicated, block: B:39:0x00c7 */
    public static Typeface a(Context context, int i, TypedValue typedValue, int i2, ve2 ve2Var, boolean z, boolean z2) {
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i) + "\" (" + Integer.toHexString(i) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        Typeface typefaceA = null;
        if (string.startsWith("res/")) {
            int i3 = typedValue.assetCookie;
            mr6 mr6Var = wi7.b;
            Typeface typeface = (Typeface) mr6Var.h(wi7.b(resources, i, string, i3, i2));
            if (typeface != null) {
                if (ve2Var != null) {
                    new Handler(Looper.getMainLooper()).post(new wp5(ve2Var, 6, typeface));
                }
                typefaceA = typeface;
            } else if (!z2) {
                try {
                    if (string.toLowerCase().endsWith(".xml")) {
                        fd2 fd2VarB = lq7.B(resources.getXml(i), resources);
                        if (fd2VarB == null) {
                            Log.e("ResourcesCompat", "Failed to find font-family tag");
                            if (ve2Var != null) {
                                ve2Var.f(-3);
                            }
                        } else {
                            typefaceA = wi7.a(context, fd2VarB, resources, i, string, typedValue.assetCookie, i2, ve2Var, z);
                        }
                    } else {
                        int i4 = typedValue.assetCookie;
                        Typeface typefaceN = wi7.a.n(context, resources, i, string, i2);
                        if (typefaceN != null) {
                            mr6Var.m(wi7.b(resources, i, string, i4, i2), typefaceN);
                        }
                        if (ve2Var != null) {
                            if (typefaceN != null) {
                                new Handler(Looper.getMainLooper()).post(new wp5(ve2Var, 6, typefaceN));
                            } else {
                                ve2Var.f(-3);
                            }
                        }
                        typefaceA = typefaceN;
                    }
                } catch (IOException e) {
                    Log.e("ResourcesCompat", "Failed to read xml resource ".concat(string), e);
                    if (ve2Var != null) {
                        ve2Var.f(-3);
                    }
                } catch (XmlPullParserException e2) {
                    Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), e2);
                    if (ve2Var != null) {
                        ve2Var.f(-3);
                    }
                }
            }
        } else if (ve2Var != null) {
            ve2Var.f(-3);
        }
        if (typefaceA != null || ve2Var != null || z2) {
            return typefaceA;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i) + " could not be retrieved.");
    }
}
