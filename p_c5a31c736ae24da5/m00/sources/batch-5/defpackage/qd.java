package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import expo.modules.kotlin.exception.DynamicCastException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.SingleType;
import io.sentry.a2;
import java.io.File;
import java.net.URI;
import java.net.URL;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qd extends no1 {
    public final /* synthetic */ int a;

    public /* synthetic */ qd(int i) {
        this.a = i;
    }

    public static Color g(double[] dArr) throws c83 {
        if (dArr.length < 3) {
            throw new c83(pa3.g(dArr.length, "Color components array must contain at least 3 values (red, green, blue), but got "), null);
        }
        Double dValueOf = 3 < dArr.length ? Double.valueOf(dArr[3]) : null;
        double dDoubleValue = dValueOf != null ? dValueOf.doubleValue() : 1.0d;
        pl0 pl0Var = ql0.a;
        return vv.P((float) dArr[0], (float) dArr[1], (float) dArr[2], (float) dDoubleValue);
    }

    public static Color h(ReadableMap readableMap, mh mhVar) throws UnexpectedException {
        ReactApplicationContext reactApplicationContextF = mhVar.b.f();
        if (reactApplicationContextF == null) {
            p70.s("The app context should be created with valid react context.");
            return null;
        }
        Context applicationContext = reactApplicationContextF.getApplicationContext();
        applicationContext.getClass();
        if (Build.VERSION.SDK_INT >= 26) {
            Color colorInstance = ColorPropConverter.getColorInstance(readableMap, applicationContext);
            if (colorInstance != null) {
                return colorInstance;
            }
            throw new UnexpectedException("ColorPropConverter returned null for a non-null color value.", null);
        }
        Integer color = ColorPropConverter.getColor(readableMap, applicationContext);
        if (color == null) {
            throw new UnexpectedException("ColorPropConverter returned null for a non-null color value.", null);
        }
        int iIntValue = color.intValue();
        pl0 pl0Var = ql0.a;
        return vv.Q(iIntValue);
    }

    public static Color i(String str) {
        float fC;
        float fD;
        float fA;
        String string = m17.O0(str).toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string.toLowerCase(locale);
        lowerCase.getClass();
        List list = (List) cm0.a.get(lowerCase);
        if (list != null) {
            pl0 pl0Var = ql0.a;
            return vv.P(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue(), ((Number) list.get(2)).floatValue(), ((Number) list.get(3)).floatValue());
        }
        Color colorP = null;
        Color colorP2 = null;
        if (m17.F0(lowerCase, '#')) {
            n21 n21VarA = cm0.g.a(lowerCase);
            if (n21VarA != null) {
                String strD0 = u17.d0(2, (CharSequence) ((g24) n21VarA.u()).get(1));
                f66.i(16);
                int i = Integer.parseInt(strD0, 16);
                String strD1 = u17.d0(2, (CharSequence) ((g24) n21VarA.u()).get(2));
                f66.i(16);
                int i2 = Integer.parseInt(strD1, 16);
                String strD2 = u17.d0(2, (CharSequence) ((g24) n21VarA.u()).get(3));
                f66.i(16);
                int i3 = Integer.parseInt(strD2, 16);
                pl0 pl0Var2 = ql0.a;
                colorP2 = vv.P(i / 255.0f, i2 / 255.0f, i3 / 255.0f, 1.0f);
            } else {
                n21 n21VarA2 = cm0.h.a(lowerCase);
                if (n21VarA2 != null) {
                    String strD3 = u17.d0(2, (CharSequence) ((g24) n21VarA2.u()).get(1));
                    f66.i(16);
                    int i4 = Integer.parseInt(strD3, 16);
                    String strD4 = u17.d0(2, (CharSequence) ((g24) n21VarA2.u()).get(2));
                    f66.i(16);
                    int i5 = Integer.parseInt(strD4, 16);
                    String strD5 = u17.d0(2, (CharSequence) ((g24) n21VarA2.u()).get(3));
                    f66.i(16);
                    int i6 = Integer.parseInt(strD5, 16);
                    String strD6 = u17.d0(2, (CharSequence) ((g24) n21VarA2.u()).get(4));
                    f66.i(16);
                    int i7 = Integer.parseInt(strD6, 16);
                    pl0 pl0Var3 = ql0.a;
                    colorP2 = vv.P(i4 / 255.0f, i5 / 255.0f, i6 / 255.0f, i7 / 255.0f);
                } else {
                    n21 n21VarA3 = cm0.i.a(lowerCase);
                    if (n21VarA3 != null) {
                        String str2 = (String) ((g24) n21VarA3.u()).get(1);
                        f66.i(16);
                        long j = Long.parseLong(str2, 16);
                        pl0 pl0Var4 = ql0.a;
                        colorP2 = vv.P(((int) ((j >> 24) & 255)) / 255.0f, ((int) ((j >> 16) & 255)) / 255.0f, ((int) ((j >> 8) & 255)) / 255.0f, ((int) (j & 255)) / 255.0f);
                    }
                }
            }
            if (colorP2 != null) {
                return colorP2;
            }
            pl0 pl0Var5 = ql0.a;
            return vv.Q(Color.parseColor(lowerCase));
        }
        String lowerCase2 = m17.O0(lowerCase).toString().toLowerCase(locale);
        lowerCase2.getClass();
        n21 n21VarA4 = cm0.b.a(lowerCase2);
        if (n21VarA4 == null) {
            n21VarA4 = cm0.c.a(lowerCase2);
        }
        if (n21VarA4 != null) {
            float fD2 = cm0.d((String) ((g24) n21VarA4.u()).get(1));
            float fD3 = cm0.d((String) ((g24) n21VarA4.u()).get(2));
            float fD4 = cm0.d((String) ((g24) n21VarA4.u()).get(3));
            CharSequence charSequence = (CharSequence) ((g24) n21VarA4.u()).get(4);
            float fC2 = cm0.c((String) (charSequence.length() != 0 ? charSequence : null));
            pl0 pl0Var6 = ql0.a;
            colorP = vv.P(fD2, fD3, fD4, fC2);
        } else {
            n21 n21VarA5 = cm0.d.a(lowerCase2);
            if (n21VarA5 == null) {
                n21VarA5 = cm0.e.a(lowerCase2);
            }
            if (n21VarA5 != null) {
                float f = Float.parseFloat((String) ((g24) n21VarA5.u()).get(1));
                float f2 = Float.parseFloat((String) ((g24) n21VarA5.u()).get(2)) / 100.0f;
                float f3 = Float.parseFloat((String) ((g24) n21VarA5.u()).get(3)) / 100.0f;
                CharSequence charSequence2 = (CharSequence) ((g24) n21VarA5.u()).get(4);
                colorP = cm0.a(f, j93.g(f2, 0.0f, 1.0f), j93.g(f3, 0.0f, 1.0f), cm0.c((String) (charSequence2.length() != 0 ? charSequence2 : null)));
            } else {
                n21 n21VarA6 = cm0.f.a(lowerCase2);
                if (n21VarA6 != null) {
                    float f4 = Float.parseFloat((String) ((g24) n21VarA6.u()).get(1));
                    float f5 = Float.parseFloat((String) ((g24) n21VarA6.u()).get(2)) / 100.0f;
                    float f6 = Float.parseFloat((String) ((g24) n21VarA6.u()).get(3)) / 100.0f;
                    CharSequence charSequence3 = (CharSequence) ((g24) n21VarA6.u()).get(4);
                    if (charSequence3.length() == 0) {
                        charSequence3 = null;
                    }
                    float fC3 = cm0.c((String) charSequence3);
                    float fG = j93.g(f5, 0.0f, 1.0f);
                    float fG2 = j93.g(f6, 0.0f, 1.0f);
                    float f7 = fG + fG2;
                    if (f7 > 1.0f) {
                        fG /= f7;
                    }
                    if (f7 > 1.0f) {
                        fG2 /= f7;
                    }
                    Color colorA = cm0.a(f4, 1.0f, 0.5f, 1.0f);
                    pl0 pl0Var7 = ql0.a;
                    int i8 = Build.VERSION.SDK_INT;
                    if (i8 >= 26) {
                        fC = yx.C(colorA);
                    } else {
                        pl0 pl0Var8 = colorA instanceof pl0 ? (pl0) colorA : null;
                        if (pl0Var8 == null) {
                            pl0Var8 = ql0.a;
                        }
                        fC = pl0Var8.a;
                    }
                    float f8 = (1.0f - fG) - fG2;
                    float f9 = (fC * f8) + fG;
                    if (i8 >= 26) {
                        fD = yx.D(colorA);
                    } else {
                        pl0 pl0Var9 = colorA instanceof pl0 ? (pl0) colorA : null;
                        if (pl0Var9 == null) {
                            pl0Var9 = ql0.a;
                        }
                        fD = pl0Var9.b;
                    }
                    float f10 = (fD * f8) + fG;
                    if (i8 >= 26) {
                        fA = yx.a(colorA);
                    } else {
                        pl0 pl0Var10 = colorA instanceof pl0 ? (pl0) colorA : null;
                        if (pl0Var10 == null) {
                            pl0Var10 = ql0.a;
                        }
                        fA = pl0Var10.c;
                    }
                    colorP = vv.P(j93.g(f9, 0.0f, 1.0f), j93.g(f10, 0.0f, 1.0f), j93.g((fA * f8) + fG, 0.0f, 1.0f), fC3);
                }
            }
        }
        if (colorP != null) {
            return colorP;
        }
        pl0 pl0Var11 = ql0.a;
        return vv.Q(Color.parseColor(lowerCase));
    }

    public boolean a() {
        switch (this.a) {
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                return false;
            case 2:
                return false;
            case 3:
                return false;
            case 4:
                return false;
            case 5:
                return false;
            case 6:
                return false;
            case 7:
                return false;
            case 8:
                return false;
            case 9:
                return false;
            default:
                return super.a();
        }
    }

    public final ExpectedType c() {
        switch (this.a) {
            case 0:
                return new ExpectedType(new aw0[]{aw0.T});
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                return new ExpectedType(new SingleType[]{new SingleType(aw0.B, null), new SingleType(aw0.F, null), new SingleType(aw0.M, new ExpectedType[]{new ExpectedType(new aw0[]{aw0.A})}), new SingleType(aw0.J, null)});
            case 2:
                return new ExpectedType(new SingleType[]{new SingleType(aw0.B, null), new SingleType(aw0.F, null)});
            case 3:
                return new ExpectedType(new aw0[]{aw0.A});
            case 4:
                return new ExpectedType(new aw0[]{aw0.F});
            case 5:
                return new ExpectedType(new aw0[]{aw0.F});
            case 6:
                return new ExpectedType(new aw0[]{aw0.F});
            case 7:
                return new ExpectedType(new aw0[]{aw0.J});
            case 8:
                return new ExpectedType(new aw0[]{aw0.F});
            default:
                return new ExpectedType(new aw0[]{aw0.F});
        }
    }

    public final Object e(Object obj, mh mhVar, boolean z) throws UnexpectedException {
        switch (this.a) {
            case 0:
                return obj;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                if (obj instanceof Integer) {
                    int iIntValue = ((Number) obj).intValue();
                    pl0 pl0Var = ql0.a;
                    return vv.Q(iIntValue);
                }
                if (obj instanceof String) {
                    return i((String) obj);
                }
                if (obj instanceof double[]) {
                    return g((double[]) obj);
                }
                if (obj instanceof ReadableMap) {
                    return h((ReadableMap) obj, mhVar);
                }
                throw new UnexpectedException("Unknown argument type: " + iz5.a.b(obj.getClass()), null);
            case 2:
                if (obj instanceof String) {
                    yx.w();
                    LocalDate localDateR = yx.r((CharSequence) obj);
                    localDateR.getClass();
                    return localDateR;
                }
                if (obj instanceof Long) {
                    LocalDate localDateT = yx.t(yx.v(yx.q(((Number) obj).longValue()), yx.u()));
                    localDateT.getClass();
                    return localDateT;
                }
                throw new UnexpectedException("Unknown argument type: " + iz5.a.b(obj.getClass()), null);
            case 3:
                return new yn1(ak4.B(((Double) obj).doubleValue(), bo1.B));
            case 4:
                return new File((String) obj);
            case 5:
                URI uriCreate = URI.create((String) obj);
                uriCreate.getClass();
                return uriCreate;
            case 6:
                Path pathL = b02.l((String) obj, new String[0]);
                pathL.getClass();
                return pathL;
            case 7:
                return new d14(((ReadableMap) obj).toHashMap());
            case 8:
                return new URL((String) obj);
            default:
                return Uri.parse((String) obj);
        }
    }

    public final Object f(Dynamic dynamic, mh mhVar, boolean z) throws pq4, DynamicCastException, UnexpectedException, sv1 {
        Uri uri;
        int i = 0;
        switch (this.a) {
            case 0:
                switch (pd.a[dynamic.getType().ordinal()]) {
                    case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                        return Boolean.valueOf(dynamic.asBoolean());
                    case 2:
                        return Double.valueOf(dynamic.asDouble());
                    case 3:
                        String strAsString = dynamic.asString();
                        if (strAsString != null) {
                            return strAsString;
                        }
                        throw new DynamicCastException(iz5.a.b(String.class));
                    case 4:
                        ReadableMap readableMapAsMap = dynamic.asMap();
                        if (readableMapAsMap != null) {
                            return readableMapAsMap.toHashMap();
                        }
                        throw new DynamicCastException(iz5.a.b(ReadableMap.class));
                    case 5:
                        ReadableArray readableArrayAsArray = dynamic.asArray();
                        if (readableArrayAsArray != null) {
                            return readableArrayAsArray.toArrayList();
                        }
                        throw new DynamicCastException(iz5.a.b(ReadableArray.class));
                    case 6:
                        throw new pq4();
                    default:
                        c82.b();
                        return null;
                }
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                int i2 = bm0.a[dynamic.getType().ordinal()];
                if (i2 == 1) {
                    int iAsDouble = (int) dynamic.asDouble();
                    pl0 pl0Var = ql0.a;
                    return vv.Q(iAsDouble);
                }
                if (i2 == 2) {
                    String strAsString2 = dynamic.asString();
                    if (strAsString2 != null) {
                        return i(strAsString2);
                    }
                    throw new DynamicCastException(iz5.a.b(String.class));
                }
                if (i2 != 3) {
                    if (i2 == 4) {
                        ReadableMap readableMapAsMap2 = dynamic.asMap();
                        if (readableMapAsMap2 != null) {
                            return h(readableMapAsMap2, mhVar);
                        }
                        throw new DynamicCastException(iz5.a.b(ReadableMap.class));
                    }
                    throw new UnexpectedException("Unknown argument type: " + dynamic.getType(), null);
                }
                ReadableArray readableArrayAsArray2 = dynamic.asArray();
                if (readableArrayAsArray2 == null) {
                    throw new DynamicCastException(iz5.a.b(ReadableArray.class));
                }
                ArrayList arrayList = readableArrayAsArray2.toArrayList();
                ArrayList arrayList2 = new ArrayList(il0.j0(arrayList, 10));
                for (Object obj : arrayList) {
                    obj.getClass();
                    arrayList2.add((Double) obj);
                }
                double[] dArr = new double[arrayList2.size()];
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    dArr[i] = ((Number) it.next()).doubleValue();
                    i++;
                }
                return g(dArr);
            case 2:
                int i3 = p41.a[dynamic.getType().ordinal()];
                if (i3 == 1) {
                    String strAsString3 = dynamic.asString();
                    yx.w();
                    LocalDate localDateS = yx.s(strAsString3);
                    localDateS.getClass();
                    return localDateS;
                }
                if (i3 == 2) {
                    LocalDate localDateT = yx.t(yx.v(yx.q((long) dynamic.asDouble()), yx.u()));
                    localDateT.getClass();
                    return localDateT;
                }
                throw new UnexpectedException("Unknown argument type: " + dynamic.getType(), null);
            case 3:
                if (dynamic.getType() == ReadableType.Number) {
                    return new yn1(ak4.B(dynamic.asDouble(), bo1.B));
                }
                a2.i(dynamic.getType(), "Expected a number, but received ");
                return null;
            case 4:
                String strAsString4 = dynamic.asString();
                if (strAsString4 != null) {
                    return new File(strAsString4);
                }
                throw new sv1("Cannot convert " + dynamic.getType() + " to File", null);
            case 5:
                URI uriCreate = URI.create(dynamic.asString());
                uriCreate.getClass();
                return uriCreate;
            case 6:
                Path pathK = lo4.k(dynamic.asString(), new String[0]);
                pathK.getClass();
                return pathK;
            case 7:
                ReadableMap readableMapAsMap3 = dynamic.asMap();
                if (readableMapAsMap3 != null) {
                    return new d14(readableMapAsMap3.toHashMap());
                }
                throw new DynamicCastException(iz5.a.b(ReadableMap.class));
            case 8:
                return new URL(dynamic.asString());
            default:
                String strAsString5 = dynamic.asString();
                if (strAsString5 == null || (uri = Uri.parse(strAsString5)) == null) {
                    throw new DynamicCastException(iz5.a.b(Uri.class));
                }
                return uri;
        }
    }
}
