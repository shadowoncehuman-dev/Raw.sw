package defpackage;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nk8 {
    public static final Object g = new Object();
    public static volatile wj8 h;
    public static final AtomicInteger i;
    public final b40 a;
    public final String b;
    public final Object c;
    public volatile int d = -1;
    public volatile Object e;
    public final /* synthetic */ int f;

    static {
        new AtomicReference();
        i = new AtomicInteger();
    }

    public /* synthetic */ nk8(b40 b40Var, String str, Object obj, int i2) {
        this.f = i2;
        if (((Uri) b40Var.z) == null) {
            p70.s("Must pass a valid SharedPreferences file name or ContentProvider URI");
            throw null;
        }
        this.a = b40Var;
        this.b = str;
        this.c = obj;
    }

    public final Object a(Object obj) {
        int i2 = this.f;
        String str = this.b;
        switch (i2) {
            case 0:
                if (obj instanceof Long) {
                    return (Long) obj;
                }
                if (obj instanceof String) {
                    try {
                        return Long.valueOf(Long.parseLong((String) obj));
                    } catch (NumberFormatException unused) {
                    }
                }
                String string = obj.toString();
                StringBuilder sb = new StringBuilder(str.length() + 25 + string.length());
                sb.append("Invalid long value for ");
                sb.append(str);
                sb.append(": ");
                sb.append(string);
                Log.e("PhenotypeFlag", sb.toString());
                return null;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                if (obj instanceof Boolean) {
                    return (Boolean) obj;
                }
                if (obj instanceof String) {
                    String str2 = (String) obj;
                    if (oj8.b.matcher(str2).matches()) {
                        return Boolean.TRUE;
                    }
                    if (oj8.c.matcher(str2).matches()) {
                        return Boolean.FALSE;
                    }
                }
                String string2 = obj.toString();
                StringBuilder sb2 = new StringBuilder(str.length() + 28 + string2.length());
                sb2.append("Invalid boolean value for ");
                sb2.append(str);
                sb2.append(": ");
                sb2.append(string2);
                Log.e("PhenotypeFlag", sb2.toString());
                return null;
            case 2:
                if (obj instanceof Double) {
                    return (Double) obj;
                }
                if (obj instanceof Float) {
                    return Double.valueOf(((Float) obj).doubleValue());
                }
                if (obj instanceof String) {
                    try {
                        return Double.valueOf(Double.parseDouble((String) obj));
                    } catch (NumberFormatException unused2) {
                    }
                }
                String string3 = obj.toString();
                StringBuilder sb3 = new StringBuilder(str.length() + 27 + string3.length());
                sb3.append("Invalid double value for ");
                sb3.append(str);
                sb3.append(": ");
                sb3.append(string3);
                Log.e("PhenotypeFlag", sb3.toString());
                return null;
            default:
                if (obj instanceof String) {
                    return (String) obj;
                }
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005a */
    /* JADX WARN: Code duplicated, block: B:36:0x0098 */
    public final Object b() {
        String str;
        Object objA;
        String strF;
        j37 j37Var;
        np6 np6Var;
        int i2 = i.get();
        if (this.d < i2) {
            synchronized (this) {
                try {
                    if (this.d < i2) {
                        wj8 wj8Var = h;
                        ey4 ey4Var = a1.x;
                        Object objA2 = null;
                        if (wj8Var == null || (j37Var = wj8Var.b) == null) {
                            str = null;
                        } else {
                            ey4Var = (ey4) j37Var.get();
                            if (ey4Var.b()) {
                                ak8 ak8Var = (ak8) ey4Var.a();
                                Uri uri = (Uri) this.a.z;
                                String str2 = this.b;
                                if (uri != null) {
                                    np6Var = (np6) ak8Var.a.get(uri.toString());
                                } else {
                                    ak8Var.getClass();
                                    np6Var = null;
                                }
                                if (np6Var == null) {
                                    str = null;
                                } else {
                                    str = (String) np6Var.get("".concat(str2));
                                }
                            } else {
                                str = null;
                            }
                        }
                        t78.r("Must call PhenotypeFlagInitializer.maybeInit() first", wj8Var != null);
                        b40 b40Var = this.a;
                        Uri uri2 = (Uri) b40Var.z;
                        if (uri2 == null) {
                            Context context = wj8Var.a;
                            throw null;
                        }
                        yj8 yj8VarA = kk8.a(uri2, wj8Var.a) ? yj8.a(wj8Var.a.getContentResolver(), uri2, zh.A) : null;
                        if (yj8VarA != null) {
                            String str3 = (String) yj8VarA.b().get(this.b);
                            if (str3 != null) {
                                objA = a(str3);
                            } else {
                                objA = null;
                            }
                        } else {
                            objA = null;
                        }
                        if (objA == null) {
                            if (!b40Var.y && (strF = dk8.c(wj8Var.a).f(this.b)) != null) {
                                objA2 = a(strF);
                            }
                            objA = objA2 == null ? this.c : objA2;
                        }
                        if (ey4Var.b()) {
                            objA = str == null ? this.c : a(str);
                        }
                        this.e = objA;
                        this.d = i2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.e;
    }
}
