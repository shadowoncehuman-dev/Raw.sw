package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.text.PositionedGlyphs;
import android.graphics.text.TextRunShaper;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class wi7 {
    public static final un2 a;
    public static final mr6 b;
    public static Paint c;

    static {
        Trace.beginSection(xq7.V("TypefaceCompat static init"));
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            a = new cj7();
        } else if (i >= 29) {
            a = new bj7();
        } else if (i >= 28) {
            a = new aj7();
        } else if (i >= 26) {
            a = new zi7();
        } else {
            Method method = yi7.h;
            if (method == null) {
                Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
            }
            if (method != null) {
                a = new yi7();
            } else {
                a = new xi7();
            }
        }
        b = new mr6(16);
        c = null;
        Trace.endSection();
    }

    public static Typeface a(Context context, fd2 fd2Var, Resources resources, int i, String str, int i2, int i3, ve2 ve2Var, boolean z) {
        Typeface typefaceK;
        Typeface typefaceG;
        FontFamily fontFamilyM;
        int i4 = 6;
        if (fd2Var instanceof id2) {
            id2 id2Var = (id2) fd2Var;
            String str2 = id2Var.d;
            typefaceK = null;
            if (TextUtils.isEmpty(str2) || (typefaceG = c(str2)) == null) {
                ArrayList arrayList = id2Var.a;
                if (arrayList.size() != 1) {
                    if (Build.VERSION.SDK_INT >= 31) {
                        int i5 = 0;
                        while (true) {
                            if (i5 >= arrayList.size()) {
                                Typeface.CustomFallbackBuilder customFallbackBuilderF = null;
                                int i6 = 0;
                                while (true) {
                                    if (i6 < arrayList.size()) {
                                        yc2 yc2Var = (yc2) arrayList.get(i6);
                                        if (i6 == arrayList.size() - 1 && TextUtils.isEmpty(yc2Var.f)) {
                                            l16.u(customFallbackBuilderF, yc2Var.e);
                                        } else {
                                            String str3 = yc2Var.e;
                                            String str4 = yc2Var.f;
                                            Font fontD = d(c(str3));
                                            if (fontD == null) {
                                                Log.w("TypefaceCompat", "Unable identify the primary font for " + yc2Var.e + ". Falling back to provider font.");
                                            } else {
                                                if (TextUtils.isEmpty(str4)) {
                                                    fontFamilyM = l16.m(l16.A(fontD));
                                                } else {
                                                    try {
                                                        l16.p();
                                                        l16.B();
                                                        fontFamilyM = l16.m(l16.l(l16.k(l16.i(y66.e(fontD), str4))));
                                                    } catch (IOException unused) {
                                                        Log.e("TypefaceCompat", "Failed to clone Font instance. Fall back to provider font.");
                                                    }
                                                }
                                                if (customFallbackBuilderF == null) {
                                                    customFallbackBuilderF = l16.f(fontFamilyM);
                                                } else {
                                                    l16.t(customFallbackBuilderF, fontFamilyM);
                                                }
                                                i6++;
                                            }
                                        }
                                    }
                                    typefaceG = l16.g(customFallbackBuilderF);
                                    break;
                                }
                            }
                            if (c(((yc2) arrayList.get(i5)).e) != null) {
                                i5++;
                            }
                            typefaceG = null;
                            break;
                        }
                    }
                    typefaceG = null;
                    break;
                }
                typefaceG = c(((yc2) arrayList.get(0)).e);
            }
            if (typefaceG != null) {
                if (ve2Var != null) {
                    new Handler(Looper.getMainLooper()).post(new wp5(ve2Var, i4, typefaceG));
                }
                b.m(b(resources, i, str, i2, i3), typefaceG);
                return typefaceG;
            }
            boolean z2 = !z ? ve2Var != null : id2Var.c != 0;
            int i7 = z ? id2Var.b : -1;
            Handler handler = new Handler(Looper.getMainLooper());
            fv6 fv6Var = new fv6();
            fv6Var.x = ve2Var;
            ArrayList arrayList2 = id2Var.a;
            na naVar = new na(handler, 4);
            ba5 ba5Var = new ba5(fv6Var, naVar);
            if (!z2) {
                String strA = ed2.a(i3, arrayList2);
                Typeface typeface = (Typeface) ed2.a.h(strA);
                if (typeface != null) {
                    naVar.execute(new jl2(fv6Var, 7, typeface));
                    typefaceK = typeface;
                } else {
                    cd2 cd2Var = new cd2(0, ba5Var);
                    synchronized (ed2.c) {
                        try {
                            np6 np6Var = ed2.d;
                            ArrayList arrayList3 = (ArrayList) np6Var.get(strA);
                            if (arrayList3 != null) {
                                arrayList3.add(cd2Var);
                            } else {
                                ArrayList arrayList4 = new ArrayList();
                                arrayList4.add(cd2Var);
                                np6Var.put(strA, arrayList4);
                                bd2 bd2Var = new bd2(strA, context, arrayList2, i3, 1);
                                ThreadPoolExecutor threadPoolExecutor = ed2.b;
                                cd2 cd2Var2 = new cd2(1, strA);
                                Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                                cr0 cr0Var = new cr0();
                                cr0Var.y = bd2Var;
                                cr0Var.z = cd2Var2;
                                cr0Var.A = handler2;
                                threadPoolExecutor.execute(cr0Var);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } else {
                if (arrayList2.size() > 1) {
                    p70.s("Fallbacks with blocking fetches are not supported for performance reasons");
                    return null;
                }
                yc2 yc2Var2 = (yc2) arrayList2.get(0);
                mr6 mr6Var = ed2.a;
                ArrayList arrayList5 = new ArrayList(1);
                Object obj = new Object[]{yc2Var2}[0];
                Objects.requireNonNull(obj);
                arrayList5.add(obj);
                String strA2 = ed2.a(i3, Collections.unmodifiableList(arrayList5));
                Typeface typeface2 = (Typeface) ed2.a.h(strA2);
                if (typeface2 != null) {
                    naVar.execute(new jl2(fv6Var, 7, typeface2));
                    typefaceK = typeface2;
                } else if (i7 == -1) {
                    Object[] objArr = {yc2Var2};
                    ArrayList arrayList6 = new ArrayList(1);
                    Object obj2 = objArr[0];
                    Objects.requireNonNull(obj2);
                    arrayList6.add(obj2);
                    dd2 dd2VarB = ed2.b(strA2, context, Collections.unmodifiableList(arrayList6), i3);
                    ba5Var.R0(dd2VarB);
                    typefaceK = dd2VarB.a;
                } else {
                    try {
                        try {
                            try {
                                dd2 dd2Var = (dd2) ed2.b.submit(new bd2(strA2, context, yc2Var2, i3, 0)).get(i7, TimeUnit.MILLISECONDS);
                                ba5Var.R0(dd2Var);
                                typefaceK = dd2Var.a;
                            } catch (InterruptedException e) {
                                throw e;
                            }
                        } catch (ExecutionException e2) {
                            throw new RuntimeException(e2);
                        } catch (TimeoutException unused2) {
                            throw new InterruptedException("timeout");
                        }
                    } catch (InterruptedException unused3) {
                        ((na) ba5Var.y).execute(new rb0(-3, 0, (fv6) ba5Var.x));
                    }
                }
            }
        } else {
            typefaceK = a.k(context, (gd2) fd2Var, resources, i3);
            if (ve2Var != null) {
                if (typefaceK != null) {
                    new Handler(Looper.getMainLooper()).post(new wp5(ve2Var, i4, typefaceK));
                } else {
                    ve2Var.f(-3);
                }
            }
        }
        if (typefaceK != null) {
            b.m(b(resources, i, str, i2, i3), typefaceK);
        }
        return typefaceK;
    }

    public static String b(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }

    public static Typeface c(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface typefaceCreate = Typeface.create(str, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate != null && !typefaceCreate.equals(typefaceCreate2)) {
                return typefaceCreate;
            }
        }
        return null;
    }

    public static Font d(Typeface typeface) {
        if (c == null) {
            c = new Paint();
        }
        c.setTextSize(10.0f);
        c.setTypeface(typeface);
        PositionedGlyphs positionedGlyphsShapeTextRun = TextRunShaper.shapeTextRun((CharSequence) " ", 0, 1, 0, 1, 0.0f, 0.0f, false, c);
        if (positionedGlyphsShapeTextRun.glyphCount() == 0) {
            return null;
        }
        return positionedGlyphsShapeTextRun.getFont(0);
    }
}
