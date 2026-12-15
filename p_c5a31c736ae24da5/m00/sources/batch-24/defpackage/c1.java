package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.text.format.DateFormat;
import expo.modules.crypto.aes.objects.EncryptionKey;
import expo.modules.crypto.aes.records.EncryptOptions;
import expo.modules.filesystem.FileSystemDownloadTask;
import expo.modules.filesystem.FileSystemUploadTask;
import expo.modules.kotlin.types.Either;
import io.github.expo.kolibri.binary.BinaryTag;
import java.lang.annotation.Annotation;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c1 implements Function1 {
    public final /* synthetic */ int x;
    public final Object y;

    public /* synthetic */ c1(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    /* JADX WARN: Code duplicated, block: B:205:0x06dc */
    /* JADX WARN: Code duplicated, block: B:242:0x0799 */
    /* JADX WARN: Code duplicated, block: B:245:0x07a3 */
    /* JADX WARN: Code duplicated, block: B:247:0x07af */
    /* JADX WARN: Code duplicated, block: B:303:0x08dd */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws vv1, cs1 {
        eh7 eh7VarE0;
        List listZ;
        Either additionalData;
        Object obj2;
        Activity currentActivity;
        boolean zIsEmpty;
        nf2 nf2VarC;
        kh0 kh0VarQ;
        Object next;
        oz4 oz4Var;
        yh yhVar;
        oz4 oz4Var2;
        if4 nf1Var;
        float f;
        o73 o73Var;
        Object next2;
        boolean z = true;
        int i = 0;
        Object[] objArr = 0;
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                sa6 sa6Var = (sa6) this.y;
                dz5 dz5Var = (dz5) obj;
                dz5Var.getClass();
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                HashMap map3 = new HashMap();
                be1 be1Var = new be1(sa6Var, map, map2);
                Class cls = dz5Var.a;
                cls.getClass();
                a3 a3VarP = ua1.p(cls.getDeclaredMethods());
                while (a3VarP.hasNext()) {
                    Method method = (Method) a3VarP.next();
                    vi4 vi4VarE = vi4.e(method.getName());
                    StringBuilder sb = new StringBuilder("(");
                    a3 a3VarP2 = ua1.p(method.getParameterTypes());
                    while (a3VarP2.hasNext()) {
                        Class cls2 = (Class) a3VarP2.next();
                        cls2.getClass();
                        sb.append(by5.b(cls2));
                    }
                    sb.append(")");
                    Class<?> returnType = method.getReturnType();
                    returnType.getClass();
                    sb.append(by5.b(returnType));
                    String string = sb.toString();
                    String strB = vi4VarE.b();
                    strB.getClass();
                    r57 r57Var = new r57(be1Var, new la4(strB.concat(string)));
                    a3 a3VarP3 = ua1.p(method.getDeclaredAnnotations());
                    while (a3VarP3.hasNext()) {
                        Annotation annotation = (Annotation) a3VarP3.next();
                        annotation.getClass();
                        lq7.C(r57Var, annotation);
                    }
                    Annotation[][] parameterAnnotations = method.getParameterAnnotations();
                    parameterAnnotations.getClass();
                    Annotation[][] annotationArr = parameterAnnotations;
                    int length = annotationArr.length;
                    for (int i2 = 0; i2 < length; i2++) {
                        a3 a3VarP4 = ua1.p(annotationArr[i2]);
                        while (a3VarP4.hasNext()) {
                            Annotation annotation2 = (Annotation) a3VarP4.next();
                            Class clsQ = yh7.q(yh7.m(annotation2));
                            bo0 bo0VarU = r57Var.U(i2, by5.a(clsQ), new ay5(annotation2));
                            if (bo0VarU != null) {
                                lq7.D(bo0VarU, annotation2, clsQ);
                            }
                        }
                    }
                    r57Var.j();
                }
                a3 a3VarP5 = ua1.p(cls.getDeclaredConstructors());
                while (a3VarP5.hasNext()) {
                    Constructor constructor = (Constructor) a3VarP5.next();
                    vi4 vi4Var = cu6.e;
                    constructor.getClass();
                    StringBuilder sb2 = new StringBuilder("(");
                    a3 a3VarP6 = ua1.p(constructor.getParameterTypes());
                    while (a3VarP6.hasNext()) {
                        Class cls3 = (Class) a3VarP6.next();
                        cls3.getClass();
                        sb2.append(by5.b(cls3));
                    }
                    sb2.append(")V");
                    String string2 = sb2.toString();
                    vi4Var.getClass();
                    String strB2 = vi4Var.b();
                    strB2.getClass();
                    r57 r57Var2 = new r57(be1Var, new la4(strB2.concat(string2)));
                    a3 a3VarP7 = ua1.p(constructor.getDeclaredAnnotations());
                    while (a3VarP7.hasNext()) {
                        Annotation annotation3 = (Annotation) a3VarP7.next();
                        annotation3.getClass();
                        lq7.C(r57Var2, annotation3);
                    }
                    Annotation[][] parameterAnnotations2 = constructor.getParameterAnnotations();
                    parameterAnnotations2.getClass();
                    if (parameterAnnotations2.length != 0) {
                        int length2 = constructor.getParameterTypes().length - parameterAnnotations2.length;
                        int length3 = parameterAnnotations2.length;
                        for (int i3 = 0; i3 < length3; i3++) {
                            a3 a3VarP8 = ua1.p(parameterAnnotations2[i3]);
                            while (a3VarP8.hasNext()) {
                                Annotation annotation4 = (Annotation) a3VarP8.next();
                                Class clsQ2 = yh7.q(yh7.m(annotation4));
                                Class cls4 = cls;
                                a3 a3Var = a3VarP5;
                                bo0 bo0VarU2 = r57Var2.U(i3 + length2, by5.a(clsQ2), new ay5(annotation4));
                                if (bo0VarU2 != null) {
                                    lq7.D(bo0VarU2, annotation4, clsQ2);
                                }
                                a3VarP5 = a3Var;
                                cls = cls4;
                            }
                        }
                    }
                    Class cls5 = cls;
                    a3 a3Var2 = a3VarP5;
                    r57Var2.j();
                    a3VarP5 = a3Var2;
                    cls = cls5;
                }
                a3 a3VarP9 = ua1.p(cls.getDeclaredFields());
                while (a3VarP9.hasNext()) {
                    Field field = (Field) a3VarP9.next();
                    vi4 vi4VarE2 = vi4.e(field.getName());
                    Class<?> type = field.getType();
                    type.getClass();
                    String strB3 = by5.b(type);
                    String strB4 = vi4VarE2.b();
                    strB4.getClass();
                    la4 la4Var = new la4(strB4 + '#' + strB3);
                    ArrayList arrayList = new ArrayList();
                    a3 a3VarP10 = ua1.p(field.getDeclaredAnnotations());
                    while (a3VarP10.hasNext()) {
                        Annotation annotation5 = (Annotation) a3VarP10.next();
                        annotation5.getClass();
                        Class clsQ3 = yh7.q(yh7.m(annotation5));
                        bo0 bo0VarJ0 = ((sa6) be1Var.y).j0(by5.a(clsQ3), new ay5(annotation5), arrayList);
                        if (bo0VarJ0 != null) {
                            lq7.D(bo0VarJ0, annotation5, clsQ3);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        ((HashMap) be1Var.z).put(la4Var, arrayList);
                    }
                }
                return new dd(map, map2, map3);
            case 1:
                f1 f1Var = (f1) this.y;
                ((bo3) obj).getClass();
                return (bq6) f1Var.y.y.invoke();
            case BinaryTag.INT /* 2 */:
                qf3 qf3Var = (qf3) this.y;
                nf2 nf2Var = (nf2) obj;
                nf2Var.getClass();
                f70 f70VarC = qf3Var.c(nf2Var);
                if (f70VarC == null) {
                    return null;
                }
                df1 df1Var = qf3Var.c;
                if (df1Var != null) {
                    f70VarC.k1(df1Var);
                    return f70VarC;
                }
                t73.J("components");
                throw null;
            case BinaryTag.LONG /* 3 */:
                ip6 ip6Var = (ip6) this.y;
                so4 so4Var = so4.J;
                m4 m4Var = (m4) obj;
                m4Var.getClass();
                zn3 zn3Var = m4Var.a;
                if ((ip6Var.b && zn3Var != null && q58.l0(zn3Var)) || zn3Var == null || (eh7VarE0 = so4Var.e0(zn3Var)) == null) {
                    return null;
                }
                List listM = q58.M(eh7VarE0);
                zn3Var.getClass();
                if (zn3Var instanceof vn3) {
                    listZ = ((vn3) zn3Var).z();
                } else {
                    StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                    sb3.append(zn3Var);
                    sb3.append(", ");
                    p70.q(bv0.e(iz5.a, zn3Var.getClass(), sb3));
                    listZ = null;
                }
                Iterator it = listM.iterator();
                Iterator it2 = listZ.iterator();
                ArrayList arrayList2 = new ArrayList(Math.min(il0.j0(listM, 10), il0.j0(listZ, 10)));
                while (it.hasNext() && it2.hasNext()) {
                    ai7 ai7Var = (ai7) it.next();
                    ln7 ln7VarO = q58.O(so4Var, (ei7) it2.next());
                    mb3 mb3Var = m4Var.b;
                    arrayList2.add(ln7VarO == null ? new m4(null, mb3Var, ai7Var) : new m4(ln7VarO, ((ua3) ((fk6) ip6Var.d).x).q.b(mb3Var, ln7VarO.getAnnotations()), ai7Var));
                }
                return arrayList2;
            case BinaryTag.FLOAT /* 4 */:
                bg1 bg1Var = (bg1) this.y;
                ln7 ln7Var = (ln7) obj;
                ln7Var.getClass();
                if (!a51.n(ln7Var)) {
                    li0 li0VarA = ln7Var.L().a();
                    z = (li0VarA instanceof ai7) && !t73.d(((ai7) li0VarA).h(), bg1Var);
                }
                return Boolean.valueOf(z);
            case BinaryTag.DOUBLE /* 5 */:
                r4 r4Var = (r4) this.y;
                q4 q4Var = (q4) obj;
                q4Var.getClass();
                vo4 vo4VarH = r4Var.h();
                Collection collection = q4Var.a;
                vo4VarH.getClass();
                collection.getClass();
                if (collection.isEmpty()) {
                    vn3 vn3VarF = r4Var.f();
                    List listS = vn3VarF != null ? hl0.S(vn3VarF) : null;
                    if (listS == null) {
                        listS = dr1.x;
                    }
                    collection = listS;
                }
                List listB1 = collection instanceof List ? (List) collection : null;
                if (listB1 == null) {
                    listB1 = gl0.b1(collection);
                }
                List listK = r4Var.k(listB1);
                listK.getClass();
                q4Var.b = listK;
                return Unit.INSTANCE;
            case BinaryTag.LIST /* 6 */:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                Object obj3 = objArr2[0];
                Object obj4 = objArr2[1];
                EncryptOptions encryptOptions = (EncryptOptions) objArr2[2];
                d9 d9Var = (d9) this.y;
                SecretKey secretKey = ((EncryptionKey) obj4).A;
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(d9.a((Either) obj3));
                try {
                    Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                    cipher.init(1, secretKey, encryptOptions != null ? encryptOptions.gcmParameterSpec$expo_crypto_release((SecureRandom) d9Var.a.getValue()) : null);
                    if (encryptOptions != null && (additionalData = encryptOptions.getAdditionalData()) != null) {
                        cipher.updateAAD(d9.a(additionalData));
                    }
                    byteBufferWrap.getClass();
                    return g07.l(cipher, byteBufferWrap);
                } catch (Throwable th) {
                    throw new cs1(dr0.i("AES encryption failed: ", th.getMessage()), th);
                }
            case BinaryTag.MAP /* 7 */:
                ((Object[]) obj).getClass();
                mh appContext = ((ai) this.y).getAppContext();
                appContext.getClass();
                try {
                    obj2 = appContext.a.a.get(uj7.class);
                    break;
                } catch (Exception unused) {
                    obj2 = null;
                }
                uj7 uj7Var = (uj7) obj2;
                if (uj7Var == null || (currentActivity = uj7Var.a.getCurrentActivity()) == null) {
                    throw new vv1();
                }
                currentActivity.runOnUiThread(new c7(4, currentActivity));
                return Unit.INSTANCE;
            case 8:
                wp6 wp6Var = (wp6) this.y;
                ((fb0) obj).getClass();
                return Boolean.valueOf(au6.i.containsKey(zj4.m(wp6Var)));
            case BinaryTag.BYTE_ARRAY /* 9 */:
                mh0 mh0Var = (mh0) this.y;
                vy5 vy5Var = (vy5) obj;
                vy5Var.getClass();
                if (((Boolean) mh0Var.b.invoke(vy5Var)).booleanValue()) {
                    Class<?> declaringClass = ((Method) vy5Var.b()).getDeclaringClass();
                    declaringClass.getClass();
                    if (declaringClass.isInterface()) {
                        String strB5 = vy5Var.c().b();
                        int iHashCode = strB5.hashCode();
                        if (iHashCode != -1776922004) {
                            if (iHashCode != -1295482945) {
                                if (iHashCode == 147696667 && strB5.equals("hashCode")) {
                                    zIsEmpty = ((ArrayList) vy5Var.g()).isEmpty();
                                } else {
                                    zIsEmpty = false;
                                }
                            } else if (strB5.equals("equals")) {
                                bz5 bz5Var = (bz5) gl0.T0(vy5Var.g());
                                zy5 zy5Var = bz5Var != null ? bz5Var.a : null;
                                oy5 oy5Var = zy5Var instanceof oy5 ? (oy5) zy5Var : null;
                                if (oy5Var == null) {
                                    zIsEmpty = false;
                                } else {
                                    ea3 ea3Var = oy5Var.b;
                                    if ((ea3Var instanceof my5) && (nf2VarC = ((my5) ea3Var).c()) != null && t73.d(nf2VarC.a.a, "java.lang.Object")) {
                                        zIsEmpty = true;
                                    } else {
                                        zIsEmpty = false;
                                    }
                                }
                            } else {
                                zIsEmpty = false;
                            }
                        } else if (strB5.equals("toString")) {
                            zIsEmpty = ((ArrayList) vy5Var.g()).isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        if (zIsEmpty) {
                            z = false;
                        }
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
                sh0 sh0Var = (sh0) this.y;
                rh0 rh0Var = (rh0) obj;
                rh0Var.getClass();
                uh0 uh0Var = rh0Var.a;
                df1 df1Var2 = sh0Var.a;
                Iterator it3 = ((Iterable) df1Var2.k).iterator();
                while (it3.hasNext()) {
                    nf1Var = ((ph0) it3.next()).a(uh0Var);
                    if (nf1Var != null) {
                        return nf1Var;
                    }
                }
                if (!sh0.c.contains(uh0Var) && ((kh0VarQ = rh0Var.b) != null || (kh0VarQ = ((lh0) df1Var2.d).q(uh0Var)) != null)) {
                    wi4 wi4Var = kh0VarQ.a;
                    ke5 ke5Var = kh0VarQ.b;
                    g00 g00Var = kh0VarQ.c;
                    dt6 dt6Var = kh0VarQ.d;
                    uh0 uh0VarE = uh0Var.e();
                    if (uh0VarE != null) {
                        if4 if4VarA = sh0Var.a(uh0VarE, null);
                        nf1 nf1Var2 = if4VarA instanceof nf1 ? (nf1) if4VarA : null;
                        if (nf1Var2 != null) {
                            if (nf1Var2.w0().m().contains(uh0Var.f())) {
                                yhVar = nf1Var2.I;
                                nf1Var = new nf1(yhVar, ke5Var, wi4Var, g00Var, dt6Var);
                            }
                        }
                    } else {
                        rz4 rz4Var = (rz4) df1Var2.f;
                        nf2 nf2Var2 = uh0Var.a;
                        rz4Var.getClass();
                        nf2Var2.getClass();
                        ArrayList arrayList3 = new ArrayList();
                        rz4Var.b(nf2Var2, arrayList3);
                        Iterator it4 = arrayList3.iterator();
                        do {
                            if (it4.hasNext()) {
                                next = it4.next();
                                oz4Var2 = (oz4) next;
                                if (oz4Var2 instanceof f70) {
                                }
                            } else {
                                next = null;
                            }
                            oz4Var = (oz4) next;
                            if (oz4Var != null) {
                                yf5 yf5Var = ke5Var.c0;
                                yf5Var.getClass();
                                ki7 ki7Var = new ki7(yf5Var);
                                et7 et7Var = et7.b;
                                fg5 fg5Var = ke5Var.e0;
                                fg5Var.getClass();
                                et7 et7VarF = l70.f(fg5Var);
                                wi4Var.getClass();
                                yhVar = new yh(df1Var2, wi4Var, oz4Var, ki7Var, et7VarF, g00Var, null, null, dr1.x);
                                nf1Var = new nf1(yhVar, ke5Var, wi4Var, g00Var, dt6Var);
                            }
                        } while (!((xf1) ((f70) oz4Var2).I()).m().contains(uh0Var.f()));
                        oz4Var = (oz4) next;
                        if (oz4Var != null) {
                            yf5 yf5Var2 = ke5Var.c0;
                            yf5Var2.getClass();
                            ki7 ki7Var2 = new ki7(yf5Var2);
                            et7 et7Var2 = et7.b;
                            fg5 fg5Var2 = ke5Var.e0;
                            fg5Var2.getClass();
                            et7 et7VarF2 = l70.f(fg5Var2);
                            wi4Var.getClass();
                            yhVar = new yh(df1Var2, wi4Var, oz4Var, ki7Var2, et7VarF2, g00Var, null, null, dr1.x);
                            nf1Var = new nf1(yhVar, ke5Var, wi4Var, g00Var, dt6Var);
                        }
                    }
                    return nf1Var;
                }
                return null;
            case 11:
                db5 db5Var = (db5) this.y;
                nf4 nf4Var = (nf4) obj;
                nf4Var.getClass();
                return nf4Var.g().r(db5Var);
            case 12:
                fb0 fb0Var = (fb0) obj;
                if (fb0Var != null) {
                    ((we1) this.y).i.q(fb0Var);
                    return Unit.INSTANCE;
                }
                p70.s("Argument for @NotNull parameter 'descriptor' of kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1$1.invoke must not be null");
                return null;
            case 13:
                Bitmap bitmap = (Bitmap) obj;
                bitmap.getClass();
                Pair pair = (Pair) this.y;
                pair.getClass();
                Object obj5 = pair.x;
                int[] iArr = new int[bitmap.getHeight() * bitmap.getWidth()];
                bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                ArrayList arrayList4 = new ArrayList();
                Number number = (Number) pair.y;
                int iIntValue = number.intValue();
                int i4 = 0;
                while (i4 < iIntValue) {
                    int iIntValue2 = ((Number) obj5).intValue();
                    int i5 = i;
                    while (i5 < iIntValue2) {
                        float f2 = (i5 == 0 && i4 == 0) ? 1.0f : 2.0f;
                        int i6 = i;
                        float fQ = 0.0f;
                        float fQ2 = 0.0f;
                        float fQ3 = 0.0f;
                        while (i6 < height) {
                            int i7 = i;
                            while (i7 < width) {
                                float fCos = ((float) Math.cos(((i5 * 3.1415927f) * i7) / width)) * f2 * ((float) Math.cos(((i4 * 3.1415927f) * i6) / height));
                                int i8 = iArr[(i6 * width) + i7];
                                fQ = (eo7.Q(Color.red(i8)) * fCos) + fQ;
                                fQ2 = (eo7.Q(Color.green(i8)) * fCos) + fQ2;
                                fQ3 = (fCos * eo7.Q(Color.blue(i8))) + fQ3;
                                i7++;
                                i5 = i5;
                            }
                            i6++;
                            i = 0;
                        }
                        int i9 = i5;
                        float f3 = 1.0f / (width * height);
                        arrayList4.add(new ag7(Float.valueOf(fQ * f3), Float.valueOf(fQ2 * f3), Float.valueOf(fQ3 * f3)));
                        i5 = i9 + 1;
                        i = 0;
                    }
                    i4++;
                    i = 0;
                }
                ag7 ag7Var = (ag7) gl0.B0(arrayList4);
                List<ag7> listX0 = gl0.x0(1, arrayList4);
                StringBuilder sb4 = new StringBuilder();
                sb4.append(hj7.o(((number.intValue() - 1) * 9) + (((Number) obj5).intValue() - 1), 1));
                if (listX0.isEmpty()) {
                    sb4.append(hj7.o(0, 1));
                    f = 1.0f;
                } else {
                    Iterator it5 = listX0.iterator();
                    if (!it5.hasNext()) {
                        of7.c();
                        return null;
                    }
                    ag7 ag7Var2 = (ag7) it5.next();
                    float fMax = Math.max(Math.max(Math.abs(((Number) ag7Var2.x).floatValue()), Math.abs(((Number) ag7Var2.y).floatValue())), Math.abs(((Number) ag7Var2.z).floatValue()));
                    while (it5.hasNext()) {
                        ag7 ag7Var3 = (ag7) it5.next();
                        fMax = Math.max(fMax, Math.max(Math.max(Math.abs(((Number) ag7Var3.x).floatValue()), Math.abs(((Number) ag7Var3.y).floatValue())), Math.abs(((Number) ag7Var3.z).floatValue())));
                    }
                    int iMax = (int) Math.max(0.0f, Math.min(82.0f, (float) Math.floor((fMax * 166.0f) - 0.5f)));
                    f = (iMax + 1) / 166.0f;
                    sb4.append(hj7.o(iMax, 1));
                }
                sb4.append(hj7.o((eo7.t(((Number) ag7Var.x).floatValue()) << 16) + (eo7.t(((Number) ag7Var.y).floatValue()) << 8) + eo7.t(((Number) ag7Var.z).floatValue()), 4));
                for (ag7 ag7Var4 : listX0) {
                    float fFloatValue = ((Number) ag7Var4.x).floatValue() / f;
                    float fMax2 = Math.max(0.0f, Math.min(18.0f, (float) Math.floor((Math.signum(fFloatValue) * ((float) Math.pow(Math.abs(fFloatValue), 0.5d)) * 9.0f) + 9.5f)));
                    float fFloatValue2 = ((Number) ag7Var4.y).floatValue() / f;
                    float fMax3 = Math.max(0.0f, Math.min(18.0f, (float) Math.floor((Math.signum(fFloatValue2) * ((float) Math.pow(Math.abs(fFloatValue2), 0.5d)) * 9.0f) + 9.5f)));
                    float fFloatValue3 = ((Number) ag7Var4.z).floatValue() / f;
                    sb4.append(hj7.o((int) ((fMax3 * 19.0f) + (fMax2 * 19.0f * 19.0f) + Math.max(0.0f, Math.min(18.0f, (float) Math.floor((Math.signum(fFloatValue3) * ((float) Math.pow(Math.abs(fFloatValue3), 0.5d)) * 9.0f) + 9.5f)))), 2));
                }
                return sb4.toString();
            case 14:
                Uri uri = (Uri) obj;
                sz1 sz1Var = (sz1) ((WeakReference) this.y).get();
                if (sz1Var != null) {
                    sz1Var.sendEvent("onURLReceived", vv.d(new Pair[]{new Pair("url", uri != null ? uri.toString() : null)}));
                }
                return Unit.INSTANCE;
            case 15:
                ((qv5) this.y).cancel();
                return Unit.INSTANCE;
            case 16:
                if (!((FileSystemDownloadTask) this.y).A) {
                    FileSystemDownloadTask fileSystemDownloadTask = (FileSystemDownloadTask) this.y;
                    fileSystemDownloadTask.A = false;
                    fileSystemDownloadTask.B = true;
                    qv5 qv5Var = fileSystemDownloadTask.z;
                    if (qv5Var != null) {
                        qv5Var.cancel();
                    }
                }
                return Unit.INSTANCE;
            case 17:
                FileSystemUploadTask fileSystemUploadTask = (FileSystemUploadTask) this.y;
                fileSystemUploadTask.A = true;
                qv5 qv5Var2 = fileSystemUploadTask.z;
                if (qv5Var2 != null) {
                    qv5Var2.cancel();
                }
                return Unit.INSTANCE;
            case 18:
                Function1 function1 = (Function1) this.y;
                vn3 vn3Var = (vn3) obj;
                vn3Var.getClass();
                return function1.invoke(vn3Var).toString();
            case 19:
                o73 o73Var2 = (o73) this.y;
                bo3 bo3Var = (bo3) obj;
                bo3Var.getClass();
                LinkedHashSet linkedHashSet = o73Var2.b;
                ArrayList arrayList5 = new ArrayList(il0.j0(linkedHashSet, 10));
                Iterator it6 = linkedHashSet.iterator();
                while (it6.hasNext()) {
                    arrayList5.add(((vn3) it6.next()).S(bo3Var));
                    objArr = 1;
                }
                if (objArr == 0) {
                    o73Var = null;
                } else {
                    vn3 vn3Var2 = o73Var2.a;
                    vn3 vn3VarI0 = vn3Var2 != null ? vn3Var2.S(bo3Var) : null;
                    arrayList5.isEmpty();
                    LinkedHashSet linkedHashSet2 = new LinkedHashSet(arrayList5);
                    linkedHashSet2.hashCode();
                    o73 o73Var3 = new o73(linkedHashSet2);
                    o73Var3.a = vn3VarI0;
                    o73Var = o73Var3;
                }
                if (o73Var != null) {
                    o73Var2 = o73Var;
                }
                return o73Var2.e();
            case 20:
                co3 co3Var = (co3) this.y;
                nf2 nf2Var3 = (nf2) obj;
                nf2Var3.getClass();
                nf2 nf2Var4 = ra3.a;
                xq4.k.getClass();
                d68 d68Var = wq4.b;
                d68Var.getClass();
                d26 d26Var = (d26) ((t52) d68Var.z).invoke(nf2Var3);
                if (d26Var != null) {
                    return d26Var;
                }
                d68 d68Var2 = ra3.c;
                d68Var2.getClass();
                sa3 sa3Var = (sa3) ((t52) d68Var2.z).invoke(nf2Var3);
                if (sa3Var == null) {
                    return d26.IGNORE;
                }
                co3 co3Var2 = sa3Var.b;
                return (co3Var2 == null || co3Var2.A - co3Var.A > 0) ? sa3Var.a : sa3Var.c;
            case 21:
                of3 of3Var = (of3) this.y;
                Pair pair2 = (Pair) obj;
                pair2.getClass();
                String str = (String) pair2.x;
                String str2 = (String) pair2.y;
                List listS2 = hl0.S(zc.a(of3Var.x.B, dr0.k("'", str, "()' member of List is redundant in Kotlin and might be removed soon. Please use '", str2, "()' stdlib extension instead"), str2 + "()", "HIDDEN"));
                return listS2.isEmpty() ? pr2.y : new ed(i, listS2);
            case 22:
                zo3 zo3Var = (zo3) this.y;
                cy5 cy5Var = (cy5) obj;
                cy5Var.getClass();
                vi4 vi4Var2 = z93.a;
                return z93.b(cy5Var, zo3Var.x, zo3Var.z);
            case 23:
                bp3 bp3Var = (bp3) this.y;
                ((bo3) obj).getClass();
                return new fp3(bp3Var.G, bp3Var, bp3Var.E, bp3Var.F != null, bp3Var.N);
            case 24:
                vi4 vi4Var3 = (vi4) this.y;
                ja4 ja4Var = (ja4) obj;
                ja4Var.getClass();
                return ja4Var.f(vi4Var3, qo4.B);
            case 25:
                wd7 wd7Var = (wd7) this.y;
                az5 az5Var = (az5) obj;
                az5Var.getClass();
                LinkedHashMap linkedHashMap = (LinkedHashMap) wd7Var.B;
                h51 h51Var = (h51) wd7Var.A;
                Integer num = (Integer) linkedHashMap.get(az5Var);
                if (num == null) {
                    return null;
                }
                int iIntValue3 = num.intValue();
                fk6 fk6Var = (fk6) wd7Var.z;
                fk6Var.getClass();
                return new vp3(ml6.g(new fk6((ua3) fk6Var.x, wd7Var, (Lazy) fk6Var.z), h51Var.getAnnotations()), az5Var, wd7Var.y + iIntValue3, h51Var);
            case 26:
                ((Object[]) obj).getClass();
                xv3 xv3Var = (xv3) this.y;
                return hl0.S(x14.U(new Pair[]{new Pair("calendar", Build.VERSION.SDK_INT >= 26 ? b02.k(Calendar.getInstance()).toString() : "gregory"), new Pair("uses24hourClock", Boolean.valueOf(xv3Var.getAppContext().b.f() != null ? DateFormat.is24HourFormat(xv3Var.getAppContext().b.f()) : false)), new Pair("firstWeekday", Integer.valueOf(Calendar.getInstance().getFirstDayOfWeek())), new Pair("timeZone", Calendar.getInstance().getTimeZone().getID())}));
            case 27:
                of4 of4Var = (of4) this.y;
                nf2 nf2Var5 = (nf2) obj;
                nf2Var5.getClass();
                xz4 xz4Var = of4Var.D;
                iw3 iw3Var = of4Var.A;
                ((wz4) xz4Var).getClass();
                iw3Var.getClass();
                return new yp3(of4Var, nf2Var5, iw3Var);
            case 28:
                d68 d68Var3 = (d68) this.y;
                nf2 nf2Var6 = (nf2) obj;
                nf2Var6.getClass();
                Map map4 = (Map) d68Var3.y;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : map4.entrySet()) {
                    nf2 nf2Var7 = (nf2) entry.getKey();
                    if (nf2Var6.equals(nf2Var7)) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    } else {
                        nf2Var7.getClass();
                        if (t73.d(nf2Var6.a.c() ? null : nf2Var6.b(), nf2Var7)) {
                            linkedHashMap2.put(entry.getKey(), entry.getValue());
                        }
                    }
                }
                if (linkedHashMap2.isEmpty()) {
                    linkedHashMap2 = null;
                }
                if (linkedHashMap2 != null) {
                    Iterator it7 = linkedHashMap2.entrySet().iterator();
                    if (it7.hasNext()) {
                        next2 = it7.next();
                        if (it7.hasNext()) {
                            int length4 = qj8.B((nf2) ((Map.Entry) next2).getKey(), nf2Var6).a.a.length();
                            do {
                                Object next3 = it7.next();
                                int length5 = qj8.B((nf2) ((Map.Entry) next3).getKey(), nf2Var6).a.a.length();
                                if (length4 > length5) {
                                    next2 = next3;
                                    length4 = length5;
                                }
                            } while (it7.hasNext());
                        }
                    } else {
                        next2 = null;
                    }
                    Map.Entry entry2 = (Map.Entry) next2;
                    if (entry2 != null) {
                        return entry2.getValue();
                    }
                }
                return null;
            default:
                as6 as6Var = (as6) this.y;
                obj.getClass();
                as6Var.add(obj);
                return Unit.INSTANCE;
        }
    }
}
