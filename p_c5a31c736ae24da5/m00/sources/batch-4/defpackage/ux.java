package defpackage;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class ux implements pm1, qx, yk3 {
    public float A;
    public BlurMaskFilter B;
    public eo3 C;
    public final Path a = new Path();
    public final Matrix b = new Matrix();
    public final Matrix c = new Matrix();
    public final eo3 d = new eo3(1, 0);
    public final eo3 e;
    public final eo3 f;
    public final eo3 g;
    public final eo3 h;
    public final RectF i;
    public final RectF j;
    public final RectF k;
    public final RectF l;
    public final RectF m;
    public final Matrix n;
    public final oz3 o;
    public final mo3 p;
    public final t58 q;
    public final ob2 r;
    public ux s;
    public ux t;
    public List u;
    public final ArrayList v;
    public final ne7 w;
    public boolean x;
    public boolean y;
    public eo3 z;

    public ux(oz3 oz3Var, mo3 mo3Var) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.e = new eo3(mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f = new eo3(mode2);
        eo3 eo3Var = new eo3(1, 0);
        this.g = eo3Var;
        PorterDuff.Mode mode3 = PorterDuff.Mode.CLEAR;
        eo3 eo3Var2 = new eo3();
        eo3Var2.setXfermode(new PorterDuffXfermode(mode3));
        this.h = eo3Var2;
        this.i = new RectF();
        this.j = new RectF();
        this.k = new RectF();
        this.l = new RectF();
        this.m = new RectF();
        this.n = new Matrix();
        this.v = new ArrayList();
        this.x = true;
        this.A = 0.0f;
        this.o = oz3Var;
        this.p = mo3Var;
        List list = mo3Var.h;
        if (mo3Var.u == 3) {
            eo3Var.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            eo3Var.setXfermode(new PorterDuffXfermode(mode));
        }
        db dbVar = mo3Var.i;
        dbVar.getClass();
        ne7 ne7Var = new ne7(dbVar);
        this.w = ne7Var;
        ne7Var.b(this);
        if (list != null && !list.isEmpty()) {
            t58 t58Var = new t58(list);
            this.q = t58Var;
            Iterator it = ((ArrayList) t58Var.y).iterator();
            while (it.hasNext()) {
                ((tx) it.next()).a(this);
            }
            for (tx txVar : (ArrayList) this.q.z) {
                e(txVar);
                txVar.a(this);
            }
        }
        mo3 mo3Var2 = this.p;
        if (mo3Var2.t.isEmpty()) {
            if (true != this.x) {
                this.x = true;
                this.o.invalidateSelf();
                return;
            }
            return;
        }
        ob2 ob2Var = new ob2(mo3Var2.t);
        this.r = ob2Var;
        ((tx) ob2Var).b = true;
        ob2Var.a(new me7(3, this));
        boolean z = ((Float) this.r.e()).floatValue() == 1.0f;
        if (z != this.x) {
            this.x = z;
            this.o.invalidateSelf();
        }
        e(this.r);
    }

    public final void a() {
        this.o.invalidateSelf();
    }

    public final void c(xk3 xk3Var, int i, ArrayList arrayList, xk3 xk3Var2) {
        ux uxVar = this.s;
        mo3 mo3Var = this.p;
        if (uxVar != null) {
            String str = uxVar.p.c;
            xk3 xk3Var3 = new xk3(xk3Var2);
            xk3Var3.a.add(str);
            if (xk3Var.a(i, this.s.p.c)) {
                ux uxVar2 = this.s;
                xk3 xk3Var4 = new xk3(xk3Var3);
                xk3Var4.b = uxVar2;
                arrayList.add(xk3Var4);
            }
            if (xk3Var.c(i, this.s.p.c) && xk3Var.d(i, mo3Var.c)) {
                this.s.p(xk3Var, xk3Var.b(i, this.s.p.c) + i, arrayList, xk3Var3);
            }
        }
        String str2 = mo3Var.c;
        String str3 = mo3Var.c;
        if (xk3Var.c(i, str2)) {
            if (!"__container".equals(str3)) {
                xk3 xk3Var5 = new xk3(xk3Var2);
                xk3Var5.a.add(str3);
                if (xk3Var.a(i, str3)) {
                    xk3 xk3Var6 = new xk3(xk3Var5);
                    xk3Var6.b = this;
                    arrayList.add(xk3Var6);
                }
                xk3Var2 = xk3Var5;
            }
            if (xk3Var.d(i, str3)) {
                p(xk3Var, xk3Var.b(i, str3) + i, arrayList, xk3Var2);
            }
        }
    }

    @Override // defpackage.pm1
    public void d(RectF rectF, Matrix matrix, boolean z) {
        this.i.set(0.0f, 0.0f, 0.0f, 0.0f);
        i();
        Matrix matrix2 = this.n;
        matrix2.set(matrix);
        if (z) {
            List list = this.u;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    matrix2.preConcat(((ux) this.u.get(size)).w.e());
                }
            } else {
                ux uxVar = this.t;
                if (uxVar != null) {
                    matrix2.preConcat(uxVar.w.e());
                }
            }
        }
        matrix2.preConcat(this.w.e());
    }

    public final void e(tx txVar) {
        if (txVar == null) {
            return;
        }
        this.v.add(txVar);
    }

    public void f(s58 s58Var, Object obj) {
        this.w.c(s58Var, obj);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0216 */
    /* JADX WARN: Code duplicated, block: B:105:0x0221 */
    /* JADX WARN: Code duplicated, block: B:109:0x0233 */
    /* JADX WARN: Code duplicated, block: B:111:0x025a */
    /* JADX WARN: Code duplicated, block: B:113:0x025f */
    /* JADX WARN: Code duplicated, block: B:115:0x0262 */
    /* JADX WARN: Code duplicated, block: B:117:0x0265 */
    /* JADX WARN: Code duplicated, block: B:118:0x026c */
    /* JADX WARN: Code duplicated, block: B:120:0x0272 */
    /* JADX WARN: Code duplicated, block: B:121:0x0274 */
    /* JADX WARN: Code duplicated, block: B:124:0x027b */
    /* JADX WARN: Code duplicated, block: B:128:0x028c */
    /* JADX WARN: Code duplicated, block: B:130:0x0299 */
    /* JADX WARN: Code duplicated, block: B:132:0x029d */
    /* JADX WARN: Code duplicated, block: B:134:0x02cc */
    /* JADX WARN: Code duplicated, block: B:135:0x02f7 */
    /* JADX WARN: Code duplicated, block: B:137:0x02fd */
    /* JADX WARN: Code duplicated, block: B:138:0x030b */
    /* JADX WARN: Code duplicated, block: B:140:0x030f */
    /* JADX WARN: Code duplicated, block: B:141:0x033b */
    /* JADX WARN: Code duplicated, block: B:142:0x034b */
    /* JADX WARN: Code duplicated, block: B:144:0x0352 */
    /* JADX WARN: Code duplicated, block: B:145:0x037e */
    /* JADX WARN: Code duplicated, block: B:150:0x03ab */
    /* JADX WARN: Code duplicated, block: B:160:0x03a4 */
    /* JADX WARN: Code duplicated, block: B:167:0x028f */
    /* JADX WARN: Code duplicated, block: B:168:0x0286 */
    /* JADX WARN: Code duplicated, block: B:56:0x0112 */
    /* JADX WARN: Code duplicated, block: B:57:0x0116 */
    @Override // defpackage.pm1
    public final void h(Canvas canvas, Matrix matrix, int i, jn1 jn1Var) {
        t58 t58Var;
        Path path;
        float f;
        int i2;
        RectF rectF;
        eo3 eo3Var;
        float f2;
        int i3;
        Paint paint;
        int i4;
        List list;
        ArrayList arrayList;
        tx txVar;
        tx txVar2;
        boolean z;
        int iY;
        int i5;
        eo3 eo3Var2;
        Path path2;
        Path path3;
        int i6;
        Integer num;
        if (this.x) {
            mo3 mo3Var = this.p;
            boolean z2 = mo3Var.v;
            int i7 = mo3Var.y;
            if (z2) {
                return;
            }
            i();
            Matrix matrix2 = this.b;
            matrix2.reset();
            matrix2.set(matrix);
            for (int size = this.u.size() - 1; size >= 0; size--) {
                matrix2.preConcat(((ux) this.u.get(size)).w.e());
            }
            ne7 ne7Var = this.w;
            tx txVar3 = ne7Var.p;
            int iIntValue = (int) ((((i / 255.0f) * ((txVar3 == null || (num = (Integer) txVar3.e()) == null) ? 100 : num.intValue())) / 100.0f) * 255.0f);
            if (this.s == null && !m() && i7 == 1) {
                matrix2.preConcat(ne7Var.e());
                k(canvas, matrix2, iIntValue, jn1Var);
                n();
                return;
            }
            RectF rectF2 = this.i;
            d(rectF2, matrix2, false);
            if (this.s != null && mo3Var.u != 3) {
                RectF rectF3 = this.l;
                rectF3.set(0.0f, 0.0f, 0.0f, 0.0f);
                this.s.d(rectF3, matrix, true);
                if (!rectF2.intersect(rectF3)) {
                    rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
                }
            }
            matrix2.preConcat(ne7Var.e());
            RectF rectF4 = this.k;
            rectF4.set(0.0f, 0.0f, 0.0f, 0.0f);
            boolean zM = m();
            t58 t58Var2 = this.q;
            Path path4 = this.a;
            if (zM) {
                int size2 = ((List) t58Var2.A).size();
                int i8 = 0;
                while (true) {
                    if (i8 < size2) {
                        a24 a24Var = (a24) ((List) t58Var2.A).get(i8);
                        Path path5 = (Path) ((tx) ((ArrayList) t58Var2.y).get(i8)).e();
                        if (path5 == null) {
                            i2 = size2;
                        } else {
                            path4.set(path5);
                            path4.transform(matrix2);
                            int iY2 = bv0.y(a24Var.a);
                            i2 = size2;
                            if (iY2 != 0) {
                                if (iY2 != 1) {
                                    if (iY2 != 2) {
                                        if (iY2 == 3) {
                                        }
                                        rectF = this.m;
                                        path4.computeBounds(rectF, false);
                                        if (i8 == 0) {
                                            rectF4.set(rectF);
                                        } else {
                                            rectF4.set(Math.min(rectF4.left, rectF.left), Math.min(rectF4.top, rectF.top), Math.max(rectF4.right, rectF.right), Math.max(rectF4.bottom, rectF.bottom));
                                        }
                                        i8++;
                                        size2 = i2;
                                        t58Var2 = t58Var2;
                                        path4 = path4;
                                    }
                                }
                                t58Var = t58Var2;
                                path = path4;
                                f = 0.0f;
                            }
                            if (a24Var.d) {
                                t58Var = t58Var2;
                                path = path4;
                                f = 0.0f;
                            }
                            rectF = this.m;
                            path4.computeBounds(rectF, false);
                            if (i8 == 0) {
                                rectF4.set(rectF);
                            } else {
                                rectF4.set(Math.min(rectF4.left, rectF.left), Math.min(rectF4.top, rectF.top), Math.max(rectF4.right, rectF.right), Math.max(rectF4.bottom, rectF.bottom));
                            }
                            i8++;
                            size2 = i2;
                            t58Var2 = t58Var2;
                            path4 = path4;
                        }
                        i8++;
                        size2 = i2;
                        t58Var2 = t58Var2;
                        path4 = path4;
                    } else {
                        t58Var = t58Var2;
                        path = path4;
                        if (rectF2.intersect(rectF4)) {
                            f = 0.0f;
                        } else {
                            f = 0.0f;
                            rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                    }
                }
            } else {
                t58Var = t58Var2;
                path = path4;
                f = 0.0f;
            }
            float width = canvas.getWidth();
            float height = canvas.getHeight();
            RectF rectF5 = this.j;
            rectF5.set(f, f, width, height);
            Matrix matrix3 = this.c;
            canvas.getMatrix(matrix3);
            if (!matrix3.isIdentity()) {
                matrix3.invert(matrix3);
                matrix3.mapRect(rectF5);
            }
            if (!rectF2.intersect(rectF5)) {
                rectF2.set(f, f, f, f);
            }
            if (rectF2.width() >= 1.0f && rectF2.height() >= 1.0f) {
                eo3 eo3Var3 = this.d;
                eo3Var3.setAlpha(255);
                int iY3 = bv0.y(i7);
                if (iY3 == 1) {
                    f2 = 1.0f;
                    i3 = Build.VERSION.SDK_INT >= 29 ? 25 : 14;
                } else if (iY3 != 2) {
                    i3 = 16;
                    f2 = 1.0f;
                    if (iY3 != 3) {
                        if (iY3 == 4) {
                            i3 = 17;
                        } else if (iY3 != 5) {
                            i3 = iY3 != 16 ? 0 : 13;
                        } else {
                            i3 = 18;
                        }
                    }
                } else {
                    f2 = 1.0f;
                    i3 = 15;
                }
                tn2.z(i3, eo3Var3);
                Matrix matrix4 = cr7.a;
                canvas.saveLayer(rectF2, eo3Var3);
                if (i7 != 2) {
                    j(canvas);
                } else {
                    if (Build.VERSION.SDK_INT < 29) {
                        if (this.C == null) {
                            eo3 eo3Var4 = new eo3();
                            this.C = eo3Var4;
                            eo3Var4.setColor(-1);
                        }
                        canvas.drawRect(rectF2.left - f2, rectF2.top - f2, rectF2.right + f2, rectF2.bottom + f2, this.C);
                    }
                    k(canvas, matrix2, iIntValue, jn1Var);
                    if (m()) {
                        paint = this.e;
                        canvas.saveLayer(rectF2, paint);
                        if (Build.VERSION.SDK_INT < 28) {
                            j(canvas);
                        }
                        i4 = 0;
                        while (true) {
                            list = (List) t58Var.A;
                            arrayList = (ArrayList) t58Var.y;
                            if (i4 < list.size()) {
                                break;
                            }
                            a24 a24Var2 = (a24) list.get(i4);
                            txVar = (tx) arrayList.get(i4);
                            txVar2 = (tx) ((ArrayList) t58Var.z).get(i4);
                            int i9 = a24Var2.a;
                            z = a24Var2.d;
                            iY = bv0.y(i9);
                            i5 = i4;
                            eo3Var2 = this.f;
                            if (iY != 0) {
                                path2 = path;
                                if (z) {
                                    Matrix matrix5 = cr7.a;
                                    canvas.saveLayer(rectF2, eo3Var3);
                                    canvas.drawRect(rectF2, eo3Var3);
                                    path2.set((Path) txVar.e());
                                    path2.transform(matrix2);
                                    eo3Var3.setAlpha((int) (((Integer) txVar2.e()).intValue() * 2.55f));
                                    canvas.drawPath(path2, eo3Var2);
                                    canvas.restore();
                                } else {
                                    path2.set((Path) txVar.e());
                                    path2.transform(matrix2);
                                    eo3Var3.setAlpha((int) (((Integer) txVar2.e()).intValue() * 2.55f));
                                    canvas.drawPath(path2, eo3Var3);
                                }
                            } else if (iY != 1) {
                                path2 = path;
                                if (i5 == 0) {
                                    eo3Var3.setColor(-16777216);
                                    eo3Var3.setAlpha(255);
                                    canvas.drawRect(rectF2, eo3Var3);
                                }
                                if (z) {
                                    Matrix matrix6 = cr7.a;
                                    canvas.saveLayer(rectF2, eo3Var2);
                                    canvas.drawRect(rectF2, eo3Var3);
                                    eo3Var2.setAlpha((int) (((Integer) txVar2.e()).intValue() * 2.55f));
                                    path2.set((Path) txVar.e());
                                    path2.transform(matrix2);
                                    canvas.drawPath(path2, eo3Var2);
                                    canvas.restore();
                                } else {
                                    path2.set((Path) txVar.e());
                                    path2.transform(matrix2);
                                    canvas.drawPath(path2, eo3Var2);
                                }
                            } else if (iY != 2) {
                                if (z) {
                                    Matrix matrix7 = cr7.a;
                                    canvas.saveLayer(rectF2, paint);
                                    canvas.drawRect(rectF2, eo3Var3);
                                    eo3Var2.setAlpha((int) (((Integer) txVar2.e()).intValue() * 2.55f));
                                    path3 = path;
                                    path3.set((Path) txVar.e());
                                    path3.transform(matrix2);
                                    canvas.drawPath(path3, eo3Var2);
                                    canvas.restore();
                                } else {
                                    path3 = path;
                                    Matrix matrix8 = cr7.a;
                                    canvas.saveLayer(rectF2, paint);
                                    path3.set((Path) txVar.e());
                                    path3.transform(matrix2);
                                    eo3Var3.setAlpha((int) (((Integer) txVar2.e()).intValue() * 2.55f));
                                    canvas.drawPath(path3, eo3Var3);
                                    canvas.restore();
                                }
                                path2 = path3;
                            } else if (iY != 3) {
                                path2 = path;
                            } else {
                                if (arrayList.isEmpty()) {
                                    i6 = 0;
                                    while (true) {
                                        if (i6 < list.size()) {
                                            eo3Var3.setAlpha(255);
                                            canvas.drawRect(rectF2, eo3Var3);
                                            break;
                                        } else if (((a24) list.get(i6)).a != 4) {
                                            break;
                                        } else {
                                            i6++;
                                        }
                                    }
                                }
                                path2 = path;
                            }
                            i4 = i5 + 1;
                            path = path2;
                        }
                        canvas.restore();
                    }
                    if (this.s != null) {
                        canvas.saveLayer(rectF2, this.g);
                        j(canvas);
                        this.s.h(canvas, matrix, i, null);
                        canvas.restore();
                    }
                    canvas.restore();
                }
                k(canvas, matrix2, iIntValue, jn1Var);
                if (m()) {
                    paint = this.e;
                    canvas.saveLayer(rectF2, paint);
                    if (Build.VERSION.SDK_INT < 28) {
                        j(canvas);
                    }
                    i4 = 0;
                    while (true) {
                        list = (List) t58Var.A;
                        arrayList = (ArrayList) t58Var.y;
                        if (i4 < list.size()) {
                            break;
                            break;
                        }
                        a24 a24Var3 = (a24) list.get(i4);
                        txVar = (tx) arrayList.get(i4);
                        txVar2 = (tx) ((ArrayList) t58Var.z).get(i4);
                        int i10 = a24Var3.a;
                        z = a24Var3.d;
                        iY = bv0.y(i10);
                        i5 = i4;
                        eo3Var2 = this.f;
                        if (iY != 0) {
                            path2 = path;
                            if (z) {
                                Matrix matrix9 = cr7.a;
                                canvas.saveLayer(rectF2, eo3Var3);
                                canvas.drawRect(rectF2, eo3Var3);
                                path2.set((Path) txVar.e());
                                path2.transform(matrix2);
                                eo3Var3.setAlpha((int) (((Integer) txVar2.e()).intValue() * 2.55f));
                                canvas.drawPath(path2, eo3Var2);
                                canvas.restore();
                            } else {
                                path2.set((Path) txVar.e());
                                path2.transform(matrix2);
                                eo3Var3.setAlpha((int) (((Integer) txVar2.e()).intValue() * 2.55f));
                                canvas.drawPath(path2, eo3Var3);
                            }
                        } else if (iY != 1) {
                            path2 = path;
                            if (i5 == 0) {
                                eo3Var3.setColor(-16777216);
                                eo3Var3.setAlpha(255);
                                canvas.drawRect(rectF2, eo3Var3);
                            }
                            if (z) {
                                Matrix matrix10 = cr7.a;
                                canvas.saveLayer(rectF2, eo3Var2);
                                canvas.drawRect(rectF2, eo3Var3);
                                eo3Var2.setAlpha((int) (((Integer) txVar2.e()).intValue() * 2.55f));
                                path2.set((Path) txVar.e());
                                path2.transform(matrix2);
                                canvas.drawPath(path2, eo3Var2);
                                canvas.restore();
                            } else {
                                path2.set((Path) txVar.e());
                                path2.transform(matrix2);
                                canvas.drawPath(path2, eo3Var2);
                            }
                        } else if (iY != 2) {
                            if (z) {
                                Matrix matrix11 = cr7.a;
                                canvas.saveLayer(rectF2, paint);
                                canvas.drawRect(rectF2, eo3Var3);
                                eo3Var2.setAlpha((int) (((Integer) txVar2.e()).intValue() * 2.55f));
                                path3 = path;
                                path3.set((Path) txVar.e());
                                path3.transform(matrix2);
                                canvas.drawPath(path3, eo3Var2);
                                canvas.restore();
                            } else {
                                path3 = path;
                                Matrix matrix12 = cr7.a;
                                canvas.saveLayer(rectF2, paint);
                                path3.set((Path) txVar.e());
                                path3.transform(matrix2);
                                eo3Var3.setAlpha((int) (((Integer) txVar2.e()).intValue() * 2.55f));
                                canvas.drawPath(path3, eo3Var3);
                                canvas.restore();
                            }
                            path2 = path3;
                        } else if (iY != 3) {
                            path2 = path;
                        } else {
                            if (arrayList.isEmpty()) {
                                i6 = 0;
                                while (true) {
                                    if (i6 < list.size()) {
                                        eo3Var3.setAlpha(255);
                                        canvas.drawRect(rectF2, eo3Var3);
                                        break;
                                    } else {
                                        if (((a24) list.get(i6)).a != 4) {
                                            break;
                                            break;
                                        }
                                        i6++;
                                    }
                                }
                            }
                            path2 = path;
                        }
                        i4 = i5 + 1;
                        path = path2;
                    }
                    canvas.restore();
                }
                if (this.s != null) {
                    canvas.saveLayer(rectF2, this.g);
                    j(canvas);
                    this.s.h(canvas, matrix, i, null);
                    canvas.restore();
                }
                canvas.restore();
            }
            if (this.y && (eo3Var = this.z) != null) {
                eo3Var.setStyle(Paint.Style.STROKE);
                this.z.setColor(-251901);
                this.z.setStrokeWidth(4.0f);
                canvas.drawRect(rectF2, this.z);
                this.z.setStyle(Paint.Style.FILL);
                this.z.setColor(1357638635);
                canvas.drawRect(rectF2, this.z);
            }
            n();
        }
    }

    public final void i() {
        if (this.u != null) {
            return;
        }
        if (this.t == null) {
            this.u = Collections.EMPTY_LIST;
            return;
        }
        this.u = new ArrayList();
        for (ux uxVar = this.t; uxVar != null; uxVar = uxVar.t) {
            this.u.add(uxVar);
        }
    }

    public final void j(Canvas canvas) {
        RectF rectF = this.i;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.h);
    }

    public abstract void k(Canvas canvas, Matrix matrix, int i, jn1 jn1Var);

    public z98 l() {
        return this.p.w;
    }

    public final boolean m() {
        t58 t58Var = this.q;
        return (t58Var == null || ((ArrayList) t58Var.y).isEmpty()) ? false : true;
    }

    public final void n() {
        k25 k25Var = this.o.x.a;
        String str = this.p.c;
        HashMap map = k25Var.c;
        if (k25Var.a) {
            x34 x34Var = (x34) map.get(str);
            if (x34Var == null) {
                x34Var = new x34();
                map.put(str, x34Var);
            }
            int i = x34Var.a + 1;
            x34Var.a = i;
            if (i == Integer.MAX_VALUE) {
                x34Var.a = i / 2;
            }
            if (str.equals("__container")) {
                tk tkVar = k25Var.b;
                tkVar.getClass();
                jk jkVar = new jk(tkVar);
                if (jkVar.hasNext()) {
                    jkVar.next().getClass();
                    q80.b();
                }
            }
        }
    }

    public final void o(tx txVar) {
        this.v.remove(txVar);
    }

    public void q(boolean z) {
        if (z && this.z == null) {
            this.z = new eo3();
        }
        this.y = z;
    }

    public void r(float f) {
        ne7 ne7Var = this.w;
        tx txVar = ne7Var.p;
        if (txVar != null) {
            txVar.i(f);
        }
        tx txVar2 = ne7Var.v;
        if (txVar2 != null) {
            txVar2.i(f);
        }
        tx txVar3 = ne7Var.w;
        if (txVar3 != null) {
            txVar3.i(f);
        }
        tx txVar4 = ne7Var.l;
        if (txVar4 != null) {
            txVar4.i(f);
        }
        tx txVar5 = ne7Var.m;
        if (txVar5 != null) {
            txVar5.i(f);
        }
        tx txVar6 = ne7Var.n;
        if (txVar6 != null) {
            txVar6.i(f);
        }
        tx txVar7 = ne7Var.o;
        if (txVar7 != null) {
            txVar7.i(f);
        }
        ob2 ob2Var = ne7Var.q;
        if (ob2Var != null) {
            ob2Var.i(f);
        }
        ob2 ob2Var2 = ne7Var.r;
        if (ob2Var2 != null) {
            ob2Var2.i(f);
        }
        ob2 ob2Var3 = ne7Var.s;
        if (ob2Var3 != null) {
            ob2Var3.i(f);
        }
        ob2 ob2Var4 = ne7Var.t;
        if (ob2Var4 != null) {
            ob2Var4.i(f);
        }
        ob2 ob2Var5 = ne7Var.u;
        if (ob2Var5 != null) {
            ob2Var5.i(f);
        }
        int i = 0;
        t58 t58Var = this.q;
        if (t58Var != null) {
            ArrayList arrayList = (ArrayList) t58Var.y;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((tx) arrayList.get(i2)).i(f);
            }
        }
        ob2 ob2Var6 = this.r;
        if (ob2Var6 != null) {
            ob2Var6.i(f);
        }
        ux uxVar = this.s;
        if (uxVar != null) {
            uxVar.r(f);
        }
        while (true) {
            ArrayList arrayList2 = this.v;
            if (i >= arrayList2.size()) {
                return;
            }
            ((tx) arrayList2.get(i)).i(f);
            i++;
        }
    }

    public final void b(List list, List list2) {
    }

    public void p(xk3 xk3Var, int i, ArrayList arrayList, xk3 xk3Var2) {
    }
}
