package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import com.facebook.imageutils.JfifUtil;
import com.facebook.imageutils.TiffUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bm implements df4 {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public bm(Context context, bi1 bi1Var) {
        this.a = 1;
        this.b = context.getApplicationContext();
        this.c = bi1Var;
    }

    @Override // defpackage.df4
    public final boolean a(Object obj) {
        int i = this.a;
        Object obj2 = this.b;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                Uri uri = (Uri) obj;
                return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
            case 1:
                return true;
            case 2:
                Iterator it = ((ArrayList) obj2).iterator();
                while (it.hasNext()) {
                    if (((df4) it.next()).a(obj)) {
                        return true;
                    }
                }
                return false;
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                return true;
            default:
                Uri uri2 = (Uri) obj;
                return "android.resource".equals(uri2.getScheme()) && ((Context) obj2).getPackageName().equals(uri2.getAuthority());
        }
    }

    @Override // defpackage.df4
    public final cf4 b(Object obj, int i, int i2, hy4 hy4Var) {
        v32 v32Var;
        cf4 cf4VarB;
        Uri uri;
        int i3 = this.a;
        cf4 cf4VarB2 = null;
        Object obj2 = this.b;
        Object obj3 = this.c;
        switch (i3) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                Uri uri2 = (Uri) obj;
                String strSubstring = uri2.toString().substring(22);
                vu4 vu4Var = new vu4(uri2);
                AssetManager assetManager = (AssetManager) obj2;
                switch (((am) obj3).a) {
                    case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                        v32Var = new v32(assetManager, strSubstring, 0);
                        break;
                    default:
                        v32Var = new v32(assetManager, strSubstring, 1);
                        break;
                }
                return new cf4(vu4Var, v32Var);
            case 1:
                Integer num = (Integer) obj;
                Resources.Theme theme = (Resources.Theme) hy4Var.c(v36.b);
                return new cf4(new vu4(num), new ci1(theme, theme != null ? theme.getResources() : ((Context) obj2).getResources(), (bi1) obj3, num.intValue()));
            case 2:
                ArrayList arrayList = (ArrayList) obj2;
                int size = arrayList.size();
                ArrayList arrayList2 = new ArrayList(size);
                rk3 rk3Var = null;
                for (int i4 = 0; i4 < size; i4++) {
                    df4 df4Var = (df4) arrayList.get(i4);
                    if (df4Var.a(obj) && (cf4VarB = df4Var.b(obj, i, i2, hy4Var)) != null) {
                        rk3Var = cf4VarB.a;
                        arrayList2.add(cf4VarB.c);
                    }
                }
                if (arrayList2.isEmpty() || rk3Var == null) {
                    return null;
                }
                return new cf4(rk3Var, new nh4(arrayList2, (c95) obj3));
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                Integer num2 = (Integer) obj;
                try {
                    uri = Uri.parse("android.resource://" + ((Resources) obj3).getResourcePackageName(num2.intValue()) + '/' + num2);
                    break;
                } catch (Resources.NotFoundException e) {
                    if (Log.isLoggable("ResourceLoader", 5)) {
                        Log.w("ResourceLoader", "Received invalid resource id: " + num2, e);
                    }
                    uri = null;
                }
                if (uri == null) {
                    return null;
                }
                return ((df4) obj2).b(uri, i, i2, hy4Var);
            default:
                Uri uri3 = (Uri) obj;
                df4 df4Var2 = (df4) obj3;
                List<String> pathSegments = uri3.getPathSegments();
                if (pathSegments.size() == 1) {
                    try {
                        int i5 = Integer.parseInt(uri3.getPathSegments().get(0));
                        if (i5 != 0) {
                            cf4VarB2 = df4Var2.b(Integer.valueOf(i5), i, i2, hy4Var);
                        } else if (Log.isLoggable("ResourceUriLoader", 5)) {
                            Log.w("ResourceUriLoader", "Failed to parse a valid non-0 resource id from: " + uri3);
                        }
                        return cf4VarB2;
                    } catch (NumberFormatException e2) {
                        if (!Log.isLoggable("ResourceUriLoader", 5)) {
                            return cf4VarB2;
                        }
                        Log.w("ResourceUriLoader", "Failed to parse resource id from: " + uri3, e2);
                        return cf4VarB2;
                    }
                }
                if (pathSegments.size() != 2) {
                    if (!Log.isLoggable("ResourceUriLoader", 5)) {
                        return null;
                    }
                    Log.w("ResourceUriLoader", "Failed to parse resource uri: " + uri3);
                    return null;
                }
                List<String> pathSegments2 = uri3.getPathSegments();
                Context context = (Context) obj2;
                int identifier = context.getResources().getIdentifier(pathSegments2.get(1), pathSegments2.get(0), context.getPackageName());
                if (identifier != 0) {
                    return df4Var2.b(Integer.valueOf(identifier), i, i2, hy4Var);
                }
                if (!Log.isLoggable("ResourceUriLoader", 5)) {
                    return null;
                }
                Log.w("ResourceUriLoader", "Failed to find resource id for: " + uri3);
                return null;
        }
    }

    public String toString() {
        switch (this.a) {
            case 2:
                return "MultiModelLoader{modelLoaders=" + Arrays.toString(((ArrayList) this.b).toArray()) + '}';
            default:
                return super.toString();
        }
    }

    public bm(Resources resources, df4 df4Var) {
        this.a = 3;
        this.c = resources;
        this.b = df4Var;
    }

    public /* synthetic */ bm(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    public bm(Context context, df4 df4Var) {
        this.a = 4;
        this.b = context.getApplicationContext();
        this.c = df4Var;
    }
}
