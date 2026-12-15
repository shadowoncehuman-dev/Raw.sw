package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import com.testranker.android.R;
import io.github.expo.kolibri.binary.BinaryTag;
import java.lang.annotation.Annotation;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class yh7 {
    public static final String[] a = new String[0];
    public static final int[] b = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};
    public static final int c = 63;
    public static WeakReference d;

    public static final boolean A(View view, y75 y75Var) {
        int iOrdinal;
        if (view != null && (iOrdinal = y75Var.ordinal()) != 0 && iOrdinal != 1 && iOrdinal != 2 && iOrdinal != 3 && iOrdinal != 4 && iOrdinal != 5 && iOrdinal != 12 && iOrdinal != 13) {
            Object tag = view.getTag(R.id.pointer_events);
            Integer num = tag instanceof Integer ? (Integer) tag : null;
            if (num == null || (num.intValue() & (1 << y75Var.ordinal())) == 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean B(Object obj) {
        if (obj instanceof Map) {
            return !(obj instanceof ni3) || (obj instanceof k14);
        }
        return false;
    }

    public static final boolean C(float f) {
        return Float.compare(f, Float.NaN) == 0;
    }

    public static PorterDuff.Mode D(int i) {
        if (i == 0) {
            return null;
        }
        switch (bv0.y(i)) {
            case BinaryTag.BOOLEAN /* 0 */:
                return PorterDuff.Mode.CLEAR;
            case 1:
                return PorterDuff.Mode.SRC;
            case BinaryTag.INT /* 2 */:
                return PorterDuff.Mode.DST;
            case BinaryTag.LONG /* 3 */:
                return PorterDuff.Mode.SRC_OVER;
            case BinaryTag.FLOAT /* 4 */:
                return PorterDuff.Mode.DST_OVER;
            case BinaryTag.DOUBLE /* 5 */:
                return PorterDuff.Mode.SRC_IN;
            case BinaryTag.LIST /* 6 */:
                return PorterDuff.Mode.DST_IN;
            case BinaryTag.MAP /* 7 */:
                return PorterDuff.Mode.SRC_OUT;
            case 8:
                return PorterDuff.Mode.DST_OUT;
            case BinaryTag.BYTE_ARRAY /* 9 */:
                return PorterDuff.Mode.SRC_ATOP;
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
                return PorterDuff.Mode.DST_ATOP;
            case 11:
                return PorterDuff.Mode.XOR;
            case 12:
                return PorterDuff.Mode.ADD;
            case 13:
                return PorterDuff.Mode.MULTIPLY;
            case 14:
                return PorterDuff.Mode.SCREEN;
            case 15:
                return PorterDuff.Mode.OVERLAY;
            case 16:
                return PorterDuff.Mode.DARKEN;
            case 17:
                return PorterDuff.Mode.LIGHTEN;
            default:
                return null;
        }
    }

    public static final int E(String str) {
        if (str == null) {
            return -1;
        }
        switch (str.hashCode()) {
            case -1039745817:
                return !str.equals("normal") ? -1 : 400;
            case 48625:
                return !str.equals("100") ? -1 : 100;
            case 49586:
                return !str.equals("200") ? -1 : 200;
            case 50547:
                return !str.equals("300") ? -1 : 300;
            case 51508:
                return !str.equals("400") ? -1 : 400;
            case 52469:
                return !str.equals("500") ? -1 : 500;
            case 53430:
                return !str.equals("600") ? -1 : 600;
            case 54391:
                return !str.equals("700") ? -1 : 700;
            case 55352:
                return !str.equals("800") ? -1 : 800;
            case 56313:
                return !str.equals("900") ? -1 : 900;
            case 3029637:
                return !str.equals("bold") ? -1 : 700;
            default:
                return -1;
        }
    }

    public static final void G(ry3 ry3Var, boolean z) {
        Context context = ry3Var.getContext();
        context.getClass();
        z97 z97Var = (z97) context;
        ry3Var.getId();
        t73.n(z97Var).e(new kw4(z97Var.b, ry3Var.getId(), 0, z));
    }

    public static void H(EditorInfo editorInfo, CharSequence charSequence, int i, int i2) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", charSequence != null ? new SpannableStringBuilder(charSequence) : null);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", i);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", i2);
    }

    public static void I(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            lc7.a(view, charSequence);
            return;
        }
        nc7 nc7Var = nc7.H;
        if (nc7Var != null && nc7Var.x == view) {
            nc7.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new nc7(view, charSequence);
            return;
        }
        nc7 nc7Var2 = nc7.I;
        if (nc7Var2 != null && nc7Var2.x == view) {
            nc7Var2.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x016d */
    /* JADX WARN: Code duplicated, block: B:103:0x0170 */
    /* JADX WARN: Code duplicated, block: B:94:0x0161 */
    /* JADX WARN: Code duplicated, block: B:96:0x0164 */
    /* JADX WARN: Code duplicated, block: B:98:0x0168 */
    /* JADX WARN: Code duplicated, block: B:99:0x016a */
    /* JADX WARN: Multi-variable type inference failed */
    public static fs6 J(b12 b12Var, boolean z, boolean z2) {
        fs6 fs6Var;
        int i;
        long jU;
        int i2;
        long j;
        int i3;
        int[] iArr;
        long length = b12Var.getLength();
        long j2 = -1;
        int i4 = (length > (-1L) ? 1 : (length == (-1L) ? 0 : -1));
        long j3 = 4096;
        if (i4 != 0 && length <= 4096) {
            j3 = length;
        }
        int i5 = (int) j3;
        y05 y05Var = new y05(64);
        int i6 = 0;
        int i7 = 0;
        boolean z3 = false;
        while (true) {
            if (i7 < i5) {
                y05Var.K(8);
                boolean z4 = true;
                if (b12Var.h(y05Var.a, i6, 8, true)) {
                    long jC = y05Var.C();
                    int iM = y05Var.m();
                    if (jC == 1) {
                        j2 = j2;
                        b12Var.x(y05Var.a, 8, 8);
                        i2 = 16;
                        y05Var.M(16);
                        jU = y05Var.u();
                    } else {
                        j2 = j2;
                        if (jC == 0) {
                            long length2 = b12Var.getLength();
                            if (length2 != j2) {
                                jC = (length2 - b12Var.i()) + 8;
                            }
                        }
                        jU = jC;
                        i2 = 8;
                    }
                    long j4 = i2;
                    if (jU < j4) {
                        fs6Var = null;
                        if (iM != 1718773093 || i2 != 8) {
                            return new gn(iM, i2, jU);
                        }
                        jU = j4;
                    } else {
                        fs6Var = null;
                    }
                    int i8 = i7 + i2;
                    if (iM == 1836019574) {
                        i5 += (int) jU;
                        if (i4 != 0 && i5 > length) {
                            i5 = (int) length;
                        }
                        i7 = i8;
                        i6 = 0;
                    } else {
                        if (iM == 1953653099 || iM == 1835297121 || iM == 1835626086) {
                            j = length;
                            i3 = 0;
                            i7 = i8;
                        } else if (iM == 1836019558 || iM == 1836475768) {
                            i = 1;
                        } else {
                            if (iM == 1835295092) {
                                z3 = true;
                            }
                            if (iM != 1937007212 || jU <= 1000000) {
                                j = length;
                                if ((((long) i8) + jU) - j4 < i5) {
                                    int i9 = (int) (jU - j4);
                                    i7 = i8 + i9;
                                    if (iM != 1718909296) {
                                        i3 = 0;
                                        if (i9 != 0) {
                                            b12Var.k(i9);
                                        }
                                    } else {
                                        if (i9 < 8) {
                                            return new gn(iM, 8, i9);
                                        }
                                        y05Var.K(i9);
                                        i3 = 0;
                                        b12Var.x(y05Var.a, 0, i9);
                                        int iM2 = y05Var.m();
                                        if (x(iM2, z2)) {
                                            z3 = true;
                                        }
                                        y05Var.O(4);
                                        int iA = y05Var.a() / 4;
                                        if (!z3 && iA > 0) {
                                            iArr = new int[iA];
                                            int i10 = 0;
                                            while (true) {
                                                if (i10 >= iA) {
                                                    z4 = z3;
                                                    break;
                                                }
                                                int iM3 = y05Var.m();
                                                iArr[i10] = iM3;
                                                if (x(iM3, z2)) {
                                                    break;
                                                }
                                                i10++;
                                            }
                                        } else {
                                            z4 = z3;
                                            iArr = fs6Var;
                                        }
                                        if (!z4) {
                                            return new sw(iM2, iArr);
                                        }
                                        z3 = z4;
                                    }
                                }
                            }
                            i = 0;
                        }
                        i6 = i3;
                        length = j;
                    }
                }
                if (!z3) {
                    return uo4.F;
                }
                if ((z ? 1 : 0) != i) {
                    return i != 0 ? f21.z : f21.A;
                }
                return fs6Var;
            }
            fs6Var = null;
            i = i6;
            if (!z3) {
                return uo4.F;
            }
            if ((z ? 1 : 0) != i) {
                if (i != 0) {
                }
            }
            return fs6Var;
        }
    }

    public static void K(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException(bv0.i(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        t73.H(classCastException, yh7.class.getName());
        throw classCastException;
    }

    public static uh0 L(nf2 nf2Var) {
        nf2Var.getClass();
        return new uh0(nf2Var.b(), nf2Var.a.f());
    }

    public static Object a(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() != 0) {
            return creator.createFromParcel(parcel);
        }
        return null;
    }

    public static final Typeface c(Typeface typeface, int i) {
        if (Build.VERSION.SDK_INT < 31 || i == 0 || i == Integer.MAX_VALUE) {
            return typeface;
        }
        if (typeface == null) {
            typeface = Typeface.DEFAULT;
        }
        return vv3.z(typeface, Math.min(Math.max(vv3.a(typeface) + i, 1), 1000), (typeface.getStyle() & 2) != 0);
    }

    public static final Typeface d(Typeface typeface, int i, int i2, String str, AssetManager assetManager) {
        int i3;
        assetManager.getClass();
        jo5 jo5Var = new jo5(i, i2);
        if (str != null) {
            return ko5.e.b(str, jo5Var, assetManager);
        }
        if (typeface == null) {
            typeface = Typeface.DEFAULT;
        }
        int i4 = Build.VERSION.SDK_INT;
        boolean z = jo5Var.a;
        int i5 = jo5Var.b;
        if (i4 >= 28) {
            Typeface typefaceE = vv3.e(typeface, i5, z);
            typefaceE.getClass();
            return typefaceE;
        }
        if (i5 < 700) {
            i3 = z ? 2 : 0;
        } else {
            i3 = z ? 3 : 1;
        }
        Typeface typefaceCreate = Typeface.create(typeface, i3);
        typefaceCreate.getClass();
        return typefaceCreate;
    }

    public static Collection e(AbstractCollection abstractCollection) {
        if (!(abstractCollection instanceof ni3) || (abstractCollection instanceof pi3)) {
            return abstractCollection;
        }
        K(abstractCollection, "kotlin.collections.MutableCollection");
        throw null;
    }

    public static Map f(Object obj) {
        if ((obj instanceof ni3) && !(obj instanceof k14)) {
            K(obj, "kotlin.collections.MutableMap");
            throw null;
        }
        try {
            return (Map) obj;
        } catch (ClassCastException e) {
            t73.H(e, yh7.class.getName());
            throw e;
        }
    }

    public static Set g(Object obj) {
        if ((obj instanceof ni3) && !(obj instanceof yi3)) {
            K(obj, "kotlin.collections.MutableSet");
            throw null;
        }
        try {
            return (Set) obj;
        } catch (ClassCastException e) {
            t73.H(e, yh7.class.getName());
            throw e;
        }
    }

    public static void h(int i, Object obj) {
        if (obj == null || z(i, obj)) {
            return;
        }
        K(obj, "kotlin.jvm.functions.Function" + i);
        throw null;
    }

    public static final boolean j(int i, int i2) {
        return (i2 == 0 || (i & i2) == 0) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0057 */
    /* JADX WARN: Code duplicated, block: B:30:0x0061 */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public static final Object k(sb2 sb2Var, tt0 tt0Var) {
        gc2 gc2Var;
        yx5 yx5Var;
        w0 e;
        p31 p31Var;
        if (tt0Var instanceof gc2) {
            gc2Var = (gc2) tt0Var;
            int i = gc2Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                gc2Var.A = i - Integer.MIN_VALUE;
            } else {
                gc2Var = new gc2(tt0Var);
            }
        } else {
            gc2Var = new gc2(tt0Var);
        }
        Object obj = gc2Var.z;
        int i2 = gc2Var.A;
        if (i2 == 0) {
            tn2.C(obj);
            yx5Var = new yx5();
            p31 p31Var2 = new p31(2, yx5Var);
            try {
                gc2Var.x = yx5Var;
                gc2Var.y = p31Var2;
                gc2Var.A = 1;
                Object objB = sb2Var.b(p31Var2, gc2Var);
                Object obj2 = ov0.x;
                if (objB == obj2) {
                    return obj2;
                }
            } catch (w0 e2) {
                e = e2;
                p31Var = p31Var2;
                if (e.x == p31Var) {
                    throw e;
                }
                qx4.l(gc2Var.getContext());
            }
        } else {
            if (i2 != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            p31Var = gc2Var.y;
            yx5Var = gc2Var.x;
            try {
                tn2.C(obj);
            } catch (w0 e3) {
                e = e3;
                if (e.x == p31Var) {
                    throw e;
                }
                qx4.l(gc2Var.getContext());
            }
        }
        return yx5Var.x;
    }

    public static uh0 l(String str, boolean z) {
        String strF0;
        str.getClass();
        int iP0 = m17.p0(str, '`', 0, 6);
        if (iP0 == -1) {
            iP0 = str.length();
        }
        int iV0 = m17.v0(str, iP0, 4, "/");
        String str2 = "";
        if (iV0 == -1) {
            strF0 = u17.f0(str, "`", "");
        } else {
            String strReplace = str.substring(0, iV0).replace('/', '.');
            strReplace.getClass();
            strF0 = u17.f0(str.substring(iV0 + 1), "`", "");
            str2 = strReplace;
        }
        return new uh0(new nf2(str2), new nf2(strF0), z);
    }

    public static final nh3 m(Annotation annotation) {
        annotation.getClass();
        Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
        clsAnnotationType.getClass();
        return iz5.a.b(clsAnnotationType);
    }

    public static final uh0 n(wi4 wi4Var, int i) {
        wi4Var.getClass();
        return l(wi4Var.G(i), wi4Var.S(i));
    }

    public static Set o() {
        try {
            Object objInvoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (objInvoke == null) {
                return Collections.EMPTY_SET;
            }
            Set set = (Set) objInvoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.EMPTY_SET;
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.EMPTY_SET;
        }
    }

    public static final int p(Context context) {
        context.getClass();
        if (Build.VERSION.SDK_INT >= 31) {
            return h64.b(context.getResources().getConfiguration());
        }
        return 0;
    }

    public static final Class q(nh3 nh3Var) {
        nh3Var.getClass();
        Class clsA = ((fh0) nh3Var).a();
        clsA.getClass();
        return clsA;
    }

    public static final Class r(nh3 nh3Var) {
        nh3Var.getClass();
        Class clsA = ((fh0) nh3Var).a();
        if (!clsA.isPrimitive()) {
            return clsA;
        }
        String name = clsA.getName();
        switch (name.hashCode()) {
            case -1325958191:
                return !name.equals("double") ? clsA : Double.class;
            case 104431:
                return !name.equals("int") ? clsA : Integer.class;
            case 3039496:
                return !name.equals("byte") ? clsA : Byte.class;
            case 3052374:
                return !name.equals("char") ? clsA : Character.class;
            case 3327612:
                return !name.equals("long") ? clsA : Long.class;
            case 3625364:
                return !name.equals("void") ? clsA : Void.class;
            case 64711720:
                return !name.equals("boolean") ? clsA : Boolean.class;
            case 97526364:
                return !name.equals("float") ? clsA : Float.class;
            case 109413500:
                return !name.equals("short") ? clsA : Short.class;
            default:
                return clsA;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class s(nh3 nh3Var) {
        nh3Var.getClass();
        Class clsA = ((fh0) nh3Var).a();
        if (clsA.isPrimitive()) {
            return clsA;
        }
        String name = clsA.getName();
        switch (name.hashCode()) {
            case -2056817302:
                if (name.equals("java.lang.Integer")) {
                    return Integer.TYPE;
                }
                return null;
            case -527879800:
                if (name.equals("java.lang.Float")) {
                    return Float.TYPE;
                }
                return null;
            case -515992664:
                if (name.equals("java.lang.Short")) {
                    return Short.TYPE;
                }
                return null;
            case 155276373:
                if (name.equals("java.lang.Character")) {
                    return Character.TYPE;
                }
                return null;
            case 344809556:
                if (name.equals("java.lang.Boolean")) {
                    return Boolean.TYPE;
                }
                return null;
            case 398507100:
                if (name.equals("java.lang.Byte")) {
                    return Byte.TYPE;
                }
                return null;
            case 398795216:
                if (name.equals("java.lang.Long")) {
                    return Long.TYPE;
                }
                return null;
            case 399092968:
                if (name.equals("java.lang.Void")) {
                    return Void.TYPE;
                }
                return null;
            case 761287205:
                if (name.equals("java.lang.Double")) {
                    return Double.TYPE;
                }
                return null;
            default:
                return null;
        }
    }

    public static final nh3 t(Class cls) {
        cls.getClass();
        return iz5.a.b(cls);
    }

    public static final vi4 u(wi4 wi4Var, int i) {
        wi4Var.getClass();
        return vi4.d(wi4Var.getString(i));
    }

    public static boolean v(ch7 ch7Var, u56 u56Var, vv vvVar) {
        bh7 bh7Var = bh7.i;
        ch7Var.getClass();
        u56Var.getClass();
        ki0 ki0Var = ch7Var.c;
        if ((ki0Var.n(u56Var) && !ki0Var.s0(u56Var)) || ki0Var.B(u56Var)) {
            return true;
        }
        ch7Var.c();
        ArrayDeque arrayDeque = ch7Var.g;
        arrayDeque.getClass();
        as6 as6Var = ch7Var.h;
        as6Var.getClass();
        arrayDeque.push(u56Var);
        while (!arrayDeque.isEmpty()) {
            u56 u56Var2 = (u56) arrayDeque.pop();
            u56Var2.getClass();
            if (as6Var.add(u56Var2)) {
                vv vvVar2 = ki0Var.s0(u56Var2) ? bh7Var : vvVar;
                if (vvVar2.equals(bh7Var)) {
                    vvVar2 = null;
                }
                if (vvVar2 == null) {
                    continue;
                } else {
                    Iterator it = ki0Var.u(ki0Var.x(u56Var2)).iterator();
                    while (it.hasNext()) {
                        u56 u56VarK = vvVar2.K(ch7Var, (zn3) it.next());
                        if ((ki0Var.n(u56VarK) && !ki0Var.s0(u56VarK)) || ki0Var.B(u56VarK)) {
                            ch7Var.a();
                            return true;
                        }
                        arrayDeque.add(u56VarK);
                    }
                }
            }
        }
        ch7Var.a();
        return false;
    }

    public static boolean w(ch7 ch7Var, u56 u56Var, fh7 fh7Var) {
        ki0 ki0Var = ch7Var.c;
        if (ki0Var.m(u56Var)) {
            return true;
        }
        if (ki0Var.s0(u56Var)) {
            return false;
        }
        if (ch7Var.b) {
            ki0Var.L(u56Var);
        }
        return ki0Var.Y(ki0Var.x(u56Var), fh7Var);
    }

    public static boolean x(int i, boolean z) {
        if ((i >>> 8) == 3368816) {
            return true;
        }
        if (i == 1751476579 && z) {
            return true;
        }
        for (int i2 = 0; i2 < 29; i2++) {
            if (b[i2] == i) {
                return true;
            }
        }
        return false;
    }

    public static boolean y(String str) {
        if (str == null) {
            return false;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == -1780335505) {
            return str.equals("topPointerLeave");
        }
        if (iHashCode != -1065042973) {
            return iHashCode == 1343400710 && str.equals("topPointerOut");
        }
        return str.equals("topPointerUp");
    }

    public static boolean z(int i, Object obj) {
        int arity;
        if (obj instanceof Function) {
            if (obj instanceof mk2) {
                arity = ((mk2) obj).getArity();
            } else if (obj instanceof pj2) {
                arity = 0;
            } else if (obj instanceof Function1) {
                arity = 1;
            } else if (obj instanceof Function2) {
                arity = 2;
            } else if (obj instanceof dk2) {
                arity = 3;
            } else if (obj instanceof ek2) {
                arity = 4;
            } else if (obj instanceof fk2) {
                arity = 5;
            } else if (obj instanceof gk2) {
                arity = 6;
            } else if (obj instanceof hk2) {
                arity = 7;
            } else if (obj instanceof ik2) {
                arity = 8;
            } else if (obj instanceof jk2) {
                arity = 9;
            } else if (obj instanceof qj2) {
                arity = 10;
            } else if (obj instanceof rj2) {
                arity = 11;
            } else if (obj instanceof sj2) {
                arity = 12;
            } else if (obj instanceof tj2) {
                arity = 13;
            } else if (obj instanceof uj2) {
                arity = 14;
            } else if (obj instanceof vj2) {
                arity = 15;
            } else if (obj instanceof wj2) {
                arity = 16;
            } else if (obj instanceof xj2) {
                arity = 17;
            } else if (obj instanceof yj2) {
                arity = 18;
            } else if (obj instanceof zj2) {
                arity = 19;
            } else if (obj instanceof ak2) {
                arity = 20;
            } else if (obj instanceof bk2) {
                arity = 21;
            } else {
                arity = obj instanceof ck2 ? 22 : -1;
            }
            if (arity == i) {
                return true;
            }
        }
        return false;
    }

    public abstract Object F();

    public abstract boolean i(Object obj);

    public void b(Object obj) {
    }
}
