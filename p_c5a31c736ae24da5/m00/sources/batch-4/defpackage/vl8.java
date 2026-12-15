package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.ContextWrapper;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.SystemClock;
import android.provider.DocumentsContract;
import android.util.Log;
import android.view.ViewParent;
import android.webkit.MimeTypeMap;
import android.widget.FrameLayout;
import com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl;
import expo.modules.imagepicker.MediaType;
import java.io.File;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.ServiceConfigurationError;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class vl8 {
    public static final zr0 a = new zr0("InvalidModuleNotifier", 1);
    public static final Type[] b = new Type[0];
    public static boolean c = true;
    public static boolean d;
    public static AnimatedFactoryV2Impl e;

    public static final boolean A(Throwable th) {
        Class<?> superclass = th.getClass();
        while (!t73.d(superclass.getCanonicalName(), "com.intellij.openapi.progress.ProcessCanceledException")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:151:0x0363 */
    /* JADX WARN: Code duplicated, block: B:153:0x0374 */
    /* JADX WARN: Code duplicated, block: B:175:0x0249 */
    /* JADX WARN: Code duplicated, block: B:176:0x00e9 */
    /* JADX WARN: Code duplicated, block: B:177:? */
    /* JADX WARN: Code duplicated, block: B:26:0x00e9 */
    /* JADX WARN: Code duplicated, block: B:50:0x0159 */
    /* JADX WARN: Code duplicated, block: B:72:0x01e3 */
    /* JADX WARN: Code duplicated, block: B:74:0x01ea */
    /* JADX WARN: Code duplicated, block: B:75:0x01ff */
    /* JADX WARN: Code duplicated, block: B:78:0x0220 */
    /* JADX WARN: Code duplicated, block: B:88:0x0239 */
    public static final Object C(vn3 vn3Var, zh7 zh7Var, dk2 dk2Var) {
        db5 db5VarU;
        db5 db5VarS;
        boolean z;
        of2 of2VarG;
        uh0 uh0VarG;
        Object dh3Var;
        List list;
        Iterator it;
        eh3 eh3Var;
        boolean z2;
        if4 if4Var;
        dh3 dh3Var2;
        vn3 vn3Var2;
        zh7 zh7Var2;
        Object objC;
        int iOrdinal;
        ab2 ab2VarM;
        lp1 lp1Var = lp1.J;
        vn3Var.getClass();
        boolean z3 = zh7Var.c;
        dk2Var.getClass();
        li0 li0VarA = vn3Var.L().a();
        dl2 dl2VarP = li0VarA != null ? to.p(li0VarA) : null;
        cl2 cl2Var = cl2.c;
        if (t73.d(dl2VarP, cl2Var)) {
            di4 di4Var = h47.a;
            li0 li0VarA2 = vn3Var.L().a();
            t73.d(li0VarA2 != null ? to.p(li0VarA2) : null, cl2Var);
            gn3 gn3VarR = ml6.r(vn3Var);
            cd annotations = vn3Var.getAnnotations();
            vn3 vn3VarS = to.s(vn3Var);
            List listO = to.o(vn3Var);
            List listV = to.v(vn3Var);
            ArrayList arrayList = new ArrayList(il0.j0(listV, 10));
            Iterator it2 = listV.iterator();
            while (it2.hasNext()) {
                arrayList.add(((ei7) it2.next()).b());
            }
            zg7.y.getClass();
            zg7 zg7Var = zg7.z;
            eh7 eh7VarO = h47.a.o();
            to.w(vn3Var);
            vn3 vn3VarB = ((ei7) gl0.J0(vn3Var.z())).b();
            vn3VarB.getClass();
            ArrayList arrayListO0 = gl0.O0(arrayList, l70.G(zg7Var, eh7VarO, hl0.S(new xy6(vn3VarB)), false));
            bq6 bq6VarP = ml6.r(vn3Var).p();
            bq6VarP.getClass();
            return C(to.f(gn3VarR, annotations, vn3VarS, listO, arrayListO0, bq6VarP, false).o0(vn3Var.N()), zh7Var, dk2Var);
        }
        bq6 bq6VarN = q58.n(vn3Var);
        if (bq6VarN == null && ((ab2VarM = q58.m(vn3Var)) == null || (bq6VarN = q58.p0(ab2VarM)) == null)) {
            bq6VarN = q58.n(vn3Var);
            bq6VarN.getClass();
        }
        eh7 eh7VarV0 = q58.V0(bq6VarN);
        if (q58.Y(eh7VarV0)) {
            eh7VarV0.getClass();
            if (eh7VarV0 instanceof eh7) {
                li0 li0VarA3 = eh7VarV0.a();
                li0VarA3.getClass();
                db5VarU = gn3.u((if4) li0VarA3);
            } else {
                StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb.append(eh7VarV0);
                sb.append(", ");
                p70.q(bv0.e(iz5.a, eh7VarV0.getClass(), sb));
                db5VarU = null;
            }
            if (db5VarU != null) {
                switch (db5VarU.ordinal()) {
                    case 0:
                        eh3Var = fh3.a;
                        break;
                    case 1:
                        eh3Var = fh3.b;
                        break;
                    case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                        eh3Var = fh3.c;
                        break;
                    case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                        eh3Var = fh3.d;
                        break;
                    case ma5.LONG_FIELD_NUMBER /* 4 */:
                        eh3Var = fh3.e;
                        break;
                    case ma5.STRING_FIELD_NUMBER /* 5 */:
                        eh3Var = fh3.f;
                        break;
                    case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                        eh3Var = fh3.g;
                        break;
                    case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                        eh3Var = fh3.h;
                        break;
                    default:
                        c82.b();
                        return null;
                }
                if (q58.i0(vn3Var)) {
                    z2 = true;
                } else {
                    nf2 nf2Var = gf3.p;
                    nf2Var.getClass();
                    if (q58.R(vn3Var, nf2Var)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                dh3Var = ve2.e(eh3Var, z2);
            } else {
                eh7VarV0.getClass();
                if (eh7VarV0 instanceof eh7) {
                    li0 li0VarA4 = eh7VarV0.a();
                    li0VarA4.getClass();
                    db5VarS = gn3.s((if4) li0VarA4);
                } else {
                    StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                    sb2.append(eh7VarV0);
                    sb2.append(", ");
                    p70.q(bv0.e(iz5.a, eh7VarV0.getClass(), sb2));
                    db5VarS = null;
                }
                if (db5VarS != null) {
                    jg3 jg3Var = (jg3) jg3.K.get(db5VarS);
                    if (jg3Var == null) {
                        jg3.a(6);
                        throw null;
                    }
                    dh3Var = wo4.k("[".concat(jg3Var.z));
                } else {
                    eh7VarV0.getClass();
                    if (eh7VarV0 instanceof eh7) {
                        li0 li0VarA5 = eh7VarV0.a();
                        if (li0VarA5 != null && gn3.J(li0VarA5)) {
                            z = true;
                        }
                        if (z) {
                            eh7VarV0.getClass();
                            if (eh7VarV0 instanceof eh7) {
                                li0 li0VarA6 = eh7VarV0.a();
                                li0VarA6.getClass();
                                int i = af1.a;
                                of2VarG = ye1.g((if4) li0VarA6);
                                of2VarG.getClass();
                            } else {
                                StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                                sb3.append(eh7VarV0);
                                sb3.append(", ");
                                p70.q(bv0.e(iz5.a, eh7VarV0.getClass(), sb3));
                                of2VarG = null;
                            }
                            String str = gb3.a;
                            uh0VarG = gb3.g(of2VarG);
                            if (uh0VarG == null) {
                                dh3Var = null;
                            } else {
                                if (!zh7Var.g && ((list = gb3.n) == null || !list.isEmpty())) {
                                    it = list.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (((fb3) it.next()).a.equals(uh0VarG)) {
                                                dh3Var = null;
                                            }
                                        }
                                    }
                                }
                                dh3Var = new dh3(tf3.e(uh0VarG));
                            }
                        } else {
                            dh3Var = null;
                        }
                    } else {
                        StringBuilder sb4 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                        sb4.append(eh7VarV0);
                        sb4.append(", ");
                        p70.q(bv0.e(iz5.a, eh7VarV0.getClass(), sb4));
                    }
                    z = false;
                    if (z) {
                        eh7VarV0.getClass();
                        if (eh7VarV0 instanceof eh7) {
                            li0 li0VarA7 = eh7VarV0.a();
                            li0VarA7.getClass();
                            int i2 = af1.a;
                            of2VarG = ye1.g((if4) li0VarA7);
                            of2VarG.getClass();
                        } else {
                            StringBuilder sb5 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                            sb5.append(eh7VarV0);
                            sb5.append(", ");
                            p70.q(bv0.e(iz5.a, eh7VarV0.getClass(), sb5));
                            of2VarG = null;
                        }
                        String str2 = gb3.a;
                        uh0VarG = gb3.g(of2VarG);
                        if (uh0VarG == null) {
                            dh3Var = null;
                        } else {
                            if (!zh7Var.g) {
                                it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (((fb3) it.next()).a.equals(uh0VarG)) {
                                            dh3Var = null;
                                        }
                                    }
                                }
                            }
                            dh3Var = new dh3(tf3.e(uh0VarG));
                        }
                    } else {
                        dh3Var = null;
                    }
                }
            }
        } else {
            dh3Var = null;
        }
        if (dh3Var != null) {
            Object objE = ve2.e(dh3Var, zh7Var.a);
            dk2Var.g(vn3Var, objE, zh7Var);
            return objE;
        }
        eh7 eh7VarL = vn3Var.L();
        if (eh7VarL instanceof o73) {
            o73 o73Var = (o73) eh7VarL;
            vn3 vn3Var3 = o73Var.a;
            if (vn3Var3 != null) {
                return C(ml6.J(vn3Var3), zh7Var, dk2Var);
            }
            LinkedHashSet linkedHashSet = o73Var.b;
            linkedHashSet.getClass();
            p70.g("There should be no intersection type in existing descriptors, but found: ".concat(gl0.H0(linkedHashSet, null, null, null, null, 63)));
            return null;
        }
        li0 li0VarA8 = eh7VarL.a();
        if (li0VarA8 == null) {
            of7.m(vn3Var, "no descriptor for type constructor of ");
            return null;
        }
        if (au1.f(li0VarA8)) {
            return new dh3("error/NonExistentClass");
        }
        boolean z4 = li0VarA8 instanceof if4;
        if (z4 && gn3.z(vn3Var)) {
            if (vn3Var.z().size() != 1) {
                c82.r("arrays must have one type argument");
                return null;
            }
            ei7 ei7Var = (ei7) vn3Var.z().get(0);
            vn3 vn3VarB2 = ei7Var.b();
            vn3VarB2.getClass();
            if (ei7Var.a() == fs7.A) {
                objC = new dh3("java/lang/Object");
            } else {
                fs7 fs7VarA = ei7Var.a();
                fs7VarA.getClass();
                if (z3 || ((iOrdinal = fs7VarA.ordinal()) == 0 ? (zh7Var2 = zh7Var.i) == null : !(iOrdinal == 1 ? (zh7Var2 = zh7Var.h) != null : (zh7Var2 = zh7Var.f) != null))) {
                    zh7Var2 = zh7Var;
                }
                objC = C(vn3VarB2, zh7Var2, dk2Var);
            }
            return wo4.k("[".concat(wo4.C((fh3) objC)));
        }
        if (!z4) {
            if (li0VarA8 instanceof ai7) {
                vn3 vn3VarU = ml6.u((ai7) li0VarA8);
                if (vn3Var.N()) {
                    vn3VarU = oi7.h(vn3VarU, true);
                }
                return C(vn3VarU, zh7Var, gl2.y);
            }
            if ((li0VarA8 instanceof bg1) && zh7Var.j) {
                return C(((bg1) li0VarA8).k1(), zh7Var, dk2Var);
            }
            of7.m(vn3Var, "Unknown type ");
            return null;
        }
        if (a53.b(li0VarA8) && !zh7Var.b && (vn3Var2 = (vn3) x78.h(vn3Var, new HashSet())) != null) {
            return C(vn3Var2, new zh7(zh7Var.a, true, zh7Var.c, zh7Var.d, zh7Var.e, zh7Var.f, zh7Var.g, zh7Var.h, zh7Var.i, 512), dk2Var);
        }
        if (z3) {
            vi4 vi4Var = gn3.e;
            if (gn3.b((if4) li0VarA8, uy6.Q)) {
                dh3Var2 = new dh3("java/lang/Class");
            } else {
                if4Var = (if4) li0VarA8;
                if4Var.J().getClass();
                if (if4Var.q() == wh0.A) {
                    f51 f51VarH = if4Var.h();
                    f51VarH.getClass();
                    if4Var = (if4) f51VarH;
                }
                if4 if4VarJ = if4Var.J();
                if4VarJ.getClass();
                dh3Var2 = new dh3(d(if4VarJ, lp1Var));
            }
        } else {
            if4Var = (if4) li0VarA8;
            if4Var.J().getClass();
            if (if4Var.q() == wh0.A) {
                f51 f51VarH2 = if4Var.h();
                f51VarH2.getClass();
                if4Var = (if4) f51VarH2;
            }
            if4 if4VarJ2 = if4Var.J();
            if4VarJ2.getClass();
            dh3Var2 = new dh3(d(if4VarJ2, lp1Var));
        }
        dk2Var.g(vn3Var, dh3Var2, zh7Var);
        return dh3Var2;
    }

    public static String D(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            p70.s("Invalid input received");
            return null;
        }
        StringBuilder sb = new StringBuilder(str2.length() + str.length());
        for (int i = 0; i < str.length(); i++) {
            sb.append(str.charAt(i));
            if (str2.length() > i) {
                sb.append(str2.charAt(i));
            }
        }
        return sb.toString();
    }

    public static IllegalArgumentException E(Method method, Exception exc, String str, Object... objArr) {
        StringBuilder sbO = pa3.o(String.format(str, objArr), "\n    for method ");
        sbO.append(method.getDeclaringClass().getSimpleName());
        sbO.append(".");
        sbO.append(method.getName());
        return new IllegalArgumentException(sbO.toString(), exc);
    }

    public static dg6 F(int i, int i2, eg6 eg6Var, float f, float f2, float f3, float f4, int i3, int i4, int i5, int i6) {
        dg6 dg6Var = (dg6) dg6.k.f();
        if (dg6Var == null) {
            dg6Var = new dg6();
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        dg6Var.init(i, i2, jUptimeMillis);
        dg6Var.i = eg6Var;
        dg6Var.a = f;
        dg6Var.b = f2;
        dg6Var.c = f3;
        dg6Var.d = f4;
        dg6Var.e = i3;
        dg6Var.f = i4;
        dg6Var.g = i5;
        dg6Var.h = i6;
        dg6Var.j = jUptimeMillis;
        return dg6Var;
    }

    public static IllegalArgumentException G(Method method, int i, String str, Object... objArr) {
        return E(method, null, str + " (" + i45.b.c(method, i) + ")", objArr);
    }

    public static IllegalArgumentException H(Method method, Exception exc, int i, String str, Object... objArr) {
        return E(method, exc, str + " (" + i45.b.c(method, i) + ")", objArr);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003e */
    public static Type I(Type type, Class cls, Type type2) {
        Type type3;
        Type type4 = type2;
        while (true) {
            int i = 0;
            if (!(type4 instanceof TypeVariable)) {
                if (type4 instanceof Class) {
                    Class cls2 = (Class) type4;
                    if (cls2.isArray()) {
                        Class<?> componentType = cls2.getComponentType();
                        Type typeI = I(type, cls, componentType);
                        return componentType == typeI ? cls2 : new yq7(typeI);
                    }
                }
                if (type4 instanceof GenericArrayType) {
                    GenericArrayType genericArrayType = (GenericArrayType) type4;
                    Type genericComponentType = genericArrayType.getGenericComponentType();
                    Type typeI2 = I(type, cls, genericComponentType);
                    return genericComponentType == typeI2 ? genericArrayType : new yq7(typeI2);
                }
                if (type4 instanceof ParameterizedType) {
                    ParameterizedType parameterizedType = (ParameterizedType) type4;
                    Type ownerType = parameterizedType.getOwnerType();
                    Type typeI3 = I(type, cls, ownerType);
                    boolean z = typeI3 != ownerType;
                    Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                    int length = actualTypeArguments.length;
                    while (i < length) {
                        Type typeI4 = I(type, cls, actualTypeArguments[i]);
                        if (typeI4 != actualTypeArguments[i]) {
                            if (!z) {
                                actualTypeArguments = (Type[]) actualTypeArguments.clone();
                                z = true;
                            }
                            actualTypeArguments[i] = typeI4;
                        }
                        i++;
                    }
                    return z ? new zq7(typeI3, parameterizedType.getRawType(), actualTypeArguments) : parameterizedType;
                }
                boolean z2 = type4 instanceof WildcardType;
                Type type5 = type4;
                if (z2) {
                    WildcardType wildcardType = (WildcardType) type4;
                    Type[] lowerBounds = wildcardType.getLowerBounds();
                    Type[] upperBounds = wildcardType.getUpperBounds();
                    if (lowerBounds.length == 1) {
                        Type typeI5 = I(type, cls, lowerBounds[0]);
                        type5 = wildcardType;
                        if (typeI5 != lowerBounds[0]) {
                            return new ar7(new Type[]{Object.class}, new Type[]{typeI5});
                        }
                    } else {
                        type5 = wildcardType;
                        if (upperBounds.length == 1) {
                            Type typeI6 = I(type, cls, upperBounds[0]);
                            type5 = wildcardType;
                            if (typeI6 != upperBounds[0]) {
                                return new ar7(new Type[]{typeI6}, b);
                            }
                        }
                    }
                }
                return type5;
            }
            TypeVariable typeVariable = (TypeVariable) type4;
            GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
            Class cls3 = genericDeclaration instanceof Class ? (Class) genericDeclaration : null;
            if (cls3 == null) {
                type3 = typeVariable;
            } else {
                Type typeN = n(type, cls, cls3);
                if (typeN instanceof ParameterizedType) {
                    TypeVariable[] typeParameters = cls3.getTypeParameters();
                    while (true) {
                        if (i >= typeParameters.length) {
                            of7.c();
                            return null;
                        }
                        if (typeVariable.equals(typeParameters[i])) {
                            type3 = ((ParameterizedType) typeN).getActualTypeArguments()[i];
                            break;
                        }
                        i++;
                    }
                } else {
                    type3 = typeVariable;
                }
            }
            if (type3 == typeVariable) {
                return type3;
            }
            type4 = type3;
        }
    }

    public static int J(double d2) {
        if (Double.isNaN(d2)) {
            p70.s("Cannot round NaN value.");
            return 0;
        }
        if (d2 > 2.147483647E9d) {
            return Integer.MAX_VALUE;
        }
        if (d2 < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d2);
    }

    public static int K(float f) {
        if (!Float.isNaN(f)) {
            return Math.round(f);
        }
        p70.s("Cannot round NaN value.");
        return 0;
    }

    public static long L(double d2) {
        if (!Double.isNaN(d2)) {
            return Math.round(d2);
        }
        p70.s("Cannot round NaN value.");
        return 0L;
    }

    public static void M(Throwable th) {
        if (th instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th);
        }
        if (th instanceof ThreadDeath) {
            throw ((ThreadDeath) th);
        }
        if (th instanceof LinkageError) {
            throw ((LinkageError) th);
        }
    }

    public static final Pair N(Object obj, Object obj2) {
        return new Pair(obj, obj2);
    }

    public static final Bitmap.CompressFormat O(String str) {
        if (u17.a0(str, "png", true) || u17.a0(str, "gif", true) || u17.a0(str, "bmp", true) || u17.a0(str, "webp", true)) {
            return Bitmap.CompressFormat.PNG;
        }
        if (!u17.a0(str, "jpeg", true)) {
            Log.w("ExponentImagePicker", "Image file " + str + " is of unsupported type. Falling back to JPEG instead.");
        }
        return Bitmap.CompressFormat.JPEG;
    }

    public static final String P(Bitmap.CompressFormat compressFormat) {
        compressFormat.getClass();
        int i = r13.a[compressFormat.ordinal()];
        if (i == 1) {
            return ".png";
        }
        if (i == 2) {
            return ".jpeg";
        }
        of7.n(dr0.j("Compress format not supported '", compressFormat.name(), "'"));
        return null;
    }

    public static final MediaType Q(ContentResolver contentResolver, Uri uri) throws IOException {
        uri.getClass();
        String strX = x(contentResolver, uri);
        if (strX != null && m17.j0(strX, "image/", false)) {
            return MediaType.IMAGE;
        }
        if (strX == null || !m17.j0(strX, "video/", false)) {
            return null;
        }
        return MediaType.VIDEO;
    }

    public static String R(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    public static int S(byte[] bArr, int i, yk8 yk8Var) {
        int i2 = i + 1;
        byte b2 = bArr[i];
        if (b2 < 0) {
            return T(b2, bArr, i2, yk8Var);
        }
        yk8Var.a = b2;
        return i2;
    }

    public static int T(int i, byte[] bArr, int i2, yk8 yk8Var) {
        byte b2 = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & 127;
        if (b2 >= 0) {
            yk8Var.a = i4 | (b2 << 7);
            return i3;
        }
        int i5 = i4 | ((b2 & 127) << 7);
        int i6 = i2 + 2;
        byte b3 = bArr[i3];
        if (b3 >= 0) {
            yk8Var.a = i5 | (b3 << 14);
            return i6;
        }
        int i7 = i5 | ((b3 & 127) << 14);
        int i8 = i2 + 3;
        byte b4 = bArr[i6];
        if (b4 >= 0) {
            yk8Var.a = i7 | (b4 << 21);
            return i8;
        }
        int i9 = i7 | ((b4 & 127) << 21);
        int i10 = i2 + 4;
        byte b5 = bArr[i8];
        if (b5 >= 0) {
            yk8Var.a = i9 | (b5 << 28);
            return i10;
        }
        int i11 = i9 | ((b5 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                yk8Var.a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static nl8 U() {
        String str;
        ClassLoader classLoader = vl8.class.getClassLoader();
        if (nl8.class.equals(nl8.class)) {
            str = "com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader";
        } else {
            if (!nl8.class.getPackage().equals(vl8.class.getPackage())) {
                p70.s(nl8.class.getName());
                return null;
            }
            str = nl8.class.getPackage().getName() + ".BlazeGenerated" + nl8.class.getSimpleName() + "Loader";
        }
        try {
            try {
                try {
                    try {
                        dr0.q(Class.forName(str, true, classLoader).getConstructor(null).newInstance(null));
                        throw null;
                    } catch (InvocationTargetException e2) {
                        throw new IllegalStateException(e2);
                    }
                } catch (NoSuchMethodException e3) {
                    throw new IllegalStateException(e3);
                }
            } catch (IllegalAccessException e4) {
                throw new IllegalStateException(e4);
            } catch (InstantiationException e5) {
                throw new IllegalStateException(e5);
            }
        } catch (ClassNotFoundException unused) {
            try {
                Iterator it = Arrays.asList(new vl8[0]).iterator();
                ArrayList arrayList = new ArrayList();
                while (it.hasNext()) {
                    try {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    } catch (ServiceConfigurationError e6) {
                        Logger.getLogger(hl8.class.getName()).logp(Level.SEVERE, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", "Unable to load ".concat(nl8.class.getSimpleName()), (Throwable) e6);
                    }
                }
                if (arrayList.size() == 1) {
                    return (nl8) arrayList.get(0);
                }
                if (arrayList.size() == 0) {
                    return null;
                }
                try {
                    return (nl8) nl8.class.getMethod("combine", Collection.class).invoke(null, arrayList);
                } catch (IllegalAccessException e7) {
                    throw new IllegalStateException(e7);
                } catch (NoSuchMethodException e8) {
                    throw new IllegalStateException(e8);
                } catch (InvocationTargetException e9) {
                    throw new IllegalStateException(e9);
                }
            } catch (Throwable th) {
                throw new ServiceConfigurationError(th.getMessage(), th);
            }
        }
    }

    public static int V(byte[] bArr, int i, yk8 yk8Var) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            yk8Var.b = j;
            return i2;
        }
        int i3 = i + 2;
        byte b2 = bArr[i2];
        long j2 = (j & 127) | (((long) (b2 & 127)) << 7);
        int i4 = 7;
        while (b2 < 0) {
            int i5 = i3 + 1;
            byte b3 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b3 & 127)) << i4;
            b2 = b3;
            i3 = i5;
        }
        yk8Var.b = j2;
        return i3;
    }

    public static int W(byte[] bArr, int i) {
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    public static long X(byte[] bArr, int i) {
        return (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x009c */
    /* JADX WARN: Code duplicated, block: B:47:0x009e */
    /* JADX WARN: Code duplicated, block: B:48:0x009f */
    /* JADX WARN: Code duplicated, block: B:50:0x00a5 */
    /* JADX WARN: Code duplicated, block: B:89:0x00b7 */
    /* JADX WARN: Code duplicated, block: B:90:0x00b7 */
    public static int Y(byte[] bArr, int i, yk8 yk8Var) {
        int iS = S(bArr, i, yk8Var);
        int i2 = yk8Var.a;
        if (i2 < 0) {
            of7.q("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        if (i2 == 0) {
            yk8Var.c = "";
            return iS;
        }
        int i3 = po8.a;
        int length = bArr.length;
        if ((((length - iS) - i2) | iS | i2) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iS), Integer.valueOf(i2)));
        }
        int i4 = iS + i2;
        char[] cArr = new char[i2];
        int i5 = 0;
        while (iS < i4) {
            byte b2 = bArr[iS];
            if (b2 < 0) {
                break;
            }
            iS++;
            cArr[i5] = (char) b2;
            i5++;
        }
        while (iS < i4) {
            int i6 = iS + 1;
            byte b3 = bArr[iS];
            if (b3 >= 0) {
                cArr[i5] = (char) b3;
                i5++;
                iS = i6;
                while (iS < i4) {
                    byte b4 = bArr[iS];
                    if (b4 < 0) {
                        break;
                    }
                    iS++;
                    cArr[i5] = (char) b4;
                    i5++;
                }
            } else {
                if (b3 >= -32) {
                    if (b3 >= -16) {
                        if (i6 >= i4 - 2) {
                            of7.q("Protocol message had invalid UTF-8.");
                            return 0;
                        }
                        byte b5 = bArr[i6];
                        int i7 = iS + 3;
                        byte b6 = bArr[iS + 2];
                        iS += 4;
                        byte b7 = bArr[i7];
                        if (!x78.I(b5)) {
                            if ((((b5 + 112) + (b3 << 28)) >> 30) == 0 && !x78.I(b6) && !x78.I(b7)) {
                                int i8 = ((b5 & 63) << 12) | ((b3 & 7) << 18) | ((b6 & 63) << 6) | (b7 & 63);
                                cArr[i5] = (char) ((i8 >>> 10) + 55232);
                                cArr[i5 + 1] = (char) ((i8 & 1023) + 56320);
                                i5 += 2;
                            }
                        }
                        of7.q("Protocol message had invalid UTF-8.");
                        return 0;
                    }
                    if (i6 >= i4 - 1) {
                        of7.q("Protocol message had invalid UTF-8.");
                        return 0;
                    }
                    int i9 = i5 + 1;
                    int i10 = iS + 2;
                    byte b8 = bArr[i6];
                    iS += 3;
                    byte b9 = bArr[i10];
                    if (!x78.I(b8)) {
                        if (b3 != -32) {
                            if (b3 != -19) {
                                if (!x78.I(b9)) {
                                    cArr[i5] = (char) (((b8 & 63) << 6) | ((b3 & 15) << 12) | (b9 & 63));
                                    i5 = i9;
                                }
                            } else if (b8 < -96) {
                                b3 = -19;
                                if (!x78.I(b9)) {
                                    cArr[i5] = (char) (((b8 & 63) << 6) | ((b3 & 15) << 12) | (b9 & 63));
                                    i5 = i9;
                                }
                            }
                        } else if (b8 >= -96) {
                            b3 = -32;
                            if (b3 != -19) {
                                if (!x78.I(b9)) {
                                    cArr[i5] = (char) (((b8 & 63) << 6) | ((b3 & 15) << 12) | (b9 & 63));
                                    i5 = i9;
                                }
                            } else if (b8 < -96) {
                                b3 = -19;
                                if (!x78.I(b9)) {
                                    cArr[i5] = (char) (((b8 & 63) << 6) | ((b3 & 15) << 12) | (b9 & 63));
                                    i5 = i9;
                                }
                            }
                        }
                    }
                    of7.q("Protocol message had invalid UTF-8.");
                    return 0;
                }
                if (i6 >= i4) {
                    of7.q("Protocol message had invalid UTF-8.");
                    return 0;
                }
                int i11 = i5 + 1;
                iS += 2;
                byte b10 = bArr[i6];
                if (b3 < -62 || x78.I(b10)) {
                    of7.q("Protocol message had invalid UTF-8.");
                    return 0;
                }
                cArr[i5] = (char) ((b10 & 63) | ((b3 & 31) << 6));
                i5 = i11;
            }
        }
        yk8Var.c = new String(cArr, 0, i5);
        return i4;
    }

    public static int Z(byte[] bArr, int i, yk8 yk8Var) {
        int iS = S(bArr, i, yk8Var);
        int i2 = yk8Var.a;
        if (i2 < 0) {
            of7.q("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        if (i2 > bArr.length - iS) {
            of7.q("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        if (i2 == 0) {
            yk8Var.c = el8.z;
            return iS;
        }
        yk8Var.c = el8.d(bArr, iS, i2);
        return iS + i2;
    }

    public static final es3 a(ek3 ek3Var) {
        g17 g17Var = g17.a;
        return new es3(ek3Var);
    }

    public static int a0(Object obj, pn8 pn8Var, byte[] bArr, int i, int i2, yk8 yk8Var) {
        int iT = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iT = T(i3, bArr, iT, yk8Var);
            i3 = yk8Var.a;
        }
        int i4 = iT;
        if (i3 < 0 || i3 > i2 - i4) {
            of7.q("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        int i5 = yk8Var.d + 1;
        yk8Var.d = i5;
        if (i5 >= 100) {
            of7.q("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return 0;
        }
        int i6 = i4 + i3;
        pn8Var.i(obj, bArr, i4, i6, yk8Var);
        yk8Var.d--;
        yk8Var.c = obj;
        return i6;
    }

    public static void b(Type type) {
        if ((type instanceof Class) && ((Class) type).isPrimitive()) {
            a66.i();
        }
    }

    public static int b0(Object obj, pn8 pn8Var, byte[] bArr, int i, int i2, int i3, yk8 yk8Var) {
        gn8 gn8Var = (gn8) pn8Var;
        int i4 = yk8Var.d + 1;
        yk8Var.d = i4;
        if (i4 >= 100) {
            of7.q("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return 0;
        }
        int iT = gn8Var.t(obj, bArr, i, i2, i3, yk8Var);
        yk8Var.d--;
        yk8Var.c = obj;
        return iT;
    }

    public static final List c(ArrayList arrayList) {
        arrayList.getClass();
        int size = arrayList.size();
        if (size == 0) {
            return dr1.x;
        }
        if (size == 1) {
            return hl0.S(gl0.B0(arrayList));
        }
        arrayList.trimToSize();
        return arrayList;
    }

    public static int c0(int i, byte[] bArr, int i2, int i3, im8 im8Var, yk8 yk8Var) {
        cm8 cm8Var = (cm8) im8Var;
        int iS = S(bArr, i2, yk8Var);
        cm8Var.d(yk8Var.a);
        while (iS < i3) {
            int iS2 = S(bArr, iS, yk8Var);
            if (i != yk8Var.a) {
                break;
            }
            iS = S(bArr, iS2, yk8Var);
            cm8Var.d(yk8Var.a);
        }
        return iS;
    }

    public static final String d(if4 if4Var, lp1 lp1Var) {
        if4Var.getClass();
        lp1Var.getClass();
        f51 f51VarH = if4Var.h();
        f51VarH.getClass();
        vi4 name = if4Var.getName();
        vi4 vi4Var = cu6.a;
        if (name == null || name.y) {
            name = cu6.c;
        }
        String strC = name.c();
        if (f51VarH instanceof oz4) {
            nf2 nf2Var = ((pz4) ((oz4) f51VarH)).C;
            if (nf2Var.a.c()) {
                return strC;
            }
            return u17.e0(nf2Var.a.a, '.', '/') + '/' + strC;
        }
        if4 if4Var2 = f51VarH instanceof if4 ? (if4) f51VarH : null;
        if (if4Var2 == null) {
            of7.k(f51VarH, " for ", if4Var, "Unexpected container: ");
            return null;
        }
        return d(if4Var2, lp1Var) + '$' + strC;
    }

    public static int d0(byte[] bArr, int i, im8 im8Var, yk8 yk8Var) {
        cm8 cm8Var = (cm8) im8Var;
        int iS = S(bArr, i, yk8Var);
        int i2 = yk8Var.a + iS;
        while (iS < i2) {
            iS = S(bArr, iS, yk8Var);
            cm8Var.d(yk8Var.a);
        }
        if (iS == i2) {
            return iS;
        }
        of7.q("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return 0;
    }

    public static final File e(File file, String str) throws u12 {
        str.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append(file);
        String str2 = File.separator;
        File file2 = new File(bv0.j(sb, str2, "ImagePicker"));
        if (!file2.isDirectory() && !file2.mkdirs()) {
            a66.j(file2, "'", "Couldn't create directory '");
            return null;
        }
        String string = UUID.randomUUID().toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(file2);
        sb2.append(str2);
        sb2.append(string);
        if (!str.startsWith(".")) {
            str = ".".concat(str);
        }
        sb2.append(str);
        String string2 = sb2.toString();
        try {
            File file3 = new File(string2);
            file3.createNewFile();
            return file3;
        } catch (IOException e2) {
            throw new u12(dr0.j("Failed to create the file '", string2, "'"), e2);
        }
    }

    public static int e0(pn8 pn8Var, int i, byte[] bArr, int i2, int i3, im8 im8Var, yk8 yk8Var) {
        bm8 bm8VarA = pn8Var.a();
        pn8 pn8Var2 = pn8Var;
        byte[] bArr2 = bArr;
        int i4 = i3;
        yk8 yk8Var2 = yk8Var;
        int iA0 = a0(bm8VarA, pn8Var2, bArr2, i2, i4, yk8Var2);
        pn8Var2.g(bm8VarA);
        yk8Var2.c = bm8VarA;
        im8Var.add(bm8VarA);
        while (iA0 < i4) {
            yk8 yk8Var3 = yk8Var2;
            int i5 = i4;
            int iS = S(bArr2, iA0, yk8Var3);
            if (i != yk8Var3.a) {
                break;
            }
            byte[] bArr3 = bArr2;
            pn8 pn8Var3 = pn8Var2;
            bm8 bm8VarA2 = pn8Var3.a();
            iA0 = a0(bm8VarA2, pn8Var3, bArr3, iS, i5, yk8Var3);
            pn8Var2 = pn8Var3;
            bArr2 = bArr3;
            i4 = i5;
            yk8Var2 = yk8Var3;
            pn8Var2.g(bm8VarA2);
            yk8Var2.c = bm8VarA2;
            im8Var.add(bm8VarA2);
        }
        return iA0;
    }

    public static final String f(eh7 eh7Var) {
        StringBuilder sb = new StringBuilder();
        sb.append("type: " + eh7Var);
        sb.append('\n');
        sb.append("hashCode: " + eh7Var.hashCode());
        sb.append('\n');
        sb.append("javaClass: " + eh7Var.getClass().getCanonicalName());
        sb.append('\n');
        for (f51 f51VarA = eh7Var.a(); f51VarA != null; f51VarA = f51VarA.h()) {
            sb.append("fqName: ".concat(se1.c.w(f51VarA)));
            sb.append('\n');
            sb.append("javaClass: " + f51VarA.getClass().getCanonicalName());
            sb.append('\n');
        }
        return sb.toString();
    }

    public static int f0(int i, byte[] bArr, int i2, int i3, co8 co8Var, yk8 yk8Var) {
        if ((i >>> 3) == 0) {
            of7.q("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iV = V(bArr, i2, yk8Var);
            co8Var.d(i, Long.valueOf(yk8Var.b));
            return iV;
        }
        if (i4 == 1) {
            co8Var.d(i, Long.valueOf(X(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iS = S(bArr, i2, yk8Var);
            int i5 = yk8Var.a;
            if (i5 < 0) {
                of7.q("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                return 0;
            }
            if (i5 > bArr.length - iS) {
                of7.q("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return 0;
            }
            if (i5 == 0) {
                co8Var.d(i, el8.z);
            } else {
                co8Var.d(i, el8.d(bArr, iS, i5));
            }
            return iS + i5;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                co8Var.d(i, Integer.valueOf(W(bArr, i2)));
                return i2 + 4;
            }
            of7.q("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i6 = (i & (-8)) | 4;
        co8 co8VarA = co8.a();
        int i7 = yk8Var.d + 1;
        yk8Var.d = i7;
        if (i7 >= 100) {
            of7.q("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return 0;
        }
        int i8 = 0;
        while (i2 < i3) {
            int iS2 = S(bArr, i2, yk8Var);
            int i9 = yk8Var.a;
            if (i9 == i6) {
                i8 = i9;
                i2 = iS2;
                break;
            }
            i2 = f0(i9, bArr, iS2, i3, co8VarA, yk8Var);
            i8 = i9;
        }
        yk8Var.d--;
        if (i2 > i3 || i8 != i6) {
            of7.q("Failed to parse the message.");
            return 0;
        }
        co8Var.d(i, co8VarA);
        return i2;
    }

    public static boolean g(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int g0(int i, byte[] bArr, int i2, int i3, yk8 yk8Var) {
        if ((i >>> 3) == 0) {
            of7.q("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return V(bArr, i2, yk8Var);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return S(bArr, i2, yk8Var) + yk8Var.a;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            of7.q("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i5 = (i & (-8)) | 4;
        int i6 = 0;
        while (i2 < i3) {
            i2 = S(bArr, i2, yk8Var);
            i6 = yk8Var.a;
            if (i6 == i5) {
                break;
            }
            i2 = g0(i6, bArr, i2, i3, yk8Var);
        }
        if (i2 <= i3 && i6 == i5) {
            return i2;
        }
        of7.q("Failed to parse the message.");
        return 0;
    }

    public static boolean h(Type type, Type type2) {
        if (type == type2) {
            return true;
        }
        if (type instanceof Class) {
            return type.equals(type2);
        }
        if (type instanceof ParameterizedType) {
            if (!(type2 instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            ParameterizedType parameterizedType2 = (ParameterizedType) type2;
            Type ownerType = parameterizedType.getOwnerType();
            Type ownerType2 = parameterizedType2.getOwnerType();
            return (ownerType == ownerType2 || (ownerType != null && ownerType.equals(ownerType2))) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return h(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
            }
            return false;
        }
        if (type instanceof WildcardType) {
            if (!(type2 instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) type;
            WildcardType wildcardType2 = (WildcardType) type2;
            return Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
        }
        if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
            return false;
        }
        TypeVariable typeVariable = (TypeVariable) type;
        TypeVariable typeVariable2 = (TypeVariable) type2;
        if (typeVariable.getGenericDeclaration() == typeVariable2.getGenericDeclaration() && typeVariable.getName().equals(typeVariable2.getName())) {
            return true;
        }
        return false;
    }

    public static final int i(MediaMetadataRetriever mediaMetadataRetriever, int i) throws w12 {
        String strExtractMetadata = mediaMetadataRetriever.extractMetadata(i);
        if (strExtractMetadata != null) {
            return Integer.parseInt(strExtractMetadata);
        }
        throw new w12(null, null);
    }

    public static kg2 j(FrameLayout frameLayout) {
        boolean z;
        boolean z2;
        ViewParent viewParent = frameLayout;
        while (true) {
            z = viewParent instanceof ps5;
            if (z || (viewParent instanceof rg2) || viewParent.getParent() == null) {
                break;
            }
            ViewParent parent = viewParent.getParent();
            parent.getClass();
            viewParent = parent;
        }
        if (viewParent instanceof rg2) {
            uf2 associatedFragment = ((rg2) viewParent).getAssociatedFragment();
            if (associatedFragment != null) {
                return associatedFragment.p();
            }
            a66.l(viewParent, " returned nullish fragment", "[RNScreens] Parent fragment providing view ");
            return null;
        }
        if (!z) {
            of7.g("[RNScreens] Expected parent to be a ReactRootView, instead found: ".concat(viewParent.getClass().getName()));
            return null;
        }
        ps5 ps5Var = (ps5) viewParent;
        Context context = ps5Var.getContext();
        while (true) {
            z2 = context instanceof xf2;
            if (z2 || !(context instanceof ContextWrapper)) {
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (!z2) {
            a66.m("[RNScreens] In order to use react-native-screens components your app's activity need to extend ReactActivity");
            return null;
        }
        xf2 xf2Var = (xf2) context;
        if (xf2Var.o().c.C().isEmpty()) {
            return xf2Var.o();
        }
        try {
            return kg2.B(ps5Var).p();
        } catch (IllegalStateException unused) {
            return xf2Var.o();
        }
    }

    public static final Uri m(File file, ContextWrapper contextWrapper) {
        Uri uriD = b52.d(contextWrapper, file, contextWrapper.getPackageName() + ".ImagePickerFileProvider");
        uriD.getClass();
        return uriD;
    }

    public static Type n(Type type, Class cls, Class cls2) {
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i = 0; i < length; i++) {
                Class<?> cls3 = interfaces[i];
                if (cls3 == cls2) {
                    return cls.getGenericInterfaces()[i];
                }
                if (cls2.isAssignableFrom(cls3)) {
                    return n(cls.getGenericInterfaces()[i], interfaces[i], cls2);
                }
            }
        }
        if (!cls.isInterface()) {
            while (cls != Object.class) {
                Class<?> superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    return n(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    public static final nh3 o(zh3 zh3Var) {
        if (zh3Var instanceof nh3) {
            return (nh3) zh3Var;
        }
        Object obj = null;
        if (!(zh3Var instanceof ik3)) {
            c82.t(zh3Var, "Cannot calculate JVM erasure for type: ");
            return null;
        }
        gz5 gz5Var = ((ik3) zh3Var).y;
        wj3 wj3Var = ik3.A[0];
        Object objInvoke = gz5Var.invoke();
        objInvoke.getClass();
        List list = (List) objInvoke;
        for (Object obj2 : list) {
            fk3 fk3Var = (fk3) obj2;
            fk3Var.getClass();
            li0 li0VarA = ((hk3) fk3Var).x.L().a();
            if4 if4Var = li0VarA instanceof if4 ? (if4) li0VarA : null;
            if (if4Var != null && if4Var.q() != wh0.y && if4Var.q() != wh0.B) {
                obj = obj2;
                break;
            }
        }
        fk3 fk3Var2 = (fk3) obj;
        if (fk3Var2 == null) {
            fk3Var2 = (fk3) gl0.D0(list);
        }
        return fk3Var2 != null ? p(fk3Var2) : iz5.a.b(Object.class);
    }

    public static final nh3 p(fk3 fk3Var) {
        zh3 zh3VarL = fk3Var.l();
        if (zh3VarL != null) {
            return o(zh3VarL);
        }
        c82.t(fk3Var, "Cannot calculate JVM erasure for type: ");
        return null;
    }

    public static final String q(Uri uri) {
        uri.getClass();
        if (!t73.d(uri.getAuthority(), "com.android.providers.media.documents")) {
            if (!t73.d(uri.getAuthority(), "com.android.providers.downloads.documents")) {
                return null;
            }
            String documentId = DocumentsContract.getDocumentId(uri);
            documentId.getClass();
            if (!u17.h0(documentId, "msf:", false)) {
                return null;
            }
        }
        String documentId2 = DocumentsContract.getDocumentId(uri);
        documentId2.getClass();
        return m17.k0(documentId2, ':') ? (String) m17.E0(documentId2, new char[]{':'}).get(1) : documentId2;
    }

    public static final ek3 r(ek3 ek3Var) {
        ek3Var.getClass();
        return ek3Var.d().isNullable() ? ek3Var : new ar4(ek3Var);
    }

    public static Type s(int i, ParameterizedType parameterizedType) {
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        if (i >= 0 && i < actualTypeArguments.length) {
            Type type = actualTypeArguments[i];
            return type instanceof WildcardType ? ((WildcardType) type).getUpperBounds()[0] : type;
        }
        StringBuilder sbL = d37.l("Index ", i, " not in range [0,");
        sbL.append(actualTypeArguments.length);
        sbL.append(") for ");
        sbL.append(parameterizedType);
        throw new IllegalArgumentException(sbL.toString());
    }

    public static final int t(int i, int i2, int i3) {
        if (i3 > 0) {
            if (i < i2) {
                int i4 = i2 % i3;
                if (i4 < 0) {
                    i4 += i3;
                }
                int i5 = i % i3;
                if (i5 < 0) {
                    i5 += i3;
                }
                int i6 = (i4 - i5) % i3;
                if (i6 < 0) {
                    i6 += i3;
                }
                return i2 - i6;
            }
        } else {
            if (i3 >= 0) {
                p70.s("Step is zero.");
                return 0;
            }
            if (i > i2) {
                int i7 = -i3;
                int i8 = i % i7;
                if (i8 < 0) {
                    i8 += i7;
                }
                int i9 = i2 % i7;
                if (i9 < 0) {
                    i9 += i7;
                }
                int i10 = (i8 - i9) % i7;
                if (i10 < 0) {
                    i10 += i7;
                }
                return i10 + i2;
            }
        }
        return i2;
    }

    public static Class u(Type type) {
        Objects.requireNonNull(type, "type == null");
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            if (rawType instanceof Class) {
                return (Class) rawType;
            }
            a66.i();
            return null;
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance((Class<?>) u(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return u(((WildcardType) type).getUpperBounds()[0]);
        }
        StringBuilder sb = new StringBuilder("Expected a Class, ParameterizedType, or GenericArrayType, but <");
        sb.append(type);
        String name = type.getClass().getName();
        sb.append("> is of type ");
        sb.append(name);
        throw new IllegalArgumentException(sb.toString());
    }

    public static Type w(Type type, Class cls) {
        if (Map.class.isAssignableFrom(cls)) {
            return I(type, cls, n(type, cls, Map.class));
        }
        a66.i();
        return null;
    }

    public static final String x(ContentResolver contentResolver, Uri uri) throws IOException {
        int columnIndex;
        uri.getClass();
        String type = contentResolver.getType(uri);
        if (type == null) {
            Cursor cursorQuery = contentResolver.query(uri, (String[]) hl0.S("mime_type").toArray(new String[0]), null, null, null);
            if (cursorQuery != null) {
                try {
                    type = (!cursorQuery.moveToFirst() || (columnIndex = cursorQuery.getColumnIndex("mime_type")) == -1 || cursorQuery.isNull(columnIndex)) ? null : cursorQuery.getString(columnIndex);
                    cursorQuery.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        qj8.f(cursorQuery, th);
                        throw th2;
                    }
                }
            } else {
                type = null;
            }
            if (type == null) {
                String string = uri.toString();
                string.getClass();
                String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(string);
                if (fileExtensionFromUrl != null) {
                    return MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl);
                }
                return null;
            }
        }
        return type;
    }

    public static boolean y(Type type) {
        if (type instanceof Class) {
            return false;
        }
        if (!(type instanceof ParameterizedType)) {
            if (type instanceof GenericArrayType) {
                return y(((GenericArrayType) type).getGenericComponentType());
            }
            if ((type instanceof TypeVariable) || (type instanceof WildcardType)) {
                return true;
            }
            of7.k(type, "> is of type ", type == null ? "null" : type.getClass().getName(), "Expected a Class, ParameterizedType, or GenericArrayType, but <");
            return false;
        }
        for (Type type2 : ((ParameterizedType) type).getActualTypeArguments()) {
            if (y(type2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean z(Annotation[] annotationArr, Class cls) {
        for (Annotation annotation : annotationArr) {
            if (cls.isInstance(annotation)) {
                return true;
            }
        }
        return false;
    }

    public abstract boolean B(Class cls);

    public abstract Method k(Class cls, Field field);

    public abstract Constructor l(Class cls);

    public abstract String[] v(Class cls);
}
