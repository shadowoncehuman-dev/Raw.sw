package defpackage;

import android.graphics.drawable.Drawable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class vl1 {
    public static final boolean a;
    public static final Method b;
    public static final Field c;
    public static final Field d;
    public static final Field e;
    public static final Field f;

    /* JADX WARN: Code duplicated, block: B:25:0x004a */
    /* JADX WARN: Code duplicated, block: B:26:0x0057 */
    static {
        Method method;
        Field field;
        Field field2;
        boolean z;
        Field field3 = null;
        try {
            Class<?> cls = Class.forName("android.graphics.Insets");
            method = Drawable.class.getMethod("getOpticalInsets", null);
            try {
                field3 = cls.getField("left");
                try {
                    field3 = cls.getField("top");
                    try {
                        field = cls.getField("right");
                        try {
                            field2 = cls.getField("bottom");
                            z = true;
                        } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused) {
                            field2 = null;
                            z = false;
                        }
                    } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused2) {
                        field = null;
                    }
                } catch (ClassNotFoundException unused3) {
                    field = null;
                    field2 = null;
                    z = false;
                    if (z) {
                        b = method;
                        c = field3;
                        d = field3;
                        e = field;
                        f = field2;
                        a = true;
                        return;
                    }
                    b = null;
                    c = null;
                    d = null;
                    e = null;
                    f = null;
                    a = false;
                } catch (NoSuchFieldException unused4) {
                    field = null;
                    field2 = null;
                    z = false;
                    if (z) {
                        b = method;
                        c = field3;
                        d = field3;
                        e = field;
                        f = field2;
                        a = true;
                        return;
                    }
                    b = null;
                    c = null;
                    d = null;
                    e = null;
                    f = null;
                    a = false;
                } catch (NoSuchMethodException unused5) {
                    field = null;
                    field2 = null;
                    z = false;
                    if (z) {
                        b = method;
                        c = field3;
                        d = field3;
                        e = field;
                        f = field2;
                        a = true;
                        return;
                    }
                    b = null;
                    c = null;
                    d = null;
                    e = null;
                    f = null;
                    a = false;
                }
            } catch (ClassNotFoundException unused6) {
                field = null;
                field2 = null;
                z = false;
                if (z) {
                    b = method;
                    c = field3;
                    d = field3;
                    e = field;
                    f = field2;
                    a = true;
                    return;
                }
                b = null;
                c = null;
                d = null;
                e = null;
                f = null;
                a = false;
            } catch (NoSuchFieldException unused7) {
                field = null;
                field2 = null;
                z = false;
                if (z) {
                    b = method;
                    c = field3;
                    d = field3;
                    e = field;
                    f = field2;
                    a = true;
                    return;
                }
                b = null;
                c = null;
                d = null;
                e = null;
                f = null;
                a = false;
            } catch (NoSuchMethodException unused8) {
                field = null;
                field2 = null;
                z = false;
                if (z) {
                    b = method;
                    c = field3;
                    d = field3;
                    e = field;
                    f = field2;
                    a = true;
                    return;
                }
                b = null;
                c = null;
                d = null;
                e = null;
                f = null;
                a = false;
            }
        } catch (ClassNotFoundException unused9) {
            method = null;
        } catch (NoSuchFieldException unused10) {
            method = null;
        } catch (NoSuchMethodException unused11) {
            method = null;
        }
        if (z) {
            b = method;
            c = field3;
            d = field3;
            e = field;
            f = field2;
            a = true;
            return;
        }
        b = null;
        c = null;
        d = null;
        e = null;
        f = null;
        a = false;
    }
}
