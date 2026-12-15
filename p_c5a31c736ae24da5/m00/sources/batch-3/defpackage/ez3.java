package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class ez3 {
    public static final HashMap a = new HashMap();
    public static final HashSet b = new HashSet();
    public static final byte[] c = {80, 75, 3, 4};
    public static final byte[] d = {31, -117, 8};

    public static xz3 a(String str, Callable callable, Runnable runnable) {
        zy3 zy3VarA = str == null ? null : az3.b.a(str);
        xz3 xz3Var = zy3VarA != null ? new xz3(zy3VarA) : null;
        HashMap map = a;
        if (str != null && map.containsKey(str)) {
            xz3Var = (xz3) map.get(str);
        }
        if (xz3Var != null) {
            if (runnable != null) {
                runnable.run();
            }
            return xz3Var;
        }
        xz3 xz3Var2 = new xz3(callable, false);
        if (str != null) {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            xz3Var2.b(new cz3(str, atomicBoolean, 0));
            xz3Var2.a(new cz3(str, atomicBoolean, 1));
            if (!atomicBoolean.get()) {
                map.put(str, xz3Var2);
                if (map.size() == 1) {
                    j();
                }
            }
        }
        return xz3Var2;
    }

    public static vz3 b(Context context, String str, String str2) {
        zy3 zy3VarA = str2 == null ? null : az3.b.a(str2);
        if (zy3VarA != null) {
            return new vz3(zy3VarA);
        }
        try {
            return c(context, context.getAssets().open(str), str2);
        } catch (IOException e) {
            return new vz3(e);
        }
    }

    public static vz3 c(Context context, InputStream inputStream, String str) {
        zy3 zy3VarA = str == null ? null : az3.b.a(str);
        if (zy3VarA != null) {
            return new vz3(zy3VarA);
        }
        try {
            mv5 mv5Var = new mv5(q40.E(inputStream));
            if (i(mv5Var, c).booleanValue()) {
                return g(context, new ZipInputStream(new t50(mv5Var, 1)), str);
            }
            if (i(mv5Var, d).booleanValue()) {
                return d(new GZIPInputStream(new t50(mv5Var, 1)), str);
            }
            String[] strArr = se3.B;
            return e(new af3(mv5Var), str, true);
        } catch (IOException e) {
            return new vz3(e);
        }
    }

    public static vz3 d(InputStream inputStream, String str) {
        mv5 mv5Var = new mv5(q40.E(inputStream));
        String[] strArr = se3.B;
        return e(new af3(mv5Var), str, true);
    }

    public static vz3 e(af3 af3Var, String str, boolean z) {
        try {
            zy3 zy3VarA = str == null ? null : az3.b.a(str);
            if (zy3VarA != null) {
                return new vz3(zy3VarA);
            }
            zy3 zy3VarA2 = fz3.a(af3Var);
            if (str != null) {
                az3.b.a.m(str, zy3VarA2);
            }
            return new vz3(zy3VarA2);
        } catch (Exception e) {
            return new vz3(e);
        } finally {
            if (z) {
                cr7.b(af3Var);
            }
        }
    }

    public static vz3 f(int i, Context context, String str) {
        zy3 zy3VarA = str == null ? null : az3.b.a(str);
        if (zy3VarA != null) {
            return new vz3(zy3VarA);
        }
        try {
            mv5 mv5Var = new mv5(q40.E(context.getResources().openRawResource(i)));
            if (i(mv5Var, c).booleanValue()) {
                return g(context, new ZipInputStream(new t50(mv5Var, 1)), str);
            }
            if (!i(mv5Var, d).booleanValue()) {
                String[] strArr = se3.B;
                return e(new af3(mv5Var), str, true);
            }
            try {
                return d(new GZIPInputStream(new t50(mv5Var, 1)), str);
            } catch (IOException e) {
                return new vz3(e);
            }
        } catch (Resources.NotFoundException e2) {
            return new vz3(e2);
        }
    }

    public static vz3 g(Context context, ZipInputStream zipInputStream, String str) {
        try {
            return h(context, zipInputStream, str);
        } finally {
            cr7.b(zipInputStream);
        }
    }

    public static vz3 h(Context context, ZipInputStream zipInputStream, String str) {
        rz3 rz3Var;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        try {
            zy3 zy3VarA = str == null ? null : az3.b.a(str);
            if (zy3VarA != null) {
                return new vz3(zy3VarA);
            }
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            zy3 zy3Var = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().contains(".json")) {
                    mv5 mv5Var = new mv5(q40.E(zipInputStream));
                    String[] strArr = se3.B;
                    zy3Var = e(new af3(mv5Var), null, false).a;
                } else if (name.contains(".png") || name.contains(".webp") || name.contains(".jpg") || name.contains(".jpeg")) {
                    String[] strArrSplit = name.split("/");
                    map.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
                } else if (name.contains(".ttf") || name.contains(".otf")) {
                    String[] strArrSplit2 = name.split("/");
                    String str2 = strArrSplit2[strArrSplit2.length - 1];
                    String str3 = str2.split("\\.")[0];
                    if (context == null) {
                        return new vz3(new IllegalStateException("Unable to extract font " + str3 + " please pass a non-null Context parameter"));
                    }
                    File file = new File(context.getCacheDir(), str2);
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                            try {
                                byte[] bArr = new byte[4096];
                                while (true) {
                                    int i = zipInputStream.read(bArr);
                                    if (i == -1) {
                                        break;
                                    }
                                    fileOutputStream2.write(bArr, 0, i);
                                }
                                fileOutputStream2.flush();
                                fileOutputStream2.close();
                                fileOutputStream.close();
                            } catch (Throwable th) {
                                try {
                                    fileOutputStream2.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                            throw th3;
                        }
                    } catch (Throwable th5) {
                        mx3.c("Unable to save font " + str3 + " to the temporary file: " + str2 + ". ", th5);
                    }
                    Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                    if (!file.delete()) {
                        mx3.b("Failed to delete temp font file " + file.getAbsolutePath() + ".");
                    }
                    map2.put(str3, typefaceCreateFromFile);
                } else {
                    zipInputStream.closeEntry();
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (zy3Var == null) {
                return new vz3(new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : map.entrySet()) {
                String str4 = (String) entry.getKey();
                Iterator it = ((HashMap) zy3Var.c()).values().iterator();
                do {
                    if (!it.hasNext()) {
                        rz3Var = null;
                        break;
                    }
                    rz3Var = (rz3) it.next();
                } while (!rz3Var.d.equals(str4));
                if (rz3Var != null) {
                    rz3Var.f = cr7.d(rz3Var.a, rz3Var.b, (Bitmap) entry.getValue());
                }
            }
            for (Map.Entry entry2 : map2.entrySet()) {
                boolean z = false;
                for (mc2 mc2Var : zy3Var.f.values()) {
                    if (mc2Var.a.equals(entry2.getKey())) {
                        mc2Var.d = (Typeface) entry2.getValue();
                        z = true;
                    }
                }
                if (!z) {
                    mx3.b("Parsed font for " + ((String) entry2.getKey()) + " however it was not found in the animation.");
                }
            }
            if (map.isEmpty()) {
                Iterator it2 = ((HashMap) zy3Var.c()).entrySet().iterator();
                while (it2.hasNext()) {
                    rz3 rz3Var2 = (rz3) ((Map.Entry) it2.next()).getValue();
                    if (rz3Var2 == null) {
                        return null;
                    }
                    String str5 = rz3Var2.d;
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = true;
                    options.inDensity = 160;
                    if (str5.startsWith("data:") && str5.indexOf("base64,") > 0) {
                        try {
                            byte[] bArrDecode = Base64.decode(str5.substring(str5.indexOf(44) + 1), 0);
                            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                            if (bitmapDecodeByteArray != null) {
                                rz3Var2.f = cr7.d(rz3Var2.a, rz3Var2.b, bitmapDecodeByteArray);
                            }
                        } catch (IllegalArgumentException e) {
                            mx3.c("data URL did not have correct base64 format.", e);
                            return null;
                        }
                    }
                }
            }
            if (str != null) {
                az3.b.a.m(str, zy3Var);
            }
            return new vz3(zy3Var);
        } catch (IOException e2) {
            return new vz3(e2);
        }
    }

    public static Boolean i(mv5 mv5Var, byte[] bArr) {
        try {
            mv5 mv5VarPeek = mv5Var.peek();
            for (byte b2 : bArr) {
                if (mv5VarPeek.readByte() != b2) {
                    return Boolean.FALSE;
                }
            }
            mv5VarPeek.close();
            return Boolean.TRUE;
        } catch (Exception unused) {
            mx3.a.getClass();
            return Boolean.FALSE;
        } catch (NoSuchMethodError unused2) {
            return Boolean.FALSE;
        }
    }

    public static void j() {
        ArrayList arrayList = new ArrayList(b);
        if (arrayList.size() > 0) {
            throw d37.h(0, arrayList);
        }
    }

    public static String k(Context context, int i) {
        return dr0.m(new StringBuilder("rawRes"), (context.getResources().getConfiguration().uiMode & 48) == 32 ? "_night_" : "_day_", i);
    }
}
