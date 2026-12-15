package defpackage;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.util.Xml;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.video.records.VideoSource;
import io.sentry.a2;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lq7 {
    public static volatile Integer b;
    public static final to4 c = new to4(24);
    public static final zr0 d = new zr0("StdlibClassFinder", 1);
    public static xe4 e;
    public final /* synthetic */ int a;

    public /* synthetic */ lq7(int i) {
        this.a = i;
    }

    public static final boolean A(jh3 jh3Var) {
        sb0 sb0VarO;
        sb0 sb0VarQ;
        if (jh3Var instanceof xi3) {
            wj3 wj3Var = (wj3) jh3Var;
            Field fieldO = oc8.o(wj3Var);
            if (!(fieldO != null ? fieldO.isAccessible() : true)) {
                return false;
            }
            Method methodP = oc8.p(wj3Var.b());
            if (!(methodP != null ? methodP.isAccessible() : true)) {
                return false;
            }
            Method methodP2 = oc8.p(((xi3) jh3Var).c());
            if (!(methodP2 != null ? methodP2.isAccessible() : true)) {
                return false;
            }
        } else if (jh3Var instanceof wj3) {
            wj3 wj3Var2 = (wj3) jh3Var;
            Field fieldO2 = oc8.o(wj3Var2);
            if (!(fieldO2 != null ? fieldO2.isAccessible() : true)) {
                return false;
            }
            Method methodP3 = oc8.p(wj3Var2.b());
            if (!(methodP3 != null ? methodP3.isAccessible() : true)) {
                return false;
            }
        } else if (jh3Var instanceof ak3) {
            Field fieldO3 = oc8.o(((ak3) jh3Var).d());
            if (!(fieldO3 != null ? fieldO3.isAccessible() : true)) {
                return false;
            }
            Method methodP4 = oc8.p((ki3) jh3Var);
            if (!(methodP4 != null ? methodP4.isAccessible() : true)) {
                return false;
            }
        } else if (jh3Var instanceof ck3) {
            Field fieldO4 = oc8.o(((ck3) jh3Var).d());
            if (!(fieldO4 != null ? fieldO4.isAccessible() : true)) {
                return false;
            }
            Method methodP5 = oc8.p((ki3) jh3Var);
            if (!(methodP5 != null ? methodP5.isAccessible() : true)) {
                return false;
            }
        } else {
            if (!(jh3Var instanceof ki3)) {
                StringBuilder sb = new StringBuilder("Unknown callable: ");
                sb.append(jh3Var);
                Class<?> cls = jh3Var.getClass();
                sb.append(" (");
                sb.append(cls);
                sb.append(')');
                throw new UnsupportedOperationException(sb.toString());
            }
            ki3 ki3Var = (ki3) jh3Var;
            Method methodP6 = oc8.p(ki3Var);
            if (!(methodP6 != null ? methodP6.isAccessible() : true)) {
                return false;
            }
            mh3 mh3VarA = uq7.a(jh3Var);
            Object objB = (mh3VarA == null || (sb0VarQ = mh3VarA.q()) == null) ? null : sb0VarQ.b();
            AccessibleObject accessibleObject = objB instanceof AccessibleObject ? (AccessibleObject) objB : null;
            if (!(accessibleObject != null ? accessibleObject.isAccessible() : true)) {
                return false;
            }
            mh3 mh3VarA2 = uq7.a(ki3Var);
            Member memberB = (mh3VarA2 == null || (sb0VarO = mh3VarA2.o()) == null) ? null : sb0VarO.b();
            Constructor constructor = memberB instanceof Constructor ? (Constructor) memberB : null;
            if (!(constructor != null ? constructor.isAccessible() : true)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:155:0x0118 */
    /* JADX WARN: Code duplicated, block: B:195:? */
    /* JADX WARN: Code duplicated, block: B:196:? */
    /* JADX WARN: Code duplicated, block: B:68:0x011c */
    /* JADX WARN: Code duplicated, block: B:70:0x0120 */
    /* JADX WARN: Code duplicated, block: B:72:0x0129 */
    /* JADX WARN: Code duplicated, block: B:83:0x014b */
    /* JADX WARN: Code duplicated, block: B:84:0x014f */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20, types: [long] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v16, types: [int] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v22, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r8v10, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14, types: [java.util.concurrent.ExecutorService] */
    public static fd2 B(XmlResourceParser xmlResourceParser, Resources resources) throws Exception {
        int next;
        ?? ObtainAttributes;
        Throwable th;
        Throwable th2;
        ?? r4;
        ?? r2;
        ?? r8;
        boolean zIsTerminated;
        boolean zIsTerminated2;
        TimeUnit timeUnit = TimeUnit.DAYS;
        do {
            next = xmlResourceParser.next();
            ObtainAttributes = 2;
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        xmlResourceParser.require(2, null, "font-family");
        if (!xmlResourceParser.getName().equals("font-family")) {
            J(xmlResourceParser);
            return null;
        }
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), yh5.b);
        int i = 0;
        String string = typedArrayObtainAttributes.getString(0);
        String string2 = typedArrayObtainAttributes.getString(5);
        String string3 = typedArrayObtainAttributes.getString(6);
        String string4 = typedArrayObtainAttributes.getString(2);
        int resourceId = typedArrayObtainAttributes.getResourceId(1, 0);
        int i2 = 3;
        int integer = typedArrayObtainAttributes.getInteger(3, 1);
        ?? integer2 = typedArrayObtainAttributes.getInteger(4, 500);
        String string5 = typedArrayObtainAttributes.getString(7);
        typedArrayObtainAttributes.recycle();
        if (string == null || string2 == null) {
            ArrayList arrayList = new ArrayList();
            while (xmlResourceParser.next() != 3) {
                if (xmlResourceParser.getEventType() == 2) {
                    if (xmlResourceParser.getName().equals("font")) {
                        TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), yh5.c);
                        int i3 = typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(8) ? 8 : 1, 400);
                        boolean z = 1 == typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(6) ? 6 : 2, 0);
                        int i4 = typedArrayObtainAttributes2.hasValue(9) ? 9 : 3;
                        String string6 = typedArrayObtainAttributes2.getString(typedArrayObtainAttributes2.hasValue(7) ? 7 : 4);
                        int i5 = typedArrayObtainAttributes2.getInt(i4, 0);
                        int i6 = typedArrayObtainAttributes2.hasValue(5) ? 5 : 0;
                        int resourceId2 = typedArrayObtainAttributes2.getResourceId(i6, 0);
                        String string7 = typedArrayObtainAttributes2.getString(i6);
                        typedArrayObtainAttributes2.recycle();
                        while (xmlResourceParser.next() != 3) {
                            J(xmlResourceParser);
                        }
                        arrayList.add(new hd2(i3, i5, resourceId2, string7, string6, z));
                    } else {
                        J(xmlResourceParser);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            return new gd2((hd2[]) arrayList.toArray(new hd2[0]));
        }
        List listE = E(resources, resourceId);
        ArrayList arrayList2 = new ArrayList();
        while (xmlResourceParser.next() != i2) {
            if (xmlResourceParser.getEventType() == ObtainAttributes) {
                if (xmlResourceParser.getName().equals("fallback")) {
                    ObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), yh5.d);
                    try {
                        String string8 = ObtainAttributes.getString(i);
                        String string9 = ObtainAttributes.getString(1);
                        String string10 = ObtainAttributes.getString(ObtainAttributes);
                        try {
                            if (string8 == null) {
                                ObtainAttributes = ObtainAttributes;
                                integer2 = 1;
                                throw new XmlPullParserException("query attribute must be set in fallback element");
                            }
                            while (xmlResourceParser.next() != 3) {
                                try {
                                    J(xmlResourceParser);
                                } catch (Throwable th3) {
                                    th2 = th3;
                                    r4 = ObtainAttributes;
                                    r2 = 1;
                                    if (r4 == 0) {
                                        throw th2;
                                    }
                                    try {
                                        if (r4 instanceof AutoCloseable) {
                                            ((AutoCloseable) r4).close();
                                            throw th2;
                                        }
                                        if (!(r4 instanceof ExecutorService)) {
                                            r4.recycle();
                                            throw th2;
                                        }
                                        r8 = (ExecutorService) r4;
                                        if (r8 != ForkJoinPool.commonPool()) {
                                            throw th2;
                                        }
                                        throw th2;
                                    } catch (Throwable th4) {
                                        th2.addSuppressed(th4);
                                        throw th2;
                                    }
                                }
                            }
                            try {
                                yc2 yc2Var = new yc2(string, string2, string8, listE, string9, string10);
                                if (ObtainAttributes instanceof AutoCloseable) {
                                    ((AutoCloseable) ObtainAttributes).close();
                                } else if (ObtainAttributes instanceof ExecutorService) {
                                    ExecutorService executorService = (ExecutorService) ObtainAttributes;
                                    if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated2 = executorService.isTerminated())) {
                                        executorService.shutdown();
                                        boolean z2 = false;
                                        while (!zIsTerminated2) {
                                            try {
                                                zIsTerminated2 = executorService.awaitTermination(1L, timeUnit);
                                            } catch (InterruptedException unused) {
                                                if (!z2) {
                                                    executorService.shutdownNow();
                                                    z2 = true;
                                                }
                                            }
                                        }
                                        if (z2) {
                                            Thread.currentThread().interrupt();
                                        }
                                    }
                                } else {
                                    ObtainAttributes.recycle();
                                }
                                arrayList2.add(yc2Var);
                            } catch (Throwable th5) {
                                th = th5;
                                integer2 = 1;
                                th2 = th;
                                r2 = integer2;
                                r4 = ObtainAttributes;
                                if (r4 == 0) {
                                    throw th2;
                                }
                                try {
                                    if (r4 instanceof AutoCloseable) {
                                        ((AutoCloseable) r4).close();
                                        throw th2;
                                    }
                                    if (!(r4 instanceof ExecutorService)) {
                                        r4.recycle();
                                        throw th2;
                                    }
                                    r8 = (ExecutorService) r4;
                                    if (r8 != ForkJoinPool.commonPool()) {
                                        throw th2;
                                    }
                                    throw th2;
                                } catch (Throwable th6) {
                                    th2.addSuppressed(th6);
                                    throw th2;
                                }
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            th2 = th;
                            r2 = integer2;
                            r4 = ObtainAttributes;
                            if (r4 == 0) {
                                throw th2;
                            }
                            try {
                                if (r4 instanceof AutoCloseable) {
                                    ((AutoCloseable) r4).close();
                                    throw th2;
                                }
                                if (!(r4 instanceof ExecutorService)) {
                                    r4.recycle();
                                    throw th2;
                                }
                                r8 = (ExecutorService) r4;
                                if (r8 != ForkJoinPool.commonPool() || (zIsTerminated = r8.isTerminated())) {
                                    throw th2;
                                }
                                r8.shutdown();
                                boolean z3 = false;
                                while (!zIsTerminated) {
                                    try {
                                        zIsTerminated = r8.awaitTermination(r2, timeUnit);
                                    } catch (InterruptedException unused2) {
                                        if (!z3) {
                                            r8.shutdownNow();
                                            z3 = true;
                                        }
                                    }
                                }
                                if (!z3) {
                                    throw th2;
                                }
                                Thread.currentThread().interrupt();
                                throw th2;
                            } catch (Throwable th8) {
                                th2.addSuppressed(th8);
                                throw th2;
                            }
                        }
                    } catch (Throwable th9) {
                        th = th9;
                    }
                } else {
                    J(xmlResourceParser);
                }
                integer = integer;
                integer2 = integer2;
                string5 = string5;
                ObtainAttributes = 2;
                i = 0;
                i2 = 3;
            }
        }
        ?? r18 = integer2;
        String str = string5;
        int i7 = integer;
        if (!arrayList2.isEmpty()) {
            return new id2(i7, r18 == true ? 1 : 0, str, arrayList2);
        }
        if (string3 == null) {
            p70.s("The provider font XML requires query attribute or fallback children.");
            return null;
        }
        arrayList2.add(new yc2(string, string2, string3, listE, null, null));
        if (string4 != null) {
            arrayList2.add(new yc2(string, string2, string4, listE, null, null));
        }
        return new id2(i7, r18 == true ? 1 : 0, str, arrayList2);
    }

    public static void C(nn3 nn3Var, Annotation annotation) throws InvocationTargetException {
        Class clsQ = yh7.q(yh7.m(annotation));
        ln3 ln3VarA = nn3Var.a(by5.a(clsQ), new ay5(annotation));
        if (ln3VarA != null) {
            D(ln3VarA, annotation, clsQ);
        }
    }

    public static void D(ln3 ln3Var, Annotation annotation, Class cls) throws InvocationTargetException {
        a3 a3VarP = ua1.p(cls.getDeclaredMethods());
        while (a3VarP.hasNext()) {
            Method method = (Method) a3VarP.next();
            try {
                Object objInvoke = method.invoke(annotation, null);
                objInvoke.getClass();
                vi4 vi4VarE = vi4.e(method.getName());
                Class<?> enclosingClass = objInvoke.getClass();
                if (enclosingClass.equals(Class.class)) {
                    ln3Var.w(vi4VarE, p((Class) objInvoke));
                } else if (ez5.a.contains(enclosingClass)) {
                    ln3Var.k(vi4VarE, objInvoke);
                } else {
                    List list = by5.a;
                    if (Enum.class.isAssignableFrom(enclosingClass)) {
                        if (!enclosingClass.isEnum()) {
                            enclosingClass = enclosingClass.getEnclosingClass();
                        }
                        enclosingClass.getClass();
                        ln3Var.E(vi4VarE, by5.a(enclosingClass), vi4.e(((Enum) objInvoke).name()));
                    } else if (Annotation.class.isAssignableFrom(enclosingClass)) {
                        Class<?>[] interfaces = enclosingClass.getInterfaces();
                        interfaces.getClass();
                        Class cls2 = (Class) zk.p0(interfaces);
                        cls2.getClass();
                        ln3 ln3VarM = ln3Var.M(by5.a(cls2), vi4VarE);
                        if (ln3VarM != null) {
                            D(ln3VarM, (Annotation) objInvoke, cls2);
                        }
                    } else {
                        if (!enclosingClass.isArray()) {
                            throw new UnsupportedOperationException("Unsupported annotation argument value (" + enclosingClass + "): " + objInvoke);
                        }
                        mn3 mn3VarA = ln3Var.A(vi4VarE);
                        if (mn3VarA != null) {
                            Class<?> componentType = enclosingClass.getComponentType();
                            int i = 0;
                            if (componentType.isEnum()) {
                                uh0 uh0VarA = by5.a(componentType);
                                Object[] objArr = (Object[]) objInvoke;
                                int length = objArr.length;
                                while (i < length) {
                                    Object obj = objArr[i];
                                    obj.getClass();
                                    mn3VarA.N(uh0VarA, vi4.e(((Enum) obj).name()));
                                    i++;
                                }
                            } else if (componentType.equals(Class.class)) {
                                Object[] objArr2 = (Object[]) objInvoke;
                                int length2 = objArr2.length;
                                while (i < length2) {
                                    Object obj2 = objArr2[i];
                                    obj2.getClass();
                                    mn3VarA.q0(p((Class) obj2));
                                    i++;
                                }
                            } else if (Annotation.class.isAssignableFrom(componentType)) {
                                Object[] objArr3 = (Object[]) objInvoke;
                                int length3 = objArr3.length;
                                while (i < length3) {
                                    Object obj3 = objArr3[i];
                                    ln3 ln3VarM2 = mn3VarA.m(by5.a(componentType));
                                    if (ln3VarM2 != null) {
                                        obj3.getClass();
                                        D(ln3VarM2, (Annotation) obj3, componentType);
                                    }
                                    i++;
                                }
                            } else {
                                Object[] objArr4 = (Object[]) objInvoke;
                                int length4 = objArr4.length;
                                while (i < length4) {
                                    mn3VarA.J(objArr4[i]);
                                    i++;
                                }
                            }
                            mn3VarA.j();
                        }
                    }
                }
            } catch (IllegalAccessException unused) {
            }
        }
        ln3Var.j();
    }

    public static List E(Resources resources, int i) {
        if (i == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (typedArrayObtainTypedArray.getType(0) == 1) {
                for (int i2 = 0; i2 < typedArrayObtainTypedArray.length(); i2++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i2, 0);
                    if (resourceId != 0) {
                        String[] stringArray = resources.getStringArray(resourceId);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : stringArray) {
                            arrayList2.add(Base64.decode(str, 0));
                        }
                        arrayList.add(arrayList2);
                    }
                }
            } else {
                String[] stringArray2 = resources.getStringArray(i);
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : stringArray2) {
                    arrayList3.add(Base64.decode(str2, 0));
                }
                arrayList.add(arrayList3);
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    public static void F(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            wd.r(context, broadcastReceiver, intentFilter);
        } else if (i >= 26) {
            wd.q(context, broadcastReceiver, intentFilter);
        } else {
            context.registerReceiver(broadcastReceiver, intentFilter, null, null);
        }
    }

    public static void G(xf2 xf2Var, String[] strArr, int i) {
        HashSet hashSet = new HashSet();
        for (int i2 = 0; i2 < strArr.length; i2++) {
            if (TextUtils.isEmpty(strArr[i2])) {
                p70.s(bv0.j(new StringBuilder("Permission request for permissions "), Arrays.toString(strArr), " must not contain null or empty values"));
                return;
            }
            if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(strArr[i2], "android.permission.POST_NOTIFICATIONS")) {
                hashSet.add(Integer.valueOf(i2));
            }
        }
        int size = hashSet.size();
        String[] strArr2 = size > 0 ? new String[strArr.length - size] : strArr;
        if (size > 0) {
            if (size == strArr.length) {
                return;
            }
            int i3 = 0;
            for (int i4 = 0; i4 < strArr.length; i4++) {
                if (!hashSet.contains(Integer.valueOf(i4))) {
                    strArr2[i3] = strArr[i4];
                    i3++;
                }
            }
        }
        xf2Var.requestPermissions(strArr, i);
    }

    public static final long H(fr2 fr2Var) {
        int size = fr2Var.size();
        long length = 2;
        for (int i = 0; i < size; i++) {
            length += (long) (fr2Var.f(i).length() + fr2Var.b(i).length() + 2 + 2);
        }
        return length;
    }

    public static final void I(oj3 oj3Var) {
        oj3Var.getClass();
        if (!(oj3Var instanceof xi3)) {
            Field fieldO = oc8.o(oj3Var);
            if (fieldO != null) {
                fieldO.setAccessible(true);
            }
            Method methodP = oc8.p(oj3Var.b());
            if (methodP != null) {
                methodP.setAccessible(true);
                return;
            }
            return;
        }
        Field fieldO2 = oc8.o(oj3Var);
        if (fieldO2 != null) {
            fieldO2.setAccessible(true);
        }
        Method methodP2 = oc8.p(oj3Var.b());
        if (methodP2 != null) {
            methodP2.setAccessible(true);
        }
        Method methodP3 = oc8.p(((xi3) oj3Var).c());
        if (methodP3 != null) {
            methodP3.setAccessible(true);
        }
    }

    public static void J(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i = 1;
        while (i > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i++;
            } else if (next == 3) {
                i--;
            }
        }
    }

    public static final vn3 K(ai7 ai7Var) {
        ai7Var.getClass();
        f51 f51VarH = ai7Var.h();
        f51VarH.getClass();
        boolean z = f51VarH instanceof mi0;
        fs7 fs7Var = fs7.B;
        if (z) {
            List parameters = ((mi0) f51VarH).o().getParameters();
            parameters.getClass();
            ArrayList arrayList = new ArrayList(il0.j0(parameters, 10));
            Iterator it = parameters.iterator();
            while (it.hasNext()) {
                eh7 eh7VarO = ((ai7) it.next()).o();
                eh7VarO.getClass();
                arrayList.add(eh7VarO);
            }
            List upperBounds = ai7Var.getUpperBounds();
            upperBounds.getClass();
            gn3 gn3VarE = af1.e(ai7Var);
            vn3 vn3VarH = new ji7(new yy6(0, arrayList)).h((vn3) gl0.B0(upperBounds), fs7Var);
            return vn3VarH == null ? gn3VarE.n() : vn3VarH;
        }
        if (!(f51VarH instanceof tk2)) {
            p70.s("Unsupported descriptor type to build star projection type based on type parameters of it");
            return null;
        }
        List typeParameters = ((tk2) f51VarH).getTypeParameters();
        typeParameters.getClass();
        ArrayList arrayList2 = new ArrayList(il0.j0(typeParameters, 10));
        Iterator it2 = typeParameters.iterator();
        while (it2.hasNext()) {
            eh7 eh7VarO2 = ((ai7) it2.next()).o();
            eh7VarO2.getClass();
            arrayList2.add(eh7VarO2);
        }
        List upperBounds2 = ai7Var.getUpperBounds();
        upperBounds2.getClass();
        gn3 gn3VarE2 = af1.e(ai7Var);
        vn3 vn3VarH2 = new ji7(new yy6(0, arrayList2)).h((vn3) gl0.B0(upperBounds2), fs7Var);
        return vn3VarH2 == null ? gn3VarE2.n() : vn3VarH2;
    }

    public static final boolean L(byte[] bArr, byte[] bArr2) {
        bArr.getClass();
        bArr2.getClass();
        return z(0, bArr, bArr2);
    }

    public static t58 M(int i, o12 o12Var) {
        return new t58(new d95(i), o12Var, c, 16);
    }

    public static final float a(float f, float f2) {
        float fPow = (f2 * (f < Math.abs(f2) ? 1.0f + ((float) Math.pow((f / Math.abs(f2)) - 1.0f, 3.0d)) : 1.0f)) + f;
        if (fPow < 0.0f) {
            return 0.0f;
        }
        return fPow;
    }

    public static final byte[] b(String str) {
        try {
            Charset charsetForName = Charset.forName("ASCII");
            charsetForName.getClass();
            byte[] bytes = str.getBytes(charsetForName);
            bytes.getClass();
            return bytes;
        } catch (UnsupportedEncodingException e2) {
            a66.h("ASCII not found!", e2);
            return null;
        }
    }

    public static final t21 c(Context context, VideoSource videoSource, String str) {
        String scheme;
        Context context2;
        String string;
        String str2;
        String str3;
        Uri uri = videoSource.getUri();
        if (uri == null || (scheme = uri.getScheme()) == null || !u17.h0(scheme, "http", false)) {
            return new s58(context, 10);
        }
        xv4 xv4Var = new xv4();
        if (videoSource.getUseCaching()) {
            Uri uri2 = videoSource.getUri();
            String string2 = uri2 != null ? uri2.toString() : null;
            Map headers = videoSource.getHeaders();
            if (headers == null) {
                headers = er1.x;
            }
            context2 = context;
            xv4Var.d.add(new b31(string2, str, context2, headers, ConcurrentHashMap.newKeySet()));
        } else {
            context2 = context;
        }
        yv4 yv4Var = new yv4(xv4Var);
        ApplicationInfo applicationInfo = context2.getApplicationInfo();
        applicationInfo.getClass();
        int i = applicationInfo.labelRes;
        if (i == 0) {
            string = applicationInfo.nonLocalizedLabel.toString();
        } else {
            string = context2.getString(i);
            string.getClass();
        }
        StringBuilder sb = new StringBuilder();
        int length = string.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = string.charAt(i2);
            if (cCharAt >= 0 && cCharAt < 128) {
                sb.append(cCharAt);
            }
        }
        String string3 = sb.toString();
        String str4 = sq7.a;
        try {
            str2 = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            str2 = "?";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(string3);
        sb2.append("/");
        sb2.append(str2);
        sb2.append(" (Linux;Android ");
        String strJ = bv0.j(sb2, Build.VERSION.RELEASE, ") AndroidXMedia3/1.9.1");
        aw4 aw4Var = new aw4(yv4Var);
        Map headers2 = videoSource.getHeaders();
        if (headers2 != null) {
            Map map = headers2.isEmpty() ? null : headers2;
            if (map != null) {
                aw4Var.k(map);
            }
        }
        if (headers2 != null && (str3 = (String) headers2.get("User-Agent")) != null) {
            strJ = str3;
        }
        aw4Var.z = strJ;
        return aw4Var;
    }

    public static int d(int i) {
        if (i < 3) {
            ek8.f(i, "expectedSize");
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) Math.ceil(((double) i) / 0.75d);
        }
        return Integer.MAX_VALUE;
    }

    public static int e(ReactApplicationContext reactApplicationContext) {
        long j;
        int i;
        int i2;
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) reactApplicationContext.getSystemService("activity")).getMemoryInfo(memoryInfo);
        long j2 = memoryInfo.totalMem;
        int i3 = 2011;
        if (j2 != -1) {
            if (j2 <= 805306368) {
                return qx4.B() <= 1 ? 2009 : 2010;
            }
            if (j2 > 1073741824) {
                if (j2 <= 1610612736) {
                    if (qx4.x() < 1800000) {
                    }
                } else if (j2 > 2147483648L) {
                    if (j2 <= 3221225472L) {
                        return 2014;
                    }
                    return j2 <= 5368709120L ? 2015 : 2016;
                }
                return 2013;
            }
            if (qx4.x() < 1300000) {
                return 2011;
            }
            return 2012;
        }
        ArrayList arrayList = new ArrayList();
        int iB = qx4.B();
        if (iB < 1) {
            i = -1;
            j = -1;
        } else if (iB == 1) {
            j = -1;
            i = 2008;
        } else {
            j = -1;
            i = iB <= 3 ? 2011 : 2012;
        }
        if (i != -1) {
            arrayList.add(Integer.valueOf(i));
        }
        long jX = qx4.x();
        if (jX == j) {
            i2 = -1;
        } else if (jX <= 528000) {
            i2 = 2008;
        } else if (jX <= 620000) {
            i2 = 2009;
        } else if (jX <= 1020000) {
            i2 = 2010;
        } else if (jX <= 1220000) {
            i2 = 2011;
        } else if (jX <= 1520000) {
            i2 = 2012;
        } else {
            i2 = jX <= 2020000 ? 2013 : 2014;
        }
        if (i2 != -1) {
            arrayList.add(Integer.valueOf(i2));
        }
        ActivityManager.MemoryInfo memoryInfo2 = new ActivityManager.MemoryInfo();
        ((ActivityManager) reactApplicationContext.getSystemService("activity")).getMemoryInfo(memoryInfo2);
        long j3 = memoryInfo2.totalMem;
        if (j3 <= 0) {
            i3 = -1;
        } else if (j3 <= 201326592) {
            i3 = 2008;
        } else if (j3 <= 304087040) {
            i3 = 2009;
        } else if (j3 <= 536870912) {
            i3 = 2010;
        } else if (j3 > 1073741824) {
            if (j3 <= 1610612736) {
                i3 = 2012;
            } else {
                i3 = j3 <= 2147483648L ? 2013 : 2014;
            }
        }
        if (i3 != -1) {
            arrayList.add(Integer.valueOf(i3));
        }
        if (arrayList.isEmpty()) {
            return -1;
        }
        Collections.sort(arrayList);
        if ((arrayList.size() & 1) == 1) {
            return ((Integer) arrayList.get(arrayList.size() / 2)).intValue();
        }
        int size = arrayList.size() / 2;
        int i4 = size - 1;
        return ((((Integer) arrayList.get(size)).intValue() - ((Integer) arrayList.get(i4)).intValue()) / 2) + ((Integer) arrayList.get(i4)).intValue();
    }

    public static void f(String str, boolean z) {
        if (z) {
            return;
        }
        p70.s(str);
    }

    public static void g(boolean z) {
        if (z) {
            return;
        }
        a66.i();
    }

    public static void h(Handler handler) {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != handler.getLooper()) {
            String name = looperMyLooper != null ? looperMyLooper.getThread().getName() : "null current looper";
            String name2 = handler.getLooper().getThread().getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + String.valueOf(name2).length() + 35 + 1);
            dr0.s(sb, "Must be called on ", name2, " thread, but got ", name);
            a2.j(sb, ".");
        }
    }

    public static void i(String str) {
        if (TextUtils.isEmpty(str)) {
            p70.s("Given String is empty or null");
        }
    }

    public static void j(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            p70.s(str2);
        }
    }

    public static void k(String str) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return;
        }
        a66.m(str);
    }

    public static void l(Object obj) {
        if (obj != null) {
            return;
        }
        of7.p("null reference");
    }

    public static void m(Object obj, String str) {
        if (obj != null) {
            return;
        }
        of7.p(str);
    }

    public static int n(Context context, String str) {
        if (str == null) {
            of7.p("permission must be non-null");
            return 0;
        }
        if (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        }
        return new kq4(context).b.areNotificationsEnabled() ? 0 : -1;
    }

    public static void o(String str, boolean z) {
        if (z) {
            return;
        }
        a66.m(str);
    }

    public static xh0 p(Class cls) {
        int i = 0;
        while (cls.isArray()) {
            i++;
            cls = cls.getComponentType();
            cls.getClass();
        }
        if (!cls.isPrimitive()) {
            uh0 uh0VarA = by5.a(cls);
            String str = gb3.a;
            uh0 uh0VarF = gb3.f(uh0VarA.a());
            if (uh0VarF != null) {
                uh0VarA = uh0VarF;
            }
            return new xh0(uh0VarA, i);
        }
        if (cls.equals(Void.TYPE)) {
            nf2 nf2VarG = uy6.d.g();
            return new xh0(new uh0(nf2VarG.b(), nf2VarG.a.f()), i);
        }
        db5 db5VarC = jg3.b(cls.getName()).c();
        db5VarC.getClass();
        if (i > 0) {
            nf2 nf2Var = (nf2) db5VarC.A.getValue();
            nf2Var.getClass();
            return new xh0(new uh0(nf2Var.b(), nf2Var.a.f()), i - 1);
        }
        nf2 nf2Var2 = (nf2) db5VarC.z.getValue();
        nf2Var2.getClass();
        return new xh0(new uh0(nf2Var2.b(), nf2Var2.a.f()), i);
    }

    public static final void q(if4 if4Var, LinkedHashSet linkedHashSet, ja4 ja4Var, boolean z) {
        for (f51 f51Var : l70.n(ja4Var, pe1.o, 2)) {
            if (f51Var instanceof if4) {
                if4 if4VarJ1 = (if4) f51Var;
                if (if4VarJ1.A()) {
                    vi4 name = if4VarJ1.getName();
                    name.getClass();
                    li0 li0VarE = ja4Var.e(name, qo4.A);
                    if4VarJ1 = li0VarE instanceof if4 ? (if4) li0VarE : li0VarE instanceof bg1 ? ((bg1) li0VarE).j1() : null;
                }
                if (if4VarJ1 != null) {
                    int i = ye1.a;
                    Iterator it = if4VarJ1.o().b().iterator();
                    while (it.hasNext()) {
                        if (ye1.o((vn3) it.next(), if4Var.J())) {
                            linkedHashSet.add(if4VarJ1);
                            break;
                        }
                    }
                    if (z) {
                        ja4 ja4VarS = if4VarJ1.S();
                        ja4VarS.getClass();
                        q(if4Var, linkedHashSet, ja4VarS, z);
                    }
                }
            }
        }
    }

    public static yc6 r(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            bundle = bundle2;
        }
        if (bundle == null) {
            yc6 yc6Var = new yc6();
            new LinkedHashMap();
            yc6Var.a = new k71(er1.x);
            return yc6Var;
        }
        ClassLoader classLoader = yc6.class.getClassLoader();
        classLoader.getClass();
        bundle.setClassLoader(classLoader);
        k14 k14Var = new k14(bundle.size());
        for (String str : bundle.keySet()) {
            str.getClass();
            k14Var.put(str, bundle.get(str));
        }
        k14 k14VarB = k14Var.b();
        yc6 yc6Var2 = new yc6();
        new LinkedHashMap();
        yc6Var2.a = new k71(k14VarB);
        return yc6Var2;
    }

    public static final ts1 u(Enum[] enumArr) {
        enumArr.getClass();
        return new ts1(enumArr);
    }

    public static boolean v(Map map, Object obj) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    public static final void w(String str, String str2) {
        if (str2.length() != 0) {
            str = bv0.i(str, "#", str2);
        }
        try {
            gu7 gu7Var = gu7.a;
            pp6 pp6Var = (pp6) gu7.c().C;
            synchronized (pp6Var) {
                t78.s(!pp6Var.i);
                Iterator it = pp6Var.f(str).iterator();
                while (it.hasNext()) {
                    pp6Var.m((rp6) it.next());
                }
            }
        } catch (Exception unused) {
        }
    }

    public static final Object x(t85 t85Var, String str, tt0 tt0Var) {
        Object objC = t85Var.c(str, new kj6(9), tt0Var);
        return objC == ov0.x ? objC : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0049 */
    /* JADX WARN: Code duplicated, block: B:24:0x004d */
    public static ColorStateList y(Context context, int i) {
        ColorStateList colorStateListA;
        ColorStateList colorStateList;
        g46 g46Var;
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        h46 h46Var = new h46(resources, theme);
        synchronized (i46.c) {
            try {
                SparseArray sparseArray = (SparseArray) i46.b.get(h46Var);
                colorStateListA = null;
                if (sparseArray == null || sparseArray.size() <= 0 || (g46Var = (g46) sparseArray.get(i)) == null) {
                    colorStateList = null;
                } else if (!g46Var.b.equals(resources.getConfiguration())) {
                    sparseArray.remove(i);
                    colorStateList = null;
                } else if (theme == null && g46Var.c == 0) {
                    colorStateList = g46Var.a;
                } else if (theme == null || g46Var.c != theme.hashCode()) {
                    sparseArray.remove(i);
                    colorStateList = null;
                } else {
                    colorStateList = g46Var.a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (colorStateList != null) {
            return colorStateList;
        }
        ThreadLocal threadLocal = i46.a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i, typedValue, true);
        int i2 = typedValue.type;
        if (i2 < 28 || i2 > 31) {
            try {
                colorStateListA = yl0.a(resources, resources.getXml(i), theme);
            } catch (Exception e2) {
                Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e2);
            }
        }
        if (colorStateListA == null) {
            return resources.getColorStateList(i, theme);
        }
        synchronized (i46.c) {
            try {
                WeakHashMap weakHashMap = i46.b;
                SparseArray sparseArray2 = (SparseArray) weakHashMap.get(h46Var);
                if (sparseArray2 == null) {
                    sparseArray2 = new SparseArray();
                    weakHashMap.put(h46Var, sparseArray2);
                }
                sparseArray2.append(i, new g46(colorStateListA, h46Var.a.getConfiguration(), theme));
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return colorStateListA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean z(int i, byte[] bArr, byte[] bArr2) {
        int iNextInt;
        bArr.getClass();
        bArr2.getClass();
        if (bArr2.length + i <= bArr.length) {
            l63 l63Var = new l63(0, bArr2.length - 1, 1);
            if (!(l63Var instanceof Collection) || !((Collection) l63Var).isEmpty()) {
                Iterator it = l63Var.iterator();
                do {
                    k63 k63Var = (k63) it;
                    if (k63Var.z) {
                        iNextInt = k63Var.nextInt();
                    }
                } while (bArr[i + iNextInt] == bArr2[iNextInt]);
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0064 */
    /* JADX WARN: Code duplicated, block: B:20:0x004a */
    /* JADX WARN: Code duplicated, block: B:24:0x0057 */
    /* JADX WARN: Code duplicated, block: B:26:0x005b */
    /* JADX WARN: Code duplicated, block: B:31:0x006d */
    /* JADX WARN: Code duplicated, block: B:44:0x009b */
    /* JADX WARN: Code duplicated, block: B:61:0x00dd */
    /* JADX WARN: Code duplicated, block: B:63:0x00f1 */
    /* JADX WARN: Code duplicated, block: B:81:0x0067 */
    /* JADX WARN: Code duplicated, block: B:84:0x0050 */
    /* JADX WARN: Code duplicated, block: B:85:0x0093 */
    /* JADX WARN: Code duplicated, block: B:86:0x008e */
    /* JADX WARN: Code duplicated, block: B:87:0x00d9 */
    /* JADX WARN: Code duplicated, block: B:88:0x00d4 */
    /* JADX WARN: Code duplicated, block: B:93:0x006b */
    /* JADX WARN: Code duplicated, block: B:97:0x0097 */
    /* JADX WARN: Code duplicated, block: B:98:0x0132 */
    /* JADX WARN: Code duplicated, block: B:99:0x012d */
    public final String s(byte[] bArr, int i, int i2) throws k83 {
        int i3;
        byte b2;
        int i4;
        byte b3;
        byte b4;
        byte b5;
        switch (this.a) {
            case 0:
                if ((i | i2 | ((bArr.length - i) - i2)) < 0) {
                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
                }
                int i5 = i + i2;
                char[] cArr = new char[i2];
                int i6 = 0;
                while (i < i5) {
                    byte b6 = bArr[i];
                    if (b6 < 0) {
                        while (i < i5) {
                            i3 = i + 1;
                            b2 = bArr[i];
                            if (b2 < 0) {
                                i4 = i6 + 1;
                                cArr[i6] = (char) b2;
                                while (i3 < i5) {
                                    b3 = bArr[i3];
                                    if (b3 >= 0) {
                                        i3++;
                                        cArr[i4] = (char) b3;
                                        i4++;
                                    } else {
                                        i6 = i4;
                                        i = i3;
                                    }
                                }
                                i6 = i4;
                                i = i3;
                            } else if (b2 < -32) {
                                if (i3 < i5) {
                                    throw k83.a();
                                }
                                i += 2;
                                byte b7 = bArr[i3];
                                int i7 = i6 + 1;
                                if (b2 >= -62 || q58.g0(b7)) {
                                    throw k83.a();
                                }
                                cArr[i6] = (char) ((b7 & 63) | ((b2 & 31) << 6));
                                i6 = i7;
                            } else {
                                if (b2 >= -16) {
                                    if (i3 < i5 - 2) {
                                        throw k83.a();
                                    }
                                    b5 = bArr[i3];
                                    int i8 = i + 3;
                                    byte b8 = bArr[i + 2];
                                    i += 4;
                                    byte b9 = bArr[i8];
                                    int i9 = i6 + 1;
                                    if (!q58.g0(b5)) {
                                        if ((((b5 + 112) + (b2 << 28)) >> 30) != 0 && !q58.g0(b8) && !q58.g0(b9)) {
                                            int i10 = ((b5 & 63) << 12) | ((b2 & 7) << 18) | ((b8 & 63) << 6) | (b9 & 63);
                                            cArr[i6] = (char) ((i10 >>> 10) + 55232);
                                            cArr[i9] = (char) ((i10 & 1023) + 56320);
                                            i6 += 2;
                                        }
                                    }
                                    throw k83.a();
                                }
                                if (i3 < i5 - 1) {
                                    throw k83.a();
                                }
                                int i11 = i + 2;
                                b4 = bArr[i3];
                                i += 3;
                                byte b10 = bArr[i11];
                                int i12 = i6 + 1;
                                if (!q58.g0(b4) || ((b2 == -32 && b4 < -96) || ((b2 == -19 && b4 >= -96) || q58.g0(b10)))) {
                                    throw k83.a();
                                }
                                cArr[i6] = (char) (((b4 & 63) << 6) | ((b2 & 15) << 12) | (b10 & 63));
                                i6 = i12;
                            }
                        }
                        return new String(cArr, 0, i6);
                    }
                    i++;
                    cArr[i6] = (char) b6;
                    i6++;
                }
                while (i < i5) {
                    i3 = i + 1;
                    b2 = bArr[i];
                    if (b2 < 0) {
                        if (b2 < -32) {
                            if (i3 < i5) {
                                throw k83.a();
                            }
                            i += 2;
                            byte b11 = bArr[i3];
                            int i13 = i6 + 1;
                            if (b2 >= -62) {
                            }
                            throw k83.a();
                        }
                        if (b2 >= -16) {
                            if (i3 < i5 - 1) {
                                throw k83.a();
                            }
                            int i14 = i + 2;
                            b4 = bArr[i3];
                            i += 3;
                            byte b12 = bArr[i14];
                            int i15 = i6 + 1;
                            if (q58.g0(b4)) {
                            }
                            throw k83.a();
                        }
                        if (i3 < i5 - 2) {
                            throw k83.a();
                        }
                        b5 = bArr[i3];
                        int i16 = i + 3;
                        byte b13 = bArr[i + 2];
                        i += 4;
                        byte b14 = bArr[i16];
                        int i17 = i6 + 1;
                        if (!q58.g0(b5)) {
                            if ((((b5 + 112) + (b2 << 28)) >> 30) != 0) {
                            }
                        }
                        throw k83.a();
                    }
                    i4 = i6 + 1;
                    cArr[i6] = (char) b2;
                    while (i3 < i5) {
                        b3 = bArr[i3];
                        if (b3 >= 0) {
                            i3++;
                            cArr[i4] = (char) b3;
                            i4++;
                        } else {
                            i6 = i4;
                            i = i3;
                        }
                    }
                    i6 = i4;
                    i = i3;
                }
                return new String(cArr, 0, i6);
            default:
                Charset charset = a73.a;
                String str = new String(bArr, i, i2, charset);
                if (str.indexOf(65533) >= 0 && !Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i, i2 + i))) {
                    throw k83.a();
                }
                return str;
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0180 */
    /* JADX WARN: Code duplicated, block: B:71:0x0184 */
    /* JADX WARN: Code duplicated, block: B:73:0x0187 */
    /* JADX WARN: Code duplicated, block: B:77:0x0199 */
    /* JADX WARN: Code duplicated, block: B:79:0x019d */
    /* JADX WARN: Code duplicated, block: B:82:0x01b3 */
    /* JADX WARN: Code duplicated, block: B:84:0x01b8 */
    /* JADX WARN: Code duplicated, block: B:86:0x01bd */
    public final int t(String str, byte[] bArr, int i, int i2) {
        int i3;
        char cCharAt;
        int i4;
        char cCharAt2;
        int i5;
        char cCharAt3;
        char c2 = 2048;
        char c3 = 55296;
        switch (this.a) {
            case 0:
                int length = str.length();
                int i6 = i2 + i;
                int i7 = 0;
                while (i7 < length) {
                    int i8 = i7 + i;
                    if (i8 >= i6 || (cCharAt2 = str.charAt(i7)) >= 128) {
                        if (i7 == length) {
                            return i + length;
                        }
                        i3 = i + i7;
                        while (i7 < length) {
                            cCharAt = str.charAt(i7);
                            if (cCharAt >= 128 && i3 < i6) {
                                bArr[i3] = (byte) cCharAt;
                                i3++;
                            } else if (cCharAt >= 2048 && i3 <= i6 - 2) {
                                int i9 = i3 + 1;
                                bArr[i3] = (byte) ((cCharAt >>> 6) | 960);
                                i3 += 2;
                                bArr[i9] = (byte) ((cCharAt & '?') | 128);
                            } else {
                                if ((cCharAt < 55296 && 57343 >= cCharAt) || i3 > i6 - 3) {
                                    if (i3 > i6 - 4) {
                                        if (55296 <= cCharAt && cCharAt <= 57343 && ((i4 = i7 + 1) == str.length() || !Character.isSurrogatePair(cCharAt, str.charAt(i4)))) {
                                            throw new mq7(i7, length);
                                        }
                                        throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt + " at index " + i3);
                                    }
                                    int i10 = i7 + 1;
                                    if (i10 != str.length()) {
                                        char cCharAt4 = str.charAt(i10);
                                        if (Character.isSurrogatePair(cCharAt, cCharAt4)) {
                                            int codePoint = Character.toCodePoint(cCharAt, cCharAt4);
                                            bArr[i3] = (byte) ((codePoint >>> 18) | 240);
                                            bArr[i3 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                            int i11 = i3 + 3;
                                            bArr[i3 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                            i3 += 4;
                                            bArr[i11] = (byte) ((codePoint & 63) | 128);
                                            i7 = i10;
                                        } else {
                                            i7 = i10;
                                        }
                                    }
                                    throw new mq7(i7 - 1, length);
                                }
                                bArr[i3] = (byte) ((cCharAt >>> '\f') | 480);
                                int i12 = i3 + 2;
                                bArr[i3 + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                                i3 += 3;
                                bArr[i12] = (byte) ((cCharAt & '?') | 128);
                            }
                            i7++;
                        }
                        return i3;
                    }
                    bArr[i8] = (byte) cCharAt2;
                    i7++;
                }
                if (i7 == length) {
                    return i + length;
                }
                i3 = i + i7;
                while (i7 < length) {
                    cCharAt = str.charAt(i7);
                    if (cCharAt >= 128) {
                        if (cCharAt >= 2048) {
                            if (cCharAt < 55296) {
                                bArr[i3] = (byte) ((cCharAt >>> '\f') | 480);
                                int i13 = i3 + 2;
                                bArr[i3 + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                                i3 += 3;
                                bArr[i13] = (byte) ((cCharAt & '?') | 128);
                            } else {
                                bArr[i3] = (byte) ((cCharAt >>> '\f') | 480);
                                int i14 = i3 + 2;
                                bArr[i3 + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                                i3 += 3;
                                bArr[i14] = (byte) ((cCharAt & '?') | 128);
                            }
                        } else if (cCharAt < 55296) {
                            bArr[i3] = (byte) ((cCharAt >>> '\f') | 480);
                            int i15 = i3 + 2;
                            bArr[i3 + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                            i3 += 3;
                            bArr[i15] = (byte) ((cCharAt & '?') | 128);
                        } else {
                            bArr[i3] = (byte) ((cCharAt >>> '\f') | 480);
                            int i16 = i3 + 2;
                            bArr[i3 + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                            i3 += 3;
                            bArr[i16] = (byte) ((cCharAt & '?') | 128);
                        }
                    } else if (cCharAt >= 2048) {
                        if (cCharAt < 55296) {
                            bArr[i3] = (byte) ((cCharAt >>> '\f') | 480);
                            int i17 = i3 + 2;
                            bArr[i3 + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                            i3 += 3;
                            bArr[i17] = (byte) ((cCharAt & '?') | 128);
                        } else {
                            bArr[i3] = (byte) ((cCharAt >>> '\f') | 480);
                            int i18 = i3 + 2;
                            bArr[i3 + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                            i3 += 3;
                            bArr[i18] = (byte) ((cCharAt & '?') | 128);
                        }
                    } else if (cCharAt < 55296) {
                        bArr[i3] = (byte) ((cCharAt >>> '\f') | 480);
                        int i19 = i3 + 2;
                        bArr[i3 + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                        i3 += 3;
                        bArr[i19] = (byte) ((cCharAt & '?') | 128);
                    } else {
                        bArr[i3] = (byte) ((cCharAt >>> '\f') | 480);
                        int i110 = i3 + 2;
                        bArr[i3 + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                        i3 += 3;
                        bArr[i110] = (byte) ((cCharAt & '?') | 128);
                    }
                    i7++;
                }
                return i3;
            default:
                long j = i;
                long j2 = ((long) i2) + j;
                int length2 = str.length();
                if (length2 > i2 || bArr.length - i2 < i) {
                    throw new ArrayIndexOutOfBoundsException("Failed writing " + str.charAt(length2 - 1) + " at index " + (i + i2));
                }
                int i20 = 0;
                while (i20 < length2 && (cCharAt3 = str.charAt(i20)) < 128) {
                    zm7.j(bArr, j, (byte) cCharAt3);
                    i20++;
                    j++;
                }
                if (i20 != length2) {
                    while (i20 < length2) {
                        char cCharAt5 = str.charAt(i20);
                        if (cCharAt5 < 128 && j < j2) {
                            zm7.j(bArr, j, (byte) cCharAt5);
                            j++;
                        } else if (cCharAt5 >= c2 || j > j2 - 2) {
                            int i21 = i20;
                            if ((cCharAt5 >= c3 && 57343 >= cCharAt5) || j > j2 - 3) {
                                if (j > j2 - 4) {
                                    if (55296 <= cCharAt5 && cCharAt5 <= 57343 && ((i5 = i21 + 1) == length2 || !Character.isSurrogatePair(cCharAt5, str.charAt(i5)))) {
                                        throw new mq7(i21, length2);
                                    }
                                    throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt5 + " at index " + j);
                                }
                                i20 = i21 + 1;
                                if (i20 != length2) {
                                    char cCharAt6 = str.charAt(i20);
                                    if (Character.isSurrogatePair(cCharAt5, cCharAt6)) {
                                        int codePoint2 = Character.toCodePoint(cCharAt5, cCharAt6);
                                        zm7.j(bArr, j, (byte) ((codePoint2 >>> 18) | 240));
                                        zm7.j(bArr, j + 1, (byte) (((codePoint2 >>> 12) & 63) | 128));
                                        long j3 = j + 3;
                                        zm7.j(bArr, j + 2, (byte) (((codePoint2 >>> 6) & 63) | 128));
                                        j += 4;
                                        zm7.j(bArr, j3, (byte) ((codePoint2 & 63) | 128));
                                    }
                                } else {
                                    i20 = i21;
                                }
                                throw new mq7(i20 - 1, length2);
                            }
                            zm7.j(bArr, j, (byte) ((cCharAt5 >>> '\f') | 480));
                            long j4 = j + 2;
                            zm7.j(bArr, j + 1, (byte) (((cCharAt5 >>> 6) & 63) | 128));
                            j += 3;
                            zm7.j(bArr, j4, (byte) ((cCharAt5 & '?') | 128));
                            i20 = i21;
                        } else {
                            long j5 = j + 1;
                            zm7.j(bArr, j, (byte) ((cCharAt5 >>> 6) | 960));
                            j += 2;
                            zm7.j(bArr, j5, (byte) ((cCharAt5 & '?') | 128));
                            i20 = i20;
                        }
                        i20++;
                        c2 = 2048;
                        c3 = 55296;
                    }
                }
                return (int) j;
        }
    }
}
