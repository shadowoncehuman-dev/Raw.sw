package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class xi7 extends un2 {
    public static Class f = null;
    public static Constructor g = null;
    public static Method h = null;
    public static Method i = null;
    public static boolean j = false;

    public static boolean d0(Object obj, String str, int i2, boolean z) throws NoSuchMethodException {
        e0();
        try {
            return ((Boolean) h.invoke(obj, str, Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            c82.o(e);
            return false;
        }
    }

    public static void e0() throws NoSuchMethodException {
        Method method;
        Class<?> cls;
        Method method2;
        if (j) {
            return;
        }
        j = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi21Impl", e.getClass().getName(), e);
            method = null;
            cls = null;
            method2 = null;
        }
        g = constructor;
        f = cls;
        h = method2;
        i = method;
    }

    @Override // defpackage.un2
    public Typeface k(Context context, gd2 gd2Var, Resources resources, int i2) throws NoSuchMethodException {
        e0();
        try {
            Object objNewInstance = g.newInstance(null);
            for (hd2 hd2Var : gd2Var.a) {
                File fileW = q23.w(context);
                if (fileW == null) {
                    return null;
                }
                try {
                    if (!q23.j(fileW, resources, hd2Var.f)) {
                        return null;
                    }
                    if (!d0(objNewInstance, fileW.getPath(), hd2Var.b, hd2Var.c)) {
                        return null;
                    }
                    fileW.delete();
                } catch (RuntimeException unused) {
                    return null;
                } finally {
                    fileW.delete();
                }
            }
            e0();
            try {
                Object objNewInstance2 = Array.newInstance((Class<?>) f, 1);
                Array.set(objNewInstance2, 0, objNewInstance);
                return (Typeface) i.invoke(null, objNewInstance2);
            } catch (IllegalAccessException | InvocationTargetException e) {
                c82.o(e);
                return null;
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e2) {
            c82.o(e2);
            return null;
        }
    }

    @Override // defpackage.un2
    public Typeface l(Context context, qd2[] qd2VarArr, int i2) {
        File file;
        Typeface typefaceCreateFromFile;
        if (qd2VarArr.length >= 1) {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(un2.o(qd2VarArr, i2).a, "r", null);
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    try {
                        try {
                            String str = Os.readlink("/proc/self/fd/" + parcelFileDescriptorOpenFileDescriptor.getFd());
                            if (OsConstants.S_ISREG(Os.stat(str).st_mode)) {
                                file = new File(str);
                            } else {
                                file = null;
                            }
                        } catch (Throwable th) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (ErrnoException unused) {
                    }
                    if (file != null && file.canRead()) {
                        Typeface typefaceCreateFromFile2 = Typeface.createFromFile(file);
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return typefaceCreateFromFile2;
                    }
                    FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    try {
                        File fileW = q23.w(context);
                        if (fileW == null) {
                            typefaceCreateFromFile = null;
                        } else {
                            try {
                                if (q23.k(fileW, fileInputStream)) {
                                    typefaceCreateFromFile = Typeface.createFromFile(fileW.getPath());
                                    fileW.delete();
                                } else {
                                    fileW.delete();
                                    typefaceCreateFromFile = null;
                                }
                            } catch (RuntimeException unused2) {
                            } catch (Throwable th3) {
                                fileW.delete();
                                throw th3;
                            }
                        }
                        fileInputStream.close();
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return typefaceCreateFromFile;
                    } catch (Throwable th4) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                        }
                        throw th4;
                    }
                }
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return null;
                }
            } catch (IOException unused3) {
            }
        }
        return null;
    }
}
