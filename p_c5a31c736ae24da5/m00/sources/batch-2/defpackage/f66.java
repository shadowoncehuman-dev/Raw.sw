package defpackage;

import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.fonts.Font;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import expo.modules.font.FontFaceRecord;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract /* synthetic */ class f66 {
    public static final tl1 a = new tl1(15);
    public static final yk4 b = new yk4(6);
    public static boolean c;

    public static WritableMap A(i16 i16Var) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        Bundle bundle = i16Var.x;
        Bundle bundle2 = i16Var.x;
        if (bundle.getString("collapse_key") != null) {
            writableMapCreateMap.putString("collapseKey", bundle2.getString("collapse_key"));
        }
        if (bundle2.getString("from") != null) {
            writableMapCreateMap.putString("from", bundle2.getString("from"));
        }
        if (bundle2.getString("google.to") != null) {
            writableMapCreateMap.putString("to", bundle2.getString("google.to"));
        }
        if (i16Var.c() != null) {
            writableMapCreateMap.putString("messageId", i16Var.c());
        }
        if (bundle2.getString("message_type") != null) {
            writableMapCreateMap.putString("messageType", bundle2.getString("message_type"));
        }
        if (((np6) i16Var.b()).z > 0) {
            for (Map.Entry entry : ((ok) i16Var.b()).entrySet()) {
                writableMapCreateMap2.putString((String) entry.getKey(), (String) entry.getValue());
            }
        }
        writableMapCreateMap.putMap("data", writableMapCreateMap2);
        writableMapCreateMap.putDouble("ttl", i16Var.h());
        writableMapCreateMap.putDouble("sentTime", i16Var.g());
        writableMapCreateMap.putInt("priority", i16Var.f());
        String string = bundle2.getString("google.original_priority");
        if (string == null) {
            string = bundle2.getString("google.priority");
        }
        writableMapCreateMap.putInt("originalPriority", "high".equals(string) ? 1 : "normal".equals(string) ? 2 : 0);
        if (i16Var.d() != null) {
            h16 h16VarD = i16Var.d();
            WritableMap writableMapCreateMap3 = Arguments.createMap();
            WritableMap writableMapCreateMap4 = Arguments.createMap();
            String str = h16VarD.a;
            if (str != null) {
                writableMapCreateMap3.putString("title", str);
            }
            String str2 = h16VarD.b;
            if (str2 != null) {
                writableMapCreateMap3.putString("titleLocKey", str2);
            }
            String[] strArr = h16VarD.c;
            if (strArr != null) {
                writableMapCreateMap3.putArray("titleLocArgs", Arguments.fromJavaArgs(strArr));
            }
            String str3 = h16VarD.d;
            if (str3 != null) {
                writableMapCreateMap3.putString("body", str3);
            }
            String str4 = h16VarD.e;
            if (str4 != null) {
                writableMapCreateMap3.putString("bodyLocKey", str4);
            }
            String[] strArr2 = h16VarD.f;
            if (strArr2 != null) {
                writableMapCreateMap3.putArray("bodyLocArgs", Arguments.fromJavaArgs(strArr2));
            }
            String str5 = h16VarD.m;
            if (str5 != null) {
                writableMapCreateMap4.putString("channelId", str5);
            }
            String str6 = h16VarD.l;
            if (str6 != null) {
                writableMapCreateMap4.putString("clickAction", str6);
            }
            String str7 = h16VarD.k;
            if (str7 != null) {
                writableMapCreateMap4.putString("color", str7);
            }
            String str8 = h16VarD.g;
            if (str8 != null) {
                writableMapCreateMap4.putString("smallIcon", str8);
            }
            if (h16VarD.a() != null) {
                writableMapCreateMap4.putString("imageUrl", h16VarD.a().toString());
            }
            Uri uri = h16VarD.n;
            if (uri != null) {
                writableMapCreateMap4.putString("link", uri.toString());
            }
            Integer num = h16VarD.r;
            if (num != null) {
                writableMapCreateMap4.putInt("count", num.intValue());
            }
            Integer num2 = h16VarD.p;
            if (num2 != null) {
                writableMapCreateMap4.putInt("priority", num2.intValue());
            }
            String str9 = h16VarD.i;
            if (str9 != null) {
                writableMapCreateMap4.putString("sound", str9);
            }
            String str10 = h16VarD.o;
            if (str10 != null) {
                writableMapCreateMap4.putString("ticker", str10);
            }
            Integer num3 = h16VarD.q;
            if (num3 != null) {
                writableMapCreateMap4.putInt("visibility", num3.intValue());
            }
            writableMapCreateMap3.putMap("android", writableMapCreateMap4);
            writableMapCreateMap.putMap("notification", writableMapCreateMap3);
        }
        return writableMapCreateMap;
    }

    public static final r68 B(sc3 sc3Var, pj6 pj6Var) {
        pj6Var.getClass();
        a51 a51VarK = pj6Var.k();
        if (a51VarK instanceof b85) {
            return r68.C;
        }
        if (t73.d(a51VarK, w17.s)) {
            return r68.A;
        }
        if (!t73.d(a51VarK, w17.t)) {
            return r68.z;
        }
        pj6 pj6VarE = e(pj6Var.g(0), sc3Var.b);
        a51 a51VarK2 = pj6VarE.k();
        if ((a51VarK2 instanceof ab5) || t73.d(a51VarK2, vj6.s)) {
            return r68.B;
        }
        throw pb6.b(pj6VarE);
    }

    public static final void C(int i, int i2, pj6 pj6Var) {
        pj6Var.getClass();
        ArrayList arrayList = new ArrayList();
        int i3 = (~i) & i2;
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(pj6Var.e(i4));
            }
            i3 >>>= 1;
        }
        throw new pe4(pj6Var.a(), arrayList);
    }

    public static final byte[] D(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.duplicate().get(bArr);
        return bArr;
    }

    public static final bq6 E(vn3 vn3Var) {
        vn3Var.getClass();
        ln7 ln7VarD0 = vn3Var.d0();
        if (ln7VarD0 instanceof ab2) {
            return ((ab2) ln7VarD0).z;
        }
        if (ln7VarD0 instanceof bq6) {
            return (bq6) ln7VarD0;
        }
        c82.b();
        return null;
    }

    public static final Object F(long j, Function2 function2, tt0 tt0Var) {
        if (j <= 0) {
            throw new ob7("Timed out immediately", null);
        }
        pb7 pb7Var = new pb7(j, tt0Var);
        qx4.G(pb7Var, true, new dk1(ek8.q(((yd6) pb7Var).C.getContext()).J(pb7Var.D, pb7Var, ((k1) pb7Var).B)));
        return qx4.U(pb7Var, false, pb7Var, function2);
    }

    public static Object a(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() != 0) {
            return creator.createFromParcel(parcel);
        }
        return null;
    }

    public static final void b(sr1 sr1Var) {
        sr1Var.getClass();
        if ((sr1Var instanceof sd3 ? (sd3) sr1Var : null) != null) {
            return;
        }
        a66.m(bv0.e(iz5.a, sr1Var.getClass(), new StringBuilder("This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got ")));
    }

    public static final id3 c(d61 d61Var) {
        d61Var.getClass();
        id3 id3Var = d61Var instanceof id3 ? (id3) d61Var : null;
        if (id3Var != null) {
            return id3Var;
        }
        a66.m(bv0.e(iz5.a, d61Var.getClass(), new StringBuilder("This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got ")));
        return null;
    }

    public static ih4 d(FontFaceRecord fontFaceRecord, md2 md2Var) {
        ByteBuffer byteBufferD = md2Var.d();
        Object next = null;
        l63 l63VarB = byteBufferD != null ? pd2.b(byteBufferD) : null;
        dr1 dr1Var = dr1.x;
        if (l63VarB == null) {
            Font.Builder builderC = md2Var.c();
            Integer weight = fontFaceRecord.getWeight();
            if (weight != null) {
                hh4.q(builderC, weight.intValue());
            }
            String style = fontFaceRecord.getStyle();
            if (style != null) {
                hh4.z(builderC, style.equals("italic") ? 1 : 0);
            }
            Font fontK = l16.k(builderC);
            fontK.getClass();
            return new ih4(fontK, dr1Var);
        }
        if (fontFaceRecord.getWeight() != null) {
            return new ih4(t(byteBufferD, j93.i(fontFaceRecord.getWeight().intValue(), l63VarB), fontFaceRecord.getWeight().intValue(), fontFaceRecord.getStyle()), dr1Var);
        }
        List listC = pd2.c(l63VarB);
        ArrayList arrayList = new ArrayList(il0.j0(listC, 10));
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            arrayList.add(t(byteBufferD, iIntValue, iIntValue, fontFaceRecord.getStyle()));
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            next = it2.next();
            if (it2.hasNext()) {
                int iAbs = Math.abs(jd2.b(jd2.k(jd2.j(next))) - 400);
                do {
                    Object next2 = it2.next();
                    int iAbs2 = Math.abs(jd2.b(jd2.k(jd2.j(next2))) - 400);
                    if (iAbs > iAbs2) {
                        next = next2;
                        iAbs = iAbs2;
                    }
                } while (it2.hasNext());
            }
        }
        next.getClass();
        return new ih4(hh4.e(next), arrayList);
    }

    public static final pj6 e(pj6 pj6Var, yk4 yk4Var) {
        pj6Var.getClass();
        yk4Var.getClass();
        if (!t73.d(pj6Var.k(), vj6.r)) {
            return pj6Var.isInline() ? e(pj6Var.g(0), yk4Var) : pj6Var;
        }
        ej2.n(pj6Var);
        return pj6Var;
    }

    public static void i(int i) {
        if (2 > i || i >= 37) {
            q80.f(d37.l("radix ", i, " was not in valid range "), new l63(2, 36, 1));
        }
    }

    public static y10 j(x10 x10Var, Drawable drawable, int i, int i2) {
        Bitmap bitmap;
        Drawable current = drawable.getCurrent();
        boolean z = false;
        if (current instanceof BitmapDrawable) {
            bitmap = ((BitmapDrawable) current).getBitmap();
        } else if (current instanceof Animatable) {
            bitmap = null;
        } else {
            if (i == Integer.MIN_VALUE && current.getIntrinsicWidth() <= 0) {
                if (Log.isLoggable("DrawableToBitmap", 5)) {
                    Log.w("DrawableToBitmap", "Unable to draw " + current + " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic width");
                }
                bitmap = null;
            } else if (i2 != Integer.MIN_VALUE || current.getIntrinsicHeight() > 0) {
                if (current.getIntrinsicWidth() > 0) {
                    i = current.getIntrinsicWidth();
                }
                if (current.getIntrinsicHeight() > 0) {
                    i2 = current.getIntrinsicHeight();
                }
                Lock lock = qe7.b;
                lock.lock();
                Bitmap bitmapH = x10Var.h(i, i2, Bitmap.Config.ARGB_8888);
                try {
                    Canvas canvas = new Canvas(bitmapH);
                    current.setBounds(0, 0, i, i2);
                    current.draw(canvas);
                    canvas.setBitmap(null);
                    lock.unlock();
                    bitmap = bitmapH;
                } catch (Throwable th) {
                    lock.unlock();
                    throw th;
                }
            } else {
                if (Log.isLoggable("DrawableToBitmap", 5)) {
                    Log.w("DrawableToBitmap", "Unable to draw " + current + " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic height");
                }
                bitmap = null;
            }
            z = true;
        }
        if (!z) {
            x10Var = a;
        }
        return y10.b(x10Var, bitmap);
    }

    public static void k(String str, String str2, Object obj) {
        String strR = r(str);
        if (Log.isLoggable(strR, 3)) {
            Log.d(strR, String.format(str2, obj));
        }
    }

    public static void l(String str, String str2, Exception exc) {
        String strR = r(str);
        if (Log.isLoggable(strR, 6)) {
            Log.e(strR, str2, exc);
        }
    }

    public static boolean m(char c2, char c3, boolean z) {
        if (c2 == c3) {
            return true;
        }
        if (!z) {
            return false;
        }
        char upperCase = Character.toUpperCase(c2);
        char upperCase2 = Character.toUpperCase(c3);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static final int n(Cursor cursor, String str) {
        String strK0;
        cursor.getClass();
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex < 0) {
            columnIndex = cursor.getColumnIndex("`" + str + '`');
            if (columnIndex < 0) {
                if (Build.VERSION.SDK_INT <= 25 && str.length() != 0) {
                    String[] columnNames = cursor.getColumnNames();
                    columnNames.getClass();
                    String strConcat = ".".concat(str);
                    String strI = d37.i('`', ".", str);
                    int length = columnNames.length;
                    int i = 0;
                    int i2 = 0;
                    while (true) {
                        if (i2 < length) {
                            String str2 = columnNames[i2];
                            int i3 = i + 1;
                            if (str2.length() < str.length() + 2 || !(u17.a0(str2, strConcat, false) || (str2.charAt(0) == '`' && u17.a0(str2, strI, false)))) {
                                i2++;
                                i = i3;
                            } else {
                                columnIndex = i;
                            }
                        } else {
                            columnIndex = -1;
                        }
                    }
                } else {
                    columnIndex = -1;
                }
            }
        }
        if (columnIndex >= 0) {
            return columnIndex;
        }
        try {
            String[] columnNames2 = cursor.getColumnNames();
            columnNames2.getClass();
            strK0 = zk.k0(columnNames2, null, null, null, null, 63);
        } catch (Exception e) {
            Log.d("RoomCursorUtil", "Cannot collect column names for debug purposes", e);
            strK0 = "unknown";
        }
        p70.s(pa3.l("column '", str, "' does not exist. Available columns: ", strK0));
        return 0;
    }

    public static final String o(tk2 tk2Var) {
        vi4 vi4Var;
        fb0 fb0VarP = gn3.A(tk2Var) ? p(tk2Var) : null;
        if (fb0VarP != null) {
            fb0 fb0VarI = af1.i(fb0VarP);
            if (fb0VarI instanceof rd5) {
                gn3.A(fb0VarI);
                fb0 fb0VarB = af1.b(af1.i(fb0VarI), qc.L);
                if (fb0VarB != null && (vi4Var = (vi4) k70.a.get(af1.g(fb0VarB))) != null) {
                    return vi4Var.b();
                }
            } else if (fb0VarI instanceof wp6) {
                int i = i70.l;
                LinkedHashMap linkedHashMap = au6.i;
                String strM = zj4.m((wp6) fb0VarI);
                vi4 vi4Var2 = strM == null ? null : (vi4) linkedHashMap.get(strM);
                if (vi4Var2 != null) {
                    return vi4Var2.b();
                }
            }
        }
        return null;
    }

    public static final fb0 p(fb0 fb0Var) {
        fb0Var.getClass();
        if (!au6.j.contains(fb0Var.getName()) && !k70.d.contains(af1.i(fb0Var).getName())) {
            return null;
        }
        if ((fb0Var instanceof rd5) || (fb0Var instanceof ld5)) {
            return af1.b(fb0Var, di3.b0);
        }
        if (fb0Var instanceof wp6) {
            return af1.b(fb0Var, st6.y);
        }
        return null;
    }

    public static final fb0 q(fb0 fb0Var) {
        fb0Var.getClass();
        fb0 fb0VarP = p(fb0Var);
        if (fb0VarP != null) {
            return fb0VarP;
        }
        int i = j70.l;
        vi4 name = fb0Var.getName();
        name.getClass();
        if (au6.e.contains(name)) {
            return af1.b(fb0Var, st6.z);
        }
        return null;
    }

    public static String r(String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            return "TRuntime.".concat(str);
        }
        String strConcat = "TRuntime.".concat(str);
        return strConcat.length() > 23 ? strConcat.substring(0, 23) : strConcat;
    }

    public static final boolean s(if4 if4Var, fb0 fb0Var) {
        if4Var.getClass();
        fb0Var.getClass();
        f51 f51VarH = fb0Var.h();
        f51VarH.getClass();
        bq6 bq6VarZ = ((if4) f51VarH).Z();
        bq6VarZ.getClass();
        for (if4 if4VarJ = ye1.j(if4Var); if4VarJ != null; if4VarJ = ye1.j(if4VarJ)) {
            if (!(if4VarJ instanceof bp3)) {
                bq6 bq6VarZ2 = if4VarJ.Z();
                if (bq6VarZ2 == null) {
                    jf4.m("Argument for @NotNull parameter '%s' of %s.%s must not be null", new Object[]{"subtype", "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckingProcedure", "findCorrespondingSupertype"});
                    return false;
                }
                ArrayDeque arrayDeque = new ArrayDeque();
                ln7 ln7VarH = null;
                arrayDeque.add(new b37(bq6VarZ2, null));
                eh7 eh7VarL = bq6VarZ.L();
                while (!arrayDeque.isEmpty()) {
                    b37 b37Var = (b37) arrayDeque.poll();
                    vn3 vn3VarF = b37Var.a;
                    eh7 eh7VarL2 = vn3VarF.L();
                    if (eh7VarL2 == null) {
                        to.b(3);
                        throw null;
                    }
                    if (eh7VarL == null) {
                        to.b(4);
                        throw null;
                    }
                    if (eh7VarL2.equals(eh7VarL)) {
                        boolean zN = vn3VarF.N();
                        for (b37 b37Var2 = b37Var.b; b37Var2 != null; b37Var2 = b37Var2.b) {
                            vn3 vn3Var = b37Var2.a;
                            List listZ = vn3Var.z();
                            fs7 fs7Var = fs7.z;
                            ta4 ta4Var = gh7.b;
                            if (listZ != null && listZ.isEmpty()) {
                                vn3VarF = new ji7(ta4Var.j(vn3Var.L(), vn3Var.z())).f(vn3VarF, fs7Var);
                                break;
                            }
                            Iterator it = listZ.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    vn3VarF = new ji7(ta4Var.j(vn3Var.L(), vn3Var.z())).f(vn3VarF, fs7Var);
                                    break;
                                }
                                if (((ei7) it.next()).a() != fs7Var) {
                                    vn3VarF = (vn3) t73.a(new ji7(j93.a0(ta4Var.j(vn3Var.L(), vn3Var.z()))).f(vn3VarF, fs7Var)).b;
                                    break;
                                }
                            }
                            zN = zN || vn3Var.N();
                        }
                        eh7 eh7VarL3 = vn3VarF.L();
                        if (eh7VarL3 == null) {
                            to.b(3);
                            throw null;
                        }
                        if (eh7VarL3.equals(eh7VarL)) {
                            ln7VarH = oi7.h(vn3VarF, zN);
                            break;
                        }
                        throw new AssertionError("Type constructors should be equals!\nsubstitutedSuperType: " + vl8.f(eh7VarL3) + ", \n\nsupertype: " + vl8.f(eh7VarL) + " \n" + eh7VarL3.equals(eh7VarL));
                    }
                    for (vn3 vn3Var2 : eh7VarL2.b()) {
                        vn3Var2.getClass();
                        arrayDeque.add(new b37(vn3Var2, b37Var));
                    }
                }
                if (ln7VarH != null) {
                    return !gn3.A(if4VarJ);
                }
            }
        }
        return false;
    }

    public static Font t(ByteBuffer byteBuffer, int i, int i2, String str) {
        Font.Builder builderF = jd2.f(hh4.d(jd2.h(byteBuffer), "'wght' " + i), i2);
        builderF.getClass();
        if (str != null) {
            jd2.t(builderF, str.equals("italic") ? 1 : 0);
        }
        Font fontI = jd2.i(builderF);
        fontI.getClass();
        return fontI;
    }

    public static boolean u(char c2) {
        return Character.isWhitespace(c2) || Character.isSpaceChar(c2);
    }

    public static final bq6 v(vn3 vn3Var) {
        vn3Var.getClass();
        ln7 ln7VarD0 = vn3Var.d0();
        if (ln7VarD0 instanceof ab2) {
            return ((ab2) ln7VarD0).y;
        }
        if (ln7VarD0 instanceof bq6) {
            return (bq6) ln7VarD0;
        }
        c82.b();
        return null;
    }

    public abstract boolean f(t2 t2Var, c2 c2Var, c2 c2Var2);

    public abstract boolean g(t2 t2Var, Object obj, Object obj2);

    public abstract boolean h(t2 t2Var, r2 r2Var, r2 r2Var2);

    public abstract void y(r2 r2Var, r2 r2Var2);

    public abstract void z(r2 r2Var, Thread thread);

    public void x(t00 t00Var) {
    }

    public void w(int i, CharSequence charSequence) {
    }
}
