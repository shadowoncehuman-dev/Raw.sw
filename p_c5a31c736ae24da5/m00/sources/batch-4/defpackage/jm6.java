package defpackage;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jm6 extends tx {
    public final dm6 i;
    public final Path j;
    public Path k;
    public Path l;
    public ArrayList m;

    public jm6(List list) {
        super(list);
        this.i = new dm6();
        this.j = new Path();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x016f */
    public final Object f(gl3 gl3Var, float f) {
        dm6 dm6Var;
        dm6 dm6Var2;
        int i;
        int i2;
        dm6 dm6Var3 = (dm6) gl3Var.b;
        dm6 dm6Var4 = (dm6) gl3Var.c;
        dm6 dm6Var5 = dm6Var4 == null ? dm6Var3 : dm6Var4;
        dm6 dm6Var6 = this.i;
        ArrayList arrayList = dm6Var6.a;
        if (dm6Var6.b == null) {
            dm6Var6.b = new PointF();
        }
        boolean z = dm6Var3.c;
        ArrayList arrayList2 = dm6Var3.a;
        boolean z2 = true;
        dm6Var6.c = z || dm6Var5.c;
        int size = arrayList2.size();
        ArrayList arrayList3 = dm6Var5.a;
        if (size != arrayList3.size()) {
            mx3.b("Curves must have the same number of control points. Shape 1: " + arrayList2.size() + "\tShape 2: " + arrayList3.size());
        }
        int iMin = Math.min(arrayList2.size(), arrayList3.size());
        if (arrayList.size() < iMin) {
            for (int size2 = arrayList.size(); size2 < iMin; size2++) {
                arrayList.add(new jy0());
            }
        } else if (arrayList.size() > iMin) {
            for (int size3 = arrayList.size() - 1; size3 >= iMin; size3--) {
                arrayList.remove(arrayList.size() - 1);
            }
        }
        PointF pointF = dm6Var3.b;
        PointF pointF2 = dm6Var5.b;
        dm6Var6.a(le4.f(pointF.x, pointF2.x, f), le4.f(pointF.y, pointF2.y, f));
        int size4 = arrayList.size() - 1;
        while (size4 >= 0) {
            jy0 jy0Var = (jy0) arrayList2.get(size4);
            jy0 jy0Var2 = (jy0) arrayList3.get(size4);
            PointF pointF3 = jy0Var.a;
            PointF pointF4 = jy0Var.b;
            PointF pointF5 = jy0Var.c;
            boolean z3 = z2;
            PointF pointF6 = jy0Var2.a;
            PointF pointF7 = jy0Var2.b;
            PointF pointF8 = jy0Var2.c;
            ((jy0) arrayList.get(size4)).a.set(le4.f(pointF3.x, pointF6.x, f), le4.f(pointF3.y, pointF6.y, f));
            ((jy0) arrayList.get(size4)).b.set(le4.f(pointF4.x, pointF7.x, f), le4.f(pointF4.y, pointF7.y, f));
            ((jy0) arrayList.get(size4)).c.set(le4.f(pointF5.x, pointF8.x, f), le4.f(pointF5.y, pointF8.y, f));
            size4--;
            z2 = z3;
            arrayList2 = arrayList2;
            dm6Var6 = dm6Var6;
            arrayList3 = arrayList3;
        }
        dm6 dm6Var7 = dm6Var6;
        boolean z4 = z2;
        ArrayList arrayList4 = this.m;
        if (arrayList4 != null) {
            int size5 = arrayList4.size() - 1;
            dm6Var = dm6Var7;
            while (true) {
                ArrayList arrayList5 = dm6Var.a;
                if (size5 < 0) {
                    break;
                }
                c76 c76Var = (c76) this.m.get(size5);
                c76Var.getClass();
                if (arrayList5.size() <= 2) {
                    i = size5;
                } else {
                    float fFloatValue = ((Float) c76Var.b.e()).floatValue();
                    if (fFloatValue == 0.0f) {
                        i = size5;
                    } else {
                        boolean z5 = dm6Var.c;
                        int size6 = arrayList5.size() - 1;
                        int i3 = 0;
                        while (size6 >= 0) {
                            jy0 jy0Var3 = (jy0) arrayList5.get(size6);
                            jy0 jy0Var4 = (jy0) arrayList5.get(c76.c(size6 - 1, arrayList5.size()));
                            PointF pointF9 = (size6 != 0 || z5) ? jy0Var4.c : dm6Var.b;
                            int i4 = size5;
                            i3 = (((size6 != 0 || z5) ? jy0Var4.b : pointF9).equals(pointF9) && jy0Var3.a.equals(pointF9) && !((dm6Var.c || (size6 != 0 && size6 != arrayList5.size() + (-1))) ? false : z4)) ? i3 + 2 : i3 + 1;
                            size6--;
                            size5 = i4;
                        }
                        i = size5;
                        dm6 dm6Var8 = c76Var.c;
                        if (dm6Var8 == null || dm6Var8.a.size() != i3) {
                            ArrayList arrayList6 = new ArrayList(i3);
                            for (int i5 = 0; i5 < i3; i5++) {
                                arrayList6.add(new jy0());
                            }
                            i2 = 0;
                            c76Var.c = new dm6(new PointF(0.0f, 0.0f), false, arrayList6);
                        } else {
                            i2 = 0;
                        }
                        dm6 dm6Var9 = c76Var.c;
                        dm6Var9.c = z5;
                        PointF pointF10 = dm6Var.b;
                        dm6Var9.a(pointF10.x, pointF10.y);
                        ArrayList arrayList7 = dm6Var9.a;
                        boolean z6 = dm6Var.c;
                        int i6 = i2;
                        int i7 = i6;
                        while (i6 < arrayList5.size()) {
                            jy0 jy0Var5 = (jy0) arrayList5.get(i6);
                            jy0 jy0Var6 = (jy0) arrayList5.get(c76.c(i6 - 1, arrayList5.size()));
                            jy0 jy0Var7 = (jy0) arrayList5.get(c76.c(i6 - 2, arrayList5.size()));
                            PointF pointF11 = (i6 != 0 || z6) ? jy0Var6.c : dm6Var.b;
                            PointF pointF12 = (i6 != 0 || z6) ? jy0Var6.b : pointF11;
                            float f2 = fFloatValue;
                            PointF pointF13 = jy0Var5.a;
                            PointF pointF14 = jy0Var7.c;
                            boolean z7 = z6;
                            PointF pointF15 = jy0Var5.c;
                            boolean z8 = (dm6Var.c || !(i6 == 0 || i6 == arrayList5.size() + (-1))) ? false : z4;
                            if (pointF12.equals(pointF11) && pointF13.equals(pointF11) && !z8) {
                                float f3 = pointF11.x;
                                float f4 = f3 - pointF14.x;
                                float f5 = pointF11.y;
                                float f6 = f5 - pointF14.y;
                                float f7 = pointF15.x - f3;
                                float f8 = pointF15.y - f5;
                                float fHypot = (float) Math.hypot(f4, f6);
                                float fHypot2 = (float) Math.hypot(f7, f8);
                                float fMin = Math.min(f2 / fHypot, 0.5f);
                                float fMin2 = Math.min(f2 / fHypot2, 0.5f);
                                float f9 = pointF11.x;
                                float fA = dr0.a(pointF14.x, f9, fMin, f9);
                                float f10 = pointF11.y;
                                float fA2 = dr0.a(pointF14.y, f10, fMin, f10);
                                float fA3 = dr0.a(pointF15.x, f9, fMin2, f9);
                                float fA4 = dr0.a(pointF15.y, f10, fMin2, f10);
                                float f11 = fA - ((fA - f9) * 0.5519f);
                                float f12 = fA2 - ((fA2 - f10) * 0.5519f);
                                float f13 = fA3 - ((fA3 - f9) * 0.5519f);
                                float f14 = fA4 - ((fA4 - f10) * 0.5519f);
                                jy0 jy0Var8 = (jy0) arrayList7.get(c76.c(i7 - 1, arrayList7.size()));
                                jy0 jy0Var9 = (jy0) arrayList7.get(i7);
                                jy0Var8.b.set(fA, fA2);
                                jy0Var8.c.set(fA, fA2);
                                if (i6 == 0) {
                                    dm6Var9.a(fA, fA2);
                                }
                                jy0Var9.a.set(f11, f12);
                                jy0 jy0Var10 = (jy0) arrayList7.get(i7 + 1);
                                jy0Var9.b.set(f13, f14);
                                jy0Var9.c.set(fA3, fA4);
                                jy0Var10.a.set(fA3, fA4);
                                i7 += 2;
                            } else {
                                jy0 jy0Var11 = (jy0) arrayList7.get(c76.c(i7 - 1, arrayList7.size()));
                                jy0 jy0Var12 = (jy0) arrayList7.get(i7);
                                PointF pointF16 = jy0Var6.b;
                                jy0Var11.b.set(pointF16.x, pointF16.y);
                                PointF pointF17 = jy0Var6.c;
                                jy0Var11.c.set(pointF17.x, pointF17.y);
                                PointF pointF18 = jy0Var5.a;
                                jy0Var12.a.set(pointF18.x, pointF18.y);
                                i7++;
                            }
                            i6++;
                            arrayList5 = arrayList5;
                            fFloatValue = f2;
                            z6 = z7;
                            dm6Var3 = dm6Var3;
                            dm6Var4 = dm6Var4;
                            dm6Var = dm6Var;
                        }
                        dm6Var = dm6Var9;
                    }
                }
                size5 = i - 1;
                dm6Var3 = dm6Var3;
                dm6Var4 = dm6Var4;
            }
        } else {
            dm6Var = dm6Var7;
        }
        dm6 dm6Var10 = dm6Var3;
        dm6 dm6Var11 = dm6Var4;
        Path path = this.j;
        le4.e(dm6Var, path);
        if (((tx) this).e == null) {
            return path;
        }
        if (this.k == null) {
            this.k = new Path();
            this.l = new Path();
        }
        le4.e(dm6Var10, this.k);
        if (dm6Var11 != null) {
            dm6Var2 = dm6Var11;
            le4.e(dm6Var2, this.l);
        } else {
            dm6Var2 = dm6Var11;
        }
        s58 s58Var = ((tx) this).e;
        float f15 = gl3Var.g;
        float fFloatValue2 = gl3Var.h.floatValue();
        dm6 dm6Var12 = dm6Var2;
        Path path2 = this.k;
        return (Path) s58Var.k(f15, fFloatValue2, path2, dm6Var12 == null ? path2 : this.l, f, d(), ((tx) this).d);
    }

    public final boolean k() {
        ArrayList arrayList = this.m;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }
}
