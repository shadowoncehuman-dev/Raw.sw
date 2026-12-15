package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;
import android.util.TypedValue;
import android.view.WindowInsets;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class l70 {
    public static final rt0[] a = new rt0[0];
    public static final Object b = new Object();
    public static final kl4 c = new kl4(11);
    public static Boolean d;

    public static n53 A(tz0 tz0Var, int i, WindowInsets windowInsets) {
        if (windowInsets == null) {
            return n53.e;
        }
        n53 n53VarH = h48.g(null, windowInsets).a.h(i);
        n53VarH.getClass();
        return n53VarH;
    }

    public static float B(int i, float f, int i2, int i3) {
        float f2;
        if (f == -3.4028235E38f) {
            return -3.4028235E38f;
        }
        if (i == 0) {
            f2 = i3;
        } else {
            if (i != 1) {
                if (i != 2) {
                    return -3.4028235E38f;
                }
                return f;
            }
            f2 = i2;
        }
        return f * f2;
    }

    public static final sf5 C(af5 af5Var, ki7 ki7Var) {
        af5Var.getClass();
        ki7Var.getClass();
        int i = af5Var.z;
        if ((i & 8) == 8) {
            sf5 sf5Var = af5Var.D;
            sf5Var.getClass();
            return sf5Var;
        }
        if ((i & 16) == 16) {
            return ki7Var.b(af5Var.E);
        }
        a66.m("No returnType in ProtoBuf.Function");
        return null;
    }

    public static final sf5 D(if5 if5Var, ki7 ki7Var) {
        if5Var.getClass();
        ki7Var.getClass();
        int i = if5Var.z;
        if ((i & 8) == 8) {
            sf5 sf5Var = if5Var.D;
            sf5Var.getClass();
            return sf5Var;
        }
        if ((i & 16) == 16) {
            return ki7Var.b(if5Var.E);
        }
        a66.m("No returnType in ProtoBuf.Property");
        return null;
    }

    public static final Object E(Set set, Enum r2, Enum r3, Enum r4, boolean z) {
        Enum r1;
        if (!z) {
            if (r4 != null) {
                set = gl0.f1(ml6.H(set, r4));
            }
            return gl0.S0(set);
        }
        if (set.contains(r2)) {
            r1 = r2;
        } else {
            r1 = set.contains(r3) ? r3 : null;
        }
        if (t73.d(r1, r2) && t73.d(r4, r3)) {
            return null;
        }
        return r4 == null ? r1 : r4;
    }

    public static final bq6 F(zg7 zg7Var, if4 if4Var, List list) {
        zg7Var.getClass();
        if4Var.getClass();
        list.getClass();
        eh7 eh7VarO = if4Var.o();
        eh7VarO.getClass();
        return G(zg7Var, eh7VarO, list, false);
    }

    public static bq6 G(zg7 zg7Var, eh7 eh7Var, List list, boolean z) {
        ja4 ja4VarE;
        if4 if4Var;
        ja4 ja4VarZ;
        ja4 ja4Var;
        ja4 ja4VarH0;
        zg7Var.getClass();
        eh7Var.getClass();
        list.getClass();
        if (zg7Var.isEmpty() && list.isEmpty() && !z && eh7Var.a() != null) {
            li0 li0VarA = eh7Var.a();
            li0VarA.getClass();
            bq6 bq6VarZ = li0VarA.Z();
            bq6VarZ.getClass();
            return bq6VarZ;
        }
        li0 li0VarA2 = eh7Var.a();
        if (li0VarA2 instanceof ai7) {
            ja4VarE = ((ai7) li0VarA2).Z().I();
        } else {
            if (li0VarA2 instanceof if4) {
                int i = af1.a;
                nf4 nf4VarD = ye1.d(li0VarA2);
                nf4VarD.getClass();
                af1.h(nf4VarD);
                boolean zIsEmpty = list.isEmpty();
                bo3 bo3Var = bo3.a;
                if (zIsEmpty) {
                    if4 if4Var2 = (if4) li0VarA2;
                    if4Var = if4Var2 instanceof if4 ? if4Var2 : null;
                    if (if4Var == null || (ja4VarH0 = if4Var.h0(bo3Var)) == null) {
                        ja4VarE = if4Var2.d0();
                        ja4VarE.getClass();
                    } else {
                        ja4Var = ja4VarH0;
                    }
                } else {
                    if4 if4Var3 = (if4) li0VarA2;
                    hi7 hi7VarJ = gh7.b.j(eh7Var, list);
                    if4Var = if4Var3 instanceof if4 ? if4Var3 : null;
                    if (if4Var == null || (ja4VarZ = if4Var.z(hi7VarJ, bo3Var)) == null) {
                        ja4VarE = if4Var3.y(hi7VarJ);
                        ja4VarE.getClass();
                    } else {
                        ja4Var = ja4VarZ;
                    }
                }
                return I(zg7Var, eh7Var, list, z, ja4Var, new yn3(zg7Var, eh7Var, list, z));
            }
            if (li0VarA2 instanceof bg1) {
                ja4VarE = au1.a(vt1.A, true, new String[]{((bg1) li0VarA2).getName().x});
            } else {
                if (!(eh7Var instanceof o73)) {
                    throw new IllegalStateException("Unsupported classifier: " + li0VarA2 + " for constructor: " + eh7Var);
                }
                ja4VarE = a51.e("member scope for intersection type", ((o73) eh7Var).b);
            }
        }
        ja4Var = ja4VarE;
        return I(zg7Var, eh7Var, list, z, ja4Var, new yn3(zg7Var, eh7Var, list, z));
    }

    public static final bq6 H(ja4 ja4Var, zg7 zg7Var, eh7 eh7Var, List list, boolean z) {
        zg7Var.getClass();
        eh7Var.getClass();
        list.getClass();
        ja4Var.getClass();
        cq6 cq6Var = new cq6(eh7Var, list, z, ja4Var, new yn3(ja4Var, zg7Var, eh7Var, list, z));
        return zg7Var.isEmpty() ? cq6Var : new eq6(cq6Var, zg7Var);
    }

    public static final bq6 I(zg7 zg7Var, eh7 eh7Var, List list, boolean z, ja4 ja4Var, Function1 function1) {
        zg7Var.getClass();
        eh7Var.getClass();
        list.getClass();
        ja4Var.getClass();
        cq6 cq6Var = new cq6(eh7Var, list, z, ja4Var, function1);
        return zg7Var.isEmpty() ? cq6Var : new eq6(cq6Var, zg7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public static final List J(ke5 ke5Var, ki7 ki7Var) {
        ke5Var.getClass();
        List list = ke5Var.E;
        boolean zIsEmpty = list.isEmpty();
        ?? arrayList = list;
        if (zIsEmpty) {
            arrayList = 0;
        }
        if (arrayList == 0) {
            List<Integer> list2 = ke5Var.F;
            list2.getClass();
            arrayList = new ArrayList(il0.j0(list2, 10));
            for (Integer num : list2) {
                num.getClass();
                arrayList.add(ki7Var.b(num.intValue()));
            }
        }
        return arrayList;
    }

    public static int K(int i, Object obj) {
        if (obj instanceof byte[]) {
            return ((byte[]) obj)[i] & 255;
        }
        return obj instanceof short[] ? ((short[]) obj)[i] & 65535 : ((int[]) obj)[i];
    }

    public static void L(int i, int i2, Object obj) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i] = (byte) i2;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i] = (short) i2;
        } else {
            ((int[]) obj)[i] = i2;
        }
    }

    public static ArrayList M(Collection collection, kk2 kk2Var) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add((Bundle) kk2Var.apply(it.next()));
        }
        return arrayList;
    }

    public static final sf5 N(ag5 ag5Var, ki7 ki7Var) {
        ag5Var.getClass();
        ki7Var.getClass();
        int i = ag5Var.z;
        if ((i & 4) == 4) {
            sf5 sf5Var = ag5Var.C;
            sf5Var.getClass();
            return sf5Var;
        }
        if ((i & 8) == 8) {
            return ki7Var.b(ag5Var.D);
        }
        a66.m("No type in ProtoBuf.ValueParameter");
        return null;
    }

    public static final sf5 O(uf5 uf5Var, ki7 ki7Var) {
        int i = uf5Var.z;
        if ((i & 4) == 4) {
            sf5 sf5Var = uf5Var.D;
            sf5Var.getClass();
            return sf5Var;
        }
        if ((i & 8) == 8) {
            return ki7Var.b(uf5Var.E);
        }
        a66.m("No underlyingType in ProtoBuf.TypeAlias");
        return null;
    }

    public static void P(Object obj) throws Throwable {
        if (obj instanceof l68) {
            throw ((l68) obj).a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public static final List R(xf5 xf5Var, ki7 ki7Var) {
        xf5Var.getClass();
        List list = xf5Var.E;
        boolean zIsEmpty = list.isEmpty();
        ?? arrayList = list;
        if (zIsEmpty) {
            arrayList = 0;
        }
        if (arrayList == 0) {
            List<Integer> list2 = xf5Var.F;
            list2.getClass();
            arrayList = new ArrayList(il0.j0(list2, 10));
            for (Integer num : list2) {
                num.getClass();
                arrayList.add(ki7Var.b(num.intValue()));
            }
        }
        return arrayList;
    }

    public static String S(String str, Object... objArr) {
        int length;
        int iIndexOf;
        StringBuilder sb = new StringBuilder(str.length() + (objArr.length * 16));
        int i = 0;
        int i2 = 0;
        while (true) {
            length = objArr.length;
            if (i >= length || (iIndexOf = str.indexOf("%s", i2)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i2, iIndexOf);
            sb.append(T(objArr[i]));
            i2 = iIndexOf + 2;
            i++;
        }
        sb.append((CharSequence) str, i2, str.length());
        if (i < length) {
            String str2 = " [";
            while (i < objArr.length) {
                sb.append(str2);
                sb.append(T(objArr[i]));
                i++;
                str2 = ", ";
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static String T(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return obj.toString();
        } catch (Exception e) {
            String name = obj.getClass().getName();
            String hexString = Integer.toHexString(System.identityHashCode(obj));
            String strN = pa3.n(new StringBuilder(name.length() + 1 + String.valueOf(hexString).length()), name, "@", hexString);
            Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(strN), (Throwable) e);
            String name2 = e.getClass().getName();
            StringBuilder sb = new StringBuilder(strN.length() + 8 + name2.length() + 1);
            dr0.s(sb, "<", strN, " threw ", name2);
            sb.append(">");
            return sb.toString();
        }
    }

    public static final rj6 a(String str, a51 a51Var, pj6[] pj6VarArr, Function1 function1) {
        if (m17.s0(str)) {
            p70.s("Blank serial names are prohibited");
            return null;
        }
        if (a51Var.equals(w17.r)) {
            p70.s("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
            return null;
        }
        ci0 ci0Var = new ci0(str);
        function1.invoke(ci0Var);
        return new rj6(str, a51Var, ci0Var.b.size(), zk.x0(pj6VarArr), ci0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public static final List b(ke5 ke5Var, ki7 ki7Var) {
        ke5Var.getClass();
        List list = ke5Var.J;
        boolean zIsEmpty = list.isEmpty();
        ?? arrayList = list;
        if (zIsEmpty) {
            arrayList = 0;
        }
        if (arrayList == 0) {
            List<Integer> list2 = ke5Var.K;
            list2.getClass();
            arrayList = new ArrayList(il0.j0(list2, 10));
            for (Integer num : list2) {
                num.getClass();
                arrayList.add(ki7Var.b(num.intValue()));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public static final List c(af5 af5Var, ki7 ki7Var) {
        af5Var.getClass();
        List list = af5Var.I;
        boolean zIsEmpty = list.isEmpty();
        ?? arrayList = list;
        if (zIsEmpty) {
            arrayList = 0;
        }
        if (arrayList == 0) {
            List<Integer> list2 = af5Var.J;
            list2.getClass();
            arrayList = new ArrayList(il0.j0(list2, 10));
            for (Integer num : list2) {
                num.getClass();
                arrayList.add(ki7Var.b(num.intValue()));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public static final List d(if5 if5Var, ki7 ki7Var) {
        if5Var.getClass();
        List list = if5Var.I;
        boolean zIsEmpty = list.isEmpty();
        ?? arrayList = list;
        if (zIsEmpty) {
            arrayList = 0;
        }
        if (arrayList == 0) {
            List<Integer> list2 = if5Var.J;
            list2.getClass();
            arrayList = new ArrayList(il0.j0(list2, 10));
            for (Integer num : list2) {
                num.getClass();
                arrayList.add(ki7Var.b(num.intValue()));
            }
        }
        return arrayList;
    }

    public static et7 f(fg5 fg5Var) {
        fg5Var.getClass();
        if (fg5Var.y.size() == 0) {
            return et7.b;
        }
        List list = fg5Var.y;
        list.getClass();
        return new et7(list);
    }

    public static pw4 h(nw4 nw4Var, nw4 nw4Var2, ow4 ow4Var, ow4 ow4Var2) {
        return new pw4(nw4Var, nw4Var2, ow4Var, ow4Var2);
    }

    public static Object i(int i) {
        if (i < 2 || i > 1073741824 || Integer.highestOneBit(i) != i) {
            p70.s(pa3.g(i, "must be power of 2 between 2^1 and 2^30: "));
            return null;
        }
        if (i <= 256) {
            return new byte[i];
        }
        return i <= 65536 ? new short[i] : new int[i];
    }

    public static final sf5 j(uf5 uf5Var, ki7 ki7Var) {
        int i = uf5Var.z;
        if ((i & 16) == 16) {
            sf5 sf5Var = uf5Var.F;
            sf5Var.getClass();
            return sf5Var;
        }
        if ((i & 32) == 32) {
            return ki7Var.b(uf5Var.G);
        }
        a66.m("No expandedType in ProtoBuf.TypeAlias");
        return null;
    }

    public static final ln7 k(bq6 bq6Var, bq6 bq6Var2) {
        bq6Var.getClass();
        bq6Var2.getClass();
        return bq6Var.equals(bq6Var2) ? bq6Var : new cb2(bq6Var, bq6Var2);
    }

    public static g06 l(kk2 kk2Var, ArrayList arrayList) {
        b33 b33VarJ = e33.j();
        for (int i = 0; i < arrayList.size(); i++) {
            Bundle bundle = (Bundle) arrayList.get(i);
            bundle.getClass();
            b33VarJ.c(kk2Var.apply(bundle));
        }
        return b33VarJ.g();
    }

    public static Integer m(Resources resources, int i) {
        Object z46Var;
        try {
            z46Var = Integer.valueOf(resources.getColor(i, null));
        } catch (Throwable th) {
            z46Var = new z46(th);
        }
        return (Integer) (z46Var instanceof z46 ? null : z46Var);
    }

    public static /* synthetic */ Collection n(ja4 ja4Var, pe1 pe1Var, int i) {
        if ((i & 1) != 0) {
            pe1Var = pe1.m;
        }
        ja4.a.getClass();
        return ja4Var.c(pe1Var, di3.G);
    }

    public static Drawable o(Context context, int i) {
        return d46.c().d(context, i);
    }

    public static Integer q(Resources.Theme theme, int i) {
        Object z46Var;
        try {
            TypedValue typedValue = new TypedValue();
            z46Var = theme.resolveAttribute(i, typedValue, true) ? Integer.valueOf(typedValue.data) : null;
        } catch (Throwable th) {
            z46Var = new z46(th);
        }
        return (Integer) (z46Var instanceof z46 ? null : z46Var);
    }

    public static int s(int i, int i2, int i3) {
        return (i & (~i3)) | (i2 & i3);
    }

    public static final sf5 t(sf5 sf5Var, ki7 ki7Var) {
        sf5Var.getClass();
        int i = sf5Var.z;
        if ((i & 256) == 256) {
            return sf5Var.J;
        }
        if ((i & 512) == 512) {
            return ki7Var.b(sf5Var.K);
        }
        return null;
    }

    public static int u(InputStream inputStream, byte[] bArr, int i) throws IOException {
        inputStream.getClass();
        int i2 = 0;
        if (i < 0) {
            jf4.k("len is negative");
            return 0;
        }
        while (i2 < i) {
            int i3 = inputStream.read(bArr, i2, i - i2);
            if (i3 == -1) {
                break;
            }
            i2 += i3;
        }
        return i2;
    }

    public static final sf5 w(af5 af5Var, ki7 ki7Var) {
        af5Var.getClass();
        ki7Var.getClass();
        int i = af5Var.z;
        if ((i & 32) == 32) {
            return af5Var.G;
        }
        if ((i & 64) == 64) {
            return ki7Var.b(af5Var.H);
        }
        return null;
    }

    public static final sf5 x(if5 if5Var, ki7 ki7Var) {
        if5Var.getClass();
        int i = if5Var.z;
        if ((i & 32) == 32) {
            return if5Var.G;
        }
        if ((i & 64) == 64) {
            return ki7Var.b(if5Var.H);
        }
        return null;
    }

    public static int y(Object obj, Object obj2, int i, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int iB = tn2.B(obj);
        int i2 = iB & i;
        int iK = K(i2, obj3);
        if (iK != 0) {
            int i3 = ~i;
            int i4 = iB & i3;
            int i5 = -1;
            while (true) {
                int i6 = iK - 1;
                int i7 = iArr[i6];
                if ((i7 & i3) == i4 && vl8.g(obj, objArr[i6]) && (objArr2 == null || vl8.g(obj2, objArr2[i6]))) {
                    int i8 = i7 & i;
                    if (i5 == -1) {
                        L(i2, i8, obj3);
                        return i6;
                    }
                    iArr[i5] = s(iArr[i5], i8, i);
                    return i6;
                }
                int i9 = i7 & i;
                if (i9 == 0) {
                    break;
                }
                i5 = i6;
                iK = i9;
            }
        }
        return -1;
    }

    public static void z(ky0 ky0Var) {
        ky0Var.k = -3.4028235E38f;
        ky0Var.j = Integer.MIN_VALUE;
        CharSequence charSequence = ky0Var.a;
        if (charSequence instanceof Spanned) {
            if (!(charSequence instanceof Spannable)) {
                ky0Var.a = SpannableString.valueOf(charSequence);
                ky0Var.b = null;
            }
            CharSequence charSequence2 = ky0Var.a;
            charSequence2.getClass();
            Spannable spannable = (Spannable) charSequence2;
            for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
                if ((obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan)) {
                    spannable.removeSpan(obj);
                }
            }
        }
    }

    public void Q(mm2 mm2Var, ReadableMap readableMap) {
        mm2Var.getClass();
        readableMap.getClass();
        if (readableMap.hasKey("shouldCancelWhenOutside")) {
            mm2Var.E = readableMap.getBoolean("shouldCancelWhenOutside");
        }
        if (readableMap.hasKey("enabled")) {
            mm2Var.D(readableMap.getBoolean("enabled"));
        }
        if (readableMap.hasKey("hitSlop")) {
            if (readableMap.isNull("hitSlop")) {
                mm2Var.w = null;
            } else if (readableMap.getType("hitSlop") == ReadableType.Number) {
                float fE = ak4.E((float) readableMap.getDouble("hitSlop"));
                mm2Var.E(fE, fE, fE, fE, Float.NaN, Float.NaN);
            } else {
                ReadableArray array = readableMap.getArray("hitSlop");
                array.getClass();
                mm2Var.E(q40.t(array, 0), q40.t(array, 1), q40.t(array, 2), q40.t(array, 3), q40.t(array, 4), q40.t(array, 5));
            }
        }
        if (readableMap.hasKey("needsPointerData")) {
            mm2Var.s = readableMap.getBoolean("needsPointerData");
        }
        if (readableMap.hasKey("dispatchesAnimatedEvents")) {
            mm2Var.t = readableMap.getBoolean("dispatchesAnimatedEvents");
        }
        if (readableMap.hasKey("dispatchesReanimatedEvents")) {
            mm2Var.u = readableMap.getBoolean("dispatchesReanimatedEvents");
        }
        if (readableMap.hasKey("manualActivation")) {
            mm2Var.A = readableMap.getBoolean("manualActivation");
        }
        if (readableMap.hasKey("mouseButton")) {
            mm2Var.J = readableMap.getInt("mouseButton");
        }
        if (readableMap.hasKey("testID")) {
            mm2Var.e = readableMap.getString("testID");
        }
        if (readableMap.hasKey("cancelsJSResponder")) {
            mm2Var.v = readableMap.getBoolean("cancelsJSResponder");
        }
    }

    public abstract mm2 e(ReactApplicationContext reactApplicationContext);

    public abstract nm2 g(mm2 mm2Var);

    public abstract String p();

    public abstract Class r();

    public abstract Object v(ol7 ol7Var, tt0 tt0Var);
}
