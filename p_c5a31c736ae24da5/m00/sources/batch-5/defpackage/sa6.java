package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.Surface;
import android.view.View;
import com.testranker.android.R;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Stack;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sa6 implements kc, uc, vn0 {
    public static HashSet E;
    public Object A;
    public Object B;
    public Object C;
    public Object D;
    public final /* synthetic */ int x;
    public Object y;
    public Object z;

    public sa6(kn0 kn0Var, vn0 vn0Var) {
        this.x = 12;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        Set<xd1> set = kn0Var.c;
        Set set2 = kn0Var.g;
        for (xd1 xd1Var : set) {
            int i = xd1Var.c;
            int i2 = xd1Var.b;
            boolean z = i == 0;
            nh5 nh5Var = xd1Var.a;
            if (z) {
                if (i2 == 2) {
                    hashSet4.add(nh5Var);
                } else {
                    hashSet.add(nh5Var);
                }
            } else if (i == 2) {
                hashSet3.add(nh5Var);
            } else if (i2 == 2) {
                hashSet5.add(nh5Var);
            } else {
                hashSet2.add(nh5Var);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(nh5.a(gh5.class));
        }
        this.y = Collections.unmodifiableSet(hashSet);
        this.z = Collections.unmodifiableSet(hashSet2);
        Collections.unmodifiableSet(hashSet3);
        this.A = Collections.unmodifiableSet(hashSet4);
        this.B = Collections.unmodifiableSet(hashSet5);
        this.C = set2;
        this.D = vn0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        if (r7 != 9) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Matrix B(k86 r9, k86 r10, defpackage.ta5 r11) {
        /*
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            if (r11 == 0) goto L8a
            sa5 r1 = r11.a
            if (r1 != 0) goto Ld
            goto L8a
        Ld:
            float r2 = r9.c
            float r3 = r10.c
            float r2 = r2 / r3
            float r3 = r9.d
            float r4 = r10.d
            float r3 = r3 / r4
            float r4 = r10.a
            float r4 = -r4
            float r5 = r10.b
            float r5 = -r5
            ta5 r6 = defpackage.ta5.c
            boolean r6 = r11.equals(r6)
            if (r6 == 0) goto L33
            float r10 = r9.a
            float r9 = r9.b
            r0.preTranslate(r10, r9)
            r0.preScale(r2, r3)
            r0.preTranslate(r4, r5)
            return r0
        L33:
            int r11 = r11.b
            r6 = 2
            if (r11 != r6) goto L3d
            float r11 = java.lang.Math.max(r2, r3)
            goto L41
        L3d:
            float r11 = java.lang.Math.min(r2, r3)
        L41:
            float r2 = r9.c
            float r2 = r2 / r11
            float r3 = r9.d
            float r3 = r3 / r11
            int r7 = r1.ordinal()
            r8 = 1073741824(0x40000000, float:2.0)
            if (r7 == r6) goto L66
            r6 = 3
            if (r7 == r6) goto L61
            r6 = 5
            if (r7 == r6) goto L66
            r6 = 6
            if (r7 == r6) goto L61
            r6 = 8
            if (r7 == r6) goto L66
            r6 = 9
            if (r7 == r6) goto L61
            goto L6b
        L61:
            float r6 = r10.c
            float r6 = r6 - r2
        L64:
            float r4 = r4 - r6
            goto L6b
        L66:
            float r6 = r10.c
            float r6 = r6 - r2
            float r6 = r6 / r8
            goto L64
        L6b:
            int r1 = r1.ordinal()
            switch(r1) {
                case 4: goto L78;
                case 5: goto L78;
                case 6: goto L78;
                case 7: goto L73;
                case 8: goto L73;
                case 9: goto L73;
                default: goto L72;
            }
        L72:
            goto L7d
        L73:
            float r10 = r10.d
            float r10 = r10 - r3
        L76:
            float r5 = r5 - r10
            goto L7d
        L78:
            float r10 = r10.d
            float r10 = r10 - r3
            float r10 = r10 / r8
            goto L76
        L7d:
            float r10 = r9.a
            float r9 = r9.b
            r0.preTranslate(r10, r9)
            r0.preScale(r11, r11)
            r0.preTranslate(r4, r5)
        L8a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sa6.B(k86, k86, ta5):android.graphics.Matrix");
    }

    public static Typeface F(String str, Integer num, int i) {
        int i2;
        boolean z = i == 2;
        if (num.intValue() > 500) {
            i2 = z ? 3 : 1;
        } else {
            i2 = z ? 2 : 0;
        }
        str.getClass();
        switch (str) {
            case "sans-serif":
                return Typeface.create(Typeface.SANS_SERIF, i2);
            case "monospace":
                return Typeface.create(Typeface.MONOSPACE, i2);
            case "fantasy":
                return Typeface.create(Typeface.SANS_SERIF, i2);
            case "serif":
                return Typeface.create(Typeface.SERIF, i2);
            case "cursive":
                return Typeface.create(Typeface.SANS_SERIF, i2);
            default:
                return null;
        }
    }

    public static int G(float f, int i) {
        int i2 = 255;
        int iRound = Math.round(((i >> 24) & 255) * f);
        if (iRound < 0) {
            i2 = 0;
        } else if (iRound <= 255) {
            i2 = iRound;
        }
        return (i2 << 24) | (i & 16777215);
    }

    public static void G0(qa6 qa6Var, boolean z, t96 t96Var) {
        int i;
        k96 k96Var = qa6Var.a;
        float fFloatValue = (z ? k96Var.z : k96Var.B).floatValue();
        if (t96Var instanceof n86) {
            i = ((n86) t96Var).x;
        } else if (!(t96Var instanceof o86)) {
            return;
        } else {
            i = qa6Var.a.H.x;
        }
        int iG = G(fFloatValue, i);
        if (z) {
            qa6Var.d.setColor(iG);
        } else {
            qa6Var.e.setColor(iG);
        }
    }

    public static ColorStateList H(Context context, int i) {
        int iC = y97.c(context, R.attr.colorControlHighlight);
        int iB = y97.b(context, R.attr.colorButtonNormal);
        int[] iArr = y97.b;
        int[] iArr2 = y97.d;
        int iC2 = dm0.c(iC, i);
        return new ColorStateList(new int[][]{iArr, iArr2, y97.c, y97.f}, new int[]{iB, iC2, dm0.c(iC, i), i});
    }

    public static void H0(Drawable drawable, int i, PorterDuff.Mode mode) {
        Drawable drawableMutate = drawable.mutate();
        if (mode == null) {
            mode = tf.b;
        }
        drawableMutate.setColorFilter(tf.c(i, mode));
    }

    public static void N(String str, Object... objArr) {
        Log.e("SVGAndroidRenderer", String.format(str, objArr));
    }

    public static void Q(r86 r86Var, String str) {
        q96 q96VarE = ((s96) r86Var).a.e(str);
        if (q96VarE == null) {
            Log.w("SVGAndroidRenderer", "Gradient reference '" + str + "' not found");
            return;
        }
        if (!(q96VarE instanceof r86)) {
            N("Gradient href attributes must point to other gradient elements", new Object[0]);
            return;
        }
        if (q96VarE == r86Var) {
            N("Circular reference in gradient href attribute '%s'", str);
            return;
        }
        r86 r86Var2 = (r86) q96VarE;
        if (r86Var.i == null) {
            r86Var.i = r86Var2.i;
        }
        if (r86Var.j == null) {
            r86Var.j = r86Var2.j;
        }
        if (r86Var.k == 0) {
            r86Var.k = r86Var2.k;
        }
        if (r86Var.h.isEmpty()) {
            r86Var.h = r86Var2.h;
        }
        try {
            if (r86Var instanceof r96) {
                r96 r96Var = (r96) r86Var;
                r96 r96Var2 = (r96) q96VarE;
                if (r96Var.m == null) {
                    r96Var.m = r96Var2.m;
                }
                if (r96Var.n == null) {
                    r96Var.n = r96Var2.n;
                }
                if (r96Var.o == null) {
                    r96Var.o = r96Var2.o;
                }
                if (r96Var.p == null) {
                    r96Var.p = r96Var2.p;
                }
            } else {
                R((v96) r86Var, (v96) q96VarE);
            }
        } catch (ClassCastException unused) {
        }
        String str2 = r86Var2.l;
        if (str2 != null) {
            Q(r86Var, str2);
        }
    }

    public static void R(v96 v96Var, v96 v96Var2) {
        if (v96Var.m == null) {
            v96Var.m = v96Var2.m;
        }
        if (v96Var.n == null) {
            v96Var.n = v96Var2.n;
        }
        if (v96Var.o == null) {
            v96Var.o = v96Var2.o;
        }
        if (v96Var.p == null) {
            v96Var.p = v96Var2.p;
        }
        if (v96Var.q == null) {
            v96Var.q = v96Var2.q;
        }
    }

    public static void S(e96 e96Var, String str) {
        q96 q96VarE = ((s96) e96Var).a.e(str);
        if (q96VarE == null) {
            Log.w("SVGAndroidRenderer", "Pattern reference '" + str + "' not found");
            return;
        }
        if (!(q96VarE instanceof e96)) {
            N("Pattern href attributes must point to other pattern elements", new Object[0]);
            return;
        }
        if (q96VarE == e96Var) {
            N("Circular reference in pattern href attribute '%s'", str);
            return;
        }
        e96 e96Var2 = (e96) q96VarE;
        if (e96Var.p == null) {
            e96Var.p = e96Var2.p;
        }
        if (e96Var.q == null) {
            e96Var.q = e96Var2.q;
        }
        if (e96Var.r == null) {
            e96Var.r = e96Var2.r;
        }
        if (e96Var.s == null) {
            e96Var.s = e96Var2.s;
        }
        if (e96Var.t == null) {
            e96Var.t = e96Var2.t;
        }
        if (e96Var.u == null) {
            e96Var.u = e96Var2.u;
        }
        if (e96Var.v == null) {
            e96Var.v = e96Var2.v;
        }
        if (((n96) e96Var).i.isEmpty()) {
            ((n96) e96Var).i = ((n96) e96Var2).i;
        }
        if (((w96) e96Var).o == null) {
            ((w96) e96Var).o = ((w96) e96Var2).o;
        }
        if (((u96) e96Var).n == null) {
            ((u96) e96Var).n = ((u96) e96Var2).n;
        }
        String str2 = e96Var2.w;
        if (str2 != null) {
            S(e96Var, str2);
        }
    }

    public static /* synthetic */ List U(sa6 sa6Var, jg5 jg5Var, la4 la4Var, Boolean bool, boolean z, int i) {
        boolean z2 = (i & 4) == 0;
        if ((i & 16) != 0) {
            bool = null;
        }
        return sa6Var.T(jg5Var, la4Var, z2, false, bool, (i & 32) != 0 ? false : z);
    }

    public static z84 V(q55 q55Var, e33 e33Var, z84 z84Var, hb7 hb7Var) {
        kb7 kb7VarY0 = q55Var.y0();
        int iU = q55Var.u();
        Object objL = kb7VarY0.p() ? null : kb7VarY0.l(iU);
        int iB = (q55Var.g() || kb7VarY0.p()) ? -1 : kb7VarY0.f(iU, hb7Var, false).b(sq7.O(q55Var.Q0()) - hb7Var.e);
        for (int i = 0; i < e33Var.size(); i++) {
            z84 z84Var2 = (z84) e33Var.get(i);
            if (g0(z84Var2, objL, q55Var.g(), q55Var.k0(), q55Var.G(), iB)) {
                return z84Var2;
            }
        }
        if (e33Var.isEmpty() && z84Var != null && g0(z84Var, objL, q55Var.g(), q55Var.k0(), q55Var.G(), iB)) {
            return z84Var;
        }
        return null;
    }

    public static la4 a0(s3 s3Var, wi4 wi4Var, ki7 ki7Var, int i, boolean z) {
        s3Var.getClass();
        wi4Var.getClass();
        if (i == 0) {
            throw null;
        }
        if (s3Var instanceof ne5) {
            q02 q02Var = bh3.a;
            eg3 eg3VarA = bh3.a((ne5) s3Var, wi4Var, ki7Var);
            if (eg3VarA != null) {
                return tn2.m(eg3VarA);
            }
        } else if (s3Var instanceof af5) {
            q02 q02Var2 = bh3.a;
            eg3 eg3VarC = bh3.c((af5) s3Var, wi4Var, ki7Var);
            if (eg3VarC != null) {
                return tn2.m(eg3VarC);
            }
        } else if (s3Var instanceof if5) {
            wl2 wl2Var = ah3.d;
            wl2Var.getClass();
            ug3 ug3Var = (ug3) x78.o((ul2) s3Var, wl2Var);
            if (ug3Var != null) {
                int iY = bv0.y(i);
                if (iY == 1) {
                    return qx4.D((if5) s3Var, wi4Var, ki7Var, true, true, z);
                }
                if (iY != 2) {
                    if (iY != 3 || (ug3Var.y & 8) != 8) {
                        return null;
                    }
                    sg3 sg3Var = ug3Var.C;
                    sg3Var.getClass();
                    return new la4(wi4Var.getString(sg3Var.z).concat(wi4Var.getString(sg3Var.A)));
                }
                if (ug3Var.i()) {
                    sg3 sg3Var2 = ug3Var.B;
                    sg3Var2.getClass();
                    return new la4(wi4Var.getString(sg3Var2.z).concat(wi4Var.getString(sg3Var2.A)));
                }
            }
        }
        return null;
    }

    public static LayerDrawable c0(d46 d46Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable drawableD = d46Var.d(context, R.drawable.abc_star_black_48dp);
        Drawable drawableD2 = d46Var.d(context, R.drawable.abc_star_half_black_48dp);
        if ((drawableD instanceof BitmapDrawable) && drawableD.getIntrinsicWidth() == dimensionPixelSize && drawableD.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) drawableD;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawableD.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableD.draw(canvas);
            bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
            bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((drawableD2 instanceof BitmapDrawable) && drawableD2.getIntrinsicWidth() == dimensionPixelSize && drawableD2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) drawableD2;
        } else {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
            drawableD2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableD2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, android.R.id.background);
        layerDrawable.setId(1, android.R.id.secondaryProgress);
        layerDrawable.setId(2, android.R.id.progress);
        return layerDrawable;
    }

    public static boolean g0(z84 z84Var, Object obj, boolean z, int i, int i2, int i3) {
        Object obj2 = z84Var.a;
        int i4 = z84Var.b;
        if (!obj2.equals(obj)) {
            return false;
        }
        if (z && i4 == i && z84Var.c == i2) {
            return true;
        }
        return !z && i4 == -1 && z84Var.e == i3;
    }

    public static boolean h0(k96 k96Var, long j) {
        return (k96Var.x & j) != 0;
    }

    public static Path o0(f96 f96Var) {
        Path path = new Path();
        float[] fArr = f96Var.o;
        path.moveTo(fArr[0], fArr[1]);
        int i = 2;
        while (true) {
            float[] fArr2 = f96Var.o;
            if (i >= fArr2.length) {
                break;
            }
            path.lineTo(fArr2[i], fArr2[i + 1]);
            i += 2;
        }
        if (f96Var instanceof g96) {
            path.close();
        }
        if (((p96) f96Var).h == null) {
            ((p96) f96Var).h = z(path);
        }
        return path;
    }

    public static w71 p(DataInputStream dataInputStream) throws IOException {
        int i = dataInputStream.readInt();
        HashMap map = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            String utf = dataInputStream.readUTF();
            int i3 = dataInputStream.readInt();
            if (i3 < 0) {
                c82.l(pa3.g(i3, "Invalid value size: "));
                return null;
            }
            int iMin = Math.min(i3, 10485760);
            byte[] bArrCopyOf = sq7.b;
            int i4 = 0;
            while (i4 != i3) {
                int i5 = i4 + iMin;
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i5);
                dataInputStream.readFully(bArrCopyOf, i4, iMin);
                iMin = Math.min(i3 - i5, 10485760);
                i4 = i5;
            }
            map.put(utf, bArrCopyOf);
        }
        return new w71(map);
    }

    public static void q(w71 w71Var, DataOutputStream dataOutputStream) throws IOException {
        Set<Map.Entry> setEntrySet = w71Var.b.entrySet();
        dataOutputStream.writeInt(setEntrySet.size());
        for (Map.Entry entry : setEntrySet) {
            dataOutputStream.writeUTF((String) entry.getKey());
            byte[] bArr = (byte[]) entry.getValue();
            dataOutputStream.writeInt(bArr.length);
            dataOutputStream.write(bArr);
        }
    }

    public static void r(float f, float f2, float f3, float f4, float f5, boolean z, boolean z2, float f6, float f7, d96 d96Var) {
        if (f == f6 && f2 == f7) {
            return;
        }
        if (f3 == 0.0f || f4 == 0.0f) {
            d96Var.e(f6, f7);
            return;
        }
        float fAbs = Math.abs(f3);
        float fAbs2 = Math.abs(f4);
        double radians = Math.toRadians(((double) f5) % 360.0d);
        double dCos = Math.cos(radians);
        double dSin = Math.sin(radians);
        double d = ((double) (f - f6)) / 2.0d;
        double d2 = ((double) (f2 - f7)) / 2.0d;
        double d3 = (dSin * d2) + (dCos * d);
        double d4 = (dCos * d2) + ((-dSin) * d);
        double d5 = fAbs * fAbs;
        double d6 = fAbs2 * fAbs2;
        double d7 = d3 * d3;
        double d8 = d4 * d4;
        double d9 = (d8 / d6) + (d7 / d5);
        if (d9 > 0.99999d) {
            double dSqrt = Math.sqrt(d9) * 1.00001d;
            fAbs = (float) (((double) fAbs) * dSqrt);
            fAbs2 = (float) (dSqrt * ((double) fAbs2));
            d5 = fAbs * fAbs;
            d6 = fAbs2 * fAbs2;
        }
        double d10 = z == z2 ? -1.0d : 1.0d;
        double d11 = d5 * d6;
        double d12 = d5 * d8;
        double d13 = d6 * d7;
        double d14 = ((d11 - d12) - d13) / (d12 + d13);
        if (d14 < 0.0d) {
            d14 = 0.0d;
        }
        double dSqrt2 = Math.sqrt(d14) * d10;
        double d15 = fAbs;
        double d16 = fAbs2;
        double d17 = ((d15 * d4) / d16) * dSqrt2;
        double d18 = dSqrt2 * (-((d16 * d3) / d15));
        double d19 = ((dCos * d17) - (dSin * d18)) + (((double) (f + f6)) / 2.0d);
        double d20 = (dCos * d18) + (dSin * d17) + (((double) (f2 + f7)) / 2.0d);
        double d21 = (d3 - d17) / d15;
        double d22 = (d4 - d18) / d16;
        double d23 = ((-d3) - d17) / d15;
        double d24 = ((-d4) - d18) / d16;
        double d25 = (d22 * d22) + (d21 * d21);
        double dAcos = Math.acos(d21 / Math.sqrt(d25)) * (d22 < 0.0d ? -1.0d : 1.0d);
        double dSqrt3 = Math.sqrt(((d24 * d24) + (d23 * d23)) * d25);
        double d26 = (d22 * d24) + (d21 * d23);
        double d27 = d26 / dSqrt3;
        double dAcos2 = ((d21 * d24) - (d22 * d23) < 0.0d ? -1.0d : 1.0d) * (d27 < -1.0d ? 3.141592653589793d : d27 > 1.0d ? 0.0d : Math.acos(d27));
        if (!z2 && dAcos2 > 0.0d) {
            dAcos2 -= 6.283185307179586d;
        } else if (z2 && dAcos2 < 0.0d) {
            dAcos2 += 6.283185307179586d;
        }
        double d28 = dAcos2 % 6.283185307179586d;
        double d29 = dAcos % 6.283185307179586d;
        int iCeil = (int) Math.ceil((Math.abs(d28) * 2.0d) / 3.141592653589793d);
        double d30 = d28 / ((double) iCeil);
        double d31 = d30 / 2.0d;
        double dSin2 = (Math.sin(d31) * 1.3333333333333333d) / (Math.cos(d31) + 1.0d);
        int i = iCeil * 6;
        float[] fArr = new float[i];
        int i2 = 0;
        int i3 = 0;
        while (i2 < iCeil) {
            double d32 = d29;
            double d33 = (((double) i2) * d30) + d32;
            double dCos2 = Math.cos(d33);
            double dSin3 = Math.sin(d33);
            int i4 = i2;
            int i5 = i3;
            fArr[i5] = (float) (dCos2 - (dSin2 * dSin3));
            fArr[i3 + 1] = (float) ((dCos2 * dSin2) + dSin3);
            double d34 = d33 + d30;
            double dCos3 = Math.cos(d34);
            double dSin4 = Math.sin(d34);
            fArr[i5 + 2] = (float) ((dSin2 * dSin4) + dCos3);
            fArr[i5 + 3] = (float) (dSin4 - (dSin2 * dCos3));
            fArr[i5 + 4] = (float) dCos3;
            i3 = i5 + 6;
            fArr[i5 + 5] = (float) dSin4;
            i2 = i4 + 1;
            d29 = d32;
            iCeil = iCeil;
        }
        Matrix matrix = new Matrix();
        matrix.postScale(fAbs, fAbs2);
        matrix.postRotate(f5);
        matrix.postTranslate((float) d19, (float) d20);
        matrix.mapPoints(fArr);
        fArr[i - 2] = f6;
        fArr[i - 1] = f7;
        for (int i6 = 0; i6 < i; i6 += 6) {
            d96Var.c(fArr[i6], fArr[i6 + 1], fArr[i6 + 2], fArr[i6 + 3], fArr[i6 + 4], fArr[i6 + 5]);
        }
    }

    public static boolean w(int i, int[] iArr) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static k86 z(Path path) {
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        return new k86(rectF.left, rectF.top, rectF.width(), rectF.height());
    }

    public float A(da6 da6Var) {
        ra6 ra6Var = new ra6(this);
        M(da6Var, ra6Var);
        return ra6Var.l;
    }

    public void A0(s86 s86Var) {
        y86 y86Var;
        y86 y86Var2;
        y86 y86Var3;
        int i;
        float f;
        float f2;
        float f3;
        ArrayList arrayList;
        int size;
        k96 k96Var = ((qa6) this.A).a;
        String str = k96Var.N;
        if (str == null && k96Var.O == null && k96Var.P == null) {
            return;
        }
        if (str == null) {
            y86Var = null;
        } else {
            q96 q96VarE = ((s96) s86Var).a.e(str);
            if (q96VarE != null) {
                y86Var = (y86) q96VarE;
            } else {
                N("Marker reference '%s' not found", ((qa6) this.A).a.N);
                y86Var = null;
            }
        }
        String str2 = ((qa6) this.A).a.O;
        if (str2 == null) {
            y86Var2 = null;
        } else {
            q96 q96VarE2 = ((s96) s86Var).a.e(str2);
            if (q96VarE2 != null) {
                y86Var2 = (y86) q96VarE2;
            } else {
                N("Marker reference '%s' not found", ((qa6) this.A).a.O);
                y86Var2 = null;
            }
        }
        String str3 = ((qa6) this.A).a.P;
        if (str3 == null) {
            y86Var3 = null;
        } else {
            q96 q96VarE3 = ((s96) s86Var).a.e(str3);
            if (q96VarE3 != null) {
                y86Var3 = (y86) q96VarE3;
            } else {
                N("Marker reference '%s' not found", ((qa6) this.A).a.P);
                y86Var3 = null;
            }
        }
        float f4 = 0.0f;
        if (s86Var instanceof c96) {
            arrayList = new ka6(this, ((c96) s86Var).o).a;
            f2 = 0.0f;
            i = 1;
        } else if (s86Var instanceof x86) {
            x86 x86Var = (x86) s86Var;
            w86 w86Var = x86Var.o;
            float fD = w86Var != null ? w86Var.d(this) : 0.0f;
            w86 w86Var2 = x86Var.p;
            float fE = w86Var2 != null ? w86Var2.e(this) : 0.0f;
            w86 w86Var3 = x86Var.q;
            float fD2 = w86Var3 != null ? w86Var3.d(this) : 0.0f;
            w86 w86Var4 = x86Var.r;
            float fE2 = w86Var4 != null ? w86Var4.e(this) : 0.0f;
            ArrayList arrayList2 = new ArrayList(2);
            float f5 = fD2 - fD;
            i = 1;
            float f6 = fE2 - fE;
            arrayList2.add(new la6(fD, fE, f5, f6));
            arrayList2.add(new la6(fD2, fE2, f5, f6));
            f2 = 0.0f;
            arrayList = arrayList2;
        } else {
            i = 1;
            f96 f96Var = (f96) s86Var;
            int length = f96Var.o.length;
            if (length < 2) {
                arrayList = null;
                f2 = 0.0f;
            } else {
                ArrayList arrayList3 = new ArrayList();
                float[] fArr = f96Var.o;
                la6 la6Var = new la6(fArr[0], fArr[1], 0.0f, 0.0f);
                int i2 = 2;
                float f7 = 0.0f;
                float f8 = 0.0f;
                while (true) {
                    f = la6Var.b;
                    f2 = f4;
                    f3 = la6Var.a;
                    if (i2 >= length) {
                        break;
                    }
                    float[] fArr2 = f96Var.o;
                    float f9 = fArr2[i2];
                    float f10 = fArr2[i2 + 1];
                    la6Var.a(f9, f10);
                    arrayList3.add(la6Var);
                    la6Var = new la6(f9, f10, f9 - f3, f10 - f);
                    i2 += 2;
                    f8 = f10;
                    f7 = f9;
                    f4 = f2;
                }
                if (f96Var instanceof g96) {
                    float[] fArr3 = f96Var.o;
                    float f11 = fArr3[0];
                    if (f7 != f11) {
                        float f12 = fArr3[1];
                        if (f8 != f12) {
                            la6Var.a(f11, f12);
                            arrayList3.add(la6Var);
                            la6 la6Var2 = new la6(f11, f12, f11 - f3, f12 - f);
                            la6Var2.b((la6) arrayList3.get(0));
                            arrayList3.add(la6Var2);
                            arrayList3.set(0, la6Var2);
                        }
                    }
                } else {
                    arrayList3.add(la6Var);
                }
                arrayList = arrayList3;
            }
        }
        if (arrayList == null || (size = arrayList.size()) == 0) {
            return;
        }
        k96 k96Var2 = ((qa6) this.A).a;
        k96Var2.P = null;
        k96Var2.O = null;
        k96Var2.N = null;
        if (y86Var != null) {
            z0(y86Var, (la6) arrayList.get(0));
        }
        if (y86Var2 != null && arrayList.size() > 2) {
            la6 la6Var3 = (la6) arrayList.get(0);
            la6 la6Var4 = (la6) arrayList.get(i);
            int i3 = 1;
            while (i3 < size - 1) {
                i3++;
                la6 la6Var5 = (la6) arrayList.get(i3);
                if (la6Var4.e) {
                    float f13 = la6Var4.c;
                    float f14 = la6Var4.d;
                    float f15 = la6Var4.a;
                    float f16 = f15 - la6Var3.a;
                    float f17 = la6Var4.b;
                    float f18 = ((f17 - la6Var3.b) * f14) + (f16 * f13);
                    if (f18 == f2) {
                        f18 = ((la6Var5.a - f15) * f13) + ((la6Var5.b - f17) * f14);
                    }
                    if (f18 <= f2 && (f18 != f2 || (f13 <= f2 && f14 < f2))) {
                        la6Var4.c = -f13;
                        la6Var4.d = -f14;
                    }
                }
                z0(y86Var2, la6Var4);
                la6Var3 = la6Var4;
                la6Var4 = la6Var5;
            }
        }
        if (y86Var3 != null) {
            z0(y86Var3, (la6) arrayList.get(size - 1));
        }
    }

    public void B0(z86 z86Var, k86 k86Var) {
        float fD;
        float fE;
        Canvas canvas = (Canvas) this.y;
        Boolean bool = z86Var.n;
        if (bool == null || !bool.booleanValue()) {
            w86 w86Var = z86Var.p;
            float fB = w86Var != null ? w86Var.b(this, 1.0f) : 1.2f;
            w86 w86Var2 = z86Var.q;
            float fB2 = w86Var2 != null ? w86Var2.b(this, 1.0f) : 1.2f;
            fD = fB * k86Var.c;
            fE = fB2 * k86Var.d;
        } else {
            w86 w86Var3 = z86Var.p;
            fD = w86Var3 != null ? w86Var3.d(this) : k86Var.c;
            w86 w86Var4 = z86Var.q;
            fE = w86Var4 != null ? w86Var4.e(this) : k86Var.d;
        }
        if (fD == 0.0f || fE == 0.0f) {
            return;
        }
        K0();
        qa6 qa6VarW = W(z86Var);
        this.A = qa6VarW;
        qa6VarW.a.G = Float.valueOf(1.0f);
        boolean zV0 = v0();
        canvas.save();
        Boolean bool2 = z86Var.o;
        if (bool2 != null && !bool2.booleanValue()) {
            canvas.translate(k86Var.a, k86Var.b);
            canvas.scale(k86Var.c, k86Var.d);
        }
        y0(z86Var, false);
        canvas.restore();
        if (zV0) {
            u0(k86Var);
        }
        J0();
    }

    public ab0 C(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "returnType == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        List list = (List) this.C;
        int iIndexOf = list.indexOf(null) + 1;
        int size = list.size();
        for (int i = iIndexOf; i < size; i++) {
            ab0 ab0VarA = ((za0) list.get(i)).a(type, annotationArr);
            if (ab0VarA != null) {
                return ab0VarA;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate call adapter for ");
        sb.append(type);
        sb.append(".\n  Tried:");
        int size2 = list.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(((za0) list.get(iIndexOf)).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public zt0 C0(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr2, "methodAnnotations == null");
        List list = (List) this.B;
        int iIndexOf = list.indexOf(null) + 1;
        int size = list.size();
        for (int i = iIndexOf; i < size; i++) {
            zt0 zt0VarA = ((yt0) list.get(i)).a(type);
            if (zt0VarA != null) {
                return zt0VarA;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate RequestBody converter for ");
        sb.append(type);
        sb.append(".\n  Tried:");
        int size2 = list.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(((yt0) list.get(iIndexOf)).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public void D(p96 p96Var, k86 k86Var) {
        Path pathY;
        if (((qa6) this.A).a.U == null || (pathY = y(p96Var, k86Var)) == null) {
            return;
        }
        ((Canvas) this.y).clipPath(pathY);
    }

    public zt0 D0(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        List list = (List) this.B;
        int iIndexOf = list.indexOf(null) + 1;
        int size = list.size();
        for (int i = iIndexOf; i < size; i++) {
            zt0 zt0VarB = ((yt0) list.get(i)).b(type, annotationArr, this);
            if (zt0VarB != null) {
                return zt0VarB;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate ResponseBody converter for ");
        sb.append(type);
        sb.append(".\n  Tried:");
        int size2 = list.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(((yt0) list.get(iIndexOf)).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public void E(p96 p96Var) {
        t96 t96Var = ((qa6) this.A).a.y;
        if (t96Var instanceof b96) {
            I(true, p96Var.h, (b96) t96Var);
        }
        t96 t96Var2 = ((qa6) this.A).a.A;
        if (t96Var2 instanceof b96) {
            I(false, p96Var.h, (b96) t96Var2);
        }
    }

    public void E0(float f, float f2, float f3, float f4) {
        float fD = f3 + f;
        float fE = f4 + f2;
        fk6 fk6Var = ((qa6) this.A).a.M;
        if (fk6Var != null) {
            f += ((w86) fk6Var.A).d(this);
            f2 += ((w86) ((qa6) this.A).a.M.x).e(this);
            fD -= ((w86) ((qa6) this.A).a.M.y).d(this);
            fE -= ((w86) ((qa6) this.A).a.M.z).e(this);
        }
        ((Canvas) this.y).clipRect(f, f2, fD, fE);
    }

    public void F0(String str, String str2, Bundle bundle) {
        int i;
        String str3;
        String strEncodeToString;
        Throwable e;
        boolean zE;
        int i2;
        PackageInfo packageInfoC;
        bundle.putString("scope", str2);
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        l92 l92Var = (l92) this.y;
        l92Var.a();
        bundle.putString("gmp_app_id", l92Var.c.b);
        hd4 hd4Var = (hd4) this.z;
        synchronized (hd4Var) {
            try {
                if (hd4Var.a == 0 && (packageInfoC = hd4Var.c("com.google.android.gms")) != null) {
                    hd4Var.a = packageInfoC.versionCode;
                }
                i = hd4Var.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        bundle.putString("gmsv", Integer.toString(i));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((hd4) this.z).a());
        hd4 hd4Var2 = (hd4) this.z;
        synchronized (hd4Var2) {
            try {
                if (((String) hd4Var2.e) == null) {
                    hd4Var2.e();
                }
                str3 = (String) hd4Var2.e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        bundle.putString("app_ver_name", str3);
        l92 l92Var2 = (l92) this.y;
        l92Var2.a();
        try {
            strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(l92Var2.b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            strEncodeToString = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", strEncodeToString);
        try {
            String str4 = ((bu) q23.d(((p92) ((q92) this.D)).d())).a;
            if (TextUtils.isEmpty(str4)) {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            } else {
                bundle.putString("Goog-Firebase-Installations-Auth", str4);
            }
        } catch (InterruptedException e2) {
            e = e2;
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        } catch (ExecutionException e3) {
            e = e3;
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) q23.d(((p92) ((q92) this.D)).c()));
        bundle.putString("cliv", "fcm-25.0.1");
        rr2 rr2Var = (rr2) ((wg5) this.C).get();
        hc1 hc1Var = (hc1) ((wg5) this.B).get();
        if (rr2Var == null || hc1Var == null) {
            return;
        }
        x81 x81Var = (x81) rr2Var;
        synchronized (x81Var) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ur2 ur2Var = (ur2) x81Var.a.get();
            synchronized (ur2Var) {
                zE = ur2Var.e(ur2.b, jCurrentTimeMillis);
            }
            if (zE) {
                synchronized (ur2Var) {
                    ur2Var.a.a(new sw0(ur2Var, 2, ur2Var.b(System.currentTimeMillis())));
                }
                i2 = 3;
            } else {
                i2 = 1;
            }
        }
        if (i2 != 1) {
            bundle.putString("Firebase-Client-Log-Type", Integer.toString(bv0.y(i2)));
            bundle.putString("Firebase-Client", hc1Var.a());
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x009d */
    /* JADX WARN: Multi-variable type inference failed */
    public void I(boolean z, k86 k86Var, b96 b96Var) {
        float fB;
        float f;
        float fB2;
        float f2;
        float fB3;
        float fB4;
        float fB5;
        float fB6;
        q96 q96VarE = ((ja6) this.z).e(b96Var.x);
        int i = 0;
        int i2 = 0;
        if (q96VarE == null) {
            N("%s reference '%s' not found", z ? "Fill" : "Stroke", b96Var.x);
            t96 t96Var = b96Var.y;
            qa6 qa6Var = (qa6) this.A;
            if (t96Var != null) {
                G0(qa6Var, z, t96Var);
                return;
            } else if (z) {
                qa6Var.b = false;
                return;
            } else {
                qa6Var.c = false;
                return;
            }
        }
        boolean z2 = q96VarE instanceof r96;
        n86 n86Var = n86.y;
        if (z2) {
            r96 r96Var = (r96) q96VarE;
            String str = r96Var.l;
            if (str != null) {
                Q(r96Var, str);
            }
            Boolean bool = r96Var.i;
            Object[] objArr = bool != null && bool.booleanValue();
            qa6 qa6Var2 = (qa6) this.A;
            Paint paint = z ? qa6Var2.d : qa6Var2.e;
            if (objArr == true) {
                k86 k86Var2 = qa6Var2.g;
                if (k86Var2 == null) {
                    k86Var2 = qa6Var2.f;
                }
                w86 w86Var = r96Var.m;
                fB3 = w86Var != null ? w86Var.d(this) : 0.0f;
                w86 w86Var2 = r96Var.n;
                fB4 = w86Var2 != null ? w86Var2.e(this) : 0.0f;
                f2 = 0.0f;
                w86 w86Var3 = r96Var.o;
                fB5 = w86Var3 != null ? w86Var3.d(this) : k86Var2.c;
                w86 w86Var4 = r96Var.p;
                if (w86Var4 != null) {
                    fB6 = w86Var4.e(this);
                } else {
                    fB6 = f2;
                }
            } else {
                f2 = 0.0f;
                w86 w86Var5 = r96Var.m;
                fB3 = w86Var5 != null ? w86Var5.b(this, 1.0f) : 0.0f;
                w86 w86Var6 = r96Var.n;
                fB4 = w86Var6 != null ? w86Var6.b(this, 1.0f) : 0.0f;
                w86 w86Var7 = r96Var.o;
                fB5 = w86Var7 != null ? w86Var7.b(this, 1.0f) : 1.0f;
                w86 w86Var8 = r96Var.p;
                if (w86Var8 != null) {
                    fB6 = w86Var8.b(this, 1.0f);
                } else {
                    fB6 = f2;
                }
            }
            float f3 = fB4;
            float f4 = fB5;
            float f5 = fB6;
            float f6 = fB3;
            K0();
            this.A = W(r96Var);
            Matrix matrix = new Matrix();
            if (objArr == false) {
                matrix.preTranslate(k86Var.a, k86Var.b);
                matrix.preScale(k86Var.c, k86Var.d);
            }
            Matrix matrix2 = r96Var.j;
            if (matrix2 != null) {
                matrix.preConcat(matrix2);
            }
            int size = r96Var.h.size();
            if (size == 0) {
                J0();
                qa6 qa6Var3 = (qa6) this.A;
                if (z) {
                    qa6Var3.b = false;
                    return;
                } else {
                    qa6Var3.c = false;
                    return;
                }
            }
            int[] iArr = new int[size];
            float[] fArr = new float[size];
            Iterator it = r96Var.h.iterator();
            int i3 = 0;
            float f7 = -1.0f;
            while (it.hasNext()) {
                j96 j96Var = (j96) ((s96) it.next());
                Float f8 = j96Var.h;
                float fFloatValue = f8 != null ? f8.floatValue() : f2;
                if (i3 == 0 || fFloatValue >= f7) {
                    fArr[i3] = fFloatValue;
                    f7 = fFloatValue;
                } else {
                    fArr[i3] = f7;
                }
                K0();
                R0((qa6) this.A, j96Var);
                k96 k96Var = ((qa6) this.A).a;
                n86 n86Var2 = (n86) k96Var.S;
                if (n86Var2 == null) {
                    n86Var2 = n86Var;
                }
                iArr[i3] = G(k96Var.T.floatValue(), n86Var2.x);
                i3++;
                J0();
            }
            if ((f6 == f4 && f3 == f5) || size == 1) {
                J0();
                paint.setColor(iArr[size - 1]);
                return;
            }
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            int i4 = r96Var.k;
            if (i4 != 0) {
                if (i4 == 2) {
                    tileMode = Shader.TileMode.MIRROR;
                } else if (i4 == 3) {
                    tileMode = Shader.TileMode.REPEAT;
                }
            }
            Shader.TileMode tileMode2 = tileMode;
            J0();
            LinearGradient linearGradient = new LinearGradient(f6, f3, f4, f5, iArr, fArr, tileMode2);
            linearGradient.setLocalMatrix(matrix);
            paint.setShader(linearGradient);
            int iFloatValue = (int) (((qa6) this.A).a.z.floatValue() * 256.0f);
            if (iFloatValue >= 0) {
                i = iFloatValue > 255 ? 255 : iFloatValue;
            }
            paint.setAlpha(i);
            return;
        }
        if (!(q96VarE instanceof v96)) {
            if (q96VarE instanceof i96) {
                i96 i96Var = (i96) q96VarE;
                k96 k96Var2 = ((q96) i96Var).e;
                if (z) {
                    if (h0(k96Var2, 2147483648L)) {
                        qa6 qa6Var4 = (qa6) this.A;
                        k96 k96Var3 = qa6Var4.a;
                        t96 t96Var2 = ((q96) i96Var).e.W;
                        k96Var3.y = t96Var2;
                        qa6Var4.b = t96Var2 != null;
                    }
                    if (h0(((q96) i96Var).e, 4294967296L)) {
                        ((qa6) this.A).a.z = ((q96) i96Var).e.X;
                    }
                    if (h0(((q96) i96Var).e, 6442450944L)) {
                        qa6 qa6Var5 = (qa6) this.A;
                        G0(qa6Var5, z, qa6Var5.a.y);
                        return;
                    }
                    return;
                }
                if (h0(k96Var2, 2147483648L)) {
                    qa6 qa6Var6 = (qa6) this.A;
                    k96 k96Var4 = qa6Var6.a;
                    t96 t96Var3 = ((q96) i96Var).e.W;
                    k96Var4.A = t96Var3;
                    qa6Var6.c = t96Var3 != null;
                }
                if (h0(((q96) i96Var).e, 4294967296L)) {
                    ((qa6) this.A).a.B = ((q96) i96Var).e.X;
                }
                if (h0(((q96) i96Var).e, 6442450944L)) {
                    qa6 qa6Var7 = (qa6) this.A;
                    G0(qa6Var7, z, qa6Var7.a.A);
                    return;
                }
                return;
            }
            return;
        }
        v96 v96Var = (v96) q96VarE;
        String str2 = v96Var.l;
        if (str2 != null) {
            Q(v96Var, str2);
        }
        Boolean bool2 = v96Var.i;
        Object[] objArr2 = bool2 != null && bool2.booleanValue();
        qa6 qa6Var8 = (qa6) this.A;
        Paint paint2 = z ? qa6Var8.d : qa6Var8.e;
        if (objArr2 == true) {
            w86 w86Var9 = new w86(50.0f, 9);
            w86 w86Var10 = v96Var.m;
            float fD = w86Var10 != null ? w86Var10.d(this) : w86Var9.d(this);
            w86 w86Var11 = v96Var.n;
            fB = w86Var11 != null ? w86Var11.e(this) : w86Var9.e(this);
            w86 w86Var12 = v96Var.o;
            fB2 = w86Var12 != null ? w86Var12.a(this) : w86Var9.a(this);
            f = fD;
        } else {
            w86 w86Var13 = v96Var.m;
            float fB7 = w86Var13 != null ? w86Var13.b(this, 1.0f) : 0.5f;
            w86 w86Var14 = v96Var.n;
            fB = w86Var14 != null ? w86Var14.b(this, 1.0f) : 0.5f;
            w86 w86Var15 = v96Var.o;
            f = fB7;
            fB2 = w86Var15 != null ? w86Var15.b(this, 1.0f) : 0.5f;
        }
        float f9 = fB;
        K0();
        this.A = W(v96Var);
        Matrix matrix3 = new Matrix();
        if (objArr2 == false) {
            matrix3.preTranslate(k86Var.a, k86Var.b);
            matrix3.preScale(k86Var.c, k86Var.d);
        }
        Matrix matrix4 = v96Var.j;
        if (matrix4 != null) {
            matrix3.preConcat(matrix4);
        }
        int size2 = v96Var.h.size();
        if (size2 == 0) {
            J0();
            qa6 qa6Var9 = (qa6) this.A;
            if (z) {
                qa6Var9.b = false;
                return;
            } else {
                qa6Var9.c = false;
                return;
            }
        }
        int[] iArr2 = new int[size2];
        float[] fArr2 = new float[size2];
        Iterator it2 = v96Var.h.iterator();
        int i5 = 0;
        float f10 = -1.0f;
        while (it2.hasNext()) {
            j96 j96Var2 = (j96) ((s96) it2.next());
            Float f11 = j96Var2.h;
            float fFloatValue2 = f11 != null ? f11.floatValue() : 0.0f;
            if (i5 == 0 || fFloatValue2 >= f10) {
                fArr2[i5] = fFloatValue2;
                f10 = fFloatValue2;
            } else {
                fArr2[i5] = f10;
            }
            K0();
            R0((qa6) this.A, j96Var2);
            k96 k96Var5 = ((qa6) this.A).a;
            n86 n86Var3 = (n86) k96Var5.S;
            if (n86Var3 == null) {
                n86Var3 = n86Var;
            }
            iArr2[i5] = G(k96Var5.T.floatValue(), n86Var3.x);
            i5++;
            J0();
        }
        if (fB2 == 0.0f || size2 == 1) {
            J0();
            paint2.setColor(iArr2[size2 - 1]);
            return;
        }
        Shader.TileMode tileMode3 = Shader.TileMode.CLAMP;
        int i6 = v96Var.k;
        if (i6 != 0) {
            if (i6 == 2) {
                tileMode3 = Shader.TileMode.MIRROR;
            } else if (i6 == 3) {
                tileMode3 = Shader.TileMode.REPEAT;
            }
        }
        Shader.TileMode tileMode4 = tileMode3;
        J0();
        RadialGradient radialGradient = new RadialGradient(f, f9, fB2, iArr2, fArr2, tileMode4);
        radialGradient.setLocalMatrix(matrix3);
        paint2.setShader(radialGradient);
        int iFloatValue2 = (int) (((qa6) this.A).a.z.floatValue() * 256.0f);
        if (iFloatValue2 >= 0) {
            i2 = iFloatValue2 > 255 ? 255 : iFloatValue2;
        }
        paint2.setAlpha(i2);
    }

    public or8 I0(String str, String str2, Bundle bundle) {
        int i;
        try {
            F0(str, str2, bundle);
            k76 k76Var = (k76) this.A;
            af8 af8Var = af8.z;
            qv4 qv4Var = k76Var.c;
            if (qv4Var.f() < 12000000) {
                return qv4Var.g() != 0 ? k76Var.a(bundle).j(af8Var, new b57(k76Var, bundle)) : q23.q(new IOException("MISSING_INSTANCEID_SERVICE"));
            }
            mr8 mr8VarE = mr8.e(k76Var.b);
            synchronized (mr8VarE) {
                i = mr8VarE.a;
                mr8VarE.a = i + 1;
            }
            return mr8VarE.f(new vq8(i, 1, bundle, 1)).i(af8Var, o71.N);
        } catch (InterruptedException | ExecutionException e) {
            return q23.q(e);
        }
    }

    public boolean J() {
        Boolean bool = ((qa6) this.A).a.Q;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public void J0() {
        ((Canvas) this.y).restore();
        this.A = (qa6) ((Stack) this.B).pop();
    }

    /* JADX WARN: Code duplicated, block: B:78:0x0176 */
    public void K(p96 p96Var, Path path) {
        float fE;
        float fD;
        float fE2;
        float fD2;
        boolean z;
        boolean z2;
        Canvas canvas = (Canvas) this.y;
        t96 t96Var = ((qa6) this.A).a.y;
        if (t96Var instanceof b96) {
            q96 q96VarE = ((ja6) this.z).e(((b96) t96Var).x);
            if (q96VarE instanceof e96) {
                e96 e96Var = (e96) q96VarE;
                Boolean bool = e96Var.p;
                boolean z3 = bool != null && bool.booleanValue();
                String str = e96Var.w;
                if (str != null) {
                    S(e96Var, str);
                }
                w86 w86Var = e96Var.s;
                if (z3) {
                    fD = w86Var != null ? w86Var.d(this) : 0.0f;
                    w86 w86Var2 = e96Var.t;
                    fE2 = w86Var2 != null ? w86Var2.e(this) : 0.0f;
                    w86 w86Var3 = e96Var.u;
                    fD2 = w86Var3 != null ? w86Var3.d(this) : 0.0f;
                    w86 w86Var4 = e96Var.v;
                    fE = w86Var4 != null ? w86Var4.e(this) : 0.0f;
                } else {
                    float fB = w86Var != null ? w86Var.b(this, 1.0f) : 0.0f;
                    w86 w86Var5 = e96Var.t;
                    float fB2 = w86Var5 != null ? w86Var5.b(this, 1.0f) : 0.0f;
                    w86 w86Var6 = e96Var.u;
                    float fB3 = w86Var6 != null ? w86Var6.b(this, 1.0f) : 0.0f;
                    w86 w86Var7 = e96Var.v;
                    float fB4 = w86Var7 != null ? w86Var7.b(this, 1.0f) : 0.0f;
                    k86 k86Var = p96Var.h;
                    float f = k86Var.a;
                    float f2 = k86Var.c;
                    float f3 = (fB * f2) + f;
                    float f4 = k86Var.b;
                    float f5 = k86Var.d;
                    float f6 = fB3 * f2;
                    fE = fB4 * f5;
                    fD = f3;
                    fE2 = (fB2 * f5) + f4;
                    fD2 = f6;
                }
                if (fD2 == 0.0f || fE == 0.0f) {
                    return;
                }
                ta5 ta5Var = ((u96) e96Var).n;
                if (ta5Var == null) {
                    ta5Var = ta5.d;
                }
                K0();
                canvas.clipPath(path);
                qa6 qa6Var = new qa6();
                Q0(qa6Var, k96.a());
                qa6Var.a.L = Boolean.FALSE;
                X(e96Var, qa6Var);
                this.A = qa6Var;
                k86 k86Var2 = p96Var.h;
                Matrix matrix = e96Var.r;
                if (matrix != null) {
                    canvas.concat(matrix);
                    Matrix matrix2 = new Matrix();
                    if (e96Var.r.invert(matrix2)) {
                        k86 k86Var3 = p96Var.h;
                        float f7 = k86Var3.a;
                        float f8 = k86Var3.b;
                        float fA = k86Var3.a();
                        z = true;
                        k86 k86Var4 = p96Var.h;
                        z2 = false;
                        float f9 = k86Var4.b;
                        float fA2 = k86Var4.a();
                        float fB5 = p96Var.h.b();
                        k86 k86Var5 = p96Var.h;
                        float[] fArr = {f7, f8, fA, f9, fA2, fB5, k86Var5.a, k86Var5.b()};
                        matrix2.mapPoints(fArr);
                        float f10 = fArr[0];
                        float f11 = fArr[1];
                        RectF rectF = new RectF(f10, f11, f10, f11);
                        for (int i = 2; i <= 6; i += 2) {
                            float f12 = fArr[i];
                            if (f12 < rectF.left) {
                                rectF.left = f12;
                            }
                            if (f12 > rectF.right) {
                                rectF.right = f12;
                            }
                            float f13 = fArr[i + 1];
                            if (f13 < rectF.top) {
                                rectF.top = f13;
                            }
                            if (f13 > rectF.bottom) {
                                rectF.bottom = f13;
                            }
                        }
                        float f14 = rectF.left;
                        float f15 = rectF.top;
                        k86Var2 = new k86(f14, f15, rectF.right - f14, rectF.bottom - f15);
                    } else {
                        z = true;
                        z2 = false;
                    }
                } else {
                    z = true;
                    z2 = false;
                }
                float fFloor = (((float) Math.floor((k86Var2.a - fD) / fD2)) * fD2) + fD;
                float fA3 = k86Var2.a();
                float fB6 = k86Var2.b();
                k86 k86Var6 = new k86(0.0f, 0.0f, fD2, fE);
                boolean zV0 = v0();
                for (float fFloor2 = (((float) Math.floor((k86Var2.b - fE2) / fE)) * fE) + fE2; fFloor2 < fB6; fFloor2 += fE) {
                    float f16 = fFloor;
                    while (f16 < fA3) {
                        k86Var6.a = f16;
                        k86Var6.b = fFloor2;
                        K0();
                        if (!((qa6) this.A).a.L.booleanValue()) {
                            E0(k86Var6.a, k86Var6.b, k86Var6.c, k86Var6.d);
                        }
                        k86 k86Var7 = ((w96) e96Var).o;
                        if (k86Var7 != null) {
                            canvas.concat(B(k86Var6, k86Var7, ta5Var));
                        } else {
                            Boolean bool2 = e96Var.q;
                            boolean z4 = (bool2 == null || bool2.booleanValue()) ? z : z2;
                            canvas.translate(f16, fFloor2);
                            if (!z4) {
                                k86 k86Var8 = p96Var.h;
                                canvas.scale(k86Var8.c, k86Var8.d);
                            }
                        }
                        Iterator it = ((n96) e96Var).i.iterator();
                        while (it.hasNext()) {
                            x0((s96) it.next());
                        }
                        J0();
                        f16 += fD2;
                        fB6 = fB6;
                        fFloor = fFloor;
                    }
                }
                if (zV0) {
                    u0(((p96) e96Var).h);
                }
                J0();
                return;
            }
        }
        canvas.drawPath(path, ((qa6) this.A).d);
    }

    public void K0() {
        ((Canvas) this.y).save();
        ((Stack) this.B).push((qa6) this.A);
        this.A = new qa6((qa6) this.A);
    }

    public void L(Path path) {
        qa6 qa6Var = (qa6) this.A;
        int i = qa6Var.a.i0;
        Canvas canvas = (Canvas) this.y;
        if (i != 2) {
            canvas.drawPath(path, qa6Var.e);
            return;
        }
        Matrix matrix = canvas.getMatrix();
        Path path2 = new Path();
        path.transform(matrix, path2);
        canvas.setMatrix(new Matrix());
        Shader shader = ((qa6) this.A).e.getShader();
        Matrix matrix2 = new Matrix();
        if (shader != null) {
            shader.getLocalMatrix(matrix2);
            Matrix matrix3 = new Matrix(matrix2);
            matrix3.postConcat(matrix);
            shader.setLocalMatrix(matrix3);
        }
        canvas.drawPath(path2, ((qa6) this.A).e);
        canvas.setMatrix(matrix);
        if (shader != null) {
            shader.setLocalMatrix(matrix2);
        }
    }

    public void L0() {
        ((ra0) this.C).i((HashMap) this.y);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.A;
        int size = sparseBooleanArray.size();
        for (int i = 0; i < size; i++) {
            ((SparseArray) this.z).remove(sparseBooleanArray.keyAt(i));
        }
        sparseBooleanArray.clear();
        ((SparseBooleanArray) this.B).clear();
    }

    public void M(da6 da6Var, pb6 pb6Var) {
        float f;
        float fE;
        float fD;
        int iZ;
        if (J()) {
            Iterator it = ((n96) da6Var).i.iterator();
            boolean z = true;
            while (it.hasNext()) {
                s96 s96Var = (s96) it.next();
                if (s96Var instanceof ga6) {
                    pb6Var.M(N0(((ga6) s96Var).c, z, !it.hasNext()));
                } else if (pb6Var.m((da6) s96Var)) {
                    float fE2 = 0.0f;
                    if (s96Var instanceof ea6) {
                        K0();
                        ea6 ea6Var = (ea6) s96Var;
                        R0((qa6) this.A, ea6Var);
                        if (J() && T0()) {
                            q96 q96VarE = ((s96) ea6Var).a.e(ea6Var.n);
                            if (q96VarE == null) {
                                N("TextPath reference '%s' not found", ea6Var.n);
                            } else {
                                c96 c96Var = (c96) q96VarE;
                                Path path = (Path) new ma6(c96Var.o).c;
                                Matrix matrix = ((s86) c96Var).n;
                                if (matrix != null) {
                                    path.transform(matrix);
                                }
                                PathMeasure pathMeasure = new PathMeasure(path, false);
                                w86 w86Var = ea6Var.o;
                                fE2 = w86Var != null ? w86Var.b(this, pathMeasure.getLength()) : 0.0f;
                                int iZ2 = Z();
                                if (iZ2 != 1) {
                                    float fA = A(ea6Var);
                                    if (iZ2 == 2) {
                                        fA /= 2.0f;
                                    }
                                    fE2 -= fA;
                                }
                                E(ea6Var.p);
                                boolean zV0 = v0();
                                M(ea6Var, new na6(this, path, fE2));
                                if (zV0) {
                                    u0(((p96) ea6Var).h);
                                }
                            }
                        }
                        J0();
                    } else if (s96Var instanceof aa6) {
                        K0();
                        aa6 aa6Var = (aa6) s96Var;
                        R0((qa6) this.A, aa6Var);
                        if (J()) {
                            ArrayList arrayList = ((fa6) aa6Var).n;
                            boolean z2 = arrayList != null && arrayList.size() > 0;
                            boolean z3 = pb6Var instanceof oa6;
                            if (z3) {
                                float fD2 = !z2 ? ((oa6) pb6Var).l : ((w86) ((fa6) aa6Var).n.get(0)).d(this);
                                ArrayList arrayList2 = ((fa6) aa6Var).o;
                                fE = (arrayList2 == null || arrayList2.size() == 0) ? ((oa6) pb6Var).m : ((w86) ((fa6) aa6Var).o.get(0)).e(this);
                                ArrayList arrayList3 = ((fa6) aa6Var).p;
                                fD = (arrayList3 == null || arrayList3.size() == 0) ? 0.0f : ((w86) ((fa6) aa6Var).p.get(0)).d(this);
                                ArrayList arrayList4 = ((fa6) aa6Var).q;
                                if (arrayList4 != null && arrayList4.size() != 0) {
                                    fE2 = ((w86) ((fa6) aa6Var).q.get(0)).e(this);
                                }
                                float f2 = fD2;
                                f = fE2;
                                fE2 = f2;
                            } else {
                                f = 0.0f;
                                fE = 0.0f;
                                fD = 0.0f;
                            }
                            if (z2 && (iZ = Z()) != 1) {
                                float fA2 = A(aa6Var);
                                if (iZ == 2) {
                                    fA2 /= 2.0f;
                                }
                                fE2 -= fA2;
                            }
                            E(aa6Var.r);
                            if (z3) {
                                oa6 oa6Var = (oa6) pb6Var;
                                oa6Var.l = fE2 + fD;
                                oa6Var.m = fE + f;
                            }
                            boolean zV1 = v0();
                            M(aa6Var, pb6Var);
                            if (zV1) {
                                u0(((p96) aa6Var).h);
                            }
                        }
                        J0();
                    } else if (s96Var instanceof z96) {
                        K0();
                        z96 z96Var = (z96) s96Var;
                        R0((qa6) this.A, z96Var);
                        if (J()) {
                            E(z96Var.o);
                            q96 q96VarE2 = s96Var.a.e(z96Var.n);
                            if (q96VarE2 == null || !(q96VarE2 instanceof da6)) {
                                N("Tref reference '%s' not found", z96Var.n);
                            } else {
                                StringBuilder sb = new StringBuilder();
                                O((da6) q96VarE2, sb);
                                if (sb.length() > 0) {
                                    pb6Var.M(sb.toString());
                                }
                            }
                        }
                        J0();
                    }
                }
                z = false;
            }
        }
    }

    public void M0(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        List list = (List) this.B;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((yt0) list.get(i)).getClass();
        }
    }

    public String N0(String str, boolean z, boolean z2) {
        if (((qa6) this.A).h) {
            return str.replaceAll("[\\n\\t]", " ");
        }
        String strReplaceAll = str.replaceAll("\\n", "").replaceAll("\\t", " ");
        if (z) {
            strReplaceAll = strReplaceAll.replaceAll("^\\s+", "");
        }
        if (z2) {
            strReplaceAll = strReplaceAll.replaceAll("\\s+$", "");
        }
        return strReplaceAll.replaceAll("\\s{2,}", " ");
    }

    public void O(da6 da6Var, StringBuilder sb) {
        Iterator it = ((n96) da6Var).i.iterator();
        boolean z = true;
        while (it.hasNext()) {
            s96 s96Var = (s96) it.next();
            if (s96Var instanceof da6) {
                O((da6) s96Var, sb);
            } else if (s96Var instanceof ga6) {
                sb.append(N0(((ga6) s96Var).c, z, !it.hasNext()));
            }
            z = false;
        }
    }

    public void O0(kb7 kb7Var) {
        e33 e33Var;
        qi2 qi2Var = new qi2(4);
        if (((e33) this.z).isEmpty()) {
            t(qi2Var, (z84) this.C, kb7Var);
            if (!Objects.equals((z84) this.D, (z84) this.C)) {
                t(qi2Var, (z84) this.D, kb7Var);
            }
            if (!Objects.equals((z84) this.B, (z84) this.C) && !Objects.equals((z84) this.B, (z84) this.D)) {
                t(qi2Var, (z84) this.B, kb7Var);
            }
        } else {
            int i = 0;
            while (true) {
                int size = ((e33) this.z).size();
                e33Var = (e33) this.z;
                if (i >= size) {
                    break;
                }
                t(qi2Var, (z84) e33Var.get(i), kb7Var);
                i++;
            }
            if (!e33Var.contains((z84) this.B)) {
                t(qi2Var, (z84) this.B, kb7Var);
            }
        }
        this.A = qi2Var.h(true);
    }

    public or8 P(or8 or8Var) {
        return or8Var.i(new wj(2), new c82(16, this));
    }

    public void P0(p96 p96Var) {
        if (((s96) p96Var).b == null || p96Var.h == null) {
            return;
        }
        Matrix matrix = new Matrix();
        if (((Matrix) ((Stack) this.D).peek()).invert(matrix)) {
            k86 k86Var = p96Var.h;
            float f = k86Var.a;
            float f2 = k86Var.b;
            float fA = k86Var.a();
            k86 k86Var2 = p96Var.h;
            float f3 = k86Var2.b;
            float fA2 = k86Var2.a();
            float fB = p96Var.h.b();
            k86 k86Var3 = p96Var.h;
            float[] fArr = {f, f2, fA, f3, fA2, fB, k86Var3.a, k86Var3.b()};
            matrix.preConcat(((Canvas) this.y).getMatrix());
            matrix.mapPoints(fArr);
            float f4 = fArr[0];
            float f5 = fArr[1];
            RectF rectF = new RectF(f4, f5, f4, f5);
            for (int i = 2; i <= 6; i += 2) {
                float f6 = fArr[i];
                if (f6 < rectF.left) {
                    rectF.left = f6;
                }
                if (f6 > rectF.right) {
                    rectF.right = f6;
                }
                float f7 = fArr[i + 1];
                if (f7 < rectF.top) {
                    rectF.top = f7;
                }
                if (f7 > rectF.bottom) {
                    rectF.bottom = f7;
                }
            }
            p96 p96Var2 = (p96) ((Stack) this.C).peek();
            k86 k86Var4 = p96Var2.h;
            float f8 = rectF.left;
            float f9 = rectF.top;
            if (k86Var4 == null) {
                p96Var2.h = new k86(f8, f9, rectF.right - f8, rectF.bottom - f9);
                return;
            }
            float f10 = rectF.right - f8;
            float f11 = rectF.bottom - f9;
            if (f8 < k86Var4.a) {
                k86Var4.a = f8;
            }
            if (f9 < k86Var4.b) {
                k86Var4.b = f9;
            }
            if (f8 + f10 > k86Var4.a()) {
                k86Var4.c = (f8 + f10) - k86Var4.a;
            }
            if (f9 + f11 > k86Var4.b()) {
                k86Var4.d = (f9 + f11) - k86Var4.b;
            }
        }
    }

    public void Q0(qa6 qa6Var, k96 k96Var) {
        if (h0(k96Var, 4096L)) {
            qa6Var.a.H = k96Var.H;
        }
        if (h0(k96Var, 2048L)) {
            qa6Var.a.G = k96Var.G;
        }
        boolean zH0 = h0(k96Var, 1L);
        n86 n86Var = n86.z;
        if (zH0) {
            qa6Var.a.y = k96Var.y;
            t96 t96Var = k96Var.y;
            qa6Var.b = (t96Var == null || t96Var == n86Var) ? false : true;
        }
        if (h0(k96Var, 4L)) {
            qa6Var.a.z = k96Var.z;
        }
        if (h0(k96Var, 6149L)) {
            G0(qa6Var, true, qa6Var.a.y);
        }
        if (h0(k96Var, 2L)) {
            qa6Var.a.a0 = k96Var.a0;
        }
        if (h0(k96Var, 8L)) {
            qa6Var.a.A = k96Var.A;
            t96 t96Var2 = k96Var.A;
            qa6Var.c = (t96Var2 == null || t96Var2 == n86Var) ? false : true;
        }
        if (h0(k96Var, 16L)) {
            qa6Var.a.B = k96Var.B;
        }
        if (h0(k96Var, 6168L)) {
            G0(qa6Var, false, qa6Var.a.A);
        }
        if (h0(k96Var, 34359738368L)) {
            qa6Var.a.i0 = k96Var.i0;
        }
        if (h0(k96Var, 32L)) {
            k96 k96Var2 = qa6Var.a;
            w86 w86Var = k96Var.C;
            k96Var2.C = w86Var;
            qa6Var.e.setStrokeWidth(w86Var.a(this));
        }
        if (h0(k96Var, 64L)) {
            k96 k96Var3 = qa6Var.a;
            Paint paint = qa6Var.e;
            k96Var3.b0 = k96Var.b0;
            int iY = bv0.y(k96Var.b0);
            if (iY == 0) {
                paint.setStrokeCap(Paint.Cap.BUTT);
            } else if (iY == 1) {
                paint.setStrokeCap(Paint.Cap.ROUND);
            } else if (iY == 2) {
                paint.setStrokeCap(Paint.Cap.SQUARE);
            }
        }
        if (h0(k96Var, 128L)) {
            k96 k96Var4 = qa6Var.a;
            Paint paint2 = qa6Var.e;
            k96Var4.c0 = k96Var.c0;
            int iY2 = bv0.y(k96Var.c0);
            if (iY2 == 0) {
                paint2.setStrokeJoin(Paint.Join.MITER);
            } else if (iY2 == 1) {
                paint2.setStrokeJoin(Paint.Join.ROUND);
            } else if (iY2 == 2) {
                paint2.setStrokeJoin(Paint.Join.BEVEL);
            }
        }
        if (h0(k96Var, 256L)) {
            qa6Var.a.D = k96Var.D;
            qa6Var.e.setStrokeMiter(k96Var.D.floatValue());
        }
        if (h0(k96Var, 512L)) {
            qa6Var.a.E = k96Var.E;
        }
        if (h0(k96Var, 1024L)) {
            qa6Var.a.F = k96Var.F;
        }
        Typeface typefaceF = null;
        if (h0(k96Var, 1536L)) {
            k96 k96Var5 = qa6Var.a;
            Paint paint3 = qa6Var.e;
            w86[] w86VarArr = k96Var5.E;
            if (w86VarArr == null) {
                paint3.setPathEffect(null);
            } else {
                int length = w86VarArr.length;
                int i = length % 2 == 0 ? length : length * 2;
                float[] fArr = new float[i];
                float f = 0.0f;
                for (int i2 = 0; i2 < i; i2++) {
                    float fA = k96Var5.E[i2 % length].a(this);
                    fArr[i2] = fA;
                    f += fA;
                }
                if (f == 0.0f) {
                    paint3.setPathEffect(null);
                } else {
                    float fA2 = k96Var5.F.a(this);
                    if (fA2 < 0.0f) {
                        fA2 = (fA2 % f) + f;
                    }
                    paint3.setPathEffect(new DashPathEffect(fArr, fA2));
                }
            }
        }
        if (h0(k96Var, 16384L)) {
            float textSize = ((qa6) this.A).d.getTextSize();
            qa6Var.a.J = k96Var.J;
            qa6Var.d.setTextSize(k96Var.J.b(this, textSize));
            qa6Var.e.setTextSize(k96Var.J.b(this, textSize));
        }
        if (h0(k96Var, 8192L)) {
            qa6Var.a.I = k96Var.I;
        }
        if (h0(k96Var, 32768L)) {
            if (k96Var.K.intValue() == -1 && qa6Var.a.K.intValue() > 100) {
                k96 k96Var6 = qa6Var.a;
                k96Var6.K = Integer.valueOf(k96Var6.K.intValue() - 100);
            } else if (k96Var.K.intValue() != 1 || qa6Var.a.K.intValue() >= 900) {
                qa6Var.a.K = k96Var.K;
            } else {
                k96 k96Var7 = qa6Var.a;
                k96Var7.K = Integer.valueOf(k96Var7.K.intValue() + 100);
            }
        }
        if (h0(k96Var, 65536L)) {
            qa6Var.a.d0 = k96Var.d0;
        }
        if (h0(k96Var, 106496L)) {
            k96 k96Var8 = qa6Var.a;
            ArrayList arrayList = k96Var8.I;
            if (arrayList != null && ((ja6) this.z) != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext() && (typefaceF = F((String) it.next(), k96Var8.K, k96Var8.d0)) == null) {
                }
            }
            if (typefaceF == null) {
                typefaceF = F("serif", k96Var8.K, k96Var8.d0);
            }
            qa6Var.d.setTypeface(typefaceF);
            qa6Var.e.setTypeface(typefaceF);
        }
        if (h0(k96Var, 131072L)) {
            k96 k96Var9 = qa6Var.a;
            Paint paint4 = qa6Var.e;
            Paint paint5 = qa6Var.d;
            k96Var9.e0 = k96Var.e0;
            paint5.setStrikeThruText(k96Var.e0 == 4);
            paint5.setUnderlineText(k96Var.e0 == 2);
            paint4.setStrikeThruText(k96Var.e0 == 4);
            paint4.setUnderlineText(k96Var.e0 == 2);
        }
        if (h0(k96Var, 68719476736L)) {
            qa6Var.a.f0 = k96Var.f0;
        }
        if (h0(k96Var, 262144L)) {
            qa6Var.a.g0 = k96Var.g0;
        }
        if (h0(k96Var, 524288L)) {
            qa6Var.a.L = k96Var.L;
        }
        if (h0(k96Var, 2097152L)) {
            qa6Var.a.N = k96Var.N;
        }
        if (h0(k96Var, 4194304L)) {
            qa6Var.a.O = k96Var.O;
        }
        if (h0(k96Var, 8388608L)) {
            qa6Var.a.P = k96Var.P;
        }
        if (h0(k96Var, 16777216L)) {
            qa6Var.a.Q = k96Var.Q;
        }
        if (h0(k96Var, 33554432L)) {
            qa6Var.a.R = k96Var.R;
        }
        if (h0(k96Var, 1048576L)) {
            qa6Var.a.M = k96Var.M;
        }
        if (h0(k96Var, 268435456L)) {
            qa6Var.a.U = k96Var.U;
        }
        if (h0(k96Var, 536870912L)) {
            qa6Var.a.h0 = k96Var.h0;
        }
        if (h0(k96Var, 1073741824L)) {
            qa6Var.a.V = k96Var.V;
        }
        if (h0(k96Var, 67108864L)) {
            qa6Var.a.S = k96Var.S;
        }
        if (h0(k96Var, 134217728L)) {
            qa6Var.a.T = k96Var.T;
        }
        if (h0(k96Var, 8589934592L)) {
            qa6Var.a.Y = k96Var.Y;
        }
        if (h0(k96Var, 17179869184L)) {
            qa6Var.a.Z = k96Var.Z;
        }
        if (h0(k96Var, 137438953472L)) {
            qa6Var.a.j0 = k96Var.j0;
        }
    }

    public void R0(qa6 qa6Var, q96 q96Var) {
        boolean z = ((s96) q96Var).b == null;
        k96 k96Var = qa6Var.a;
        Float fValueOf = Float.valueOf(1.0f);
        Boolean bool = Boolean.TRUE;
        k96Var.Q = bool;
        if (!z) {
            bool = Boolean.FALSE;
        }
        k96Var.L = bool;
        k96Var.M = null;
        k96Var.U = null;
        k96Var.G = fValueOf;
        k96Var.S = n86.y;
        k96Var.T = fValueOf;
        k96Var.V = null;
        k96Var.W = null;
        k96Var.X = fValueOf;
        k96Var.Y = null;
        k96Var.Z = fValueOf;
        k96Var.i0 = 1;
        k96 k96Var2 = q96Var.e;
        if (k96Var2 != null) {
            Q0(qa6Var, k96Var2);
        }
        ArrayList arrayList = ((ja6) this.z).b.b;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (n90 n90Var : ((ja6) this.z).b.b) {
                if (f21.l(n90Var.a, q96Var)) {
                    Q0(qa6Var, n90Var.b);
                }
            }
        }
        k96 k96Var3 = q96Var.f;
        if (k96Var3 != null) {
            Q0(qa6Var, k96Var3);
        }
    }

    public void S0() {
        int iG;
        k96 k96Var = ((qa6) this.A).a;
        t96 t96Var = k96Var.Y;
        if (t96Var instanceof n86) {
            iG = ((n86) t96Var).x;
        } else if (!(t96Var instanceof o86)) {
            return;
        } else {
            iG = k96Var.H.x;
        }
        Float f = k96Var.Z;
        if (f != null) {
            iG = G(f.floatValue(), iG);
        }
        ((Canvas) this.y).drawColor(iG);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002e */
    public List T(jg5 jg5Var, la4 la4Var, boolean z, boolean z2, Boolean bool, boolean z3) {
        List list;
        dz5 dz5VarN = ak4.n(jg5Var, z, z2, bool, z3, (pm4) this.y, (td4) this.D);
        if (dz5VarN == null) {
            if (jg5Var instanceof hg5) {
                dt6 dt6Var = (dt6) ((jg5) ((hg5) jg5Var)).d;
                on3 on3Var = dt6Var instanceof on3 ? (on3) dt6Var : null;
                if (on3Var != null) {
                    dz5VarN = on3Var.x;
                } else {
                    dz5VarN = null;
                }
            } else {
                dz5VarN = null;
            }
        }
        return (dz5VarN == null || (list = (List) ((dd) ((dw3) this.z).invoke(dz5VarN)).a.get(la4Var)) == null) ? dr1.x : list;
    }

    public boolean T0() {
        Boolean bool = ((qa6) this.A).a.R;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public qa6 W(q96 q96Var) {
        qa6 qa6Var = new qa6();
        Q0(qa6Var, k96.a());
        X(q96Var, qa6Var);
        return qa6Var;
    }

    public void X(s96 s96Var, qa6 qa6Var) {
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (s96Var instanceof q96) {
                arrayList.add(0, (q96) s96Var);
            }
            Object obj = s96Var.b;
            if (obj == null) {
                break;
            } else {
                s96Var = (s96) obj;
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            R0(qa6Var, (q96) it.next());
        }
        qa6 qa6Var2 = (qa6) this.A;
        qa6Var.g = qa6Var2.g;
        qa6Var.f = qa6Var2.f;
    }

    public qa0 Y(String str) {
        return (qa0) ((HashMap) this.y).get(str);
    }

    public int Z() {
        int i;
        k96 k96Var = ((qa6) this.A).a;
        if (k96Var.f0 == 1 || (i = k96Var.g0) == 2) {
            return k96Var.g0;
        }
        return i == 1 ? 3 : 1;
    }

    public Object a(Class cls) {
        if (!((Set) this.y).contains(nh5.a(cls))) {
            throw new ce1(pa3.k("Attempting to request an undeclared dependency ", ".", cls));
        }
        Object objA = ((vn0) this.D).a(cls);
        return !cls.equals(gh5.class) ? objA : new w46((Set) this.C, (gh5) objA);
    }

    public Set b(nh5 nh5Var) {
        if (((Set) this.A).contains(nh5Var)) {
            return ((vn0) this.D).b(nh5Var);
        }
        jf4.h(nh5Var, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    public qa0 b0(String str) {
        HashMap map = (HashMap) this.y;
        qa0 qa0Var = (qa0) map.get(str);
        if (qa0Var != null) {
            return qa0Var;
        }
        SparseArray sparseArray = (SparseArray) this.z;
        int size = sparseArray.size();
        int i = 0;
        int iKeyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (iKeyAt < 0) {
            while (i < size && i == sparseArray.keyAt(i)) {
                i++;
            }
            iKeyAt = i;
        }
        qa0 qa0Var2 = new qa0(iKeyAt, str, w71.c);
        map.put(str, qa0Var2);
        sparseArray.put(iKeyAt, str);
        ((SparseBooleanArray) this.B).put(iKeyAt, true);
        ((ra0) this.C).h(qa0Var2);
        return qa0Var2;
    }

    public List c(jg5 jg5Var, s3 s3Var, int i) {
        s3Var.getClass();
        if (i == 0) {
            throw null;
        }
        if (i == 2) {
            return l0(jg5Var, (if5) s3Var, e1.x);
        }
        la4 la4VarA0 = a0(s3Var, (wi4) jg5Var.b, (ki7) jg5Var.c, i, false);
        return la4VarA0 == null ? dr1.x : U(this, jg5Var, la4VarA0, null, false, 60);
    }

    public Object d(jg5 jg5Var, if5 if5Var, vn3 vn3Var) {
        if5Var.getClass();
        return k0(jg5Var, if5Var, 3, vn3Var, d1.y);
    }

    public ColorStateList d0(Context context, int i) {
        if (i == R.drawable.abc_edit_text_material) {
            return lq7.y(context, R.color.abc_tint_edittext);
        }
        if (i == 2131230826) {
            return lq7.y(context, R.color.abc_tint_switch_track);
        }
        if (i != R.drawable.abc_switch_thumb_material) {
            if (i == R.drawable.abc_btn_default_mtrl_shape) {
                return H(context, y97.c(context, R.attr.colorButtonNormal));
            }
            if (i == R.drawable.abc_btn_borderless_material) {
                return H(context, 0);
            }
            if (i == R.drawable.abc_btn_colored_material) {
                return H(context, y97.c(context, R.attr.colorAccent));
            }
            if (i == 2131230821 || i == R.drawable.abc_spinner_textfield_background_material) {
                return lq7.y(context, R.color.abc_tint_spinner);
            }
            if (w(i, (int[]) this.z)) {
                return y97.d(context, R.attr.colorControlNormal);
            }
            if (w(i, (int[]) this.C)) {
                return lq7.y(context, R.color.abc_tint_default);
            }
            if (w(i, (int[]) this.D)) {
                return lq7.y(context, R.color.abc_tint_btn_checkable);
            }
            if (i == R.drawable.abc_seekbar_thumb_material) {
                return lq7.y(context, R.color.abc_tint_seek_thumb);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList colorStateListD = y97.d(context, R.attr.colorSwitchThumbNormal);
        if (colorStateListD == null || !colorStateListD.isStateful()) {
            iArr[0] = y97.b;
            iArr2[0] = y97.b(context, R.attr.colorSwitchThumbNormal);
            iArr[1] = y97.e;
            iArr2[1] = y97.c(context, R.attr.colorControlActivated);
            iArr[2] = y97.f;
            iArr2[2] = y97.c(context, R.attr.colorSwitchThumbNormal);
        } else {
            int[] iArr3 = y97.b;
            iArr[0] = iArr3;
            iArr2[0] = colorStateListD.getColorForState(iArr3, 0);
            iArr[1] = y97.e;
            iArr2[1] = y97.c(context, R.attr.colorControlActivated);
            iArr[2] = y97.f;
            iArr2[2] = colorStateListD.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    public wg5 e(Class cls) {
        return m(nh5.a(cls));
    }

    public void e0(long j) {
        ra0 ra0Var;
        SparseArray sparseArray = (SparseArray) this.z;
        HashMap map = (HashMap) this.y;
        ra0 ra0Var2 = (ra0) this.C;
        ra0Var2.k(j);
        ra0 ra0Var3 = (ra0) this.D;
        if (ra0Var3 != null) {
            ra0Var3.k(j);
        }
        if (ra0Var2.exists() || (ra0Var = (ra0) this.D) == null || !ra0Var.exists()) {
            ra0Var2.n(map, sparseArray);
        } else {
            ((ra0) this.D).n(map, sparseArray);
            ra0Var2.d(map);
        }
        ra0 ra0Var4 = (ra0) this.D;
        if (ra0Var4 != null) {
            ra0Var4.delete();
            this.D = null;
        }
    }

    public List f(jg5 jg5Var, if5 if5Var) {
        if5Var.getClass();
        return l0(jg5Var, if5Var, e1.z);
    }

    public boolean f0(uh0 uh0Var) {
        dz5 dz5VarK;
        if (uh0Var.e() != null && t73.d(uh0Var.f().b(), "Container") && (dz5VarK = x78.k((pm4) this.y, uh0Var, (td4) this.D)) != null) {
            LinkedHashSet linkedHashSet = bu6.a;
            Class cls = dz5VarK.a;
            cls.getClass();
            a3 a3VarP = ua1.p(cls.getDeclaredAnnotations());
            boolean z = false;
            while (a3VarP.hasNext()) {
                Annotation annotation = (Annotation) a3VarP.next();
                annotation.getClass();
                if (by5.a(yh7.q(yh7.m(annotation))).equals(ff3.b)) {
                    z = true;
                }
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public ArrayList g(sf5 sf5Var, wi4 wi4Var) {
        sf5Var.getClass();
        wi4Var.getClass();
        Object objK = sf5Var.k(ah3.f);
        objK.getClass();
        Iterable<he5> iterable = (Iterable) objK;
        ArrayList arrayList = new ArrayList(il0.j0(iterable, 10));
        for (he5 he5Var : iterable) {
            he5Var.getClass();
            arrayList.add(((ba5) this.C).A0(he5Var, wi4Var));
        }
        return arrayList;
    }

    public Object h(jg5 jg5Var, if5 if5Var, vn3 vn3Var) {
        if5Var.getClass();
        return k0(jg5Var, if5Var, 2, vn3Var, d1.z);
    }

    public ArrayList i(xf5 xf5Var, wi4 wi4Var) {
        xf5Var.getClass();
        wi4Var.getClass();
        Object objK = xf5Var.k(ah3.h);
        objK.getClass();
        Iterable<he5> iterable = (Iterable) objK;
        ArrayList arrayList = new ArrayList(il0.j0(iterable, 10));
        for (he5 he5Var : iterable) {
            he5Var.getClass();
            arrayList.add(((ba5) this.C).A0(he5Var, wi4Var));
        }
        return arrayList;
    }

    public bo0 i0(uh0 uh0Var, dt6 dt6Var, List list) {
        list.getClass();
        return new bo0(this, qx4.v((of4) this.A, uh0Var, (r57) this.B), uh0Var, list, dt6Var);
    }

    public List j(jg5 jg5Var, ve5 ve5Var) {
        jg5Var.getClass();
        return U(this, jg5Var, new la4(((wi4) jg5Var.b).getString(ve5Var.A) + '#' + yh0.b(((hg5) jg5Var).g.b())), null, false, 60);
    }

    public bo0 j0(uh0 uh0Var, ay5 ay5Var, List list) {
        list.getClass();
        if (bu6.a.contains(uh0Var)) {
            return null;
        }
        return i0(uh0Var, ay5Var, list);
    }

    public List k(jg5 jg5Var, if5 if5Var) {
        if5Var.getClass();
        return l0(jg5Var, if5Var, e1.y);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0038 */
    public Object k0(jg5 jg5Var, if5 if5Var, int i, vn3 vn3Var, Function2 function2) {
        Object objInvoke;
        dz5 dz5VarN = ak4.n(jg5Var, true, true, ya2.B.d(if5Var.A), bh3.d(if5Var), (pm4) this.y, (td4) this.D);
        if (dz5VarN == null) {
            if (jg5Var instanceof hg5) {
                dt6 dt6Var = (dt6) ((jg5) ((hg5) jg5Var)).d;
                on3 on3Var = dt6Var instanceof on3 ? (on3) dt6Var : null;
                if (on3Var != null) {
                    dz5VarN = on3Var.x;
                } else {
                    dz5VarN = null;
                }
            } else {
                dz5VarN = null;
            }
        }
        if (dz5VarN != null) {
            td4 td4Var = (td4) dz5VarN.b.d;
            td4 td4Var2 = rf1.e;
            td4Var2.getClass();
            la4 la4VarA0 = a0(if5Var, (wi4) jg5Var.b, (ki7) jg5Var.c, i, td4Var.a(((g00) td4Var2).b, ((g00) td4Var2).c, ((g00) td4Var2).d));
            if (la4VarA0 != null && (objInvoke = function2.invoke(((dw3) this.z).invoke(dz5VarN), la4VarA0)) != null) {
                if (cn7.a(vn3Var)) {
                    objInvoke = (pq0) objInvoke;
                    if (objInvoke instanceof y80) {
                        return new nj7(((Number) ((pq0) ((y80) objInvoke)).a).byteValue());
                    }
                    if (objInvoke instanceof yo6) {
                        return new nj7(((Number) ((pq0) ((yo6) objInvoke)).a).shortValue());
                    }
                    if (objInvoke instanceof o63) {
                        return new nj7(((Number) ((pq0) ((o63) objInvoke)).a).intValue());
                    }
                    if (objInvoke instanceof ly3) {
                        return new nj7(((Number) ((pq0) ((ly3) objInvoke)).a).longValue());
                    }
                }
                return objInvoke;
            }
        }
        return null;
    }

    public wg5 l(nh5 nh5Var) {
        if (((Set) this.B).contains(nh5Var)) {
            return ((vn0) this.D).l(nh5Var);
        }
        jf4.h(nh5Var, ">>.", "Attempting to request an undeclared dependency Provider<Set<");
        return null;
    }

    public List l0(jg5 jg5Var, if5 if5Var, e1 e1Var) {
        ki7 ki7Var = (ki7) jg5Var.c;
        Boolean boolD = ya2.B.d(if5Var.A);
        boolean zD = bh3.d(if5Var);
        wi4 wi4Var = (wi4) jg5Var.b;
        if (e1Var == e1.x) {
            la4 la4VarE = qx4.E(if5Var, wi4Var, ki7Var, 40);
            if (la4VarE != null) {
                return U(this, jg5Var, la4VarE, boolD, zD, 8);
            }
        } else {
            la4 la4VarE2 = qx4.E(if5Var, wi4Var, ki7Var, 48);
            if (la4VarE2 != null) {
                if (m17.j0(la4VarE2.a, "$delegate", false) == (e1Var == e1.z)) {
                    return T(jg5Var, la4VarE2, true, true, boolD, zD);
                }
            }
        }
        return dr1.x;
    }

    public wg5 m(nh5 nh5Var) {
        if (((Set) this.z).contains(nh5Var)) {
            return ((vn0) this.D).m(nh5Var);
        }
        jf4.h(nh5Var, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    public Path m0(l86 l86Var) {
        w86 w86Var = l86Var.o;
        float fD = w86Var != null ? w86Var.d(this) : 0.0f;
        w86 w86Var2 = l86Var.p;
        float fE = w86Var2 != null ? w86Var2.e(this) : 0.0f;
        float fA = l86Var.q.a(this);
        float f = fD - fA;
        float f2 = fE - fA;
        float f3 = fD + fA;
        float f4 = fE + fA;
        if (((p96) l86Var).h == null) {
            float f5 = 2.0f * fA;
            ((p96) l86Var).h = new k86(f, f2, f5, f5);
        }
        float f6 = fA * 0.5522848f;
        Path path = new Path();
        path.moveTo(fD, f2);
        float f7 = fD + f6;
        float f8 = fE - f6;
        path.cubicTo(f7, f2, f3, f8, f3, fE);
        float f9 = fE + f6;
        path.cubicTo(f3, f9, f7, f4, fD, f4);
        float f10 = fD - f6;
        path.cubicTo(f10, f4, f, f9, f, fE);
        path.cubicTo(f, f8, f10, f2, fD, f2);
        path.close();
        return path;
    }

    public Object n(nh5 nh5Var) {
        if (((Set) this.y).contains(nh5Var)) {
            return ((vn0) this.D).n(nh5Var);
        }
        jf4.h(nh5Var, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    public Path n0(q86 q86Var) {
        w86 w86Var = q86Var.o;
        float fD = w86Var != null ? w86Var.d(this) : 0.0f;
        w86 w86Var2 = q86Var.p;
        float fE = w86Var2 != null ? w86Var2.e(this) : 0.0f;
        float fD2 = q86Var.q.d(this);
        float fE2 = q86Var.r.e(this);
        float f = fD - fD2;
        float f2 = fE - fE2;
        float f3 = fD + fD2;
        float f4 = fE + fE2;
        if (((p96) q86Var).h == null) {
            ((p96) q86Var).h = new k86(f, f2, fD2 * 2.0f, 2.0f * fE2);
        }
        float f5 = fD2 * 0.5522848f;
        float f6 = fE2 * 0.5522848f;
        Path path = new Path();
        path.moveTo(fD, f2);
        float f7 = fD + f5;
        float f8 = fE - f6;
        path.cubicTo(f7, f2, f3, f8, f3, fE);
        float f9 = fE + f6;
        path.cubicTo(f3, f9, f7, f4, fD, f4);
        float f10 = fD - f5;
        path.cubicTo(f10, f4, f, f9, f, fE);
        path.cubicTo(f, f8, f10, f2, fD, f2);
        path.close();
        return path;
    }

    public List o(jg5 jg5Var, s3 s3Var, int i) {
        s3Var.getClass();
        if (i == 0) {
            throw null;
        }
        la4 la4VarA0 = a0(s3Var, (wi4) jg5Var.b, (ki7) jg5Var.c, i, false);
        return la4VarA0 != null ? U(this, jg5Var, new la4(la4VarA0.a.concat("@0")), null, false, 60) : dr1.x;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0046 */
    /* JADX WARN: Code duplicated, block: B:17:0x004c */
    /* JADX WARN: Code duplicated, block: B:20:0x0051 */
    /* JADX WARN: Code duplicated, block: B:21:0x0057 */
    /* JADX WARN: Code duplicated, block: B:24:0x0068 */
    /* JADX WARN: Code duplicated, block: B:29:0x007f */
    public Path p0(h96 h96Var) {
        float fD;
        float fE;
        float fMin;
        w86 w86Var;
        float fD2;
        w86 w86Var2;
        float fE2;
        float fD3;
        float fE3;
        float f;
        float f2;
        Path path;
        w86 w86Var3 = h96Var.s;
        if (w86Var3 == null && h96Var.t == null) {
            fD = 0.0f;
        } else {
            w86 w86Var4 = h96Var.t;
            if (w86Var3 != null) {
                if (w86Var4 == null) {
                    fD = w86Var3.d(this);
                } else {
                    fD = w86Var3.d(this);
                    fE = h96Var.t.e(this);
                }
                fMin = Math.min(fD, h96Var.q.d(this) / 2.0f);
                float fMin2 = Math.min(fE, h96Var.r.e(this) / 2.0f);
                w86Var = h96Var.o;
                if (w86Var != null) {
                    fD2 = w86Var.d(this);
                } else {
                    fD2 = 0.0f;
                }
                w86Var2 = h96Var.p;
                if (w86Var2 != null) {
                    fE2 = w86Var2.e(this);
                } else {
                    fE2 = 0.0f;
                }
                fD3 = h96Var.q.d(this);
                fE3 = h96Var.r.e(this);
                if (((p96) h96Var).h == null) {
                    ((p96) h96Var).h = new k86(fD2, fE2, fD3, fE3);
                }
                f = fD3 + fD2;
                f2 = fE2 + fE3;
                path = new Path();
                if (fMin != 0.0f || fMin2 == 0.0f) {
                    path.moveTo(fD2, fE2);
                    path.lineTo(f, fE2);
                    path.lineTo(f, f2);
                    path.lineTo(fD2, f2);
                    path.lineTo(fD2, fE2);
                } else {
                    float f3 = fMin * 0.5522848f;
                    float f4 = 0.5522848f * fMin2;
                    float f5 = fE2 + fMin2;
                    path.moveTo(fD2, f5);
                    float f6 = f5 - f4;
                    float f7 = fD2 + fMin;
                    float f8 = f7 - f3;
                    path.cubicTo(fD2, f6, f8, fE2, f7, fE2);
                    float f9 = f - fMin;
                    path.lineTo(f9, fE2);
                    float f10 = f9 + f3;
                    path.cubicTo(f10, fE2, f, f6, f, f5);
                    float f11 = f2 - fMin2;
                    path.lineTo(f, f11);
                    float f12 = f11 + f4;
                    path.cubicTo(f, f12, f10, f2, f9, f2);
                    path.lineTo(f7, f2);
                    float f13 = fD2;
                    path.cubicTo(f8, f2, f13, f12, fD2, f11);
                    path.lineTo(f13, f5);
                }
                path.close();
                return path;
            }
            fD = w86Var4.e(this);
        }
        fE = fD;
        fMin = Math.min(fD, h96Var.q.d(this) / 2.0f);
        float fMin3 = Math.min(fE, h96Var.r.e(this) / 2.0f);
        w86Var = h96Var.o;
        if (w86Var != null) {
            fD2 = w86Var.d(this);
        } else {
            fD2 = 0.0f;
        }
        w86Var2 = h96Var.p;
        if (w86Var2 != null) {
            fE2 = w86Var2.e(this);
        } else {
            fE2 = 0.0f;
        }
        fD3 = h96Var.q.d(this);
        fE3 = h96Var.r.e(this);
        if (((p96) h96Var).h == null) {
            ((p96) h96Var).h = new k86(fD2, fE2, fD3, fE3);
        }
        f = fD3 + fD2;
        f2 = fE2 + fE3;
        path = new Path();
        if (fMin != 0.0f) {
            path.moveTo(fD2, fE2);
            path.lineTo(f, fE2);
            path.lineTo(f, f2);
            path.lineTo(fD2, f2);
            path.lineTo(fD2, fE2);
        } else {
            path.moveTo(fD2, fE2);
            path.lineTo(f, fE2);
            path.lineTo(f, f2);
            path.lineTo(fD2, f2);
            path.lineTo(fD2, fE2);
        }
        path.close();
        return path;
    }

    public k86 q0(w86 w86Var, w86 w86Var2, w86 w86Var3, w86 w86Var4) {
        float fD = w86Var != null ? w86Var.d(this) : 0.0f;
        float fE = w86Var2 != null ? w86Var2.e(this) : 0.0f;
        qa6 qa6Var = (qa6) this.A;
        k86 k86Var = qa6Var.g;
        if (k86Var == null) {
            k86Var = qa6Var.f;
        }
        return new k86(fD, fE, w86Var3 != null ? w86Var3.d(this) : k86Var.c, w86Var4 != null ? w86Var4.e(this) : k86Var.d);
    }

    public void r0(String str) {
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.B;
        HashMap map = (HashMap) this.y;
        qa0 qa0Var = (qa0) map.get(str);
        if (qa0Var != null && qa0Var.c.isEmpty() && qa0Var.d.isEmpty()) {
            map.remove(str);
            int i = qa0Var.a;
            boolean z = sparseBooleanArray.get(i);
            ((ra0) this.C).e(qa0Var, z);
            SparseArray sparseArray = (SparseArray) this.z;
            if (z) {
                sparseArray.remove(i);
                sparseBooleanArray.delete(i);
            } else {
                sparseArray.put(i, null);
                ((SparseBooleanArray) this.A).put(i, true);
            }
        }
    }

    public void s(String str, String str2) {
        HashMap map = (HashMap) this.D;
        if (map != null) {
            map.put(str, str2);
        } else {
            a66.m("Property \"autoMetadata\" has not been set");
        }
    }

    public nc1 s0() {
        nc1 nc1Var = new nc1(false);
        nc1Var.C = new LinkedHashMap();
        nc1Var.y = (jv2) this.y;
        nc1Var.z = (String) this.z;
        nc1Var.B = (k26) this.B;
        Map map = (Map) this.C;
        nc1Var.C = map.isEmpty() ? new LinkedHashMap() : new LinkedHashMap(map);
        nc1Var.A = ((fr2) this.A).c();
        return nc1Var;
    }

    public void t(qi2 qi2Var, z84 z84Var, kb7 kb7Var) {
        if (z84Var == null) {
            return;
        }
        if (kb7Var.b(z84Var.a) != -1) {
            qi2Var.Q(z84Var, kb7Var);
            return;
        }
        kb7 kb7Var2 = (kb7) ((l06) this.A).get(z84Var);
        if (kb7Var2 != null) {
            qi2Var.Q(z84Var, kb7Var2);
        }
    }

    public Path t0(p96 p96Var, boolean z) {
        Path path;
        Path pathT0;
        Path pathY;
        ((Stack) this.B).push((qa6) this.A);
        qa6 qa6Var = new qa6((qa6) this.A);
        this.A = qa6Var;
        R0(qa6Var, p96Var);
        if (!J() || !T0()) {
            this.A = (qa6) ((Stack) this.B).pop();
            return null;
        }
        if (p96Var instanceof ha6) {
            if (!z) {
                N("<use> elements inside a <clipPath> cannot reference another <use>", new Object[0]);
            }
            ha6 ha6Var = (ha6) p96Var;
            q96 q96VarE = ((s96) p96Var).a.e(ha6Var.o);
            if (q96VarE == null) {
                N("Use reference '%s' not found", ha6Var.o);
                this.A = (qa6) ((Stack) this.B).pop();
                return null;
            }
            if (!(q96VarE instanceof p96)) {
                this.A = (qa6) ((Stack) this.B).pop();
                return null;
            }
            pathT0 = t0((p96) q96VarE, false);
            if (pathT0 != null) {
                if (((p96) ha6Var).h == null) {
                    ((p96) ha6Var).h = z(pathT0);
                }
                Matrix matrix = ((t86) ha6Var).n;
                if (matrix != null) {
                    pathT0.transform(matrix);
                }
                if (((qa6) this.A).a.U != null && (pathY = y(p96Var, p96Var.h)) != null) {
                    pathT0.op(pathY, Path.Op.INTERSECT);
                }
                this.A = (qa6) ((Stack) this.B).pop();
                return pathT0;
            }
            return null;
        }
        if (p96Var instanceof s86) {
            s86 s86Var = (s86) p96Var;
            if (p96Var instanceof c96) {
                path = (Path) new ma6(((c96) p96Var).o).c;
                if (p96Var.h == null) {
                    p96Var.h = z(path);
                }
            } else if (p96Var instanceof h96) {
                path = p0((h96) p96Var);
            } else if (p96Var instanceof l86) {
                path = m0((l86) p96Var);
            } else if (p96Var instanceof q86) {
                path = n0((q86) p96Var);
            } else {
                path = p96Var instanceof f96 ? o0((f96) p96Var) : null;
            }
            if (path != null) {
                if (((p96) s86Var).h == null) {
                    ((p96) s86Var).h = z(path);
                }
                Matrix matrix2 = s86Var.n;
                if (matrix2 != null) {
                    path.transform(matrix2);
                }
                int i = ((qa6) this.A).a.h0;
                path.setFillType((i == 0 || i != 2) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
            }
            return null;
        }
        if (!(p96Var instanceof ba6)) {
            N("Invalid %s element found in clipPath definition", p96Var.o());
            return null;
        }
        ba6 ba6Var = (ba6) p96Var;
        ArrayList arrayList = ((fa6) ba6Var).n;
        float fE = 0.0f;
        float fD = (arrayList == null || arrayList.size() == 0) ? 0.0f : ((w86) ((fa6) ba6Var).n.get(0)).d(this);
        ArrayList arrayList2 = ((fa6) ba6Var).o;
        float fE2 = (arrayList2 == null || arrayList2.size() == 0) ? 0.0f : ((w86) ((fa6) ba6Var).o.get(0)).e(this);
        ArrayList arrayList3 = ((fa6) ba6Var).p;
        float fD2 = (arrayList3 == null || arrayList3.size() == 0) ? 0.0f : ((w86) ((fa6) ba6Var).p.get(0)).d(this);
        ArrayList arrayList4 = ((fa6) ba6Var).q;
        if (arrayList4 != null && arrayList4.size() != 0) {
            fE = ((w86) ((fa6) ba6Var).q.get(0)).e(this);
        }
        if (((qa6) this.A).a.g0 != 1) {
            float fA = A(ba6Var);
            if (((qa6) this.A).a.g0 == 2) {
                fA /= 2.0f;
            }
            fD -= fA;
        }
        if (((p96) ba6Var).h == null) {
            pa6 pa6Var = new pa6(this, fD, fE2);
            M(ba6Var, pa6Var);
            Object obj = pa6Var.p;
            RectF rectF = (RectF) obj;
            ((p96) ba6Var).h = new k86(rectF.left, rectF.top, rectF.width(), ((RectF) obj).height());
        }
        path = new Path();
        M(ba6Var, new pa6(this, fD + fD2, fE2 + fE, path));
        Matrix matrix3 = ba6Var.r;
        if (matrix3 != null) {
            path.transform(matrix3);
        }
        int i2 = ((qa6) this.A).a.h0;
        path.setFillType((i2 == 0 || i2 != 2) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
        pathT0 = path;
        if (((qa6) this.A).a.U != null) {
            pathT0.op(pathY, Path.Op.INTERSECT);
        }
        this.A = (qa6) ((Stack) this.B).pop();
        return pathT0;
    }

    public String toString() {
        switch (this.x) {
            case 11:
                Map map = (Map) this.C;
                StringBuilder sb = new StringBuilder("Request{method=");
                sb.append((String) this.z);
                sb.append(", url=");
                sb.append((jv2) this.y);
                fr2 fr2Var = (fr2) this.A;
                if (fr2Var.size() != 0) {
                    sb.append(", headers=[");
                    Iterator it = fr2Var.iterator();
                    int i = 0;
                    while (true) {
                        a3 a3Var = (a3) it;
                        if (a3Var.hasNext()) {
                            Object next = a3Var.next();
                            int i2 = i + 1;
                            if (i < 0) {
                                hl0.c0();
                                throw null;
                            }
                            Pair pair = (Pair) next;
                            String str = (String) pair.x;
                            String str2 = (String) pair.y;
                            if (i > 0) {
                                sb.append(", ");
                            }
                            sb.append(str);
                            sb.append(':');
                            sb.append(str2);
                            i = i2;
                        } else {
                            sb.append(']');
                        }
                    }
                }
                if (!map.isEmpty()) {
                    sb.append(", tags=");
                    sb.append(map);
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public ArrayList u(hg5 hg5Var) {
        hg5Var.getClass();
        dt6 dt6Var = (dt6) ((jg5) hg5Var).d;
        on3 on3Var = dt6Var instanceof on3 ? (on3) dt6Var : null;
        dz5 dz5Var = on3Var != null ? on3Var.x : null;
        if (dz5Var == null) {
            jf4.q(hg5Var.g.a(), "Class for loading annotations is not found: ");
            return null;
        }
        ArrayList arrayList = new ArrayList(1);
        Class cls = dz5Var.a;
        cls.getClass();
        a3 a3VarP = ua1.p(cls.getDeclaredAnnotations());
        while (a3VarP.hasNext()) {
            Annotation annotation = (Annotation) a3VarP.next();
            annotation.getClass();
            Class clsQ = yh7.q(yh7.m(annotation));
            bo0 bo0VarJ0 = j0(by5.a(clsQ), new ay5(annotation), arrayList);
            if (bo0VarJ0 != null) {
                lq7.D(bo0VarJ0, annotation, clsQ);
            }
        }
        return arrayList;
    }

    public void u0(k86 k86Var) {
        Canvas canvas = (Canvas) this.y;
        if (((qa6) this.A).a.V != null) {
            Paint paint = new Paint();
            PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
            paint.setXfermode(new PorterDuffXfermode(mode));
            canvas.saveLayer(null, paint, 31);
            Paint paint2 = new Paint();
            paint2.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.2127f, 0.7151f, 0.0722f, 0.0f, 0.0f})));
            canvas.saveLayer(null, paint2, 31);
            z86 z86Var = (z86) ((ja6) this.z).e(((qa6) this.A).a.V);
            B0(z86Var, k86Var);
            canvas.restore();
            Paint paint3 = new Paint();
            paint3.setXfermode(new PorterDuffXfermode(mode));
            canvas.saveLayer(null, paint3, 31);
            B0(z86Var, k86Var);
            canvas.restore();
            canvas.restore();
        }
        J0();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0029 */
    public List v(jg5 jg5Var, s3 s3Var, int i, int i2, ag5 ag5Var) {
        s3Var.getClass();
        if (i == 0) {
            throw null;
        }
        int i3 = 0;
        la4 la4VarA0 = a0(s3Var, (wi4) jg5Var.b, (ki7) jg5Var.c, i, false);
        if (la4VarA0 == null) {
            return dr1.x;
        }
        if (s3Var instanceof af5) {
            int i4 = ((af5) s3Var).z;
            if ((i4 & 32) == 32 || (i4 & 64) == 64) {
                i3 = 1;
            }
        } else if (s3Var instanceof if5) {
            int i5 = ((if5) s3Var).z;
            if ((i5 & 32) == 32 || (i5 & 64) == 64) {
                i3 = 1;
            }
        } else {
            if (!(s3Var instanceof ne5)) {
                throw new UnsupportedOperationException("Unsupported message: " + s3Var.getClass());
            }
            hg5 hg5Var = (hg5) jg5Var;
            if (hg5Var.h == je5.A) {
                i3 = 2;
            } else if (hg5Var.i) {
                i3 = 1;
            }
        }
        return U(this, jg5Var, new la4(la4VarA0.a + '@' + (i2 + i3)), null, false, 60);
    }

    public boolean v0() {
        q96 q96VarE;
        int i = 0;
        if (((qa6) this.A).a.G.floatValue() >= 1.0f && ((qa6) this.A).a.V == null) {
            return false;
        }
        Canvas canvas = (Canvas) this.y;
        int iFloatValue = (int) (((qa6) this.A).a.G.floatValue() * 256.0f);
        if (iFloatValue >= 0) {
            i = 255;
            if (iFloatValue <= 255) {
                i = iFloatValue;
            }
        }
        canvas.saveLayerAlpha(null, i, 31);
        ((Stack) this.B).push((qa6) this.A);
        qa6 qa6Var = new qa6((qa6) this.A);
        this.A = qa6Var;
        String str = qa6Var.a.V;
        if (str != null && ((q96VarE = ((ja6) this.z).e(str)) == null || !(q96VarE instanceof z86))) {
            N("Mask reference '%s' not found", ((qa6) this.A).a.V);
            ((qa6) this.A).a.V = null;
        }
        return true;
    }

    public void w0(l96 l96Var, k86 k86Var, k86 k86Var2, ta5 ta5Var) {
        if (k86Var.c == 0.0f || k86Var.d == 0.0f) {
            return;
        }
        if (ta5Var == null && (ta5Var = ((u96) l96Var).n) == null) {
            ta5Var = ta5.d;
        }
        R0((qa6) this.A, l96Var);
        if (J()) {
            qa6 qa6Var = (qa6) this.A;
            qa6Var.f = k86Var;
            if (!qa6Var.a.L.booleanValue()) {
                k86 k86Var3 = ((qa6) this.A).f;
                E0(k86Var3.a, k86Var3.b, k86Var3.c, k86Var3.d);
            }
            D(l96Var, ((qa6) this.A).f);
            Canvas canvas = (Canvas) this.y;
            qa6 qa6Var2 = (qa6) this.A;
            if (k86Var2 != null) {
                canvas.concat(B(qa6Var2.f, k86Var2, ta5Var));
                ((qa6) this.A).g = ((w96) l96Var).o;
            } else {
                k86 k86Var4 = qa6Var2.f;
                canvas.translate(k86Var4.a, k86Var4.b);
            }
            boolean zV0 = v0();
            S0();
            y0(l96Var, true);
            if (zV0) {
                u0(((p96) l96Var).h);
            }
            P0(l96Var);
        }
    }

    public xt x() {
        String strConcat = ((String) this.y) == null ? " transportName" : "";
        if (((qr1) this.A) == null) {
            strConcat = strConcat.concat(" encodedPayload");
        }
        if (((Long) this.B) == null) {
            strConcat = strConcat.concat(" eventMillis");
        }
        if (((Long) this.C) == null) {
            strConcat = strConcat.concat(" uptimeMillis");
        }
        if (((HashMap) this.D) == null) {
            strConcat = strConcat.concat(" autoMetadata");
        }
        if (strConcat.isEmpty()) {
            return new xt((String) this.y, (Integer) this.z, (qr1) this.A, ((Long) this.B).longValue(), ((Long) this.C).longValue(), (HashMap) this.D);
        }
        a66.m("Missing required properties:".concat(strConcat));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void x0(s96 s96Var) {
        w86 w86Var;
        String str;
        int iIndexOf;
        Set setB;
        w86 w86Var2;
        Boolean bool;
        if (s96Var instanceof a96) {
            return;
        }
        K0();
        if ((s96Var instanceof q96) && (bool = ((q96) s96Var).d) != null) {
            ((qa6) this.A).h = bool.booleanValue();
        }
        if (s96Var instanceof l96) {
            l96 l96Var = (l96) s96Var;
            w0(l96Var, q0(l96Var.p, l96Var.q, l96Var.r, l96Var.s), ((w96) l96Var).o, ((u96) l96Var).n);
        } else {
            Bitmap bitmapDecodeByteArray = null;
            float fE = 0.0f;
            if (s96Var instanceof ha6) {
                ha6 ha6Var = (ha6) s96Var;
                Canvas canvas = (Canvas) this.y;
                w86 w86Var3 = ha6Var.r;
                if ((w86Var3 == null || !w86Var3.g()) && ((w86Var2 = ha6Var.s) == null || !w86Var2.g())) {
                    R0((qa6) this.A, ha6Var);
                    if (J()) {
                        s96 s96VarE = ((s96) ha6Var).a.e(ha6Var.o);
                        if (s96VarE == null) {
                            N("Use reference '%s' not found", ha6Var.o);
                        } else {
                            Matrix matrix = ((t86) ha6Var).n;
                            if (matrix != null) {
                                canvas.concat(matrix);
                            }
                            w86 w86Var4 = ha6Var.p;
                            float fD = w86Var4 != null ? w86Var4.d(this) : 0.0f;
                            w86 w86Var5 = ha6Var.q;
                            canvas.translate(fD, w86Var5 != null ? w86Var5.e(this) : 0.0f);
                            D(ha6Var, ((p96) ha6Var).h);
                            boolean zV0 = v0();
                            ((Stack) this.C).push(ha6Var);
                            ((Stack) this.D).push(((Canvas) this.y).getMatrix());
                            if (s96VarE instanceof l96) {
                                l96 l96Var2 = (l96) s96VarE;
                                k86 k86VarQ0 = q0(null, null, ha6Var.r, ha6Var.s);
                                K0();
                                w0(l96Var2, k86VarQ0, ((w96) l96Var2).o, ((u96) l96Var2).n);
                                J0();
                            } else if (s96VarE instanceof y96) {
                                w86 w86Var6 = ha6Var.r;
                                if (w86Var6 == null) {
                                    w86Var6 = new w86(100.0f, 9);
                                }
                                w86 w86Var7 = ha6Var.s;
                                if (w86Var7 == null) {
                                    w86Var7 = new w86(100.0f, 9);
                                }
                                k86 k86VarQ1 = q0(null, null, w86Var6, w86Var7);
                                K0();
                                y96 y96Var = (y96) s96VarE;
                                if (k86VarQ1.c != 0.0f && k86VarQ1.d != 0.0f) {
                                    ta5 ta5Var = ((u96) y96Var).n;
                                    if (ta5Var == null) {
                                        ta5Var = ta5.d;
                                    }
                                    R0((qa6) this.A, y96Var);
                                    qa6 qa6Var = (qa6) this.A;
                                    qa6Var.f = k86VarQ1;
                                    if (!qa6Var.a.L.booleanValue()) {
                                        k86 k86Var = ((qa6) this.A).f;
                                        E0(k86Var.a, k86Var.b, k86Var.c, k86Var.d);
                                    }
                                    k86 k86Var2 = ((w96) y96Var).o;
                                    qa6 qa6Var2 = (qa6) this.A;
                                    if (k86Var2 != null) {
                                        canvas.concat(B(qa6Var2.f, k86Var2, ta5Var));
                                        ((qa6) this.A).g = ((w96) y96Var).o;
                                    } else {
                                        k86 k86Var3 = qa6Var2.f;
                                        canvas.translate(k86Var3.a, k86Var3.b);
                                    }
                                    boolean zV1 = v0();
                                    y0(y96Var, true);
                                    if (zV1) {
                                        u0(((p96) y96Var).h);
                                    }
                                    P0(y96Var);
                                }
                                J0();
                            } else {
                                x0(s96VarE);
                            }
                            ((Stack) this.C).pop();
                            ((Stack) this.D).pop();
                            if (zV0) {
                                u0(((p96) ha6Var).h);
                            }
                            P0(ha6Var);
                        }
                    }
                }
            } else if (s96Var instanceof x96) {
                x96 x96Var = (x96) s96Var;
                R0((qa6) this.A, x96Var);
                if (J()) {
                    Matrix matrix2 = ((t86) x96Var).n;
                    if (matrix2 != null) {
                        ((Canvas) this.y).concat(matrix2);
                    }
                    D(x96Var, ((p96) x96Var).h);
                    boolean zV2 = v0();
                    String language = Locale.getDefault().getLanguage();
                    for (s96 s96Var2 : ((n96) x96Var).i) {
                        if (s96Var2 instanceof m96) {
                            m96 m96Var = (m96) s96Var2;
                            if (m96Var.c() == null && ((setB = m96Var.b()) == null || (!setB.isEmpty() && setB.contains(language)))) {
                                Set setG = m96Var.g();
                                if (setG != null) {
                                    if (E == null) {
                                        synchronized (sa6.class) {
                                            HashSet hashSet = new HashSet();
                                            E = hashSet;
                                            hashSet.add("Structure");
                                            E.add("BasicStructure");
                                            E.add("ConditionalProcessing");
                                            E.add("Image");
                                            E.add("Style");
                                            E.add("ViewportAttribute");
                                            E.add("Shape");
                                            E.add("BasicText");
                                            E.add("PaintAttribute");
                                            E.add("BasicPaintAttribute");
                                            E.add("OpacityAttribute");
                                            E.add("BasicGraphicsAttribute");
                                            E.add("Marker");
                                            E.add("Gradient");
                                            E.add("Pattern");
                                            E.add("Clip");
                                            E.add("BasicClip");
                                            E.add("Mask");
                                            E.add("View");
                                        }
                                    }
                                    if (setG.isEmpty() || !E.containsAll(setG)) {
                                    }
                                }
                                Set setM = m96Var.m();
                                if (setM == null) {
                                    Set setN = m96Var.n();
                                    if (setN == null) {
                                        x0(s96Var2);
                                        break;
                                    }
                                    setN.isEmpty();
                                } else {
                                    setM.isEmpty();
                                }
                            }
                        }
                    }
                    if (zV2) {
                        u0(((p96) x96Var).h);
                    }
                    P0(x96Var);
                }
            } else if (s96Var instanceof t86) {
                t86 t86Var = (t86) s96Var;
                R0((qa6) this.A, t86Var);
                if (J()) {
                    Matrix matrix3 = t86Var.n;
                    if (matrix3 != null) {
                        ((Canvas) this.y).concat(matrix3);
                    }
                    D(t86Var, ((p96) t86Var).h);
                    boolean zV3 = v0();
                    y0(t86Var, true);
                    if (zV3) {
                        u0(((p96) t86Var).h);
                    }
                    P0(t86Var);
                }
            } else if (s96Var instanceof v86) {
                v86 v86Var = (v86) s96Var;
                Canvas canvas2 = (Canvas) this.y;
                w86 w86Var8 = v86Var.r;
                if (w86Var8 != null && !w86Var8.g() && (w86Var = v86Var.s) != null && !w86Var.g() && (str = v86Var.o) != null) {
                    ta5 ta5Var2 = ((u96) v86Var).n;
                    if (ta5Var2 == null) {
                        ta5Var2 = ta5.d;
                    }
                    if (str.startsWith("data:") && str.length() >= 14 && (iIndexOf = str.indexOf(44)) >= 12 && ";base64".equals(str.substring(iIndexOf - 7, iIndexOf))) {
                        try {
                            byte[] bArrDecode = Base64.decode(str.substring(iIndexOf + 1), 0);
                            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                        } catch (Exception e) {
                            Log.e("SVGAndroidRenderer", "Could not decode bad Data URL", e);
                        }
                    }
                    if (bitmapDecodeByteArray != null) {
                        k86 k86Var4 = new k86(0.0f, 0.0f, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight());
                        R0((qa6) this.A, v86Var);
                        if (J() && T0()) {
                            Matrix matrix4 = v86Var.t;
                            if (matrix4 != null) {
                                canvas2.concat(matrix4);
                            }
                            w86 w86Var9 = v86Var.p;
                            float fD2 = w86Var9 != null ? w86Var9.d(this) : 0.0f;
                            w86 w86Var10 = v86Var.q;
                            float fE2 = w86Var10 != null ? w86Var10.e(this) : 0.0f;
                            float fD3 = v86Var.r.d(this);
                            float fD4 = v86Var.s.d(this);
                            qa6 qa6Var3 = (qa6) this.A;
                            qa6Var3.f = new k86(fD2, fE2, fD3, fD4);
                            if (!qa6Var3.a.L.booleanValue()) {
                                k86 k86Var5 = ((qa6) this.A).f;
                                E0(k86Var5.a, k86Var5.b, k86Var5.c, k86Var5.d);
                            }
                            ((p96) v86Var).h = ((qa6) this.A).f;
                            P0(v86Var);
                            D(v86Var, ((p96) v86Var).h);
                            boolean zV4 = v0();
                            S0();
                            canvas2.save();
                            canvas2.concat(B(((qa6) this.A).f, k86Var4, ta5Var2));
                            canvas2.drawBitmap(bitmapDecodeByteArray, 0.0f, 0.0f, new Paint(((qa6) this.A).a.j0 != 3 ? 2 : 0));
                            canvas2.restore();
                            if (zV4) {
                                u0(((p96) v86Var).h);
                            }
                        }
                    }
                }
            } else if (s96Var instanceof c96) {
                c96 c96Var = (c96) s96Var;
                if (c96Var.o != null) {
                    R0((qa6) this.A, c96Var);
                    if (J() && T0()) {
                        qa6 qa6Var4 = (qa6) this.A;
                        if (qa6Var4.c || qa6Var4.b) {
                            Matrix matrix5 = ((s86) c96Var).n;
                            if (matrix5 != null) {
                                ((Canvas) this.y).concat(matrix5);
                            }
                            Path path = (Path) new ma6(c96Var.o).c;
                            if (((p96) c96Var).h == null) {
                                ((p96) c96Var).h = z(path);
                            }
                            P0(c96Var);
                            E(c96Var);
                            D(c96Var, ((p96) c96Var).h);
                            boolean zV5 = v0();
                            qa6 qa6Var5 = (qa6) this.A;
                            if (qa6Var5.b) {
                                int i = qa6Var5.a.a0;
                                path.setFillType((i == 0 || i != 2) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                K(c96Var, path);
                            }
                            if (((qa6) this.A).c) {
                                L(path);
                            }
                            A0(c96Var);
                            if (zV5) {
                                u0(((p96) c96Var).h);
                            }
                        }
                    }
                }
            } else if (s96Var instanceof h96) {
                h96 h96Var = (h96) s96Var;
                w86 w86Var11 = h96Var.q;
                if (w86Var11 != null && h96Var.r != null && !w86Var11.g() && !h96Var.r.g()) {
                    R0((qa6) this.A, h96Var);
                    if (J() && T0()) {
                        Matrix matrix6 = ((s86) h96Var).n;
                        if (matrix6 != null) {
                            ((Canvas) this.y).concat(matrix6);
                        }
                        Path pathP0 = p0(h96Var);
                        P0(h96Var);
                        E(h96Var);
                        D(h96Var, ((p96) h96Var).h);
                        boolean zV6 = v0();
                        if (((qa6) this.A).b) {
                            K(h96Var, pathP0);
                        }
                        if (((qa6) this.A).c) {
                            L(pathP0);
                        }
                        if (zV6) {
                            u0(((p96) h96Var).h);
                        }
                    }
                }
            } else if (s96Var instanceof l86) {
                l86 l86Var = (l86) s96Var;
                w86 w86Var12 = l86Var.q;
                if (w86Var12 != null && !w86Var12.g()) {
                    R0((qa6) this.A, l86Var);
                    if (J() && T0()) {
                        Matrix matrix7 = ((s86) l86Var).n;
                        if (matrix7 != null) {
                            ((Canvas) this.y).concat(matrix7);
                        }
                        Path pathM0 = m0(l86Var);
                        P0(l86Var);
                        E(l86Var);
                        D(l86Var, ((p96) l86Var).h);
                        boolean zV7 = v0();
                        if (((qa6) this.A).b) {
                            K(l86Var, pathM0);
                        }
                        if (((qa6) this.A).c) {
                            L(pathM0);
                        }
                        if (zV7) {
                            u0(((p96) l86Var).h);
                        }
                    }
                }
            } else if (s96Var instanceof q86) {
                q86 q86Var = (q86) s96Var;
                w86 w86Var13 = q86Var.q;
                if (w86Var13 != null && q86Var.r != null && !w86Var13.g() && !q86Var.r.g()) {
                    R0((qa6) this.A, q86Var);
                    if (J() && T0()) {
                        Matrix matrix8 = ((s86) q86Var).n;
                        if (matrix8 != null) {
                            ((Canvas) this.y).concat(matrix8);
                        }
                        Path pathN0 = n0(q86Var);
                        P0(q86Var);
                        E(q86Var);
                        D(q86Var, ((p96) q86Var).h);
                        boolean zV8 = v0();
                        if (((qa6) this.A).b) {
                            K(q86Var, pathN0);
                        }
                        if (((qa6) this.A).c) {
                            L(pathN0);
                        }
                        if (zV8) {
                            u0(((p96) q86Var).h);
                        }
                    }
                }
            } else if (s96Var instanceof x86) {
                x86 x86Var = (x86) s96Var;
                R0((qa6) this.A, x86Var);
                if (J() && T0() && ((qa6) this.A).c) {
                    Matrix matrix9 = ((s86) x86Var).n;
                    if (matrix9 != null) {
                        ((Canvas) this.y).concat(matrix9);
                    }
                    w86 w86Var14 = x86Var.o;
                    float fD5 = w86Var14 == null ? 0.0f : w86Var14.d(this);
                    w86 w86Var15 = x86Var.p;
                    float fE3 = w86Var15 == null ? 0.0f : w86Var15.e(this);
                    w86 w86Var16 = x86Var.q;
                    float fD6 = w86Var16 == null ? 0.0f : w86Var16.d(this);
                    w86 w86Var17 = x86Var.r;
                    fE = w86Var17 != null ? w86Var17.e(this) : 0.0f;
                    if (((p96) x86Var).h == null) {
                        ((p96) x86Var).h = new k86(Math.min(fD5, fD6), Math.min(fE3, fE), Math.abs(fD6 - fD5), Math.abs(fE - fE3));
                    }
                    Path path2 = new Path();
                    path2.moveTo(fD5, fE3);
                    path2.lineTo(fD6, fE);
                    P0(x86Var);
                    E(x86Var);
                    D(x86Var, ((p96) x86Var).h);
                    boolean zV9 = v0();
                    L(path2);
                    A0(x86Var);
                    if (zV9) {
                        u0(((p96) x86Var).h);
                    }
                }
            } else if (s96Var instanceof g96) {
                g96 g96Var = (g96) s96Var;
                R0((qa6) this.A, g96Var);
                if (J() && T0()) {
                    qa6 qa6Var6 = (qa6) this.A;
                    if (qa6Var6.c || qa6Var6.b) {
                        Matrix matrix10 = ((s86) g96Var).n;
                        if (matrix10 != null) {
                            ((Canvas) this.y).concat(matrix10);
                        }
                        if (((f96) g96Var).o.length >= 2) {
                            Path pathO0 = o0(g96Var);
                            P0(g96Var);
                            E(g96Var);
                            D(g96Var, ((p96) g96Var).h);
                            boolean zV10 = v0();
                            if (((qa6) this.A).b) {
                                K(g96Var, pathO0);
                            }
                            if (((qa6) this.A).c) {
                                L(pathO0);
                            }
                            A0(g96Var);
                            if (zV10) {
                                u0(((p96) g96Var).h);
                            }
                        }
                    }
                }
            } else if (s96Var instanceof f96) {
                f96 f96Var = (f96) s96Var;
                R0((qa6) this.A, f96Var);
                if (J() && T0()) {
                    qa6 qa6Var7 = (qa6) this.A;
                    if (qa6Var7.c || qa6Var7.b) {
                        Matrix matrix11 = ((s86) f96Var).n;
                        if (matrix11 != null) {
                            ((Canvas) this.y).concat(matrix11);
                        }
                        if (f96Var.o.length >= 2) {
                            Path pathO1 = o0(f96Var);
                            P0(f96Var);
                            int i2 = ((qa6) this.A).a.a0;
                            pathO1.setFillType((i2 == 0 || i2 != 2) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                            E(f96Var);
                            D(f96Var, ((p96) f96Var).h);
                            boolean zV11 = v0();
                            if (((qa6) this.A).b) {
                                K(f96Var, pathO1);
                            }
                            if (((qa6) this.A).c) {
                                L(pathO1);
                            }
                            A0(f96Var);
                            if (zV11) {
                                u0(((p96) f96Var).h);
                            }
                        }
                    }
                }
            } else if (s96Var instanceof ba6) {
                ba6 ba6Var = (ba6) s96Var;
                R0((qa6) this.A, ba6Var);
                if (J()) {
                    Matrix matrix12 = ba6Var.r;
                    if (matrix12 != null) {
                        ((Canvas) this.y).concat(matrix12);
                    }
                    ArrayList arrayList = ((fa6) ba6Var).n;
                    float fD7 = (arrayList == null || arrayList.size() == 0) ? 0.0f : ((w86) ((fa6) ba6Var).n.get(0)).d(this);
                    ArrayList arrayList2 = ((fa6) ba6Var).o;
                    float fE4 = (arrayList2 == null || arrayList2.size() == 0) ? 0.0f : ((w86) ((fa6) ba6Var).o.get(0)).e(this);
                    ArrayList arrayList3 = ((fa6) ba6Var).p;
                    float fD8 = (arrayList3 == null || arrayList3.size() == 0) ? 0.0f : ((w86) ((fa6) ba6Var).p.get(0)).d(this);
                    ArrayList arrayList4 = ((fa6) ba6Var).q;
                    if (arrayList4 != null && arrayList4.size() != 0) {
                        fE = ((w86) ((fa6) ba6Var).q.get(0)).e(this);
                    }
                    int iZ = Z();
                    if (iZ != 1) {
                        float fA = A(ba6Var);
                        if (iZ == 2) {
                            fA /= 2.0f;
                        }
                        fD7 -= fA;
                    }
                    if (((p96) ba6Var).h == null) {
                        pa6 pa6Var = new pa6(this, fD7, fE4);
                        M(ba6Var, pa6Var);
                        RectF rectF = (RectF) pa6Var.p;
                        ((p96) ba6Var).h = new k86(rectF.left, rectF.top, rectF.width(), ((RectF) pa6Var.p).height());
                    }
                    P0(ba6Var);
                    E(ba6Var);
                    D(ba6Var, ((p96) ba6Var).h);
                    boolean zV12 = v0();
                    M(ba6Var, new oa6(this, fD7 + fD8, fE4 + fE));
                    if (zV12) {
                        u0(((p96) ba6Var).h);
                    }
                }
            }
        }
        J0();
    }

    public Path y(p96 p96Var, k86 k86Var) {
        Path pathT0;
        q96 q96VarE = ((s96) p96Var).a.e(((qa6) this.A).a.U);
        if (q96VarE == null) {
            N("ClipPath reference '%s' not found", ((qa6) this.A).a.U);
            return null;
        }
        m86 m86Var = (m86) q96VarE;
        ((Stack) this.B).push((qa6) this.A);
        this.A = W(m86Var);
        Boolean bool = m86Var.o;
        boolean z = bool == null || bool.booleanValue();
        Matrix matrix = new Matrix();
        if (!z) {
            matrix.preTranslate(k86Var.a, k86Var.b);
            matrix.preScale(k86Var.c, k86Var.d);
        }
        Matrix matrix2 = ((t86) m86Var).n;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        Path path = new Path();
        for (s96 s96Var : ((n96) m86Var).i) {
            if ((s96Var instanceof p96) && (pathT0 = t0((p96) s96Var, true)) != null) {
                path.op(pathT0, Path.Op.UNION);
            }
        }
        if (((qa6) this.A).a.U != null) {
            if (((p96) m86Var).h == null) {
                ((p96) m86Var).h = z(path);
            }
            Path pathY = y(m86Var, ((p96) m86Var).h);
            if (pathY != null) {
                path.op(pathY, Path.Op.INTERSECT);
            }
        }
        path.transform(matrix);
        this.A = (qa6) ((Stack) this.B).pop();
        return path;
    }

    public void y0(n96 n96Var, boolean z) {
        if (z) {
            ((Stack) this.C).push(n96Var);
            ((Stack) this.D).push(((Canvas) this.y).getMatrix());
        }
        Iterator it = n96Var.i.iterator();
        while (it.hasNext()) {
            x0((s96) it.next());
        }
        if (z) {
            ((Stack) this.C).pop();
            ((Stack) this.D).pop();
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0037 */
    /* JADX WARN: Code duplicated, block: B:70:0x010d */
    public void z0(y86 y86Var, la6 la6Var) {
        float fFloatValue;
        float f;
        float f2;
        float f3;
        Canvas canvas = (Canvas) this.y;
        K0();
        Float f4 = y86Var.u;
        float f5 = 0.0f;
        if (f4 == null) {
            fFloatValue = 0.0f;
        } else if (Float.isNaN(f4.floatValue())) {
            float f6 = la6Var.c;
            if (f6 == 0.0f && la6Var.d == 0.0f) {
                fFloatValue = 0.0f;
            } else {
                fFloatValue = (float) Math.toDegrees(Math.atan2(la6Var.d, f6));
            }
        } else {
            fFloatValue = y86Var.u.floatValue();
        }
        float fC = y86Var.p ? 1.0f : ((qa6) this.A).a.C.c();
        this.A = W(y86Var);
        Matrix matrix = new Matrix();
        matrix.preTranslate(la6Var.a, la6Var.b);
        matrix.preRotate(fFloatValue);
        matrix.preScale(fC, fC);
        w86 w86Var = y86Var.q;
        float fD = w86Var != null ? w86Var.d(this) : 0.0f;
        w86 w86Var2 = y86Var.r;
        float fE = w86Var2 != null ? w86Var2.e(this) : 0.0f;
        w86 w86Var3 = y86Var.s;
        float fD2 = w86Var3 != null ? w86Var3.d(this) : 3.0f;
        w86 w86Var4 = y86Var.t;
        float fE2 = w86Var4 != null ? w86Var4.e(this) : 3.0f;
        k86 k86Var = ((w96) y86Var).o;
        if (k86Var != null) {
            float fMax = fD2 / k86Var.c;
            float f7 = fE2 / k86Var.d;
            ta5 ta5Var = ((u96) y86Var).n;
            if (ta5Var == null) {
                ta5Var = ta5.d;
            }
            boolean zEquals = ta5Var.equals(ta5.c);
            sa5 sa5Var = ta5Var.a;
            if (!zEquals) {
                fMax = ta5Var.b == 2 ? Math.max(fMax, f7) : Math.min(fMax, f7);
                f7 = fMax;
            }
            matrix.preTranslate((-fD) * fMax, (-fE) * f7);
            canvas.concat(matrix);
            k86 k86Var2 = ((w96) y86Var).o;
            float f8 = k86Var2.c * fMax;
            float f9 = k86Var2.d * f7;
            int iOrdinal = sa5Var.ordinal();
            if (iOrdinal == 2) {
                f = (fD2 - f8) / 2.0f;
                f2 = 0.0f - f;
            } else {
                if (iOrdinal != 3) {
                    if (iOrdinal != 5) {
                        if (iOrdinal != 6) {
                            if (iOrdinal != 8) {
                                if (iOrdinal != 9) {
                                    f2 = 0.0f;
                                }
                            }
                        }
                    }
                    f = (fD2 - f8) / 2.0f;
                    f2 = 0.0f - f;
                }
                f = fD2 - f8;
                f2 = 0.0f - f;
            }
            switch (sa5Var.ordinal()) {
                case 4:
                case 5:
                case 6:
                    f3 = (fE2 - f9) / 2.0f;
                    f5 = 0.0f - f3;
                    if (!((qa6) this.A).a.L.booleanValue()) {
                        E0(f2, f5, fD2, fE2);
                    }
                    matrix.reset();
                    matrix.preScale(fMax, f7);
                    canvas.concat(matrix);
                    break;
                case 7:
                case 8:
                case 9:
                    f3 = fE2 - f9;
                    f5 = 0.0f - f3;
                    if (!((qa6) this.A).a.L.booleanValue()) {
                        E0(f2, f5, fD2, fE2);
                    }
                    matrix.reset();
                    matrix.preScale(fMax, f7);
                    canvas.concat(matrix);
                    break;
                default:
                    if (!((qa6) this.A).a.L.booleanValue()) {
                        E0(f2, f5, fD2, fE2);
                    }
                    matrix.reset();
                    matrix.preScale(fMax, f7);
                    canvas.concat(matrix);
                    break;
            }
        } else {
            matrix.preTranslate(-fD, -fE);
            canvas.concat(matrix);
            if (!((qa6) this.A).a.L.booleanValue()) {
                E0(0.0f, 0.0f, fD2, fE2);
            }
        }
        boolean zV0 = v0();
        y0(y86Var, false);
        if (zV0) {
            u0(((p96) y86Var).h);
        }
        J0();
    }

    public sa6(Set set, String str, String str2) {
        this.x = 5;
        Set setUnmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.y = setUnmodifiableSet;
        Map map = Collections.EMPTY_MAP;
        this.A = str;
        this.B = str2;
        this.C = gp6.x;
        HashSet hashSet = new HashSet(setUnmodifiableSet);
        Iterator it = map.values().iterator();
        if (!it.hasNext()) {
            this.z = Collections.unmodifiableSet(hashSet);
            return;
        }
        throw pa3.f(it);
    }

    public sa6(jv2 jv2Var, String str, fr2 fr2Var, k26 k26Var, Map map) {
        this.x = 11;
        jv2Var.getClass();
        str.getClass();
        this.y = jv2Var;
        this.z = str;
        this.A = fr2Var;
        this.B = k26Var;
        this.C = map;
    }

    public sa6(of4 of4Var, r57 r57Var, iw3 iw3Var, pm4 pm4Var) {
        this.x = 3;
        this.x = 3;
        this.y = pm4Var;
        this.z = iw3Var.b(new c1(0, this));
        this.A = of4Var;
        this.B = r57Var;
        this.C = new ba5(of4Var, r57Var);
        this.D = td4.g;
    }

    public sa6(Drawable.Callback callback, nc2 nc2Var) {
        this.x = 7;
        this.y = new hi4();
        this.z = new HashMap();
        this.A = new HashMap();
        this.D = ".ttf";
        this.C = nc2Var;
        if (!(callback instanceof View)) {
            mx3.b("LottieDrawable must be inside of a view for images to work.");
            this.B = null;
        } else {
            this.B = ((View) callback).getContext().getAssets();
        }
    }

    public /* synthetic */ sa6(int i) {
        this.x = i;
    }

    public sa6() {
        this.x = 1;
        this.y = new int[]{2131230836, 2131230834, 2131230760};
        this.z = new int[]{2131230784, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
        this.A = new int[]{2131230833, 2131230835, 2131230777, R.drawable.abc_text_cursor_material, 2131230830, 2131230831, 2131230832};
        this.B = new int[]{2131230809, R.drawable.abc_cab_background_internal_bg, 2131230808};
        this.C = new int[]{R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
        this.D = new int[]{R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};
    }

    public sa6(yv4 yv4Var, jv2 jv2Var, List list, List list2, Executor executor) {
        this.x = 13;
        this.y = new ConcurrentHashMap();
        this.z = yv4Var;
        this.A = jv2Var;
        this.B = list;
        this.C = list2;
        this.D = executor;
    }

    public sa6(l44 l44Var, MediaFormat mediaFormat, ue2 ue2Var, Surface surface, MediaCrypto mediaCrypto, n21 n21Var) {
        this.x = 10;
        this.y = l44Var;
        this.z = mediaFormat;
        this.A = ue2Var;
        this.B = surface;
        this.C = mediaCrypto;
        this.D = n21Var;
    }

    public sa6(oy6 oy6Var, File file) {
        fk6 fk6Var;
        this.x = 4;
        this.y = new HashMap();
        this.z = new SparseArray();
        this.A = new SparseBooleanArray();
        this.B = new SparseBooleanArray();
        if (oy6Var != null) {
            fk6Var = new fk6();
            fk6Var.y = oy6Var;
            fk6Var.z = new SparseArray();
        } else {
            fk6Var = null;
        }
        hb hbVar = new hb(new File(file, "cached_content_index.exi"));
        if (fk6Var != null) {
            this.C = fk6Var;
            this.D = hbVar;
        } else {
            String str = sq7.a;
            this.C = hbVar;
            this.D = fk6Var;
        }
    }

    public sa6(l92 l92Var, hd4 hd4Var, wg5 wg5Var, wg5 wg5Var2, q92 q92Var) {
        this.x = 8;
        l92Var.a();
        k76 k76Var = new k76(l92Var.a);
        this.y = l92Var;
        this.z = hd4Var;
        this.A = k76Var;
        this.B = wg5Var;
        this.C = wg5Var2;
        this.D = q92Var;
    }

    public sa6(e87 e87Var) {
        this.x = 9;
        e87Var.getClass();
        this.y = e87Var;
        this.D = iu2.a;
    }

    public sa6(hb7 hb7Var) {
        this.x = 6;
        this.y = hb7Var;
        c33 c33Var = e33.y;
        this.z = g06.B;
        this.A = l06.D;
    }
}
