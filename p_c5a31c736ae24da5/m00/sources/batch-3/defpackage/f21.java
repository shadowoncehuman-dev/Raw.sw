package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.os.Looper;
import android.util.Log;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f21 implements fs6, l23, jb {
    public static final f21 A;
    public static final f21 z;
    public final /* synthetic */ int x;
    public boolean y;

    static {
        int i = 2;
        z = new f21(i, true);
        A = new f21(i, false);
    }

    public f21(to toVar, nv4 nv4Var) throws mv4 {
        this.x = 3;
        int i = nv4Var.a;
        ByteBuffer byteBuffer = nv4Var.b;
        t78.g(i == 6 || i == 3);
        int iMin = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[iMin];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        be0 be0Var = new be0(bArr, iMin);
        toVar.getClass();
        if (be0Var.h()) {
            this.y = false;
            return;
        }
        int i2 = be0Var.i(2);
        if (!be0Var.h()) {
            this.y = true;
            return;
        }
        if (i2 != 3 && i2 != 0) {
            be0Var.h();
        }
        be0Var.s();
        throw new mv4();
    }

    public static int f(ArrayList arrayList, int i, q96 q96Var) {
        int i2 = 0;
        if (i < 0) {
            return 0;
        }
        Object obj = arrayList.get(i);
        o96 o96Var = ((s96) q96Var).b;
        if (obj != o96Var) {
            return -1;
        }
        Iterator it = o96Var.a().iterator();
        while (it.hasNext()) {
            if (((s96) it.next()) == q96Var) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public static ArrayList h(e90 e90Var) {
        ArrayList arrayList = new ArrayList();
        while (!e90Var.x()) {
            String str = (String) ((z40) e90Var).c;
            String strSubstring = null;
            if (!e90Var.x()) {
                int i = ((z40) e90Var).a;
                char cCharAt = str.charAt(i);
                if ((cCharAt < 'A' || cCharAt > 'Z') && (cCharAt < 'a' || cCharAt > 'z')) {
                    ((z40) e90Var).a = i;
                } else {
                    int iH = e90Var.h();
                    while (true) {
                        if ((iH < 65 || iH > 90) && (iH < 97 || iH > 122)) {
                            break;
                        }
                        iH = e90Var.h();
                    }
                    strSubstring = str.substring(i, ((z40) e90Var).a);
                }
            }
            if (strSubstring == null) {
                break;
            }
            try {
                arrayList.add(f90.valueOf(strSubstring));
            } catch (IllegalArgumentException unused) {
            }
            if (!e90Var.Q()) {
                break;
            }
        }
        return arrayList;
    }

    public static boolean k(p90 p90Var, int i, ArrayList arrayList, int i2, q96 q96Var) {
        q90 q90Var = (q90) p90Var.a.get(i);
        if (!o(q90Var, q96Var)) {
            return false;
        }
        int i3 = q90Var.a;
        if (i3 == 1) {
            if (i != 0) {
                while (i2 >= 0) {
                    if (!n(p90Var, i - 1, arrayList, i2)) {
                        i2--;
                    }
                }
                return false;
            }
            return true;
        }
        if (i3 == 2) {
            return n(p90Var, i - 1, arrayList, i2);
        }
        int iF = f(arrayList, i2, q96Var);
        if (iF <= 0) {
            return false;
        }
        return k(p90Var, i - 1, arrayList, i2, (q96) ((s96) q96Var).b.a().get(iF - 1));
    }

    public static boolean l(p90 p90Var, q96 q96Var) {
        ArrayList arrayList = new ArrayList();
        Object obj = ((s96) q96Var).b;
        while (true) {
            if (obj == null) {
                break;
            }
            arrayList.add(0, obj);
            obj = ((s96) obj).b;
        }
        int size = arrayList.size() - 1;
        ArrayList arrayList2 = p90Var.a;
        int size2 = arrayList2 == null ? 0 : arrayList2.size();
        ArrayList arrayList3 = p90Var.a;
        if (size2 == 1) {
            return o((q90) arrayList3.get(0), q96Var);
        }
        return k(p90Var, (arrayList3 != null ? arrayList3.size() : 0) - 1, arrayList, size, q96Var);
    }

    public static boolean n(p90 p90Var, int i, ArrayList arrayList, int i2) {
        q90 q90Var = (q90) p90Var.a.get(i);
        q96 q96Var = (q96) arrayList.get(i2);
        if (!o(q90Var, q96Var)) {
            return false;
        }
        int i3 = q90Var.a;
        if (i3 == 1) {
            if (i != 0) {
                while (i2 > 0) {
                    i2--;
                    if (n(p90Var, i - 1, arrayList, i2)) {
                    }
                }
                return false;
            }
            return true;
        }
        if (i3 == 2) {
            return n(p90Var, i - 1, arrayList, i2 - 1);
        }
        int iF = f(arrayList, i2, q96Var);
        if (iF <= 0) {
            return false;
        }
        return k(p90Var, i - 1, arrayList, i2, (q96) ((s96) q96Var).b.a().get(iF - 1));
    }

    public static boolean o(q90 q90Var, q96 q96Var) {
        ArrayList arrayList;
        String str = q90Var.b;
        if (str != null && !str.equals(q96Var.o().toLowerCase(Locale.US))) {
            return false;
        }
        ArrayList<d90> arrayList2 = q90Var.c;
        if (arrayList2 != null) {
            for (d90 d90Var : arrayList2) {
                String str2 = d90Var.a;
                String str3 = d90Var.c;
                if (str2.equals("id")) {
                    if (!str3.equals(q96Var.c)) {
                        return false;
                    }
                } else if (!str2.equals("class") || (arrayList = q96Var.g) == null || !arrayList.contains(str3)) {
                    return false;
                }
            }
        }
        ArrayList arrayList3 = q90Var.d;
        if (arrayList3 == null) {
            return true;
        }
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            if (!((g90) it.next()).a(q96Var)) {
                return false;
            }
        }
        return true;
    }

    public String a() {
        return "SimpleImageTranscoder";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public sw b(or1 or1Var, ya4 ya4Var, u66 u66Var, k36 k36Var, ColorSpace colorSpace) throws Throwable {
        Matrix matrix;
        Bitmap bitmap;
        Throwable th;
        OutOfMemoryError e;
        sz2 sz2Var;
        Object obj;
        Integer num = 85;
        or1Var.getClass();
        u66 u66Var2 = u66Var == null ? u66.b : u66Var;
        int iO = !this.y ? 1 : q23.o(u66Var2, k36Var, or1Var, 2048);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = iO;
        if (colorSpace != null && Build.VERSION.SDK_INT >= 26) {
            ja1.q(options, colorSpace);
        }
        try {
            Matrix matrix2 = null;
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(or1Var.w(), null, options);
            if (bitmapDecodeStream == null) {
                g12.g("SimpleImageTranscoder", "Couldn't decode the EncodedImage InputStream ! ");
                or1Var.m0();
                sz2 sz2Var2 = or1Var.y;
                sz2Var2.getClass();
                return new sw(2, sz2Var2);
            }
            f33 f33Var = kc3.a;
            or1Var.m0();
            if (f33Var.contains(Integer.valueOf(or1Var.A))) {
                int iA = kc3.a(u66Var2, or1Var);
                Matrix matrix3 = new Matrix();
                if (iA == 2) {
                    matrix3.setScale(-1.0f, 1.0f);
                    matrix = matrix3;
                    bitmap = matrix3;
                } else if (iA == 7) {
                    matrix3.setRotate(-90.0f);
                    matrix3.postScale(-1.0f, 1.0f);
                    matrix = matrix3;
                    bitmap = matrix3;
                } else if (iA != 4) {
                    obj = matrix3;
                    if (iA != 5) {
                        matrix = matrix2;
                        bitmap = obj;
                    } else {
                        matrix3.setRotate(90.0f);
                        matrix3.postScale(-1.0f, 1.0f);
                        matrix = matrix3;
                        bitmap = matrix3;
                    }
                } else {
                    matrix3.setRotate(180.0f);
                    matrix3.postScale(-1.0f, 1.0f);
                    matrix = matrix3;
                    bitmap = matrix3;
                }
            } else {
                int iB = kc3.b(u66Var2, or1Var);
                obj = u66Var2;
                if (iB != 0) {
                    matrix2 = new Matrix();
                    matrix2.setRotate(iB);
                    obj = u66Var2;
                }
                matrix = matrix2;
                bitmap = obj;
            }
            try {
                if (matrix != null) {
                    try {
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeStream, 0, 0, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight(), matrix, false);
                        bitmapCreateBitmap.getClass();
                        bitmap = bitmapCreateBitmap;
                    } catch (OutOfMemoryError e2) {
                        e = e2;
                        bitmap = bitmapDecodeStream;
                        g12.h("SimpleImageTranscoder", "Out-Of-Memory during transcode", e);
                        or1Var.m0();
                        sz2 sz2Var3 = or1Var.y;
                        sz2Var3.getClass();
                        sw swVar = new sw(2, sz2Var3);
                        bitmap.recycle();
                        bitmapDecodeStream.recycle();
                        return swVar;
                    } catch (Throwable th2) {
                        th = th2;
                        bitmap = bitmapDecodeStream;
                        bitmap.recycle();
                        bitmapDecodeStream.recycle();
                        throw th;
                    }
                } else {
                    bitmap = bitmapDecodeStream;
                }
                try {
                    Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
                    bitmap.compress(compressFormat, num.intValue(), ya4Var);
                    int i = iO > 1 ? 0 : 1;
                    int i2 = xp6.a[compressFormat.ordinal()];
                    if (i2 == 1) {
                        sz2Var = i91.a;
                    } else if (i2 != 2) {
                        sz2Var = i2 != 3 ? i91.a : i91.f;
                    } else {
                        sz2Var = i91.b;
                    }
                    sw swVar2 = new sw(i, sz2Var);
                    bitmap.recycle();
                    bitmapDecodeStream.recycle();
                    return swVar2;
                } catch (OutOfMemoryError e3) {
                    e = e3;
                    g12.h("SimpleImageTranscoder", "Out-Of-Memory during transcode", e);
                    or1Var.m0();
                    sz2 sz2Var4 = or1Var.y;
                    sz2Var4.getClass();
                    sw swVar3 = new sw(2, sz2Var4);
                    bitmap.recycle();
                    bitmapDecodeStream.recycle();
                    return swVar3;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (OutOfMemoryError e4) {
            g12.h("SimpleImageTranscoder", "Out-Of-Memory during transcode", e4);
            or1Var.m0();
            sz2 sz2Var5 = or1Var.y;
            sz2Var5.getClass();
            return new sw(2, sz2Var5);
        }
    }

    public boolean c(sz2 sz2Var) {
        sz2Var.getClass();
        return sz2Var == i91.k || sz2Var == i91.a;
    }

    public boolean d(or1 or1Var, u66 u66Var, k36 k36Var) {
        or1Var.getClass();
        if (u66Var == null) {
            u66Var = u66.b;
        }
        return this.y && q23.o(u66Var, k36Var, or1Var, 2048) > 1;
    }

    public void e(sz2 sz2Var) {
        sz2Var.getClass();
    }

    public void g(o90 o90Var, e90 e90Var) throws c90 {
        int iIntValue;
        char cCharAt;
        int iF0;
        String strH0 = e90Var.h0();
        e90Var.R();
        if (strH0 == null) {
            throw new c90("Invalid '@' rule");
        }
        int i = 0;
        if (!this.y && strH0.equals("media")) {
            ArrayList arrayListH = h(e90Var);
            if (!e90Var.t('{')) {
                throw new c90("Invalid @media rule: missing rule set");
            }
            e90Var.R();
            Iterator it = arrayListH.iterator();
            while (true) {
                if (!it.hasNext()) {
                    j(e90Var);
                    break;
                }
                f90 f90Var = (f90) it.next();
                if (f90Var == f90.x || f90Var == f90.y) {
                    this.y = true;
                    o90Var.c(j(e90Var));
                    this.y = false;
                    break;
                }
            }
            if (!e90Var.x() && !e90Var.t('}')) {
                throw new c90("Invalid @media rule: expected '}' at end of rule set");
            }
        } else if (this.y || !strH0.equals("import")) {
            Log.w("CSSParser", "Ignoring @" + strH0 + " rule");
            while (!e90Var.x() && ((iIntValue = e90Var.C().intValue()) != 59 || i != 0)) {
                if (iIntValue != 123) {
                    if (iIntValue == 125 && i > 0 && (i = i - 1) == 0) {
                        break;
                    }
                } else {
                    i++;
                }
            }
        } else {
            String strG0 = null;
            if (!e90Var.x()) {
                int i2 = ((z40) e90Var).a;
                if (e90Var.u("url(")) {
                    e90Var.R();
                    String strG1 = e90Var.g0();
                    if (strG1 == null) {
                        String str = (String) ((z40) e90Var).c;
                        StringBuilder sb = new StringBuilder();
                        while (!e90Var.x() && (cCharAt = str.charAt(((z40) e90Var).a)) != '\'' && cCharAt != '\"' && cCharAt != '(' && cCharAt != ')' && !z40.A(cCharAt) && !Character.isISOControl((int) cCharAt)) {
                            ((z40) e90Var).a++;
                            if (cCharAt == '\\') {
                                if (!e90Var.x()) {
                                    int i3 = ((z40) e90Var).a;
                                    ((z40) e90Var).a = i3 + 1;
                                    cCharAt = str.charAt(i3);
                                    if (cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\f') {
                                        int iF1 = e90.f0(cCharAt);
                                        if (iF1 != -1) {
                                            for (int i4 = 1; i4 <= 5 && !e90Var.x() && (iF0 = e90.f0(str.charAt(((z40) e90Var).a))) != -1; i4++) {
                                                ((z40) e90Var).a++;
                                                iF1 = (iF1 * 16) + iF0;
                                            }
                                            sb.append((char) iF1);
                                        }
                                    }
                                }
                            }
                            sb.append(cCharAt);
                        }
                        strG1 = sb.length() == 0 ? null : sb.toString();
                    }
                    if (strG1 == null) {
                        ((z40) e90Var).a = i2;
                    } else {
                        e90Var.R();
                        if (e90Var.x() || e90Var.u(")")) {
                            strG0 = strG1;
                        } else {
                            ((z40) e90Var).a = i2;
                        }
                    }
                }
            }
            if (strG0 == null) {
                strG0 = e90Var.g0();
            }
            if (strG0 == null) {
                throw new c90("Invalid @import rule: expected string or url()");
            }
            e90Var.R();
            h(e90Var);
            if (!e90Var.x() && !e90Var.t(';')) {
                throw new c90("Invalid @media rule: expected '}' at end of rule set");
            }
        }
        e90Var.R();
    }

    public boolean i(o90 o90Var, e90 e90Var) throws c90 {
        ArrayList<p90> arrayListI0 = e90Var.i0();
        if (arrayListI0 == null || arrayListI0.isEmpty()) {
            return false;
        }
        if (!e90Var.t('{')) {
            throw new c90("Malformed rule block: expected '{'");
        }
        e90Var.R();
        k96 k96Var = new k96();
        do {
            String strH0 = e90Var.h0();
            e90Var.R();
            if (!e90Var.t(':')) {
                throw new c90("Expected ':'");
            }
            e90Var.R();
            String str = (String) ((z40) e90Var).c;
            String strSubstring = null;
            if (!e90Var.x()) {
                int i = ((z40) e90Var).a;
                int iCharAt = str.charAt(i);
                int i2 = i;
                while (iCharAt != -1 && iCharAt != 59 && iCharAt != 125 && iCharAt != 33 && iCharAt != 10 && iCharAt != 13) {
                    if (!z40.A(iCharAt)) {
                        i2 = ((z40) e90Var).a + 1;
                    }
                    iCharAt = e90Var.h();
                }
                if (((z40) e90Var).a > i) {
                    strSubstring = str.substring(i, i2);
                } else {
                    ((z40) e90Var).a = i;
                }
            }
            if (strSubstring == null) {
                throw new c90("Expected property value");
            }
            e90Var.R();
            if (e90Var.t('!')) {
                e90Var.R();
                if (!e90Var.u("important")) {
                    throw new c90("Malformed rule set: found unexpected '!'");
                }
                e90Var.R();
            }
            e90Var.t(';');
            eb6.D(k96Var, strH0, strSubstring);
            e90Var.R();
            if (e90Var.x()) {
                break;
            }
        } while (!e90Var.t('}'));
        e90Var.R();
        for (p90 p90Var : arrayListI0) {
            n90 n90Var = new n90();
            n90Var.a = p90Var;
            n90Var.b = k96Var;
            o90Var.a(n90Var);
        }
        return true;
    }

    public o90 j(e90 e90Var) {
        o90 o90Var = new o90();
        while (!e90Var.x()) {
            try {
                if (!e90Var.u("<!--") && !e90Var.u("-->")) {
                    if (!e90Var.t('@')) {
                        if (!i(o90Var, e90Var)) {
                            break;
                        }
                    } else {
                        g(o90Var, e90Var);
                    }
                }
            } catch (c90 e) {
                Log.e("CSSParser", "CSS parser terminated early due to error: " + e.getMessage());
                return o90Var;
            }
        }
        return o90Var;
    }

    @Override // defpackage.jb
    public ib m(fk6 fk6Var, Rect rect) {
        return new ib(new s9(14), fk6Var, rect, this.y);
    }

    public void p(boolean z2) {
        if (this.y == z2) {
            return;
        }
        this.y = z2;
    }

    public String toString() {
        switch (this.x) {
            case 2:
                return bv0.k(new StringBuilder("IncorrectFragmentation{expected="), !this.y, "}");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ f21(int i, boolean z2) {
        this.x = i;
        this.y = z2;
    }

    public f21(Context context, Looper looper, j57 j57Var) {
        this.x = 9;
        new yk4(context.getApplicationContext());
        j57Var.a(looper, null);
        j57Var.a(Looper.getMainLooper(), null);
    }

    public /* synthetic */ f21(int i) {
        this.x = i;
    }
}
