package defpackage;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class to1 {
    public static Boolean e = null;
    public static String f = null;
    public static boolean g = false;
    public static int h = -1;
    public static Boolean i;
    public static xo8 m;
    public static zp8 n;
    public final Context a;
    public static final ThreadLocal j = new ThreadLocal();
    public static final r41 k = new r41(13);
    public static final xe4 l = new xe4(22);
    public static final bj4 b = new bj4(24);
    public static final ck4 c = new ck4(24);
    public static final dk4 d = new dk4(24);

    public to1(Context context) {
        this.a = context;
    }

    public static int a(Context context, String str) {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            StringBuilder sb = new StringBuilder(str.length() + 61);
            sb.append("com.google.android.gms.dynamite.descriptors.");
            sb.append(str);
            sb.append(".ModuleDescriptor");
            Class<?> clsLoadClass = classLoader.loadClass(sb.toString());
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (ek8.n(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            String strValueOf = String.valueOf(declaredField.get(null));
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 50 + str.length() + 1);
            sb2.append("Module descriptor id '");
            sb2.append(strValueOf);
            sb2.append("' didn't match expected id '");
            sb2.append(str);
            sb2.append("'");
            Log.e("DynamiteModule", sb2.toString());
            return 0;
        } catch (ClassNotFoundException unused) {
            StringBuilder sb3 = new StringBuilder(str.length() + 45);
            sb3.append("Local module descriptor class for ");
            sb3.append(str);
            sb3.append(" not found.");
            Log.w("DynamiteModule", sb3.toString());
            return 0;
        } catch (Exception e2) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e2.getMessage())));
            return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x023d */
    /* JADX WARN: Code duplicated, block: B:102:0x024e */
    /* JADX WARN: Code duplicated, block: B:105:0x0264 */
    /* JADX WARN: Code duplicated, block: B:106:0x026d */
    /* JADX WARN: Code duplicated, block: B:108:0x0275 */
    /* JADX WARN: Code duplicated, block: B:110:0x027f */
    /* JADX WARN: Code duplicated, block: B:114:0x028d */
    /* JADX WARN: Code duplicated, block: B:136:0x02fb */
    /* JADX WARN: Code duplicated, block: B:137:0x0301 */
    /* JADX WARN: Code duplicated, block: B:140:0x030a */
    /* JADX WARN: Code duplicated, block: B:145:0x031b */
    /* JADX WARN: Code duplicated, block: B:160:0x0134 */
    /* JADX WARN: Code duplicated, block: B:163:0x00f2 */
    /* JADX WARN: Code duplicated, block: B:19:0x00c3 */
    /* JADX WARN: Code duplicated, block: B:22:0x00d7 */
    /* JADX WARN: Code duplicated, block: B:23:0x00db */
    /* JADX WARN: Code duplicated, block: B:26:0x00e2 */
    /* JADX WARN: Code duplicated, block: B:29:0x00e9 */
    /* JADX WARN: Code duplicated, block: B:31:0x00ec */
    /* JADX WARN: Code duplicated, block: B:37:0x00f8 */
    /* JADX WARN: Code duplicated, block: B:40:0x00fd */
    /* JADX WARN: Code duplicated, block: B:42:0x0104 */
    /* JADX WARN: Code duplicated, block: B:47:0x0139 */
    /* JADX WARN: Code duplicated, block: B:77:0x01ba */
    /* JADX WARN: Code duplicated, block: B:82:0x01c5 */
    /* JADX WARN: Code duplicated, block: B:84:0x01f8 */
    /* JADX WARN: Code duplicated, block: B:86:0x020b */
    /* JADX WARN: Code duplicated, block: B:88:0x0213 */
    /* JADX WARN: Code duplicated, block: B:97:0x022f */
    /* JADX WARN: Code duplicated, block: B:99:0x0239 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v3, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r30v0, types: [so1] */
    public static to1 c(Context context, so1 so1Var, String str) throws qo1 {
        qo1 e2;
        ?? r10;
        int i2;
        to1 to1Var;
        Cursor cursor;
        int i3;
        Throwable th;
        RemoteException e3;
        Throwable th2;
        Boolean bool;
        xo8 xo8VarH;
        int i4;
        sw2 sw2VarL;
        Object objM;
        rm8 rm8Var;
        zp8 zp8Var;
        rm8 rm8Var2;
        boolean z;
        sw2 sw2VarL2;
        Cursor cursor2;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new qo1("null application Context");
        }
        ThreadLocal threadLocal = j;
        rm8 rm8Var3 = (rm8) threadLocal.get();
        rm8 rm8Var4 = new rm8();
        threadLocal.set(rm8Var4);
        r41 r41Var = k;
        Long l2 = (Long) r41Var.get();
        long jLongValue = l2.longValue();
        try {
            r41Var.set(Long.valueOf(SystemClock.uptimeMillis()));
            a5 a5VarC = so1Var.c(context, str, l);
            String str2 = "DynamiteModule";
            int i5 = a5VarC.a;
            int i6 = a5VarC.b;
            StringBuilder sb = new StringBuilder(str.length() + 26 + String.valueOf(i5).length() + 19 + str.length() + 1 + String.valueOf(i6).length());
            sb.append("Considering local module ");
            sb.append(str);
            sb.append(":");
            sb.append(i5);
            sb.append(" and remote module ");
            sb.append(str);
            sb.append(":");
            sb.append(i6);
            Log.i("DynamiteModule", sb.toString());
            int i7 = a5VarC.c;
            if (i7 != 0) {
                if (i7 != -1) {
                    if (i7 == 1 || a5VarC.b != 0) {
                        if (i7 == -1) {
                            Log.i("DynamiteModule", "Selected local version of ".concat(str));
                            to1 to1Var2 = new to1(applicationContext);
                            if (jLongValue == 0) {
                                r41Var.remove();
                            } else {
                                r41Var.set(l2);
                            }
                            cursor2 = rm8Var4.a;
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            threadLocal.set(rm8Var3);
                            return to1Var2;
                        }
                        if (i7 == 1) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(i7).length() + 36);
                            sb2.append("VersionPolicy returned invalid code:");
                            sb2.append(i7);
                            throw new qo1(sb2.toString());
                        }
                        try {
                            try {
                                i3 = a5VarC.b;
                                try {
                                    try {
                                        try {
                                            synchronized (to1.class) {
                                                try {
                                                    if (e(context)) {
                                                        throw new qo1("Remote loading disabled");
                                                    }
                                                    bool = e;
                                                    if (bool != null) {
                                                        throw new qo1("Failed to determine which loading route to use.");
                                                    }
                                                    if (bool.booleanValue()) {
                                                        StringBuilder sb3 = new StringBuilder(str.length() + 40 + String.valueOf(i3).length());
                                                        sb3.append("Selected remote version of ");
                                                        sb3.append(str);
                                                        sb3.append(", version >= ");
                                                        sb3.append(i3);
                                                        Log.i("DynamiteModule", sb3.toString());
                                                        synchronized (to1.class) {
                                                            zp8Var = n;
                                                        }
                                                        if (zp8Var != null) {
                                                            throw new qo1("DynamiteLoaderV2 was not cached.");
                                                        }
                                                        rm8Var2 = (rm8) threadLocal.get();
                                                        if (rm8Var2 != null || rm8Var2.a == null) {
                                                            throw new qo1("No result cursor");
                                                        }
                                                        Context applicationContext2 = context.getApplicationContext();
                                                        Cursor cursor3 = rm8Var2.a;
                                                        new yu4(null);
                                                        synchronized (to1.class) {
                                                            z = h >= 2;
                                                        }
                                                        if (z) {
                                                            Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                                                            sw2VarL2 = zp8Var.M(new yu4(applicationContext2), str, i3, new yu4(cursor3));
                                                        } else {
                                                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                                            sw2VarL2 = zp8Var.L(new yu4(applicationContext2), str, i3, new yu4(cursor3));
                                                        }
                                                        Context context2 = (Context) yu4.M(sw2VarL2);
                                                        if (context2 == null) {
                                                            throw new qo1("Failed to get module context");
                                                        }
                                                        to1Var = new to1(context2);
                                                    } else {
                                                        StringBuilder sb4 = new StringBuilder(str.length() + 40 + String.valueOf(i3).length());
                                                        sb4.append("Selected remote version of ");
                                                        sb4.append(str);
                                                        sb4.append(", version >= ");
                                                        sb4.append(i3);
                                                        Log.i("DynamiteModule", sb4.toString());
                                                        xo8VarH = h(context);
                                                        if (xo8VarH != null) {
                                                            throw new qo1("Failed to create IDynamiteLoader.");
                                                        }
                                                        Parcel parcelE = xo8VarH.e(xo8VarH.I(), 6);
                                                        i4 = parcelE.readInt();
                                                        parcelE.recycle();
                                                        if (i4 >= 3) {
                                                            rm8Var = (rm8) threadLocal.get();
                                                            if (rm8Var != null) {
                                                                throw new qo1("No cached result cursor holder");
                                                            }
                                                            sw2VarL = xo8VarH.O(new yu4(context), str, i3, new yu4(rm8Var.a));
                                                        } else if (i4 == 2) {
                                                            Log.w("DynamiteModule", "IDynamite loader version = 2");
                                                            sw2VarL = xo8VarH.M(new yu4(context), str, i3);
                                                        } else {
                                                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                                            sw2VarL = xo8VarH.L(new yu4(context), str, i3);
                                                        }
                                                        objM = yu4.M(sw2VarL);
                                                        if (objM != null) {
                                                            throw new qo1("Failed to load remote module.");
                                                        }
                                                        to1Var = new to1((Context) objM);
                                                    }
                                                    if (jLongValue == 0) {
                                                        k.remove();
                                                    } else {
                                                        k.set(l2);
                                                    }
                                                    cursor = rm8Var4.a;
                                                    if (cursor != null) {
                                                        cursor.close();
                                                    }
                                                    j.set(rm8Var3);
                                                    return to1Var;
                                                } catch (Throwable th3) {
                                                    th2 = th3;
                                                    throw th2;
                                                }
                                            }
                                        } catch (Throwable th4) {
                                            th2 = th4;
                                        }
                                    } catch (RemoteException e4) {
                                        e3 = e4;
                                        throw new qo1("Failed to load remote module.", e3);
                                    } catch (qo1 e5) {
                                        throw e5;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        throw new qo1("Failed to load remote module.", th);
                                    }
                                } catch (RemoteException e6) {
                                    e3 = e6;
                                    throw new qo1("Failed to load remote module.", e3);
                                } catch (qo1 e7) {
                                    throw e7;
                                } catch (Throwable th6) {
                                    th = th6;
                                    throw new qo1("Failed to load remote module.", th);
                                }
                            } catch (qo1 e8) {
                                e2 = e8;
                                r10 = str2;
                                String message = e2.getMessage();
                                StringBuilder sb5 = new StringBuilder(String.valueOf(message).length() + 30);
                                sb5.append("Failed to load remote module: ");
                                sb5.append(message);
                                Log.w("DynamiteModule", sb5.toString());
                                i2 = a5VarC.a;
                                if (i2 != 0 || so1Var.c(r10, str, new fa2(i2, false)).c != -1) {
                                    throw new qo1("Remote load failed. No local fallback found.", e2);
                                }
                                Log.i("DynamiteModule", "Selected local version of ".concat(str));
                                to1Var = new to1(applicationContext);
                            }
                        } catch (qo1 e9) {
                            e2 = e9;
                            r10 = context;
                            String message2 = e2.getMessage();
                            StringBuilder sb6 = new StringBuilder(String.valueOf(message2).length() + 30);
                            sb6.append("Failed to load remote module: ");
                            sb6.append(message2);
                            Log.w("DynamiteModule", sb6.toString());
                            i2 = a5VarC.a;
                            if (i2 != 0) {
                            }
                            throw new qo1("Remote load failed. No local fallback found.", e2);
                        }
                    }
                } else if (a5VarC.a != 0) {
                    i7 = -1;
                    if (i7 == 1) {
                    }
                    if (i7 == -1) {
                        Log.i("DynamiteModule", "Selected local version of ".concat(str));
                        to1 to1Var3 = new to1(applicationContext);
                        if (jLongValue == 0) {
                            r41Var.remove();
                        } else {
                            r41Var.set(l2);
                        }
                        cursor2 = rm8Var4.a;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        threadLocal.set(rm8Var3);
                        return to1Var3;
                    }
                    if (i7 == 1) {
                        StringBuilder sb7 = new StringBuilder(String.valueOf(i7).length() + 36);
                        sb7.append("VersionPolicy returned invalid code:");
                        sb7.append(i7);
                        throw new qo1(sb7.toString());
                    }
                    try {
                        try {
                            i3 = a5VarC.b;
                            try {
                                try {
                                    try {
                                        synchronized (to1.class) {
                                            try {
                                                if (e(context)) {
                                                    throw new qo1("Remote loading disabled");
                                                }
                                                bool = e;
                                                if (bool != null) {
                                                    throw new qo1("Failed to determine which loading route to use.");
                                                }
                                                if (bool.booleanValue()) {
                                                    StringBuilder sb8 = new StringBuilder(str.length() + 40 + String.valueOf(i3).length());
                                                    sb8.append("Selected remote version of ");
                                                    sb8.append(str);
                                                    sb8.append(", version >= ");
                                                    sb8.append(i3);
                                                    Log.i("DynamiteModule", sb8.toString());
                                                    synchronized (to1.class) {
                                                        zp8Var = n;
                                                        if (zp8Var != null) {
                                                            throw new qo1("DynamiteLoaderV2 was not cached.");
                                                        }
                                                        rm8Var2 = (rm8) threadLocal.get();
                                                        if (rm8Var2 != null) {
                                                        }
                                                        throw new qo1("No result cursor");
                                                    }
                                                }
                                                StringBuilder sb9 = new StringBuilder(str.length() + 40 + String.valueOf(i3).length());
                                                sb9.append("Selected remote version of ");
                                                sb9.append(str);
                                                sb9.append(", version >= ");
                                                sb9.append(i3);
                                                Log.i("DynamiteModule", sb9.toString());
                                                xo8VarH = h(context);
                                                if (xo8VarH != null) {
                                                    throw new qo1("Failed to create IDynamiteLoader.");
                                                }
                                                Parcel parcelE2 = xo8VarH.e(xo8VarH.I(), 6);
                                                i4 = parcelE2.readInt();
                                                parcelE2.recycle();
                                                if (i4 >= 3) {
                                                    rm8Var = (rm8) threadLocal.get();
                                                    if (rm8Var != null) {
                                                        throw new qo1("No cached result cursor holder");
                                                    }
                                                    sw2VarL = xo8VarH.O(new yu4(context), str, i3, new yu4(rm8Var.a));
                                                } else if (i4 == 2) {
                                                    Log.w("DynamiteModule", "IDynamite loader version = 2");
                                                    sw2VarL = xo8VarH.M(new yu4(context), str, i3);
                                                } else {
                                                    Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                                    sw2VarL = xo8VarH.L(new yu4(context), str, i3);
                                                }
                                                objM = yu4.M(sw2VarL);
                                                if (objM != null) {
                                                    throw new qo1("Failed to load remote module.");
                                                }
                                                to1Var = new to1((Context) objM);
                                                if (jLongValue == 0) {
                                                    k.remove();
                                                } else {
                                                    k.set(l2);
                                                }
                                                cursor = rm8Var4.a;
                                                if (cursor != null) {
                                                    cursor.close();
                                                }
                                                j.set(rm8Var3);
                                                return to1Var;
                                            } catch (Throwable th7) {
                                                th2 = th7;
                                                throw th2;
                                            }
                                        }
                                    } catch (Throwable th8) {
                                        th2 = th8;
                                    }
                                } catch (RemoteException e10) {
                                    e3 = e10;
                                    throw new qo1("Failed to load remote module.", e3);
                                } catch (qo1 e11) {
                                    throw e11;
                                } catch (Throwable th9) {
                                    th = th9;
                                    throw new qo1("Failed to load remote module.", th);
                                }
                            } catch (RemoteException e12) {
                                e3 = e12;
                                throw new qo1("Failed to load remote module.", e3);
                            } catch (qo1 e13) {
                                throw e13;
                            } catch (Throwable th10) {
                                th = th10;
                                throw new qo1("Failed to load remote module.", th);
                            }
                        } catch (qo1 e14) {
                            e2 = e14;
                            r10 = str2;
                            String message3 = e2.getMessage();
                            StringBuilder sb10 = new StringBuilder(String.valueOf(message3).length() + 30);
                            sb10.append("Failed to load remote module: ");
                            sb10.append(message3);
                            Log.w("DynamiteModule", sb10.toString());
                            i2 = a5VarC.a;
                            if (i2 != 0 || so1Var.c(r10, str, new fa2(i2, false)).c != -1) {
                                throw new qo1("Remote load failed. No local fallback found.", e2);
                            }
                            Log.i("DynamiteModule", "Selected local version of ".concat(str));
                            to1Var = new to1(applicationContext);
                        }
                    } catch (qo1 e15) {
                        e2 = e15;
                        r10 = context;
                        String message4 = e2.getMessage();
                        StringBuilder sb11 = new StringBuilder(String.valueOf(message4).length() + 30);
                        sb11.append("Failed to load remote module: ");
                        sb11.append(message4);
                        Log.w("DynamiteModule", sb11.toString());
                        i2 = a5VarC.a;
                        if (i2 != 0) {
                        }
                        throw new qo1("Remote load failed. No local fallback found.", e2);
                    }
                }
            }
            int i8 = a5VarC.a;
            int i9 = a5VarC.b;
            StringBuilder sb12 = new StringBuilder(str.length() + 46 + String.valueOf(i8).length() + 23 + String.valueOf(i9).length() + 1);
            sb12.append("No acceptable module ");
            sb12.append(str);
            sb12.append(" found. Local version is ");
            sb12.append(i8);
            sb12.append(" and remote version is ");
            sb12.append(i9);
            sb12.append(".");
            throw new qo1(sb12.toString());
        } catch (Throwable th11) {
            if (jLongValue == 0) {
                k.remove();
            } else {
                k.set(l2);
            }
            Cursor cursor4 = rm8Var4.a;
            if (cursor4 != null) {
                cursor4.close();
            }
            j.set(rm8Var3);
            throw th11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0191 */
    /* JADX WARN: Code duplicated, block: B:51:0x00b4 */
    public static int d(Context context, String str, boolean z) {
        Throwable th;
        RemoteException remoteException;
        int i2;
        Cursor cursor;
        try {
            synchronized (to1.class) {
                Boolean bool = e;
                boolean z2 = true;
                Cursor cursor2 = null;
                if (bool == null) {
                    try {
                        Field declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteModule.DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                        synchronized (declaredField.getDeclaringClass()) {
                            try {
                                ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                                if (classLoader == ClassLoader.getSystemClassLoader()) {
                                    bool = Boolean.FALSE;
                                } else if (classLoader != null) {
                                    try {
                                        g(classLoader);
                                    } catch (qo1 unused) {
                                    }
                                    bool = Boolean.TRUE;
                                } else {
                                    if (!e(context)) {
                                        return 0;
                                    }
                                    if (g) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    } else {
                                        Boolean bool2 = Boolean.TRUE;
                                        if (bool2.equals(null)) {
                                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                                            bool = Boolean.FALSE;
                                        } else {
                                            try {
                                                int iF = f(context, str, z, true);
                                                String str2 = f;
                                                if (str2 != null && !str2.isEmpty()) {
                                                    ClassLoader classLoaderF = oc8.F();
                                                    if (classLoaderF == null) {
                                                        if (Build.VERSION.SDK_INT >= 29) {
                                                            fl.g();
                                                            String str3 = f;
                                                            lq7.l(str3);
                                                            classLoaderF = fl.e(ClassLoader.getSystemClassLoader(), str3);
                                                        } else {
                                                            String str4 = f;
                                                            lq7.l(str4);
                                                            classLoaderF = new ce8(str4, ClassLoader.getSystemClassLoader());
                                                        }
                                                    }
                                                    g(classLoaderF);
                                                    declaredField.set(null, classLoaderF);
                                                    e = bool2;
                                                    return iF;
                                                }
                                                return iF;
                                            } catch (qo1 unused2) {
                                                declaredField.set(null, ClassLoader.getSystemClassLoader());
                                                bool = Boolean.FALSE;
                                            }
                                        }
                                    }
                                }
                                e = bool;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e2) {
                        String string = e2.toString();
                        StringBuilder sb = new StringBuilder(string.length() + 30);
                        sb.append("Failed to load module via V2: ");
                        sb.append(string);
                        Log.w("DynamiteModule", sb.toString());
                        bool = Boolean.FALSE;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return f(context, str, z, false);
                    } catch (qo1 e3) {
                        String message = e3.getMessage();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 42);
                        sb2.append("Failed to retrieve remote module version: ");
                        sb2.append(message);
                        Log.w("DynamiteModule", sb2.toString());
                        return 0;
                    }
                }
                xo8 xo8VarH = h(context);
                try {
                    if (xo8VarH == null) {
                        return 0;
                    }
                    try {
                        Parcel parcelE = xo8VarH.e(xo8VarH.I(), 6);
                        int i3 = parcelE.readInt();
                        parcelE.recycle();
                        if (i3 >= 3) {
                            ThreadLocal threadLocal = j;
                            rm8 rm8Var = (rm8) threadLocal.get();
                            if (rm8Var != null && (cursor = rm8Var.a) != null) {
                                return cursor.getInt(0);
                            }
                            Cursor cursor3 = (Cursor) yu4.M(xo8VarH.N(new yu4(context), str, z, ((Long) k.get()).longValue()));
                            try {
                                if (cursor3 != null && cursor3.moveToFirst()) {
                                    i2 = cursor3.getInt(0);
                                    if (i2 > 0) {
                                        rm8 rm8Var2 = (rm8) threadLocal.get();
                                        if (rm8Var2 == null || rm8Var2.a != null) {
                                            z2 = false;
                                        } else {
                                            rm8Var2.a = cursor3;
                                        }
                                        cursor2 = z2 ? null : cursor3;
                                    }
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                }
                                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                                if (cursor3 == null) {
                                    return 0;
                                }
                                cursor3.close();
                                return 0;
                            } catch (RemoteException e4) {
                                remoteException = e4;
                                cursor2 = cursor3;
                                String message2 = remoteException.getMessage();
                                StringBuilder sb3 = new StringBuilder(String.valueOf(message2).length() + 42);
                                sb3.append("Failed to retrieve remote module version: ");
                                sb3.append(message2);
                                Log.w("DynamiteModule", sb3.toString());
                                if (cursor2 == null) {
                                    return 0;
                                }
                                cursor2.close();
                                return 0;
                            } catch (Throwable th3) {
                                th = th3;
                                cursor2 = cursor3;
                                if (cursor2 == null) {
                                    throw th;
                                }
                                cursor2.close();
                                throw th;
                            }
                        }
                        if (i3 == 2) {
                            Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                            yu4 yu4Var = new yu4(context);
                            Parcel parcelI = xo8VarH.I();
                            ld8.b(parcelI, yu4Var);
                            parcelI.writeString(str);
                            parcelI.writeInt(z ? 1 : 0);
                            Parcel parcelE2 = xo8VarH.e(parcelI, 5);
                            i2 = parcelE2.readInt();
                            parcelE2.recycle();
                        } else {
                            Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                            yu4 yu4Var2 = new yu4(context);
                            Parcel parcelI2 = xo8VarH.I();
                            ld8.b(parcelI2, yu4Var2);
                            parcelI2.writeString(str);
                            parcelI2.writeInt(z ? 1 : 0);
                            Parcel parcelE3 = xo8VarH.e(parcelI2, 3);
                            i2 = parcelE3.readInt();
                            parcelE3.recycle();
                        }
                        return i2;
                    } catch (RemoteException e5) {
                        remoteException = e5;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        } catch (Throwable th5) {
            try {
                lq7.l(context);
                throw th5;
            } catch (Exception e6) {
                Log.e("CrashUtils", "Error adding exception to DropBox!", e6);
                throw th5;
            }
        }
    }

    public static boolean e(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(i)) {
            return true;
        }
        boolean z = false;
        if (i == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", Build.VERSION.SDK_INT >= 29 ? 268435456 : 0);
            if (wo2.b.b(context, 10000000) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                z = true;
            }
            i = Boolean.valueOf(z);
            if (z && (applicationInfo = providerInfoResolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                g = true;
            }
        }
        if (!z) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:85:0x013a */
    public static int f(Context context, String str, boolean z, boolean z2) throws Throwable {
        Exception exc;
        Throwable th;
        MatrixCursor matrixCursor;
        boolean z3;
        MatrixCursor matrixCursor2 = null;
        try {
            try {
                boolean z4 = true;
                Uri uriBuild = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartUptime", String.valueOf(((Long) k.get()).longValue())).build();
                ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uriBuild);
                boolean z5 = false;
                if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                    matrixCursor = null;
                } else {
                    try {
                        Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uriBuild, null, null, null, null);
                        if (cursorQuery == null) {
                            contentProviderClientAcquireUnstableContentProviderClient.release();
                            matrixCursor = null;
                        } else {
                            try {
                                int count = cursorQuery.getCount();
                                int columnCount = cursorQuery.getColumnCount();
                                matrixCursor = new MatrixCursor(cursorQuery.getColumnNames(), count);
                                for (int i2 = 0; i2 < count; i2++) {
                                    if (!cursorQuery.moveToPosition(i2)) {
                                        throw new RemoteException("Cursor read incomplete (ContentProvider dead?)");
                                    }
                                    Object[] objArr = new Object[columnCount];
                                    for (int i3 = 0; i3 < columnCount; i3++) {
                                        int type = cursorQuery.getType(i3);
                                        if (type == 0) {
                                            objArr[i3] = null;
                                        } else if (type == 1) {
                                            objArr[i3] = Long.valueOf(cursorQuery.getLong(i3));
                                        } else if (type == 2) {
                                            objArr[i3] = Double.valueOf(cursorQuery.getDouble(i3));
                                        } else if (type == 3) {
                                            objArr[i3] = cursorQuery.getString(i3);
                                        } else {
                                            if (type != 4) {
                                                throw new RemoteException("Unknown column type");
                                            }
                                            objArr[i3] = cursorQuery.getBlob(i3);
                                        }
                                    }
                                    matrixCursor.addRow(objArr);
                                }
                                cursorQuery.close();
                                contentProviderClientAcquireUnstableContentProviderClient.release();
                            } catch (Throwable th2) {
                                try {
                                    cursorQuery.close();
                                    throw th2;
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                    throw th2;
                                }
                            }
                        }
                    } catch (RemoteException unused) {
                    } catch (Throwable th4) {
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        throw th4;
                    }
                }
                try {
                    if (matrixCursor == null || !matrixCursor.moveToFirst()) {
                        Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                        throw new qo1("Failed to connect to dynamite module ContentResolver.");
                    }
                    int i4 = matrixCursor.getInt(0);
                    if (i4 > 0) {
                        synchronized (to1.class) {
                            try {
                                f = matrixCursor.getString(2);
                                int columnIndex = matrixCursor.getColumnIndex("loaderVersion");
                                if (columnIndex >= 0) {
                                    h = matrixCursor.getInt(columnIndex);
                                }
                                int columnIndex2 = matrixCursor.getColumnIndex("disableStandaloneDynamiteLoader2");
                                if (columnIndex2 >= 0) {
                                    z3 = matrixCursor.getInt(columnIndex2) != 0;
                                    g = z3;
                                } else {
                                    z3 = false;
                                }
                            } catch (Throwable th5) {
                                throw th5;
                            }
                        }
                        rm8 rm8Var = (rm8) j.get();
                        if (rm8Var == null || rm8Var.a != null) {
                            z4 = false;
                        } else {
                            rm8Var.a = matrixCursor;
                        }
                        z5 = z3;
                        matrixCursor2 = z4 ? null : matrixCursor;
                    }
                    if (z2 && z5) {
                        throw new qo1("forcing fallback to container DynamiteLoader impl");
                    }
                    if (matrixCursor2 != null) {
                        matrixCursor2.close();
                    }
                    return i4;
                } catch (Exception e2) {
                    exc = e2;
                    if (exc instanceof qo1) {
                        throw exc;
                    }
                    String message = exc.getMessage();
                    StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 25);
                    sb.append("V2 version check failed: ");
                    sb.append(message);
                    throw new qo1(sb.toString(), exc);
                } catch (Throwable th6) {
                    th = th6;
                    matrixCursor2 = matrixCursor;
                    if (matrixCursor2 == null) {
                        throw th;
                    }
                    matrixCursor2.close();
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Exception e3) {
            exc = e3;
        }
    }

    public static void g(ClassLoader classLoader) throws qo1 {
        try {
            zp8 zp8Var = null;
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder != null) {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                zp8Var = iInterfaceQueryLocalInterface instanceof zp8 ? (zp8) iInterfaceQueryLocalInterface : new zp8(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2", 2);
            }
            n = zp8Var;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e2) {
            throw new qo1("Failed to instantiate dynamite loader", e2);
        }
    }

    public static xo8 h(Context context) {
        xo8 xo8Var;
        synchronized (to1.class) {
            xo8 xo8Var2 = m;
            if (xo8Var2 != null) {
                return xo8Var2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    xo8Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    xo8Var = iInterfaceQueryLocalInterface instanceof xo8 ? (xo8) iInterfaceQueryLocalInterface : new xo8(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader", 2);
                }
                if (xo8Var != null) {
                    m = xo8Var;
                    return xo8Var;
                }
            } catch (Exception e2) {
                String message = e2.getMessage();
                StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 45);
                sb.append("Failed to load IDynamiteLoader from GmsCore: ");
                sb.append(message);
                Log.e("DynamiteModule", sb.toString());
            }
            return null;
        }
    }

    public final IBinder b(String str) throws qo1 {
        try {
            return (IBinder) this.a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e2) {
            throw new qo1("Failed to instantiate module class: ".concat(str), e2);
        }
    }
}
