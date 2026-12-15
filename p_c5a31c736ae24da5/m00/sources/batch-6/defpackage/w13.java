package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Paint;
import android.os.Build;
import com.facebook.animated.gif.GifImageDecoder;
import com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl;
import com.facebook.imageutils.BitmapUtil;
import expo.modules.updates.BSPatch;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class w13 {
    public static w13 q;
    public static t13 r;
    public final ca7 a;
    public final v13 b;
    public final jm4 c;
    public final wi1 d;
    public g04 e;
    public ba5 f;
    public ba5 g;
    public g04 h;
    public ba5 i;
    public g91 j;
    public kh4 k;
    public wb5 l;
    public zb5 m;
    public dl n;
    public l45 o;
    public AnimatedFactoryV2Impl p;

    public w13(v13 v13Var) {
        ej2.z();
        this.b = v13Var;
        cj2 cj2Var = v13Var.t;
        cj2Var.getClass();
        this.a = new ca7((ExecutorService) v13Var.g.B);
        this.c = new jm4(v13Var.v);
        ej2.z();
        this.d = v13Var.e;
        if (cj2Var.y) {
            ((tz2) tz2.d.getValue()).c = true;
        }
    }

    public final uv0 a() {
        if (this.e == null) {
            v13 v13Var = this.b;
            lp1 lp1Var = v13Var.w;
            cj2 cj2Var = v13Var.t;
            l71 l71Var = v13Var.a;
            vo4 vo4Var = v13Var.k;
            cj2Var.getClass();
            cj2Var.getClass();
            lp1Var.getClass();
            g04 g04Var = new g04(new o71(19), l71Var);
            vo4Var.getClass();
            this.e = g04Var;
        }
        return this.e;
    }

    public final ba5 b() {
        if (this.i == null) {
            v13 v13Var = this.b;
            v13Var.getClass();
            if (this.h == null) {
                d31 d31Var = v13Var.f;
                vo4 vo4Var = v13Var.k;
                g04 g04Var = new g04(new to4(23), d31Var);
                vo4Var.getClass();
                this.h = g04Var;
            }
            g04 g04Var2 = this.h;
            uo4 uo4Var = v13Var.h;
            uo4Var.getClass();
            this.i = new ba5(g04Var2, new rr5(15, uo4Var));
        }
        return this.i;
    }

    public final t13 c() {
        int i;
        Exception e;
        if (r == null) {
            v13 v13Var = this.b;
            cj2 cj2Var = v13Var.t;
            Context context = v13Var.c;
            cj2Var.getClass();
            zb5 zb5Var = this.m;
            ca7 ca7Var = this.a;
            wi1 wi1Var = this.d;
            if (zb5Var == null) {
                ContentResolver contentResolver = context.getApplicationContext().getContentResolver();
                if (this.l == null) {
                    l85 l85Var = v13Var.m;
                    cm2 cm2Var = (cm2) ((z47) l85Var.g).getValue();
                    if (this.j == null) {
                        c78 c78Var = cj2Var.y ? new c78(context.getApplicationContext().getResources()) : null;
                        HashMap map = new HashMap();
                        Class cls = Boolean.TYPE;
                        try {
                            Constructor constructor = GifImageDecoder.class.getConstructor(k45.class, cls, cls, cls);
                            k45 k45VarD = d();
                            v13Var.t.getClass();
                            Boolean bool = Boolean.FALSE;
                            try {
                                v13Var.t.getClass();
                                map.put(i91.c, (iz2) constructor.newInstance(k45VarD, bool, bool, Boolean.TRUE));
                            } catch (ClassNotFoundException unused) {
                            } catch (Exception e2) {
                                e = e2;
                                g12.p(w13.class, "Failed to instantiate GIF decoder via reflection", e);
                            }
                        } catch (ClassNotFoundException unused2) {
                        } catch (Exception e3) {
                            e = e3;
                        }
                        try {
                            Constructor<?> constructor2 = Class.forName("com.facebook.animated.webp.WebPImageDecoder").getConstructor(k45.class, cls, cls, cls);
                            k45 k45VarD2 = d();
                            v13Var.t.getClass();
                            Boolean bool2 = Boolean.FALSE;
                            v13Var.t.getClass();
                            map.put(i91.j, (iz2) constructor2.newInstance(k45VarD2, bool2, bool2, Boolean.TRUE));
                        } catch (ClassNotFoundException unused3) {
                        } catch (Exception e4) {
                            g12.p(w13.class, "Failed to instantiate WebP decoder via reflection", e4);
                        }
                        this.j = new g91(c78Var, e(), map);
                    }
                    g91 g91Var = this.j;
                    d66 d66Var = v13Var.n;
                    il1 il1Var = v13Var.d;
                    boolean z = v13Var.r;
                    r57 r57Var = v13Var.g;
                    be1 be1VarD = l85Var.d(0);
                    s85 s85Var = (s85) ((z47) l85Var.f).getValue();
                    if (this.g == null) {
                        v13Var.t.getClass();
                        if (this.f == null) {
                            uv0 uv0VarA = a();
                            uo4 uo4Var = v13Var.h;
                            uo4Var.getClass();
                            i = 19;
                            this.f = new ba5(uv0VarA, new j18(19, uo4Var));
                        } else {
                            i = 19;
                        }
                        this.g = this.f;
                    } else {
                        cm2Var = cm2Var;
                        i = 19;
                    }
                    ba5 ba5Var = this.g;
                    ba5 ba5VarB = b();
                    o71 o71Var = v13Var.b;
                    k45 k45VarD3 = d();
                    cm2Var.getClass();
                    g91Var.getClass();
                    d66Var.getClass();
                    il1Var.getClass();
                    r57Var.getClass();
                    s85Var.getClass();
                    ba5Var.getClass();
                    ba5VarB.getClass();
                    wi1Var.getClass();
                    o71Var.getClass();
                    k45VarD3.getClass();
                    jm4 jm4Var = this.c;
                    jm4Var.getClass();
                    this.l = new wb5(context, cm2Var, g91Var, d66Var, il1Var, z, r57Var, be1VarD, ba5Var, ba5VarB, wi1Var, o71Var, k45VarD3, jm4Var, v13Var);
                } else {
                    i = 19;
                }
                wb5 wb5Var = this.l;
                v05 v05Var = v13Var.l;
                boolean z2 = v13Var.r;
                il1 il1Var2 = v13Var.d;
                boolean z3 = v13Var.u;
                if (this.k == null) {
                    this.k = new kh4();
                }
                this.m = new zb5(contentResolver, wb5Var, v05Var, z2, ca7Var, il1Var2, z3, this.k, v13Var.q);
            } else {
                v13Var = v13Var;
                wi1Var = wi1Var;
                i = 19;
            }
            zb5 zb5Var2 = this.m;
            Set set = v13Var.o;
            ir1 ir1Var = v13Var.p;
            wi1 wi1Var2 = wi1Var;
            d31 d31Var = v13Var.i;
            if (this.g == null) {
                v13Var.t.getClass();
                if (this.f == null) {
                    uv0 uv0VarA2 = a();
                    uo4 uo4Var2 = v13Var.h;
                    uo4Var2.getClass();
                    this.f = new ba5(uv0VarA2, new j18(i, uo4Var2));
                }
                this.g = this.f;
            }
            r = new t13(zb5Var2, set, ir1Var, d31Var, this.g, b(), wi1Var2, v13Var.b, ca7Var, (l71) v13Var.t.z, this.b);
        }
        return r;
    }

    public final k45 d() {
        dl dlVar;
        if (this.n == null) {
            l85 l85Var = this.b.m;
            l45 l45VarE = e();
            l85Var.getClass();
            l45VarE.getClass();
            jm4 jm4Var = this.c;
            jm4Var.getClass();
            if (Build.VERSION.SDK_INT >= 31) {
                w10 w10VarC = l85Var.c();
                w10VarC.getClass();
                dlVar = new yd(w10VarC, jm4Var);
            } else {
                dlVar = new dl(l85Var.c(), jm4Var);
            }
            this.n = dlVar;
        }
        return this.n;
    }

    public final l45 e() {
        el elVar;
        if (this.o == null) {
            v13 v13Var = this.b;
            l85 l85Var = v13Var.m;
            cj2 cj2Var = v13Var.t;
            cj2Var.getClass();
            dk4 dk4Var = (dk4) cj2Var.B;
            l85Var.getClass();
            dk4Var.getClass();
            if (Build.VERSION.SDK_INT >= 26) {
                final int i = 1;
                k71 k71Var = new k71(qx4.i(l85Var), dk4Var, l85Var.c(), new dk2() { // from class: y32
                    public final Object g(Object obj, Object obj2, Object obj3) {
                        switch (i) {
                            case 0:
                                String str = (String) obj;
                                String str2 = (String) obj2;
                                String str3 = (String) obj3;
                                str.getClass();
                                str2.getClass();
                                str3.getClass();
                                return Integer.valueOf(BSPatch.applyPatch(str, str2, str3));
                            case 1:
                                int iIntValue = ((Integer) obj).intValue();
                                int iIntValue2 = ((Integer) obj2).intValue();
                                BitmapFactory.Options options = (BitmapFactory.Options) obj3;
                                options.getClass();
                                Bitmap.Config configH = lo4.h(options);
                                if (configH == null) {
                                    configH = Bitmap.Config.ARGB_8888;
                                }
                                return Integer.valueOf(BitmapUtil.getSizeInByteForBitmap(iIntValue, iIntValue2, configH));
                            case 2:
                                int iIntValue3 = ((Integer) obj).intValue();
                                int iIntValue4 = ((Integer) obj2).intValue();
                                BitmapFactory.Options options2 = (BitmapFactory.Options) obj3;
                                options2.getClass();
                                return Integer.valueOf(BitmapUtil.getSizeInByteForBitmap(iIntValue3, iIntValue4, options2.inPreferredConfig));
                            case 3:
                                Paint paint = (Paint) obj;
                                float fFloatValue = ((Float) obj2).floatValue();
                                ((Float) obj3).floatValue();
                                paint.getClass();
                                Paint.FontMetrics fontMetrics = paint.getFontMetrics();
                                return Float.valueOf(((fontMetrics.ascent + fontMetrics.descent) / 2.0f) + fFloatValue + 1.0f);
                            default:
                                float fFloatValue2 = ((Float) obj2).floatValue();
                                float fFloatValue3 = ((Float) obj3).floatValue();
                                ((Paint) obj).getClass();
                                return Float.valueOf(fFloatValue3 + fFloatValue2 + 1.0f);
                        }
                    }
                });
                w10 w10VarC = l85Var.c();
                w10VarC.getClass();
                elVar = new el(w10VarC, dk4Var, k71Var);
            } else {
                final int i2 = 2;
                k71 k71Var2 = new k71(qx4.i(l85Var), dk4Var, l85Var.c(), new dk2() { // from class: y32
                    public final Object g(Object obj, Object obj2, Object obj3) {
                        switch (i2) {
                            case 0:
                                String str = (String) obj;
                                String str2 = (String) obj2;
                                String str3 = (String) obj3;
                                str.getClass();
                                str2.getClass();
                                str3.getClass();
                                return Integer.valueOf(BSPatch.applyPatch(str, str2, str3));
                            case 1:
                                int iIntValue = ((Integer) obj).intValue();
                                int iIntValue2 = ((Integer) obj2).intValue();
                                BitmapFactory.Options options = (BitmapFactory.Options) obj3;
                                options.getClass();
                                Bitmap.Config configH = lo4.h(options);
                                if (configH == null) {
                                    configH = Bitmap.Config.ARGB_8888;
                                }
                                return Integer.valueOf(BitmapUtil.getSizeInByteForBitmap(iIntValue, iIntValue2, configH));
                            case 2:
                                int iIntValue3 = ((Integer) obj).intValue();
                                int iIntValue4 = ((Integer) obj2).intValue();
                                BitmapFactory.Options options2 = (BitmapFactory.Options) obj3;
                                options2.getClass();
                                return Integer.valueOf(BitmapUtil.getSizeInByteForBitmap(iIntValue3, iIntValue4, options2.inPreferredConfig));
                            case 3:
                                Paint paint = (Paint) obj;
                                float fFloatValue = ((Float) obj2).floatValue();
                                ((Float) obj3).floatValue();
                                paint.getClass();
                                Paint.FontMetrics fontMetrics = paint.getFontMetrics();
                                return Float.valueOf(((fontMetrics.ascent + fontMetrics.descent) / 2.0f) + fFloatValue + 1.0f);
                            default:
                                float fFloatValue2 = ((Float) obj2).floatValue();
                                float fFloatValue3 = ((Float) obj3).floatValue();
                                ((Paint) obj).getClass();
                                return Float.valueOf(fFloatValue3 + fFloatValue2 + 1.0f);
                        }
                    }
                });
                w10 w10VarC2 = l85Var.c();
                w10VarC2.getClass();
                elVar = new el(w10VarC2, dk4Var, k71Var2);
            }
            this.o = elVar;
        }
        return this.o;
    }
}
