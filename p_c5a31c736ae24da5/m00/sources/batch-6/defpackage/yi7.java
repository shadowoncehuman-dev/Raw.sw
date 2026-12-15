package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yi7 extends un2 {
    public static final Class f;
    public static final Constructor g;
    public static final Method h;
    public static final Method i;

    static {
        Class<?> cls;
        Method method;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            Class cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi24Impl", e.getClass().getName(), e);
            cls = null;
            method = null;
            method2 = null;
        }
        g = constructor;
        f = cls;
        h = method2;
        i = method;
    }

    public static boolean d0(Object obj, ByteBuffer byteBuffer, int i2, int i3, boolean z) {
        try {
            return ((Boolean) h.invoke(obj, byteBuffer, Integer.valueOf(i2), null, Integer.valueOf(i3), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public static Typeface e0(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) f, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) i.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final Typeface k(Context context, gd2 gd2Var, Resources resources, int i2) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        MappedByteBuffer map;
        try {
            objNewInstance = g.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            for (hd2 hd2Var : gd2Var.a) {
                int i3 = hd2Var.f;
                File fileW = q23.w(context);
                if (fileW == null) {
                    map = null;
                } else {
                    try {
                        if (q23.j(fileW, resources, i3)) {
                            try {
                                FileInputStream fileInputStream = new FileInputStream(fileW);
                                try {
                                    FileChannel channel = fileInputStream.getChannel();
                                    map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                                    fileInputStream.close();
                                    fileW.delete();
                                } catch (Throwable th) {
                                    try {
                                        fileInputStream.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                    throw th;
                                }
                            } catch (IOException unused2) {
                                map = null;
                            }
                        } else {
                            fileW.delete();
                            map = null;
                        }
                    } catch (Throwable th3) {
                        fileW.delete();
                        throw th3;
                    }
                }
                if (map != null && d0(objNewInstance, map, hd2Var.e, hd2Var.b, hd2Var.c)) {
                }
            }
            return e0(objNewInstance);
        }
        return null;
    }

    public final Typeface l(Context context, qd2[] qd2VarArr, int i2) {
        Object objNewInstance;
        try {
            objNewInstance = g.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            np6 np6Var = new np6(0);
            for (qd2 qd2Var : qd2VarArr) {
                Uri uri = qd2Var.a;
                ByteBuffer byteBufferB = (ByteBuffer) np6Var.get(uri);
                if (byteBufferB == null) {
                    byteBufferB = q23.B(uri, context);
                    np6Var.put(uri, byteBufferB);
                }
                if (byteBufferB != null && d0(objNewInstance, byteBufferB, qd2Var.b, qd2Var.c, qd2Var.d)) {
                }
            }
            Typeface typefaceE0 = e0(objNewInstance);
            if (typefaceE0 != null) {
                return Typeface.create(typefaceE0, i2);
            }
        }
        return null;
    }
}
