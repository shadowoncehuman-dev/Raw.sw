package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.net.URI;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class hv2 {
    public final s26 a;
    public final yv4 b;
    public final zt0 c;

    public hv2(s26 s26Var, yv4 yv4Var, zt0 zt0Var) {
        this.a = s26Var;
        this.b = yv4Var;
        this.c = zt0Var;
    }

    /* JADX WARN: Code duplicated, block: B:386:0x08f4 */
    /* JADX WARN: Code duplicated, block: B:387:0x08f6 */
    /* JADX WARN: Code duplicated, block: B:589:0x090d */
    /* JADX WARN: Code duplicated, block: B:596:0x08f8 */
    public static hv2 b(sa6 sa6Var, Class cls, Method method) {
        Type genericReturnType;
        boolean z;
        boolean z2;
        boolean z3;
        un2 un2Var;
        int i;
        un2[] un2VarArr;
        int i2;
        int i3;
        un2 g05Var;
        un2 l05Var;
        g05 g05Var2;
        r26 r26Var = new r26(sa6Var, cls, method);
        Annotation[] annotationArr = r26Var.d;
        int length = annotationArr.length;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            String str = "HEAD";
            boolean z4 = true;
            un2 un2Var2 = null;
            if (i5 >= length) {
                if (r26Var.o == null) {
                    throw vl8.E(method, null, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
                }
                if (!r26Var.p) {
                    if (r26Var.r) {
                        throw vl8.E(method, null, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    }
                    if (r26Var.q) {
                        throw vl8.E(method, null, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    }
                }
                Annotation[][] annotationArr2 = r26Var.e;
                int length2 = annotationArr2.length;
                r26Var.w = new un2[length2];
                int i6 = length2 - 1;
                int i7 = 0;
                while (i7 < length2) {
                    un2[] un2VarArr2 = r26Var.w;
                    Type type = r26Var.f[i7];
                    Annotation[] annotationArr3 = annotationArr2[i7];
                    int i8 = i7 == i6 ? 1 : i4;
                    if (annotationArr3 != null) {
                        int length3 = annotationArr3.length;
                        un2Var = un2Var2;
                        int i9 = i4;
                        while (i9 < length3) {
                            Annotation annotation = annotationArr3[i9];
                            Annotation[][] annotationArr4 = annotationArr2;
                            un2 p05Var = o05.f;
                            int i10 = length2;
                            int i11 = i6;
                            if (annotation instanceof eq7) {
                                r26Var.c(i7, type);
                                if (r26Var.n) {
                                    throw vl8.G(method, i7, "Multiple @Url method annotations found.", new Object[0]);
                                }
                                if (r26Var.j) {
                                    throw vl8.G(method, i7, "@Path parameters may not be used with @Url.", new Object[0]);
                                }
                                if (r26Var.k) {
                                    throw vl8.G(method, i7, "A @Url parameter must not come after a @Query.", new Object[0]);
                                }
                                if (r26Var.l) {
                                    throw vl8.G(method, i7, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                                }
                                if (r26Var.m) {
                                    throw vl8.G(method, i7, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                                }
                                if (r26Var.s != null) {
                                    throw vl8.G(method, i7, "@Url cannot be used with @%s URL", new Object[]{r26Var.o});
                                }
                                r26Var.n = true;
                                if (type != jv2.class && type != String.class && type != URI.class && (!(type instanceof Class) || !"android.net.Uri".equals(((Class) type).getName()))) {
                                    throw vl8.G(method, i7, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
                                }
                                g05Var = new k05(method, i7, 1);
                                i = i9;
                            } else {
                                i = i9;
                                boolean z5 = annotation instanceof p15;
                                sa6 sa6Var2 = r26Var.a;
                                if (z5) {
                                    r26Var.c(i7, type);
                                    if (r26Var.k) {
                                        throw vl8.G(method, i7, "A @Path parameter must not come after a @Query.", new Object[0]);
                                    }
                                    if (r26Var.l) {
                                        throw vl8.G(method, i7, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                                    }
                                    if (r26Var.m) {
                                        throw vl8.G(method, i7, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                                    }
                                    if (r26Var.n) {
                                        throw vl8.G(method, i7, "@Path parameters may not be used with @Url.", new Object[0]);
                                    }
                                    if (r26Var.s == null) {
                                        throw vl8.G(method, i7, "@Path can only be used with relative url on @%s", new Object[]{r26Var.o});
                                    }
                                    r26Var.j = true;
                                    p15 p15Var = (p15) annotation;
                                    String strValue = p15Var.value();
                                    if (!r26.z.matcher(strValue).matches()) {
                                        throw vl8.G(method, i7, "@Path parameter name must match %s. Found: %s", new Object[]{r26.y.pattern(), strValue});
                                    }
                                    if (!r26Var.v.contains(strValue)) {
                                        throw vl8.G(method, i7, "URL \"%s\" does not contain \"{%s}\".", new Object[]{r26Var.s, strValue});
                                    }
                                    sa6Var2.M0(type, annotationArr3);
                                    g05Var = new m05(r26Var.c, i7, strValue, p15Var.encoded());
                                } else {
                                    un2VarArr = un2VarArr2;
                                    i2 = i8;
                                    if (annotation instanceof oh5) {
                                        r26Var.c(i7, type);
                                        oh5 oh5Var = (oh5) annotation;
                                        String strValue2 = oh5Var.value();
                                        boolean zEncoded = oh5Var.encoded();
                                        Class clsU = vl8.u(type);
                                        i3 = length3;
                                        r26Var.k = true;
                                        if (!Iterable.class.isAssignableFrom(clsU)) {
                                            if (clsU.isArray()) {
                                                sa6Var2.M0(r26.a(clsU.getComponentType()), annotationArr3);
                                                g05Var2 = new g05(new i05(strValue2, zEncoded, 2), 1);
                                            } else {
                                                sa6Var2.M0(type, annotationArr3);
                                                g05Var = new i05(strValue2, zEncoded, 2);
                                            }
                                            str = str;
                                        } else {
                                            if (!(type instanceof ParameterizedType)) {
                                                throw vl8.G(method, i7, clsU.getSimpleName() + " must include generic type (e.g., " + clsU.getSimpleName() + "<String>)", new Object[0]);
                                            }
                                            sa6Var2.M0(vl8.s(0, (ParameterizedType) type), annotationArr3);
                                            g05Var2 = new g05(new i05(strValue2, zEncoded, 2), 0);
                                        }
                                        g05Var = g05Var2;
                                        str = str;
                                    } else {
                                        i3 = length3;
                                        if (annotation instanceof qh5) {
                                            r26Var.c(i7, type);
                                            boolean zEncoded2 = ((qh5) annotation).encoded();
                                            Class clsU2 = vl8.u(type);
                                            r26Var.l = true;
                                            if (!Iterable.class.isAssignableFrom(clsU2)) {
                                                if (clsU2.isArray()) {
                                                    sa6Var2.M0(r26.a(clsU2.getComponentType()), annotationArr3);
                                                    g05Var2 = new g05(new n05(zEncoded2), 1);
                                                } else {
                                                    sa6Var2.M0(type, annotationArr3);
                                                    g05Var = new n05(zEncoded2);
                                                }
                                                str = str;
                                            } else {
                                                if (!(type instanceof ParameterizedType)) {
                                                    throw vl8.G(method, i7, clsU2.getSimpleName() + " must include generic type (e.g., " + clsU2.getSimpleName() + "<String>)", new Object[0]);
                                                }
                                                sa6Var2.M0(vl8.s(0, (ParameterizedType) type), annotationArr3);
                                                g05Var2 = new g05(new n05(zEncoded2), 0);
                                            }
                                            g05Var = g05Var2;
                                            str = str;
                                        } else {
                                            str = str;
                                            if (annotation instanceof ph5) {
                                                r26Var.c(i7, type);
                                                Class clsU3 = vl8.u(type);
                                                r26Var.m = true;
                                                if (!Map.class.isAssignableFrom(clsU3)) {
                                                    throw vl8.G(method, i7, "@QueryMap parameter type must be Map.", new Object[0]);
                                                }
                                                Type typeW = vl8.w(type, clsU3);
                                                if (!(typeW instanceof ParameterizedType)) {
                                                    throw vl8.G(method, i7, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                }
                                                ParameterizedType parameterizedType = (ParameterizedType) typeW;
                                                Type typeS = vl8.s(0, parameterizedType);
                                                if (String.class != typeS) {
                                                    throw vl8.G(method, i7, "@QueryMap keys must be of type String: " + typeS, new Object[0]);
                                                }
                                                sa6Var2.M0(vl8.s(1, parameterizedType), annotationArr3);
                                                p05Var = new j05(i7, 2, method, ((ph5) annotation).encoded());
                                            } else if (annotation instanceof br2) {
                                                r26Var.c(i7, type);
                                                br2 br2Var = (br2) annotation;
                                                String strValue3 = br2Var.value();
                                                Class clsU4 = vl8.u(type);
                                                if (Iterable.class.isAssignableFrom(clsU4)) {
                                                    if (!(type instanceof ParameterizedType)) {
                                                        throw vl8.G(method, i7, clsU4.getSimpleName() + " must include generic type (e.g., " + clsU4.getSimpleName() + "<String>)", new Object[0]);
                                                    }
                                                    sa6Var2.M0(vl8.s(0, (ParameterizedType) type), annotationArr3);
                                                    g05Var = new g05(new i05(strValue3, br2Var.allowUnsafeNonAsciiValues(), 1), 0);
                                                } else if (clsU4.isArray()) {
                                                    sa6Var2.M0(r26.a(clsU4.getComponentType()), annotationArr3);
                                                    g05Var = new g05(new i05(strValue3, br2Var.allowUnsafeNonAsciiValues(), 1), 1);
                                                } else {
                                                    sa6Var2.M0(type, annotationArr3);
                                                    p05Var = new i05(strValue3, br2Var.allowUnsafeNonAsciiValues(), 1);
                                                }
                                            } else if (annotation instanceof er2) {
                                                if (type == fr2.class) {
                                                    g05Var = new k05(method, i7, 0);
                                                } else {
                                                    r26Var.c(i7, type);
                                                    Class clsU5 = vl8.u(type);
                                                    if (!Map.class.isAssignableFrom(clsU5)) {
                                                        throw vl8.G(method, i7, "@HeaderMap parameter type must be Map or Headers.", new Object[0]);
                                                    }
                                                    Type typeW2 = vl8.w(type, clsU5);
                                                    if (!(typeW2 instanceof ParameterizedType)) {
                                                        throw vl8.G(method, i7, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                    }
                                                    ParameterizedType parameterizedType2 = (ParameterizedType) typeW2;
                                                    Type typeS2 = vl8.s(0, parameterizedType2);
                                                    if (String.class != typeS2) {
                                                        throw vl8.G(method, i7, "@HeaderMap keys must be of type String: " + typeS2, new Object[0]);
                                                    }
                                                    sa6Var2.M0(vl8.s(1, parameterizedType2), annotationArr3);
                                                    g05Var = new j05(i7, 1, method, ((er2) annotation).allowUnsafeNonAsciiValues());
                                                }
                                            } else if (annotation instanceof h32) {
                                                r26Var.c(i7, type);
                                                if (!r26Var.q) {
                                                    throw vl8.G(method, i7, "@Field parameters can only be used with form encoding.", new Object[0]);
                                                }
                                                h32 h32Var = (h32) annotation;
                                                String strValue4 = h32Var.value();
                                                boolean zEncoded3 = h32Var.encoded();
                                                r26Var.g = true;
                                                Class clsU6 = vl8.u(type);
                                                if (Iterable.class.isAssignableFrom(clsU6)) {
                                                    if (!(type instanceof ParameterizedType)) {
                                                        throw vl8.G(method, i7, clsU6.getSimpleName() + " must include generic type (e.g., " + clsU6.getSimpleName() + "<String>)", new Object[0]);
                                                    }
                                                    sa6Var2.M0(vl8.s(0, (ParameterizedType) type), annotationArr3);
                                                    g05Var = new g05(new i05(strValue4, zEncoded3, 0), 0);
                                                } else if (clsU6.isArray()) {
                                                    sa6Var2.M0(r26.a(clsU6.getComponentType()), annotationArr3);
                                                    g05Var = new g05(new i05(strValue4, zEncoded3, 0), 1);
                                                } else {
                                                    sa6Var2.M0(type, annotationArr3);
                                                    l05Var = new i05(strValue4, zEncoded3, 0);
                                                    g05Var = l05Var;
                                                }
                                            } else if (annotation instanceof l32) {
                                                r26Var.c(i7, type);
                                                if (!r26Var.q) {
                                                    throw vl8.G(method, i7, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                                                }
                                                Class clsU7 = vl8.u(type);
                                                if (!Map.class.isAssignableFrom(clsU7)) {
                                                    throw vl8.G(method, i7, "@FieldMap parameter type must be Map.", new Object[0]);
                                                }
                                                Type typeW3 = vl8.w(type, clsU7);
                                                if (!(typeW3 instanceof ParameterizedType)) {
                                                    throw vl8.G(method, i7, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                }
                                                ParameterizedType parameterizedType3 = (ParameterizedType) typeW3;
                                                Type typeS3 = vl8.s(0, parameterizedType3);
                                                if (String.class != typeS3) {
                                                    throw vl8.G(method, i7, "@FieldMap keys must be of type String: " + typeS3, new Object[0]);
                                                }
                                                sa6Var2.M0(vl8.s(1, parameterizedType3), annotationArr3);
                                                r26Var.g = true;
                                                g05Var = new j05(i7, 0, method, ((l32) annotation).encoded());
                                            } else if (annotation instanceof e15) {
                                                r26Var.c(i7, type);
                                                if (!r26Var.r) {
                                                    throw vl8.G(method, i7, "@Part parameters can only be used with multipart encoding.", new Object[0]);
                                                }
                                                e15 e15Var = (e15) annotation;
                                                r26Var.h = true;
                                                String strValue5 = e15Var.value();
                                                Class clsU8 = vl8.u(type);
                                                if (!strValue5.isEmpty()) {
                                                    fr2 fr2VarJ = un2.J(new String[]{"Content-Disposition", dr0.j("form-data; name=\"", strValue5, "\""), "Content-Transfer-Encoding", e15Var.encoding()});
                                                    if (Iterable.class.isAssignableFrom(clsU8)) {
                                                        if (!(type instanceof ParameterizedType)) {
                                                            throw vl8.G(method, i7, clsU8.getSimpleName() + " must include generic type (e.g., " + clsU8.getSimpleName() + "<String>)", new Object[0]);
                                                        }
                                                        Type typeS4 = vl8.s(0, (ParameterizedType) type);
                                                        if (yh4.class.isAssignableFrom(vl8.u(typeS4))) {
                                                            throw vl8.G(method, i7, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                        }
                                                        g05Var = new g05(new l05(method, i7, fr2VarJ, sa6Var2.C0(typeS4, annotationArr3, annotationArr)), 0);
                                                    } else if (clsU8.isArray()) {
                                                        Class clsA = r26.a(clsU8.getComponentType());
                                                        if (yh4.class.isAssignableFrom(clsA)) {
                                                            throw vl8.G(method, i7, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                        }
                                                        g05Var = new g05(new l05(method, i7, fr2VarJ, sa6Var2.C0(clsA, annotationArr3, annotationArr)), 1);
                                                    } else {
                                                        if (yh4.class.isAssignableFrom(clsU8)) {
                                                            throw vl8.G(method, i7, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                        }
                                                        l05Var = new l05(method, i7, fr2VarJ, sa6Var2.C0(type, annotationArr3, annotationArr));
                                                        g05Var = l05Var;
                                                    }
                                                } else if (Iterable.class.isAssignableFrom(clsU8)) {
                                                    if (!(type instanceof ParameterizedType)) {
                                                        throw vl8.G(method, i7, clsU8.getSimpleName() + " must include generic type (e.g., " + clsU8.getSimpleName() + "<String>)", new Object[0]);
                                                    }
                                                    if (!yh4.class.isAssignableFrom(vl8.u(vl8.s(0, (ParameterizedType) type)))) {
                                                        throw vl8.G(method, i7, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                    }
                                                    g05Var = new g05(p05Var, 0);
                                                } else if (clsU8.isArray()) {
                                                    if (!yh4.class.isAssignableFrom(clsU8.getComponentType())) {
                                                        throw vl8.G(method, i7, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                    }
                                                    g05Var = new g05(p05Var, 1);
                                                } else if (!yh4.class.isAssignableFrom(clsU8)) {
                                                    throw vl8.G(method, i7, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                }
                                            } else if (annotation instanceof f15) {
                                                r26Var.c(i7, type);
                                                if (!r26Var.r) {
                                                    throw vl8.G(method, i7, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                                                }
                                                r26Var.h = true;
                                                Class clsU9 = vl8.u(type);
                                                if (!Map.class.isAssignableFrom(clsU9)) {
                                                    throw vl8.G(method, i7, "@PartMap parameter type must be Map.", new Object[0]);
                                                }
                                                Type typeW4 = vl8.w(type, clsU9);
                                                if (!(typeW4 instanceof ParameterizedType)) {
                                                    throw vl8.G(method, i7, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                }
                                                ParameterizedType parameterizedType4 = (ParameterizedType) typeW4;
                                                Type typeS5 = vl8.s(0, parameterizedType4);
                                                if (String.class != typeS5) {
                                                    throw vl8.G(method, i7, "@PartMap keys must be of type String: " + typeS5, new Object[0]);
                                                }
                                                Type typeS6 = vl8.s(1, parameterizedType4);
                                                if (yh4.class.isAssignableFrom(vl8.u(typeS6))) {
                                                    throw vl8.G(method, i7, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                                                }
                                                p05Var = new l05(method, i7, sa6Var2.C0(typeS6, annotationArr3, annotationArr), ((f15) annotation).encoding());
                                            } else if (annotation instanceof e30) {
                                                r26Var.c(i7, type);
                                                if (r26Var.q || r26Var.r) {
                                                    throw vl8.G(method, i7, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                                                }
                                                if (r26Var.i) {
                                                    throw vl8.G(method, i7, "Multiple @Body method annotations found.", new Object[0]);
                                                }
                                                try {
                                                    zt0 zt0VarC0 = sa6Var2.C0(type, annotationArr3, annotationArr);
                                                    r26Var.i = true;
                                                    p05Var = new h05(method, i7, zt0VarC0);
                                                } catch (RuntimeException e) {
                                                    throw vl8.H(method, e, i7, "Unable to create @Body converter for %s", new Object[]{type});
                                                }
                                            } else if (annotation instanceof d77) {
                                                r26Var.c(i7, type);
                                                Class clsU10 = vl8.u(type);
                                                for (int i12 = i7 - 1; i12 >= 0; i12--) {
                                                    un2 un2Var3 = r26Var.w[i12];
                                                    if ((un2Var3 instanceof p05) && ((p05) un2Var3).f.equals(clsU10)) {
                                                        throw vl8.G(method, i7, "@Tag type " + clsU10.getName() + " is duplicate of " + i45.b.c(method, i12) + " and would always overwrite its value.", new Object[0]);
                                                    }
                                                }
                                                p05Var = new p05(clsU10);
                                            } else {
                                                g05Var = null;
                                            }
                                            g05Var = p05Var;
                                        }
                                    }
                                }
                                if (g05Var != null) {
                                    if (un2Var == null) {
                                        throw vl8.G(method, i7, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                                    }
                                    un2Var = g05Var;
                                }
                                i9 = i + 1;
                                annotationArr2 = annotationArr4;
                                length2 = i10;
                                i6 = i11;
                                length3 = i3;
                                un2VarArr2 = un2VarArr;
                                i8 = i2;
                                str = str;
                            }
                            un2VarArr = un2VarArr2;
                            i2 = i8;
                            i3 = length3;
                            if (g05Var != null) {
                                if (un2Var == null) {
                                    throw vl8.G(method, i7, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                                }
                                un2Var = g05Var;
                            }
                            i9 = i + 1;
                            annotationArr2 = annotationArr4;
                            length2 = i10;
                            i6 = i11;
                            length3 = i3;
                            un2VarArr2 = un2VarArr;
                            i8 = i2;
                            str = str;
                        }
                    } else {
                        un2Var = null;
                    }
                    Annotation[][] annotationArr5 = annotationArr2;
                    int i13 = length2;
                    String str2 = str;
                    int i14 = i6;
                    un2[] un2VarArr3 = un2VarArr2;
                    int i15 = i8;
                    if (un2Var == null) {
                        if (i15 != 0) {
                            try {
                                if (vl8.u(type) == rt0.class) {
                                    r26Var.x = true;
                                    un2Var = null;
                                }
                            } catch (NoClassDefFoundError unused) {
                            }
                        }
                        throw vl8.G(method, i7, "No Retrofit annotation found.", new Object[0]);
                    }
                    un2VarArr3[i7] = un2Var;
                    i7++;
                    annotationArr2 = annotationArr5;
                    length2 = i13;
                    i6 = i14;
                    str = str2;
                    i4 = 0;
                    un2Var2 = null;
                }
                String str3 = str;
                if (r26Var.s == null && !r26Var.n) {
                    throw vl8.E(method, null, "Missing either @%s URL or @Url parameter.", new Object[]{r26Var.o});
                }
                boolean z6 = r26Var.q;
                if (!z6 && !r26Var.r && !r26Var.p && r26Var.i) {
                    throw vl8.E(method, null, "Non-body HTTP method cannot contain @Body.", new Object[0]);
                }
                if (z6 && !r26Var.g) {
                    throw vl8.E(method, null, "Form-encoded method must contain at least one @Field.", new Object[0]);
                }
                if (r26Var.r && !r26Var.h) {
                    throw vl8.E(method, null, "Multipart method must contain at least one @Part.", new Object[0]);
                }
                s26 s26Var = new s26(r26Var);
                Type genericReturnType2 = method.getGenericReturnType();
                if (vl8.y(genericReturnType2)) {
                    throw vl8.E(method, null, "Method return type must not include a type variable or wildcard: %s", new Object[]{genericReturnType2});
                }
                if (genericReturnType2 == Void.TYPE) {
                    throw vl8.E(method, null, "Service methods cannot return void.", new Object[0]);
                }
                Annotation[] annotations = method.getAnnotations();
                boolean z7 = s26Var.l;
                if (z7) {
                    Type[] genericParameterTypes = method.getGenericParameterTypes();
                    Type typeS7 = ((ParameterizedType) genericParameterTypes[genericParameterTypes.length - 1]).getActualTypeArguments()[0];
                    if (typeS7 instanceof WildcardType) {
                        typeS7 = ((WildcardType) typeS7).getLowerBounds()[0];
                    }
                    if (vl8.u(typeS7) == l46.class && (typeS7 instanceof ParameterizedType)) {
                        typeS7 = vl8.s(0, (ParameterizedType) typeS7);
                        z2 = true;
                        z3 = false;
                    } else {
                        if (vl8.u(typeS7) == xa0.class) {
                            throw vl8.E(method, null, "Suspend functions should not return Call, as they already execute asynchronously.\nChange its return type to %s", new Object[]{vl8.s(0, (ParameterizedType) typeS7)});
                        }
                        z3 = vl8.c && typeS7 == Unit.class;
                        z2 = false;
                    }
                    genericReturnType = new zq7(null, xa0.class, new Type[]{typeS7});
                    if (!vl8.z(annotations, fr6.class)) {
                        Annotation[] annotationArr6 = new Annotation[annotations.length + 1];
                        annotationArr6[0] = gr6.b;
                        System.arraycopy(annotations, 0, annotationArr6, 1, annotations.length);
                        annotations = annotationArr6;
                    }
                    z = z3;
                } else {
                    genericReturnType = method.getGenericReturnType();
                    z = false;
                    z2 = false;
                }
                try {
                    ab0 ab0VarC = sa6Var.C(genericReturnType, annotations);
                    Type typeL = ab0VarC.l();
                    if (typeL == m46.class) {
                        throw vl8.E(method, null, "'" + vl8.u(typeL).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
                    }
                    if (typeL == l46.class) {
                        throw vl8.E(method, null, "Response must include generic type (e.g., Response<String>)", new Object[0]);
                    }
                    if (s26Var.d.equals(str3) && !Void.class.equals(typeL) && (!vl8.c || typeL != Unit.class)) {
                        throw vl8.E(method, null, "HEAD method must use Void or Unit as response type.", new Object[0]);
                    }
                    try {
                        zt0 zt0VarD0 = sa6Var.D0(typeL, method.getAnnotations());
                        yv4 yv4Var = (yv4) sa6Var.z;
                        if (z7) {
                            return z2 ? new fv2(s26Var, yv4Var, zt0VarD0, ab0VarC, 1) : new gv2(s26Var, yv4Var, zt0VarD0, ab0VarC, z);
                        }
                        return new fv2(s26Var, yv4Var, zt0VarD0, ab0VarC, 0);
                    } catch (RuntimeException e2) {
                        throw vl8.E(method, e2, "Unable to create converter for %s", new Object[]{typeL});
                    }
                } catch (RuntimeException e3) {
                    throw vl8.E(method, e3, "Unable to create call adapter for %s", new Object[]{genericReturnType});
                }
            }
            Annotation annotation2 = annotationArr[i5];
            if (annotation2 instanceof j01) {
                r26Var.b("DELETE", ((j01) annotation2).value(), false);
            } else if (annotation2 instanceof kl2) {
                r26Var.b("GET", ((kl2) annotation2).value(), false);
            } else if (annotation2 instanceof mq2) {
                r26Var.b("HEAD", ((mq2) annotation2).value(), false);
            } else if (annotation2 instanceof yy4) {
                r26Var.b("PATCH", ((yy4) annotation2).value(), true);
            } else if (annotation2 instanceof bz4) {
                r26Var.b("POST", ((bz4) annotation2).value(), true);
            } else if (annotation2 instanceof lz4) {
                r26Var.b("PUT", ((lz4) annotation2).value(), true);
            } else if (annotation2 instanceof kr4) {
                r26Var.b("OPTIONS", ((kr4) annotation2).value(), false);
            } else if (annotation2 instanceof nq2) {
                nq2 nq2Var = (nq2) annotation2;
                r26Var.b(nq2Var.method(), nq2Var.path(), nq2Var.hasBody());
            } else if (annotation2 instanceof gr2) {
                gr2 gr2Var = (gr2) annotation2;
                String[] strArrValue = gr2Var.value();
                if (strArrValue.length == 0) {
                    throw vl8.E(method, null, "@Headers annotation is empty.", new Object[0]);
                }
                boolean zAllowUnsafeNonAsciiValues = gr2Var.allowUnsafeNonAsciiValues();
                rr5 rr5Var = new rr5(18);
                int length4 = strArrValue.length;
                int i16 = 0;
                while (i16 < length4) {
                    String str4 = strArrValue[i16];
                    int iIndexOf = str4.indexOf(58);
                    boolean z8 = z4;
                    if (iIndexOf == -1 || iIndexOf == 0 || iIndexOf == str4.length() - 1) {
                        throw vl8.E(method, null, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", new Object[]{str4});
                    }
                    String strSubstring = str4.substring(0, iIndexOf);
                    String strTrim = str4.substring(iIndexOf + 1).trim();
                    if ("Content-Type".equalsIgnoreCase(strSubstring)) {
                        try {
                            Pattern pattern = t94.d;
                            r26Var.u = ej2.m(strTrim);
                        } catch (IllegalArgumentException e4) {
                            throw vl8.E(method, e4, "Malformed content type: %s", new Object[]{strTrim});
                        }
                    } else if (zAllowUnsafeNonAsciiValues) {
                        rr5Var.J(strSubstring, strTrim);
                    } else {
                        rr5Var.G(strSubstring, strTrim);
                    }
                    i16++;
                    z4 = z8;
                }
                r26Var.t = rr5Var.K();
            } else if (annotation2 instanceof wh4) {
                if (r26Var.q) {
                    throw vl8.E(method, null, "Only one encoding annotation is allowed.", new Object[0]);
                }
                r26Var.r = true;
            } else if (!(annotation2 instanceof se2)) {
                continue;
            } else {
                if (r26Var.r) {
                    throw vl8.E(method, null, "Only one encoding annotation is allowed.", new Object[0]);
                }
                r26Var.q = true;
            }
            i5++;
        }
    }

    public abstract Object a(wv4 wv4Var, Object[] objArr);
}
