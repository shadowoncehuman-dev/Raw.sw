package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sp5 extends fm2 {
    public static final Matrix b0 = new Matrix();
    public final t1 E;
    public final Object F;
    public final ArrayList G;
    public j23 H;
    public j23 I;
    public Drawable J;
    public ot K;
    public int L;
    public md6 M;
    public Shader.TileMode N;
    public boolean O;
    public pp5 P;
    public a93 Q;
    public rp5 R;
    public wt0 S;
    public int T;
    public boolean U;
    public ReadableMap V;
    public float W;
    public g23 a0;

    public sp5(z97 z97Var, t1 t1Var, Object obj) {
        z97Var.getClass();
        Resources resources = z97Var.getResources();
        em2 em2Var = new em2();
        em2Var.a = resources;
        kd6 kd6Var = em2.h;
        em2Var.b = kd6Var;
        em2Var.c = kd6Var;
        em2Var.d = kd6Var;
        em2Var.e = kd6Var;
        em2Var.f = em2.i;
        em2Var.g = null;
        h76 h76Var = new h76();
        h76Var.a = 2;
        h76Var.c = 0;
        h76Var.d = false;
        float[] fArr = new float[8];
        h76Var.b = fArr;
        Arrays.fill(fArr, 0.0f);
        h76Var.d = true;
        em2Var.g = h76Var;
        dm2 dm2Var = new dm2(em2Var);
        super(z97Var);
        setHierarchy(dm2Var);
        this.E = t1Var;
        this.F = obj;
        this.G = new ArrayList();
        this.M = kd6.j;
        this.N = Shader.TileMode.CLAMP;
        this.T = -1;
        this.W = 1.0f;
        this.a0 = g23.y;
        setLegacyVisibilityHandlingEnabled(true);
    }

    public static Unit c(sp5 sp5Var, Canvas canvas) {
        try {
            super.onDraw(canvas);
        } catch (RuntimeException e) {
            if (sp5Var.R != null) {
                Context context = sp5Var.getContext();
                context.getClass();
                t73.n((ReactContext) context).e(new d03(t73.s(sp5Var), sp5Var.getId(), 1, e.getMessage(), null, 0, 0, 0, 0));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static fz2 d(String str) {
        fz2 fz2Var = fz2.x;
        if (str == null) {
            return fz2Var;
        }
        switch (str.hashCode()) {
            case -1564134880:
                if (str.equals("force-cache")) {
                    return fz2.z;
                }
                return fz2Var;
            case -934641255:
                if (str.equals("reload")) {
                    return fz2.y;
                }
                return fz2Var;
            case 706834161:
                if (str.equals("only-if-cached")) {
                    return fz2.A;
                }
                return fz2Var;
            case 1544803905:
                str.equals("default");
                return fz2Var;
            default:
                return fz2Var;
        }
    }

    private final k36 getResizeOptions() {
        int iRound = Math.round(getWidth() * this.W);
        int iRound2 = Math.round(getHeight() * this.W);
        if (iRound <= 0 || iRound2 <= 0) {
            return null;
        }
        return new k36(iRound, iRound2);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01f9 */
    /* JADX WARN: Code duplicated, block: B:104:0x0205 */
    /* JADX WARN: Code duplicated, block: B:106:0x0209 */
    /* JADX WARN: Code duplicated, block: B:107:0x020f */
    /* JADX WARN: Code duplicated, block: B:110:0x021e */
    /* JADX WARN: Code duplicated, block: B:112:0x0222 */
    /* JADX WARN: Code duplicated, block: B:113:0x022f */
    /* JADX WARN: Code duplicated, block: B:114:0x023b */
    /* JADX WARN: Code duplicated, block: B:116:0x023f */
    /* JADX WARN: Code duplicated, block: B:120:0x0252 */
    /* JADX WARN: Code duplicated, block: B:136:0x028c */
    /* JADX WARN: Code duplicated, block: B:138:0x0290 */
    /* JADX WARN: Code duplicated, block: B:142:0x02b1 */
    /* JADX WARN: Code duplicated, block: B:143:0x02b3 */
    /* JADX WARN: Code duplicated, block: B:145:0x02b7 */
    /* JADX WARN: Code duplicated, block: B:146:0x02b9 */
    /* JADX WARN: Code duplicated, block: B:149:0x02c2 */
    /* JADX WARN: Code duplicated, block: B:153:0x02cc */
    /* JADX WARN: Code duplicated, block: B:155:0x02db */
    /* JADX WARN: Code duplicated, block: B:156:0x02de */
    /* JADX WARN: Code duplicated, block: B:159:0x02e9 */
    /* JADX WARN: Code duplicated, block: B:162:0x02f0 */
    /* JADX WARN: Code duplicated, block: B:165:0x02f9 */
    /* JADX WARN: Code duplicated, block: B:167:0x02fc */
    /* JADX WARN: Code duplicated, block: B:168:0x0303 */
    /* JADX WARN: Code duplicated, block: B:169:0x030b */
    /* JADX WARN: Code duplicated, block: B:171:0x030e */
    /* JADX WARN: Code duplicated, block: B:172:0x0313 */
    /* JADX WARN: Code duplicated, block: B:175:0x0318 */
    /* JADX WARN: Code duplicated, block: B:178:0x0376 */
    /* JADX WARN: Code duplicated, block: B:181:0x039e */
    /* JADX WARN: Code duplicated, block: B:184:0x03c0 */
    /* JADX WARN: Code duplicated, block: B:187:0x03c6 */
    /* JADX WARN: Code duplicated, block: B:189:0x03da */
    /* JADX WARN: Code duplicated, block: B:196:0x03fe */
    /* JADX WARN: Code duplicated, block: B:198:0x0402 */
    /* JADX WARN: Code duplicated, block: B:199:0x0405 */
    /* JADX WARN: Code duplicated, block: B:200:0x0407 */
    /* JADX WARN: Code duplicated, block: B:203:0x040d */
    /* JADX WARN: Code duplicated, block: B:205:0x0418 */
    /* JADX WARN: Code duplicated, block: B:206:0x041f */
    /* JADX WARN: Code duplicated, block: B:215:0x0454 */
    /* JADX WARN: Code duplicated, block: B:216:0x0457 */
    /* JADX WARN: Code duplicated, block: B:218:0x0482 */
    /* JADX WARN: Code duplicated, block: B:227:0x04a9 */
    /* JADX WARN: Code duplicated, block: B:230:0x04c4 */
    /* JADX WARN: Code duplicated, block: B:233:0x04cc */
    /* JADX WARN: Code duplicated, block: B:236:0x04d3 */
    /* JADX WARN: Code duplicated, block: B:250:0x02aa */
    /* JADX WARN: Code duplicated, block: B:264:? */
    /* JADX WARN: Code duplicated, block: B:62:0x0132 */
    /* JADX WARN: Code duplicated, block: B:89:0x01a0 */
    /* JADX WARN: Code duplicated, block: B:92:0x01ac */
    /* JADX WARN: Code duplicated, block: B:95:0x01ce */
    /* JADX WARN: Code duplicated, block: B:98:0x01da */
    /* JADX WARN: Multi-variable type inference failed */
    public final void e() {
        d74 d74Var;
        j23 j23Var;
        boolean z;
        dm2 dm2Var;
        t12 t12Var;
        md6 md6Var;
        jd6 jd6VarF;
        Drawable drawable;
        ot otVar;
        h76 h76Var;
        int i;
        int i2;
        j23 j23Var2;
        Uri uri;
        fz2 fz2Var;
        c23 c23Var;
        ArrayList arrayList;
        a93 a93Var;
        pp5 pp5Var;
        int size;
        g95 qh4Var;
        k36 resizeOptions;
        f23 f23VarD;
        u66 u66Var;
        g23 g23Var;
        g23 g23Var2;
        t1 t1Var;
        Object obj;
        j23 j23Var3;
        rp5 rp5Var;
        wt0 wt0Var;
        c45 c45Var;
        bm1 bm1Var;
        b45 b45Var;
        l71 l71Var;
        b45 b45Var2;
        r10 r10VarP;
        wt0 wt0Var2;
        d23 d23Var;
        dm2 dm2Var2;
        rp5 rp5Var2;
        f23 f23VarD2;
        qp6 qp6VarO;
        Iterator it;
        int i3;
        int i4;
        j66 j66Var;
        ColorDrawable colorDrawable;
        Drawable drawable2;
        int i5;
        rl1 rl1VarE;
        h76 h76Var2;
        Object objO;
        Drawable drawableO;
        kd6 kd6Var;
        jd6 jd6VarF2;
        md6 md6Var2;
        jd6 jd6VarF3;
        if (this.O) {
            if (this.G.size() <= 1 || (getWidth() > 0 && getHeight() > 0)) {
                this.H = null;
                ArrayList arrayList2 = this.G;
                if (!arrayList2.isEmpty()) {
                    if (this.G.size() > 1) {
                        int width = getWidth();
                        int height = getHeight();
                        if (arrayList2.isEmpty()) {
                            d74Var = new d74(null, null, 23, false);
                        } else {
                            if (arrayList2.size() == 1) {
                                d74Var = new d74((j23) arrayList2.get(0), null, 23, false);
                            } else if (width <= 0 || height <= 0) {
                                d74Var = new d74(null, null, 23, false);
                            } else {
                                w13 w13Var = w13.q;
                                q58.v(w13Var, "ImagePipelineFactory was not initialized!");
                                t13 t13VarC = w13Var.c();
                                t13VarC.getClass();
                                double d = 1.0d;
                                double d2 = ((double) (width * height)) * 1.0d;
                                Iterator it2 = arrayList2.iterator();
                                double d3 = Double.MAX_VALUE;
                                j23 j23Var4 = null;
                                j23 j23Var5 = null;
                                double d4 = Double.MAX_VALUE;
                                while (it2.hasNext()) {
                                    double d5 = d;
                                    j23 j23Var6 = (j23) it2.next();
                                    Iterator it3 = it2;
                                    double d6 = j23Var6.d;
                                    Uri uri2 = j23Var6.c;
                                    double dAbs = Math.abs(d5 - (d6 / d2));
                                    if (dAbs < d3) {
                                        d3 = dAbs;
                                        j23Var5 = j23Var6;
                                    }
                                    if (dAbs < d4 && j23Var6.b != fz2.y) {
                                        if ((uri2 == null ? false : t13VarC.f.a(new js(23, uri2))) || t13VarC.c(uri2, b23.x) || t13VarC.c(uri2, b23.y) || t13VarC.c(uri2, b23.z)) {
                                            d4 = dAbs;
                                            j23Var4 = j23Var6;
                                        }
                                    }
                                    it2 = it3;
                                    d = d5;
                                }
                                if (j23Var4 != null && j23Var5 != null && t73.d(j23Var4.a, j23Var5.a)) {
                                    j23Var4 = null;
                                }
                                d74Var = new d74(j23Var5, j23Var4, 23, false);
                            }
                            this.H = (j23) d74Var.y;
                            this.I = (j23) d74Var.z;
                        }
                        this.H = (j23) d74Var.y;
                        this.I = (j23) d74Var.z;
                    }
                    j23Var = this.H;
                    if (j23Var == null) {
                        return;
                    }
                    Uri uri3 = j23Var.c;
                    int iOrdinal = this.a0.ordinal();
                    z = iOrdinal != 0 ? "content".equals(dq7.b(uri3)) || "file".equals(dq7.b(uri3)) : iOrdinal == 1;
                    if (z || (getWidth() > 0 && getHeight() > 0)) {
                        if (this.N != Shader.TileMode.CLAMP || (getWidth() > 0 && getHeight() > 0)) {
                            em1 hierarchy = getHierarchy();
                            hierarchy.getClass();
                            dm2Var = (dm2) hierarchy;
                            t12Var = dm2Var.e;
                            md6Var = this.M;
                            q58.v(md6Var, "Scale type cannot be null");
                            jd6VarF = dm2Var.f(2);
                            if (!hl0.F(jd6VarF.A, md6Var)) {
                                jd6VarF.A = md6Var;
                                jd6VarF.v();
                                jd6VarF.invalidateSelf();
                            }
                            drawable = this.J;
                            if (drawable != null) {
                                md6Var2 = this.M;
                                dm2Var.e(1).k(o68.c(drawable, dm2Var.c, dm2Var.b));
                                jd6VarF3 = dm2Var.f(1);
                                md6Var2.getClass();
                                if (!hl0.F(jd6VarF3.A, md6Var2)) {
                                    jd6VarF3.A = md6Var2;
                                    jd6VarF3.v();
                                    jd6VarF3.invalidateSelf();
                                }
                            }
                            otVar = this.K;
                            if (otVar != null) {
                                kd6Var = kd6.i;
                                dm2Var.e(1).k(o68.c(otVar, dm2Var.c, dm2Var.b));
                                jd6VarF2 = dm2Var.f(1);
                                if (!hl0.F(jd6VarF2.A, kd6Var)) {
                                    jd6VarF2.A = kd6Var;
                                    jd6VarF2.v();
                                    jd6VarF2.invalidateSelf();
                                }
                            }
                            h76Var = dm2Var.c;
                            if (h76Var != null) {
                                i3 = this.L;
                                if (i3 != 0) {
                                    h76Var.c = i3;
                                    i4 = 1;
                                    h76Var.a = 1;
                                } else {
                                    i4 = 1;
                                    h76Var.a = 2;
                                }
                                dm2Var.c = h76Var;
                                j66Var = dm2Var.d;
                                colorDrawable = o68.a;
                                drawable2 = ((af2) j66Var).x;
                                if (h76Var.a == i4) {
                                    if (drawable2 instanceof d76) {
                                        d76 d76Var = (d76) drawable2;
                                        o68.b(d76Var, h76Var);
                                        d76Var.F = h76Var.c;
                                        d76Var.invalidateSelf();
                                    } else {
                                        j66Var.u(o68.d(j66Var.u(colorDrawable), h76Var));
                                    }
                                } else if (drawable2 instanceof d76) {
                                    j66Var.u(((d76) drawable2).u(colorDrawable));
                                    colorDrawable.setCallback(null);
                                }
                                for (i5 = 0; i5 < t12Var.z.length; i5++) {
                                    rl1VarE = dm2Var.e(i5);
                                    h76Var2 = dm2Var.c;
                                    Resources resources = dm2Var.b;
                                    while (true) {
                                        objO = rl1VarE.o();
                                        if (objO == rl1VarE || !(objO instanceof rl1)) {
                                            break;
                                        } else {
                                            rl1VarE = (rl1) objO;
                                        }
                                    }
                                    drawableO = rl1VarE.o();
                                    if (h76Var2 == null && h76Var2.a == 2) {
                                        if (drawableO instanceof v66) {
                                            o68.b((v66) drawableO, h76Var2);
                                        } else if (drawableO != 0) {
                                            rl1VarE.k(o68.a);
                                            rl1VarE.k(o68.a(drawableO, h76Var2, resources));
                                        }
                                    } else if (drawableO instanceof v66) {
                                        v66 v66Var = (v66) drawableO;
                                        v66Var.i();
                                        v66Var.c();
                                        v66Var.r();
                                        v66Var.b();
                                        v66Var.p();
                                        v66Var.f(false);
                                        int i6 = w66.V;
                                        v66Var.l();
                                    }
                                }
                            }
                            i = this.T;
                            if (i >= 0) {
                                i2 = i;
                            } else if (j23Var.e) {
                                i2 = 0;
                            } else {
                                i2 = 300;
                            }
                            t12Var.I = i2;
                            if (t12Var.H == 1) {
                                t12Var.H = 0;
                            }
                            j23Var2 = this.H;
                            if (j23Var2 != null) {
                                uri = j23Var2.c;
                                fz2Var = j23Var2.b;
                                if (qp5.a[fz2Var.ordinal()] == 1) {
                                    c23Var = c23.z;
                                } else {
                                    c23Var = c23.y;
                                }
                                arrayList = new ArrayList();
                                a93Var = this.Q;
                                if (a93Var != null) {
                                    arrayList.add(a93Var);
                                }
                                pp5Var = this.P;
                                if (pp5Var != null) {
                                    arrayList.add(pp5Var);
                                }
                                size = arrayList.size();
                                if (size != 0) {
                                    qh4Var = null;
                                } else if (size != 1) {
                                    qh4Var = new qh4(arrayList);
                                } else {
                                    qh4Var = (g95) arrayList.get(0);
                                }
                                if (z) {
                                    resizeOptions = getResizeOptions();
                                } else {
                                    resizeOptions = null;
                                }
                                if (fz2Var == fz2.y) {
                                    w13 w13Var2 = w13.q;
                                    q58.v(w13Var2, "ImagePipelineFactory was not initialized!");
                                    t13 t13VarC2 = w13Var2.c();
                                    t13VarC2.getClass();
                                    uri.getClass();
                                    js jsVar = new js(23, uri);
                                    t13VarC2.f.h0(jsVar);
                                    t13VarC2.g.h0(jsVar);
                                    d23 d23VarA = f23.d(uri).a();
                                    t13VarC2.h.getClass();
                                    qp6VarO = o71.o(d23VarA, d23VarA.b);
                                    Object obj2 = t13VarC2.c.get();
                                    obj2.getClass();
                                    vi1 vi1Var = (vi1) obj2;
                                    vi1Var.b().d(qp6VarO);
                                    vi1Var.c().d(qp6VarO);
                                    it = vi1Var.a().entrySet().iterator();
                                    while (it.hasNext()) {
                                        ((n60) ((Map.Entry) it.next()).getValue()).d(qp6VarO);
                                    }
                                }
                                f23VarD = f23.d(uri);
                                f23VarD.k = qh4Var;
                                f23VarD.d = resizeOptions;
                                u66Var = u66.b;
                                f23VarD.e = u66Var;
                                f23VarD.h = this.U;
                                f23VarD.b = c23Var;
                                g23Var = this.a0;
                                g23Var2 = g23.B;
                                if (g23Var == g23Var2) {
                                    f23VarD.m = il1.z;
                                }
                                yr5 yr5Var = new yr5(f23VarD, this.V, fz2Var);
                                t1Var = this.E;
                                t1Var.getClass();
                                t1Var.a();
                                t1Var.b = yr5Var;
                                t1Var.e = true;
                                t1Var.f = getController();
                                obj = this.F;
                                if (obj != null) {
                                    t1Var.a = obj;
                                }
                                j23Var3 = this.I;
                                if (j23Var3 != null) {
                                    f23VarD2 = f23.d(j23Var3.c);
                                    f23VarD2.k = qh4Var;
                                    f23VarD2.d = resizeOptions;
                                    f23VarD2.e = u66Var;
                                    f23VarD2.h = this.U;
                                    if (this.a0 == g23Var2) {
                                        f23VarD2.m = il1.z;
                                    }
                                    t1Var.c = f23VarD2.a();
                                }
                                rp5Var = this.R;
                                if (rp5Var != null || this.S == null) {
                                    wt0Var = this.S;
                                    if (wt0Var != null) {
                                        t1Var.d = wt0Var;
                                    } else if (rp5Var != null) {
                                        t1Var.d = rp5Var;
                                    }
                                } else {
                                    xe2 xe2Var = new xe2();
                                    xe2Var.b(this.R);
                                    xe2Var.b(this.S);
                                    t1Var.d = xe2Var;
                                }
                                if (this.R != null) {
                                    dm2Var2 = (dm2) getHierarchy();
                                    rp5Var2 = this.R;
                                    if (rp5Var2 == null) {
                                        dm2Var2.e.d(3, null);
                                    } else {
                                        dm2Var2.e(3).k(o68.c(rp5Var2, dm2Var2.c, dm2Var2.b));
                                    }
                                }
                                if (t1Var.b == null && (d23Var = t1Var.c) != null) {
                                    t1Var.b = d23Var;
                                    t1Var.c = null;
                                }
                                ej2.z();
                                c45Var = (c45) t1Var;
                                ej2.z();
                                try {
                                    bm1Var = ((t1) c45Var).f;
                                    String strValueOf = String.valueOf(t1.i.getAndIncrement());
                                    if (bm1Var instanceof b45) {
                                        b45Var2 = (b45) bm1Var;
                                    } else {
                                        oc7 oc7Var = c45Var.k;
                                        b45Var = new b45((Resources) oc7Var.b, (nc1) oc7Var.c, (i71) oc7Var.d, (ra4) oc7Var.e, (qk7) oc7Var.f, (ma4) oc7Var.g);
                                        l71Var = (l71) oc7Var.h;
                                        if (l71Var != null) {
                                            b45Var.x = ((Boolean) l71Var.b).booleanValue();
                                        }
                                        b45Var2 = b45Var;
                                    }
                                    i37 i37VarB = c45Var.b(b45Var2, strValueOf);
                                    d23 d23Var2 = ((t1) c45Var).b;
                                    if (c45Var.j.h != null || d23Var2 == null) {
                                        r10VarP = null;
                                    } else {
                                        r10VarP = d23Var2.p != null ? o71.p(d23Var2) : o71.n(d23Var2);
                                    }
                                    Object obj3 = ((t1) c45Var).a;
                                    ej2.z();
                                    b45Var2.f(obj3, strValueOf);
                                    ((q1) b45Var2).o = false;
                                    b45Var2.w = i37VarB;
                                    b45Var2.q(null);
                                    b45Var2.v = r10VarP;
                                    b45Var2.q(null);
                                    ej2.z();
                                    synchronized (b45Var2) {
                                    }
                                    ej2.z();
                                    wt0Var2 = t1Var.d;
                                    if (wt0Var2 != null) {
                                        b45Var2.a(wt0Var2);
                                    }
                                    if (t1Var.e) {
                                        b45Var2.a(t1.g);
                                    }
                                    ej2.z();
                                    setController(b45Var2);
                                    t1Var.a();
                                } catch (Throwable th) {
                                    ej2.z();
                                    throw th;
                                }
                            }
                            this.O = false;
                        }
                        return;
                    }
                    return;
                }
                Context context = getContext();
                context.getClass();
                arrayList2.add(new j23(context, "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mNkYAAAAAYAAjCB0C8AAAAASUVORK5CYII=", fz2.x, 12));
                this.H = (j23) arrayList2.get(0);
                j23Var = this.H;
                if (j23Var == null) {
                    return;
                }
                Uri uri4 = j23Var.c;
                int iOrdinal2 = this.a0.ordinal();
                if (iOrdinal2 != 0) {
                }
                if (z) {
                }
                if (this.N != Shader.TileMode.CLAMP) {
                }
                em1 hierarchy2 = getHierarchy();
                hierarchy2.getClass();
                dm2Var = (dm2) hierarchy2;
                t12Var = dm2Var.e;
                md6Var = this.M;
                q58.v(md6Var, "Scale type cannot be null");
                jd6VarF = dm2Var.f(2);
                if (!hl0.F(jd6VarF.A, md6Var)) {
                    jd6VarF.A = md6Var;
                    jd6VarF.v();
                    jd6VarF.invalidateSelf();
                }
                drawable = this.J;
                if (drawable != null) {
                    md6Var2 = this.M;
                    dm2Var.e(1).k(o68.c(drawable, dm2Var.c, dm2Var.b));
                    jd6VarF3 = dm2Var.f(1);
                    md6Var2.getClass();
                    if (!hl0.F(jd6VarF3.A, md6Var2)) {
                        jd6VarF3.A = md6Var2;
                        jd6VarF3.v();
                        jd6VarF3.invalidateSelf();
                    }
                }
                otVar = this.K;
                if (otVar != null) {
                    kd6Var = kd6.i;
                    dm2Var.e(1).k(o68.c(otVar, dm2Var.c, dm2Var.b));
                    jd6VarF2 = dm2Var.f(1);
                    if (!hl0.F(jd6VarF2.A, kd6Var)) {
                        jd6VarF2.A = kd6Var;
                        jd6VarF2.v();
                        jd6VarF2.invalidateSelf();
                    }
                }
                h76Var = dm2Var.c;
                if (h76Var != null) {
                    i3 = this.L;
                    if (i3 != 0) {
                        h76Var.c = i3;
                        i4 = 1;
                        h76Var.a = 1;
                    } else {
                        i4 = 1;
                        h76Var.a = 2;
                    }
                    dm2Var.c = h76Var;
                    j66Var = dm2Var.d;
                    colorDrawable = o68.a;
                    drawable2 = ((af2) j66Var).x;
                    if (h76Var.a == i4) {
                        if (drawable2 instanceof d76) {
                            d76 d76Var2 = (d76) drawable2;
                            o68.b(d76Var2, h76Var);
                            d76Var2.F = h76Var.c;
                            d76Var2.invalidateSelf();
                        } else {
                            j66Var.u(o68.d(j66Var.u(colorDrawable), h76Var));
                        }
                    } else if (drawable2 instanceof d76) {
                        j66Var.u(((d76) drawable2).u(colorDrawable));
                        colorDrawable.setCallback(null);
                    }
                    while (i5 < t12Var.z.length) {
                        rl1VarE = dm2Var.e(i5);
                        h76Var2 = dm2Var.c;
                        Resources resources2 = dm2Var.b;
                        while (true) {
                            objO = rl1VarE.o();
                            if (objO == rl1VarE) {
                                break;
                            }
                            break;
                            break;
                            rl1VarE = (rl1) objO;
                        }
                        drawableO = rl1VarE.o();
                        if (h76Var2 == null) {
                            if (drawableO instanceof v66) {
                                v66 v66Var2 = (v66) drawableO;
                                v66Var2.i();
                                v66Var2.c();
                                v66Var2.r();
                                v66Var2.b();
                                v66Var2.p();
                                v66Var2.f(false);
                                int i7 = w66.V;
                                v66Var2.l();
                            }
                        } else if (drawableO instanceof v66) {
                            v66 v66Var3 = (v66) drawableO;
                            v66Var3.i();
                            v66Var3.c();
                            v66Var3.r();
                            v66Var3.b();
                            v66Var3.p();
                            v66Var3.f(false);
                            int i8 = w66.V;
                            v66Var3.l();
                        }
                    }
                }
                i = this.T;
                if (i >= 0) {
                    i2 = i;
                } else if (j23Var.e) {
                    i2 = 0;
                } else {
                    i2 = 300;
                }
                t12Var.I = i2;
                if (t12Var.H == 1) {
                    t12Var.H = 0;
                }
                j23Var2 = this.H;
                if (j23Var2 != null) {
                    uri = j23Var2.c;
                    fz2Var = j23Var2.b;
                    if (qp5.a[fz2Var.ordinal()] == 1) {
                        c23Var = c23.z;
                    } else {
                        c23Var = c23.y;
                    }
                    arrayList = new ArrayList();
                    a93Var = this.Q;
                    if (a93Var != null) {
                        arrayList.add(a93Var);
                    }
                    pp5Var = this.P;
                    if (pp5Var != null) {
                        arrayList.add(pp5Var);
                    }
                    size = arrayList.size();
                    if (size != 0) {
                        qh4Var = null;
                    } else if (size != 1) {
                        qh4Var = new qh4(arrayList);
                    } else {
                        qh4Var = (g95) arrayList.get(0);
                    }
                    if (z) {
                        resizeOptions = getResizeOptions();
                    } else {
                        resizeOptions = null;
                    }
                    if (fz2Var == fz2.y) {
                        w13 w13Var3 = w13.q;
                        q58.v(w13Var3, "ImagePipelineFactory was not initialized!");
                        t13 t13VarC3 = w13Var3.c();
                        t13VarC3.getClass();
                        uri.getClass();
                        js jsVar2 = new js(23, uri);
                        t13VarC3.f.h0(jsVar2);
                        t13VarC3.g.h0(jsVar2);
                        d23 d23VarA2 = f23.d(uri).a();
                        t13VarC3.h.getClass();
                        qp6VarO = o71.o(d23VarA2, d23VarA2.b);
                        Object obj4 = t13VarC3.c.get();
                        obj4.getClass();
                        vi1 vi1Var2 = (vi1) obj4;
                        vi1Var2.b().d(qp6VarO);
                        vi1Var2.c().d(qp6VarO);
                        it = vi1Var2.a().entrySet().iterator();
                        while (it.hasNext()) {
                            ((n60) ((Map.Entry) it.next()).getValue()).d(qp6VarO);
                        }
                    }
                    f23VarD = f23.d(uri);
                    f23VarD.k = qh4Var;
                    f23VarD.d = resizeOptions;
                    u66Var = u66.b;
                    f23VarD.e = u66Var;
                    f23VarD.h = this.U;
                    f23VarD.b = c23Var;
                    g23Var = this.a0;
                    g23Var2 = g23.B;
                    if (g23Var == g23Var2) {
                        f23VarD.m = il1.z;
                    }
                    yr5 yr5Var2 = new yr5(f23VarD, this.V, fz2Var);
                    t1Var = this.E;
                    t1Var.getClass();
                    t1Var.a();
                    t1Var.b = yr5Var2;
                    t1Var.e = true;
                    t1Var.f = getController();
                    obj = this.F;
                    if (obj != null) {
                        t1Var.a = obj;
                    }
                    j23Var3 = this.I;
                    if (j23Var3 != null) {
                        f23VarD2 = f23.d(j23Var3.c);
                        f23VarD2.k = qh4Var;
                        f23VarD2.d = resizeOptions;
                        f23VarD2.e = u66Var;
                        f23VarD2.h = this.U;
                        if (this.a0 == g23Var2) {
                            f23VarD2.m = il1.z;
                        }
                        t1Var.c = f23VarD2.a();
                    }
                    rp5Var = this.R;
                    if (rp5Var != null) {
                        wt0Var = this.S;
                        if (wt0Var != null) {
                            t1Var.d = wt0Var;
                        } else if (rp5Var != null) {
                            t1Var.d = rp5Var;
                        }
                    } else {
                        wt0Var = this.S;
                        if (wt0Var != null) {
                            t1Var.d = wt0Var;
                        } else if (rp5Var != null) {
                            t1Var.d = rp5Var;
                        }
                    }
                    if (this.R != null) {
                        dm2Var2 = (dm2) getHierarchy();
                        rp5Var2 = this.R;
                        if (rp5Var2 == null) {
                            dm2Var2.e.d(3, null);
                        } else {
                            dm2Var2.e(3).k(o68.c(rp5Var2, dm2Var2.c, dm2Var2.b));
                        }
                    }
                    if (t1Var.b == null) {
                        t1Var.b = d23Var;
                        t1Var.c = null;
                    }
                    ej2.z();
                    c45Var = (c45) t1Var;
                    ej2.z();
                    try {
                        bm1Var = ((t1) c45Var).f;
                        String strValueOf2 = String.valueOf(t1.i.getAndIncrement());
                        if (bm1Var instanceof b45) {
                            b45Var2 = (b45) bm1Var;
                        } else {
                            oc7 oc7Var2 = c45Var.k;
                            b45Var = new b45((Resources) oc7Var2.b, (nc1) oc7Var2.c, (i71) oc7Var2.d, (ra4) oc7Var2.e, (qk7) oc7Var2.f, (ma4) oc7Var2.g);
                            l71Var = (l71) oc7Var2.h;
                            if (l71Var != null) {
                                b45Var.x = ((Boolean) l71Var.b).booleanValue();
                            }
                            b45Var2 = b45Var;
                        }
                        i37 i37VarB2 = c45Var.b(b45Var2, strValueOf2);
                        d23 d23Var3 = ((t1) c45Var).b;
                        if (c45Var.j.h != null) {
                            r10VarP = null;
                        } else {
                            r10VarP = null;
                        }
                        Object obj5 = ((t1) c45Var).a;
                        ej2.z();
                        b45Var2.f(obj5, strValueOf2);
                        ((q1) b45Var2).o = false;
                        b45Var2.w = i37VarB2;
                        b45Var2.q(null);
                        b45Var2.v = r10VarP;
                        b45Var2.q(null);
                        ej2.z();
                        synchronized (b45Var2) {
                            ej2.z();
                            wt0Var2 = t1Var.d;
                            if (wt0Var2 != null) {
                                b45Var2.a(wt0Var2);
                            }
                            if (t1Var.e) {
                                b45Var2.a(t1.g);
                            }
                            ej2.z();
                            setController(b45Var2);
                            t1Var.a();
                        }
                    } catch (Throwable th2) {
                        ej2.z();
                        throw th2;
                    }
                }
                this.O = false;
            }
        }
    }

    public final j23 getImageSource$ReactAndroid() {
        return this.H;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        qx4.e(this, canvas, new kh(this, 11, canvas));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i <= 0 || i2 <= 0) {
            return;
        }
        boolean z = true;
        if (!this.O && this.G.size() <= 1 && this.N == Shader.TileMode.CLAMP) {
            z = false;
        }
        this.O = z;
        e();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        qx4.L(this, Integer.valueOf(i));
    }

    public final void setBlurRadius(float f) {
        int iE = ((int) ak4.E(f)) / 2;
        this.Q = iE == 0 ? null : new a93(iE);
        this.O = true;
    }

    public final void setBorderColor(int i) {
        qx4.M(this, zx3.y, Integer.valueOf(i));
    }

    public final void setBorderRadius(float f) {
        qx4.N(this, r30.x, Float.isNaN(f) ? null : new pq3(ak4.A(f), qq3.x));
    }

    public final void setBorderWidth(float f) {
        qx4.P(this, zx3.y, Float.valueOf(f));
    }

    public final void setControllerListener(wt0 wt0Var) {
        this.S = wt0Var;
        this.O = true;
        e();
    }

    public final void setDefaultSource(String str) {
        Context context = getContext();
        context.getClass();
        Drawable drawableA = w36.a(context, str);
        if (t73.d(this.J, drawableA)) {
            return;
        }
        this.J = drawableA;
        this.O = true;
    }

    public final void setFadeDuration(int i) {
        this.T = i;
    }

    public final void setHeaders(ReadableMap readableMap) {
        this.V = readableMap;
    }

    public final void setImageSource$ReactAndroid(j23 j23Var) {
        this.H = j23Var;
    }

    public final void setLoadingIndicatorSource(String str) {
        ot otVar;
        Context context = getContext();
        context.getClass();
        Drawable drawableA = w36.a(context, str);
        if (drawableA != null) {
            otVar = new ot(drawableA);
            otVar.C = 0.0f;
            otVar.D = false;
            otVar.A = 1000;
            otVar.B = true;
        } else {
            otVar = null;
        }
        if (t73.d(this.K, otVar)) {
            return;
        }
        this.K = otVar;
        this.O = true;
    }

    public final void setOverlayColor(int i) {
        if (this.L != i) {
            this.L = i;
            this.O = true;
        }
    }

    public final void setProgressiveRenderingEnabled(boolean z) {
        this.U = z;
    }

    public final void setResizeMethod(g23 g23Var) {
        g23Var.getClass();
        if (this.a0 != g23Var) {
            this.a0 = g23Var;
            this.O = true;
        }
    }

    public final void setResizeMultiplier(float f) {
        if (Math.abs(this.W - f) > 9.999999747378752E-5d) {
            this.W = f;
            this.O = true;
        }
    }

    public final void setScaleType(md6 md6Var) {
        md6Var.getClass();
        if (this.M != md6Var) {
            this.M = md6Var;
            this.O = true;
        }
    }

    public final void setShouldNotifyLoadEvents(boolean z) {
        if (z == (this.R != null)) {
            return;
        }
        if (z) {
            Context context = getContext();
            context.getClass();
            this.R = new rp5(t73.n((ReactContext) context), this);
        } else {
            this.R = null;
        }
        this.O = true;
    }

    public final void setSource(ReadableArray readableArray) {
        ArrayList arrayList = new ArrayList();
        fz2 fz2Var = fz2.x;
        if (readableArray == null || readableArray.size() == 0) {
            Context context = getContext();
            context.getClass();
            arrayList.add(new j23(context, "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mNkYAAAAAYAAjCB0C8AAAAASUVORK5CYII=", fz2Var, 12));
        } else {
            if (readableArray.size() == 1) {
                ReadableMap map = readableArray.getMap(0);
                if (map == null) {
                    a66.m("Required value was null.");
                    return;
                }
                fz2 fz2VarD = d(map.getString("cache"));
                Context context2 = getContext();
                context2.getClass();
                j23 j23Var = new j23(context2, map.getString("uri"), fz2VarD, 12);
                if (t73.d(Uri.EMPTY, j23Var.c)) {
                    map.getString("uri");
                    Context context3 = getContext();
                    context3.getClass();
                    j23Var = new j23(context3, "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mNkYAAAAAYAAjCB0C8AAAAASUVORK5CYII=", fz2Var, 12);
                }
                arrayList.add(j23Var);
            } else {
                int size = readableArray.size();
                for (int i = 0; i < size; i++) {
                    ReadableMap map2 = readableArray.getMap(i);
                    if (map2 != null) {
                        fz2 fz2VarD2 = d(map2.getString("cache"));
                        Context context4 = getContext();
                        context4.getClass();
                        j23 j23Var2 = new j23(context4, map2.getString("uri"), map2.getDouble("width"), map2.getDouble("height"), fz2VarD2);
                        if (t73.d(Uri.EMPTY, j23Var2.c)) {
                            map2.getString("uri");
                            Context context5 = getContext();
                            context5.getClass();
                            j23Var2 = new j23(context5, "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mNkYAAAAAYAAjCB0C8AAAAASUVORK5CYII=", fz2Var, 12);
                        }
                        arrayList.add(j23Var2);
                    }
                }
            }
        }
        ArrayList arrayList2 = this.G;
        if (t73.d(arrayList2, arrayList)) {
            return;
        }
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        this.O = true;
    }

    public final void setTileMode(Shader.TileMode tileMode) {
        tileMode.getClass();
        if (this.N != tileMode) {
            this.N = tileMode;
            this.P = tileMode != Shader.TileMode.CLAMP ? new pp5(this) : null;
            this.O = true;
        }
    }
}
