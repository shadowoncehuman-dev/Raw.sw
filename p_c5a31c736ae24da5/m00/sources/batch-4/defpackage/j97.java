package defpackage;

import android.content.res.AssetManager;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j97 extends ux {
    public final StringBuilder D;
    public final StringBuilder E;
    public final StringBuilder F;
    public final StringBuilder G;
    public final RectF H;
    public final Matrix I;
    public final eo3 J;
    public final eo3 K;
    public final HashMap L;
    public final ky3 M;
    public final ArrayList N;
    public final ArrayList O;
    public final tl0 P;
    public final oz3 Q;
    public final zy3 R;
    public final int S;
    public final tl0 T;
    public nr7 U;
    public final tl0 V;
    public nr7 W;
    public final ob2 X;
    public nr7 Y;
    public final ob2 Z;
    public nr7 a0;
    public final tl0 b0;
    public nr7 c0;
    public nr7 d0;
    public final tl0 e0;
    public final tl0 f0;
    public final tl0 g0;

    public j97(oz3 oz3Var, mo3 mo3Var) {
        mr8 mr8Var;
        mr8 mr8Var2;
        xa xaVar;
        mr8 mr8Var3;
        xa xaVar2;
        mr8 mr8Var4;
        xa xaVar3;
        nc1 nc1Var;
        xa xaVar4;
        nc1 nc1Var2;
        ya yaVar;
        nc1 nc1Var3;
        ya yaVar2;
        nc1 nc1Var4;
        xa xaVar5;
        nc1 nc1Var5;
        xa xaVar6;
        super(oz3Var, mo3Var);
        this.D = new StringBuilder(2);
        this.E = new StringBuilder(0);
        this.F = new StringBuilder(0);
        this.G = new StringBuilder(0);
        this.H = new RectF();
        this.I = new Matrix();
        eo3 eo3Var = new eo3(1, 1);
        eo3Var.setStyle(Paint.Style.FILL);
        this.J = eo3Var;
        eo3 eo3Var2 = new eo3(1, 2);
        eo3Var2.setStyle(Paint.Style.STROKE);
        this.K = eo3Var2;
        this.L = new HashMap();
        this.M = new ky3();
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.S = 2;
        this.Q = oz3Var;
        this.R = mo3Var.b;
        tl0 tl0Var = new tl0(2, (List) ((ko8) mo3Var.q).y);
        this.P = tl0Var;
        tl0Var.a(this);
        e(tl0Var);
        ba5 ba5Var = mo3Var.r;
        if (ba5Var != null && (nc1Var5 = (nc1) ba5Var.x) != null && (xaVar6 = (xa) nc1Var5.y) != null) {
            tx txVarK0 = xaVar6.k0();
            this.T = (tl0) txVarK0;
            txVarK0.a(this);
            e(txVarK0);
        }
        if (ba5Var != null && (nc1Var4 = (nc1) ba5Var.x) != null && (xaVar5 = (xa) nc1Var4.z) != null) {
            tx txVarK1 = xaVar5.k0();
            this.V = (tl0) txVarK1;
            txVarK1.a(this);
            e(txVarK1);
        }
        if (ba5Var != null && (nc1Var3 = (nc1) ba5Var.x) != null && (yaVar2 = (ya) nc1Var3.A) != null) {
            ob2 ob2VarH1 = yaVar2.h1();
            this.X = ob2VarH1;
            ob2VarH1.a(this);
            e(ob2VarH1);
        }
        if (ba5Var != null && (nc1Var2 = (nc1) ba5Var.x) != null && (yaVar = (ya) nc1Var2.B) != null) {
            ob2 ob2VarH2 = yaVar.h1();
            this.Z = ob2VarH2;
            ob2VarH2.a(this);
            e(ob2VarH2);
        }
        if (ba5Var != null && (nc1Var = (nc1) ba5Var.x) != null && (xaVar4 = (xa) nc1Var.C) != null) {
            tx txVarK2 = xaVar4.k0();
            this.b0 = (tl0) txVarK2;
            txVarK2.a(this);
            e(txVarK2);
        }
        if (ba5Var != null && (mr8Var4 = (mr8) ba5Var.y) != null && (xaVar3 = (xa) mr8Var4.b) != null) {
            tx txVarK3 = xaVar3.k0();
            this.e0 = (tl0) txVarK3;
            txVarK3.a(this);
            e(txVarK3);
        }
        if (ba5Var != null && (mr8Var3 = (mr8) ba5Var.y) != null && (xaVar2 = (xa) mr8Var3.c) != null) {
            tx txVarK4 = xaVar2.k0();
            this.f0 = (tl0) txVarK4;
            txVarK4.a(this);
            e(txVarK4);
        }
        if (ba5Var != null && (mr8Var2 = (mr8) ba5Var.y) != null && (xaVar = (xa) mr8Var2.d) != null) {
            tx txVarK5 = xaVar.k0();
            this.g0 = (tl0) txVarK5;
            txVarK5.a(this);
            e(txVarK5);
        }
        if (ba5Var == null || (mr8Var = (mr8) ba5Var.y) == null) {
            return;
        }
        this.S = mr8Var.a;
    }

    public static void u(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    public static void v(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    @Override // defpackage.ux, defpackage.pm1
    public final void d(RectF rectF, Matrix matrix, boolean z) {
        super.d(rectF, matrix, z);
        zy3 zy3Var = this.R;
        rectF.set(0.0f, 0.0f, zy3Var.k.width(), zy3Var.k.height());
    }

    @Override // defpackage.ux
    public final void f(s58 s58Var, Object obj) {
        super.f(s58Var, obj);
        PointF pointF = uz3.a;
        if (obj == 1) {
            nr7 nr7Var = this.U;
            if (nr7Var != null) {
                o(nr7Var);
            }
            nr7 nr7Var2 = new nr7(s58Var, null);
            this.U = nr7Var2;
            nr7Var2.a(this);
            e(this.U);
            return;
        }
        if (obj == 2) {
            nr7 nr7Var3 = this.W;
            if (nr7Var3 != null) {
                o(nr7Var3);
            }
            nr7 nr7Var4 = new nr7(s58Var, null);
            this.W = nr7Var4;
            nr7Var4.a(this);
            e(this.W);
            return;
        }
        if (obj == uz3.q) {
            nr7 nr7Var5 = this.Y;
            if (nr7Var5 != null) {
                o(nr7Var5);
            }
            nr7 nr7Var6 = new nr7(s58Var, null);
            this.Y = nr7Var6;
            nr7Var6.a(this);
            e(this.Y);
            return;
        }
        if (obj == uz3.r) {
            nr7 nr7Var7 = this.a0;
            if (nr7Var7 != null) {
                o(nr7Var7);
            }
            nr7 nr7Var8 = new nr7(s58Var, null);
            this.a0 = nr7Var8;
            nr7Var8.a(this);
            e(this.a0);
            return;
        }
        if (obj == uz3.D) {
            nr7 nr7Var9 = this.c0;
            if (nr7Var9 != null) {
                o(nr7Var9);
            }
            nr7 nr7Var10 = new nr7(s58Var, null);
            this.c0 = nr7Var10;
            nr7Var10.a(this);
            e(this.c0);
            return;
        }
        if (obj != uz3.K) {
            if (obj == uz3.M) {
                tl0 tl0Var = this.P;
                tl0Var.getClass();
                tl0Var.j(new h97(new qz3(), s58Var, new mk1()));
                return;
            }
            return;
        }
        nr7 nr7Var11 = this.d0;
        if (nr7Var11 != null) {
            o(nr7Var11);
        }
        nr7 nr7Var12 = new nr7(s58Var, null);
        this.d0 = nr7Var12;
        nr7Var12.a(this);
        e(this.d0);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0350 */
    /* JADX WARN: Code duplicated, block: B:101:0x0353 */
    /* JADX WARN: Code duplicated, block: B:103:0x035d */
    /* JADX WARN: Code duplicated, block: B:104:0x0360 */
    /* JADX WARN: Code duplicated, block: B:107:0x0369 */
    /* JADX WARN: Code duplicated, block: B:108:0x036c */
    /* JADX WARN: Code duplicated, block: B:111:0x0377 */
    /* JADX WARN: Code duplicated, block: B:114:0x0382 */
    /* JADX WARN: Code duplicated, block: B:115:0x0385 */
    /* JADX WARN: Code duplicated, block: B:117:0x038f */
    /* JADX WARN: Code duplicated, block: B:118:0x0391 */
    /* JADX WARN: Code duplicated, block: B:121:0x0399 */
    /* JADX WARN: Code duplicated, block: B:122:0x03a5 */
    /* JADX WARN: Code duplicated, block: B:124:0x03c8 */
    /* JADX WARN: Code duplicated, block: B:127:0x03d4 */
    /* JADX WARN: Code duplicated, block: B:128:0x03d6 */
    /* JADX WARN: Code duplicated, block: B:129:0x03d8 */
    /* JADX WARN: Code duplicated, block: B:135:0x0409 */
    /* JADX WARN: Code duplicated, block: B:136:0x040b */
    /* JADX WARN: Code duplicated, block: B:137:0x040e */
    /* JADX WARN: Code duplicated, block: B:138:0x0410 */
    /* JADX WARN: Code duplicated, block: B:139:0x0413 */
    /* JADX WARN: Code duplicated, block: B:143:0x041b */
    /* JADX WARN: Code duplicated, block: B:145:0x0424 */
    /* JADX WARN: Code duplicated, block: B:172:0x04de */
    /* JADX WARN: Code duplicated, block: B:174:0x04e9 */
    /* JADX WARN: Code duplicated, block: B:175:0x04eb */
    /* JADX WARN: Code duplicated, block: B:179:0x0503 */
    /* JADX WARN: Code duplicated, block: B:181:0x051c */
    /* JADX WARN: Code duplicated, block: B:183:0x0533 */
    /* JADX WARN: Code duplicated, block: B:185:0x0548 */
    /* JADX WARN: Code duplicated, block: B:188:0x056a */
    /* JADX WARN: Code duplicated, block: B:190:0x0588 */
    /* JADX WARN: Code duplicated, block: B:191:0x058e */
    /* JADX WARN: Code duplicated, block: B:194:0x059c */
    /* JADX WARN: Code duplicated, block: B:198:0x05bf */
    /* JADX WARN: Code duplicated, block: B:202:0x05d1 */
    /* JADX WARN: Code duplicated, block: B:206:0x05e5 */
    /* JADX WARN: Code duplicated, block: B:209:0x05fc */
    /* JADX WARN: Code duplicated, block: B:212:0x0609 */
    /* JADX WARN: Code duplicated, block: B:215:0x061f */
    /* JADX WARN: Code duplicated, block: B:218:0x0637 */
    /* JADX WARN: Code duplicated, block: B:219:0x063e */
    /* JADX WARN: Code duplicated, block: B:222:0x0658 */
    /* JADX WARN: Code duplicated, block: B:248:0x0625 */
    /* JADX WARN: Code duplicated, block: B:249:0x0616 */
    /* JADX WARN: Code duplicated, block: B:24:0x00e8 */
    /* JADX WARN: Code duplicated, block: B:26:0x00f2 */
    /* JADX WARN: Code duplicated, block: B:27:0x00f4 */
    /* JADX WARN: Code duplicated, block: B:31:0x0105 */
    /* JADX WARN: Code duplicated, block: B:33:0x011c */
    /* JADX WARN: Code duplicated, block: B:36:0x0128 */
    /* JADX WARN: Code duplicated, block: B:38:0x013c */
    /* JADX WARN: Code duplicated, block: B:39:0x014c */
    /* JADX WARN: Code duplicated, block: B:41:0x0157 */
    /* JADX WARN: Code duplicated, block: B:42:0x0168 */
    /* JADX WARN: Code duplicated, block: B:44:0x017f */
    /* JADX WARN: Code duplicated, block: B:49:0x01ad */
    /* JADX WARN: Code duplicated, block: B:51:0x01de */
    /* JADX WARN: Code duplicated, block: B:52:0x01e9 */
    /* JADX WARN: Code duplicated, block: B:57:0x0232 */
    /* JADX WARN: Code duplicated, block: B:80:0x02d0 */
    /* JADX WARN: Code duplicated, block: B:82:0x02d6 */
    /* JADX WARN: Code duplicated, block: B:84:0x02ea */
    /* JADX WARN: Code duplicated, block: B:85:0x02fb */
    /* JADX WARN: Code duplicated, block: B:87:0x030d */
    /* JADX WARN: Code duplicated, block: B:88:0x031a */
    /* JADX WARN: Code duplicated, block: B:90:0x0322 */
    /* JADX WARN: Code duplicated, block: B:92:0x0334 */
    /* JADX WARN: Code duplicated, block: B:93:0x0337 */
    /* JADX WARN: Code duplicated, block: B:96:0x0342 */
    /* JADX WARN: Code duplicated, block: B:97:0x0345 */
    /* JADX WARN: Instruction removed from duplicated block: B:129:0x03d8, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ux
    public final void k(Canvas canvas, Matrix matrix, int i, jn1 jn1Var) {
        int i2;
        sa6 sa6VarI;
        String str;
        String str2;
        int i3;
        Typeface typeface;
        hi4 hi4Var;
        HashMap map;
        Typeface typeface2;
        HashMap map2;
        Typeface typeface3;
        nc2 nc2Var;
        Typeface typefaceCreateFromAsset;
        Typeface typeface4;
        int i4;
        r21 r21Var;
        r21 r21Var2;
        boolean zContains;
        boolean zContains2;
        int i5;
        Typeface typeface5;
        float fFloatValue;
        float fC;
        List listAsList;
        int size;
        int i6;
        int length;
        int i7;
        PointF pointF;
        float f;
        eo3 eo3Var;
        int i8;
        List listZ;
        int i9;
        i97 i97Var;
        int i10;
        String string;
        ArrayList arrayList;
        int length2;
        int i11;
        StringBuilder sb;
        int i12;
        String string2;
        String str3;
        int i13;
        ArrayList arrayList2;
        Bidi bidi;
        int runCount;
        byte[] bArr;
        Integer[] numArr;
        int i14;
        StringBuilder sb2;
        int i15;
        int runLevel;
        String strSubstring;
        StringBuilder sb3;
        int length3;
        float fFloatValue2;
        float f2;
        int i16;
        int i17;
        PointF pointF2;
        float f3;
        float f4;
        List listZ2;
        int i18;
        i97 i97Var2;
        int i19;
        String str4;
        int i20;
        oc2 oc2Var;
        HashMap map3;
        ArrayList arrayList3;
        int size2;
        ArrayList arrayList4;
        int i21;
        List list;
        int i22;
        eo3 eo3Var2;
        eo3 eo3Var3;
        Path pathG;
        eo3 eo3Var4;
        eo3 eo3Var5;
        mk1 mk1Var = (mk1) this.P.e();
        zy3 zy3Var = this.R;
        mc2 mc2Var = (mc2) zy3Var.f.get(mk1Var.b);
        if (mc2Var == null) {
            return;
        }
        String str5 = mc2Var.b;
        String str6 = mc2Var.c;
        String str7 = mc2Var.a;
        canvas.save();
        canvas.concat(matrix);
        t(mk1Var, i, 0);
        oz3 oz3Var = this.Q;
        Map map4 = oz3Var.G;
        String str8 = "\n";
        String str9 = "\u0003";
        int i23 = 0;
        ob2 ob2Var = this.Z;
        eo3 eo3Var6 = this.J;
        eo3 eo3Var7 = eo3Var6;
        eo3 eo3Var8 = this.K;
        eo3 eo3Var9 = eo3Var8;
        if (map4 == null) {
            i2 = 2;
            if (oz3Var.J == null && oz3Var.x.h.d() > 0) {
                nr7 nr7Var = this.c0;
                float fFloatValue3 = nr7Var != null ? ((Float) nr7Var.e()).floatValue() : mk1Var.c;
                float[] fArr = (float[]) cr7.e.get();
                fArr[0] = 0.0f;
                fArr[1] = 0.0f;
                float f5 = cr7.f;
                fArr[2] = f5;
                fArr[3] = f5;
                matrix.mapPoints(fArr);
                oz3 oz3Var2 = oz3Var;
                float f6 = fFloatValue3 / 100.0f;
                Math.hypot(fArr[2] - fArr[0], fArr[3] - fArr[1]);
                List listAsList2 = Arrays.asList(mk1Var.a.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
                int size3 = listAsList2.size();
                float f7 = mk1Var.e / 10.0f;
                nr7 nr7Var2 = this.a0;
                if (nr7Var2 != null) {
                    fFloatValue2 = ((Float) nr7Var2.e()).floatValue();
                } else {
                    if (ob2Var != null) {
                        fFloatValue2 = ((Float) ob2Var.e()).floatValue();
                    }
                    f2 = f7;
                    i16 = 0;
                    i17 = -1;
                    while (i16 < size3) {
                        String str10 = (String) listAsList2.get(i16);
                        pointF2 = mk1Var.m;
                        if (pointF2 == null) {
                            f3 = 0.0f;
                        } else {
                            f3 = pointF2.x;
                        }
                        f4 = f6;
                        listZ2 = z(str10, f3, mc2Var, f4, f2, true);
                        i18 = i23;
                        while (i18 < listZ2.size()) {
                            i97Var2 = (i97) listZ2.get(i18);
                            List list2 = listZ2;
                            i19 = i17 + 1;
                            canvas.save();
                            int i24 = i18;
                            if (y(canvas, mk1Var, i19, i97Var2.b)) {
                                str4 = i97Var2.a;
                                i20 = i23;
                                while (i20 < str4.length()) {
                                    String str11 = str4;
                                    oc2Var = (oc2) zy3Var.h.b(oc2.a(str4.charAt(i20), str7, str6));
                                    if (oc2Var == null) {
                                        f2 = f2;
                                        i20 = i20;
                                        listAsList2 = listAsList2;
                                        size3 = size3;
                                        eo3Var2 = eo3Var7;
                                        eo3Var3 = eo3Var9;
                                        oz3Var2 = oz3Var2;
                                    } else {
                                        t(mk1Var, i, i20);
                                        map3 = this.L;
                                        if (map3.containsKey(oc2Var)) {
                                            list = (List) map3.get(oc2Var);
                                        } else {
                                            arrayList3 = oc2Var.a;
                                            size2 = arrayList3.size();
                                            arrayList4 = new ArrayList(size2);
                                            i21 = i23;
                                            while (i21 < size2) {
                                                arrayList4.add(new ps0(oz3Var2, this, (hm6) arrayList3.get(i21), zy3Var));
                                                size2 = size2;
                                                i21++;
                                                arrayList3 = arrayList3;
                                            }
                                            map3.put(oc2Var, arrayList4);
                                            list = arrayList4;
                                        }
                                        i22 = i23;
                                        while (i22 < list.size()) {
                                            pathG = ((ps0) list.get(i22)).g();
                                            List list3 = list;
                                            pathG.computeBounds(this.H, i23);
                                            Matrix matrix2 = this.I;
                                            matrix2.reset();
                                            int i25 = i22;
                                            matrix2.preTranslate(0.0f, (-mk1Var.g) * cr7.c());
                                            matrix2.preScale(f4, f4);
                                            pathG.transform(matrix2);
                                            if (mk1Var.k) {
                                                eo3Var4 = eo3Var7;
                                                v(pathG, eo3Var4, canvas);
                                                eo3Var5 = eo3Var9;
                                                v(pathG, eo3Var5, canvas);
                                            } else {
                                                eo3Var4 = eo3Var7;
                                                eo3Var5 = eo3Var9;
                                                v(pathG, eo3Var5, canvas);
                                                v(pathG, eo3Var4, canvas);
                                            }
                                            i22 = i25 + 1;
                                            eo3Var9 = eo3Var5;
                                            eo3Var7 = eo3Var4;
                                            list = list3;
                                            i23 = 0;
                                        }
                                        eo3Var2 = eo3Var7;
                                        eo3Var3 = eo3Var9;
                                        canvas.translate((cr7.c() * ((float) oc2Var.c) * f4) + f2, 0.0f);
                                    }
                                    i20++;
                                    eo3Var9 = eo3Var3;
                                    eo3Var7 = eo3Var2;
                                    oz3Var2 = oz3Var2;
                                    str4 = str11;
                                    f2 = f2;
                                    listAsList2 = listAsList2;
                                    size3 = size3;
                                    i23 = 0;
                                }
                            }
                            float f8 = f2;
                            List list4 = listAsList2;
                            int i26 = size3;
                            eo3 eo3Var10 = eo3Var7;
                            eo3 eo3Var11 = eo3Var9;
                            oz3 oz3Var3 = oz3Var2;
                            canvas.restore();
                            eo3Var9 = eo3Var11;
                            eo3Var7 = eo3Var10;
                            oz3Var2 = oz3Var3;
                            i17 = i19;
                            f2 = f8;
                            listAsList2 = list4;
                            size3 = i26;
                            i23 = 0;
                            i18 = i24 + 1;
                            listZ2 = list2;
                        }
                        i16++;
                        f6 = f4;
                        listAsList2 = listAsList2;
                        size3 = size3;
                        i23 = 0;
                    }
                }
                f7 += fFloatValue2;
                f2 = f7;
                i16 = 0;
                i17 = -1;
                while (i16 < size3) {
                    String str12 = (String) listAsList2.get(i16);
                    pointF2 = mk1Var.m;
                    if (pointF2 == null) {
                        f3 = 0.0f;
                    } else {
                        f3 = pointF2.x;
                    }
                    f4 = f6;
                    listZ2 = z(str12, f3, mc2Var, f4, f2, true);
                    i18 = i23;
                    while (i18 < listZ2.size()) {
                        i97Var2 = (i97) listZ2.get(i18);
                        List list5 = listZ2;
                        i19 = i17 + 1;
                        canvas.save();
                        int i27 = i18;
                        if (y(canvas, mk1Var, i19, i97Var2.b)) {
                            str4 = i97Var2.a;
                            i20 = i23;
                            while (i20 < str4.length()) {
                                String str13 = str4;
                                oc2Var = (oc2) zy3Var.h.b(oc2.a(str4.charAt(i20), str7, str6));
                                if (oc2Var == null) {
                                    f2 = f2;
                                    i20 = i20;
                                    listAsList2 = listAsList2;
                                    size3 = size3;
                                    eo3Var2 = eo3Var7;
                                    eo3Var3 = eo3Var9;
                                    oz3Var2 = oz3Var2;
                                } else {
                                    t(mk1Var, i, i20);
                                    map3 = this.L;
                                    if (map3.containsKey(oc2Var)) {
                                        list = (List) map3.get(oc2Var);
                                    } else {
                                        arrayList3 = oc2Var.a;
                                        size2 = arrayList3.size();
                                        arrayList4 = new ArrayList(size2);
                                        i21 = i23;
                                        while (i21 < size2) {
                                            arrayList4.add(new ps0(oz3Var2, this, (hm6) arrayList3.get(i21), zy3Var));
                                            size2 = size2;
                                            i21++;
                                            arrayList3 = arrayList3;
                                        }
                                        map3.put(oc2Var, arrayList4);
                                        list = arrayList4;
                                    }
                                    i22 = i23;
                                    while (i22 < list.size()) {
                                        pathG = ((ps0) list.get(i22)).g();
                                        List list6 = list;
                                        pathG.computeBounds(this.H, i23);
                                        Matrix matrix3 = this.I;
                                        matrix3.reset();
                                        int i28 = i22;
                                        matrix3.preTranslate(0.0f, (-mk1Var.g) * cr7.c());
                                        matrix3.preScale(f4, f4);
                                        pathG.transform(matrix3);
                                        if (mk1Var.k) {
                                            eo3Var4 = eo3Var7;
                                            v(pathG, eo3Var4, canvas);
                                            eo3Var5 = eo3Var9;
                                            v(pathG, eo3Var5, canvas);
                                        } else {
                                            eo3Var4 = eo3Var7;
                                            eo3Var5 = eo3Var9;
                                            v(pathG, eo3Var5, canvas);
                                            v(pathG, eo3Var4, canvas);
                                        }
                                        i22 = i28 + 1;
                                        eo3Var9 = eo3Var5;
                                        eo3Var7 = eo3Var4;
                                        list = list6;
                                        i23 = 0;
                                    }
                                    eo3Var2 = eo3Var7;
                                    eo3Var3 = eo3Var9;
                                    canvas.translate((cr7.c() * ((float) oc2Var.c) * f4) + f2, 0.0f);
                                }
                                i20++;
                                eo3Var9 = eo3Var3;
                                eo3Var7 = eo3Var2;
                                oz3Var2 = oz3Var2;
                                str4 = str13;
                                f2 = f2;
                                listAsList2 = listAsList2;
                                size3 = size3;
                                i23 = 0;
                            }
                        }
                        float f9 = f2;
                        List list7 = listAsList2;
                        int i29 = size3;
                        eo3 eo3Var12 = eo3Var7;
                        eo3 eo3Var13 = eo3Var9;
                        oz3 oz3Var4 = oz3Var2;
                        canvas.restore();
                        eo3Var9 = eo3Var13;
                        eo3Var7 = eo3Var12;
                        oz3Var2 = oz3Var4;
                        i17 = i19;
                        f2 = f9;
                        listAsList2 = list7;
                        size3 = i29;
                        i23 = 0;
                        i18 = i27 + 1;
                        listZ2 = list5;
                    }
                    i16++;
                    f6 = f4;
                    listAsList2 = listAsList2;
                    size3 = size3;
                    i23 = 0;
                }
            }
            canvas.restore();
        }
        i2 = 2;
        nr7 nr7Var3 = this.d0;
        if (nr7Var3 == null || (typeface = (Typeface) nr7Var3.e()) == null) {
            Map map5 = oz3Var.G;
            if (map5 == null) {
                sa6VarI = oz3Var.i();
                if (sa6VarI != null) {
                    hi4Var = (hi4) sa6VarI.y;
                    hi4Var.b = str7;
                    hi4Var.c = str6;
                    map = (HashMap) sa6VarI.z;
                    typeface2 = (Typeface) map.get(hi4Var);
                    if (typeface2 != null) {
                        eo3Var8 = eo3Var8;
                        str = "\r";
                        eo3Var6 = eo3Var6;
                        str2 = "\r\n";
                        typeface = typeface2;
                        i3 = -1;
                    } else {
                        map2 = (HashMap) sa6VarI.A;
                        typeface3 = (Typeface) map2.get(str7);
                        if (typeface3 != null) {
                            eo3Var8 = eo3Var8;
                            eo3Var6 = eo3Var6;
                            str2 = "\r\n";
                            typefaceCreateFromAsset = typeface3;
                            i3 = -1;
                            str = "\r";
                        } else {
                            str = "\r";
                            nc2Var = (nc2) sa6VarI.C;
                            if (nc2Var != null) {
                                xy3 xy3Var = (xy3) nc2Var;
                                str7.getClass();
                                str6.getClass();
                                str5.getClass();
                                switch (str6.hashCode()) {
                                    case -1994163307:
                                        str2 = "\r\n";
                                        if (str6.equals("Medium")) {
                                            i4 = 500;
                                        } else {
                                            i4 = -1;
                                        }
                                        break;
                                    case -1955878649:
                                        str2 = "\r\n";
                                        if (str6.equals("Normal")) {
                                            i4 = 400;
                                        } else {
                                            i4 = -1;
                                        }
                                        break;
                                    case -1543850116:
                                        str2 = "\r\n";
                                        if (str6.equals("Regular")) {
                                            i4 = 400;
                                        } else {
                                            i4 = -1;
                                        }
                                        break;
                                    case 2076325:
                                        str2 = "\r\n";
                                        if (str6.equals("Bold")) {
                                            i4 = 700;
                                        } else {
                                            i4 = -1;
                                        }
                                        break;
                                    case 2605753:
                                        str2 = "\r\n";
                                        if (str6.equals("Thin")) {
                                            i4 = 100;
                                        } else {
                                            i4 = -1;
                                        }
                                        break;
                                    case 64266207:
                                        str2 = "\r\n";
                                        if (str6.equals("Black")) {
                                            i4 = 900;
                                        } else {
                                            i4 = -1;
                                        }
                                        break;
                                    case 73417974:
                                        str2 = "\r\n";
                                        if (str6.equals("Light")) {
                                            i4 = 200;
                                        } else {
                                            i4 = -1;
                                        }
                                        break;
                                    default:
                                        str2 = "\r\n";
                                        i4 = -1;
                                        break;
                                }
                                r21Var = r21.A;
                                if (r21Var == null) {
                                    r21Var2 = new r21(ko5.e);
                                    r21.A = r21Var2;
                                } else {
                                    r21Var2 = r21Var;
                                }
                                AssetManager assets = xy3Var.a.getContext().getAssets();
                                assets.getClass();
                                ko5 ko5Var = (ko5) r21Var2.x;
                                ko5Var.getClass();
                                i3 = -1;
                                typefaceCreateFromAsset = ko5Var.b(str5, new jo5(-1, i4), assets);
                            } else {
                                eo3Var6 = eo3Var6;
                                str2 = "\r\n";
                                i3 = -1;
                                typefaceCreateFromAsset = null;
                            }
                            typeface4 = mc2Var.d;
                            if (typeface4 != null) {
                                typefaceCreateFromAsset = typeface4;
                            } else {
                                if (typefaceCreateFromAsset == null) {
                                    typefaceCreateFromAsset = Typeface.createFromAsset((AssetManager) sa6VarI.B, "fonts/" + str7 + ((String) sa6VarI.D));
                                }
                                map2.put(str7, typefaceCreateFromAsset);
                            }
                        }
                        zContains = str6.contains("Italic");
                        zContains2 = str6.contains("Bold");
                        if (!zContains && zContains2) {
                            i5 = 3;
                        } else if (zContains) {
                            i5 = i2;
                        } else if (zContains2) {
                            i5 = 1;
                        } else {
                            i5 = 0;
                        }
                        if (typefaceCreateFromAsset.getStyle() != i5) {
                            typefaceCreateFromAsset = Typeface.create(typefaceCreateFromAsset, i5);
                        }
                        map.put(hi4Var, typefaceCreateFromAsset);
                        typeface = typefaceCreateFromAsset;
                    }
                } else {
                    eo3Var8 = eo3Var8;
                    str = "\r";
                    eo3Var6 = eo3Var6;
                    str2 = "\r\n";
                    i3 = -1;
                    typeface = null;
                }
            } else {
                if (map5.containsKey(str7)) {
                    typeface5 = (Typeface) map5.get(str7);
                } else if (map5.containsKey(str5)) {
                    typeface5 = (Typeface) map5.get(str5);
                } else {
                    String strI = bv0.i(str7, "-", str6);
                    if (map5.containsKey(strI)) {
                        typeface5 = (Typeface) map5.get(strI);
                    } else {
                        sa6VarI = oz3Var.i();
                        if (sa6VarI != null) {
                            hi4Var = (hi4) sa6VarI.y;
                            hi4Var.b = str7;
                            hi4Var.c = str6;
                            map = (HashMap) sa6VarI.z;
                            typeface2 = (Typeface) map.get(hi4Var);
                            if (typeface2 != null) {
                                eo3Var8 = eo3Var8;
                                str = "\r";
                                eo3Var6 = eo3Var6;
                                str2 = "\r\n";
                                typeface = typeface2;
                                i3 = -1;
                            } else {
                                map2 = (HashMap) sa6VarI.A;
                                typeface3 = (Typeface) map2.get(str7);
                                if (typeface3 != null) {
                                    eo3Var8 = eo3Var8;
                                    eo3Var6 = eo3Var6;
                                    str2 = "\r\n";
                                    typefaceCreateFromAsset = typeface3;
                                    i3 = -1;
                                    str = "\r";
                                } else {
                                    str = "\r";
                                    nc2Var = (nc2) sa6VarI.C;
                                    if (nc2Var != null) {
                                        xy3 xy3Var2 = (xy3) nc2Var;
                                        str7.getClass();
                                        str6.getClass();
                                        str5.getClass();
                                        switch (str6.hashCode()) {
                                            case -1994163307:
                                                str2 = "\r\n";
                                                if (str6.equals("Medium")) {
                                                    i4 = -1;
                                                } else {
                                                    i4 = 500;
                                                }
                                                break;
                                            case -1955878649:
                                                str2 = "\r\n";
                                                if (str6.equals("Normal")) {
                                                    i4 = -1;
                                                } else {
                                                    i4 = 400;
                                                }
                                                break;
                                            case -1543850116:
                                                str2 = "\r\n";
                                                if (str6.equals("Regular")) {
                                                    i4 = -1;
                                                } else {
                                                    i4 = 400;
                                                }
                                                break;
                                            case 2076325:
                                                str2 = "\r\n";
                                                if (str6.equals("Bold")) {
                                                    i4 = -1;
                                                } else {
                                                    i4 = 700;
                                                }
                                                break;
                                            case 2605753:
                                                str2 = "\r\n";
                                                if (str6.equals("Thin")) {
                                                    i4 = 100;
                                                } else {
                                                    i4 = -1;
                                                }
                                                break;
                                            case 64266207:
                                                str2 = "\r\n";
                                                if (str6.equals("Black")) {
                                                    i4 = -1;
                                                } else {
                                                    i4 = 900;
                                                }
                                                break;
                                            case 73417974:
                                                str2 = "\r\n";
                                                if (str6.equals("Light")) {
                                                    i4 = -1;
                                                } else {
                                                    i4 = 200;
                                                }
                                                break;
                                            default:
                                                str2 = "\r\n";
                                                i4 = -1;
                                                break;
                                        }
                                        r21Var = r21.A;
                                        if (r21Var == null) {
                                            r21Var2 = new r21(ko5.e);
                                            r21.A = r21Var2;
                                        } else {
                                            r21Var2 = r21Var;
                                        }
                                        AssetManager assets2 = xy3Var2.a.getContext().getAssets();
                                        assets2.getClass();
                                        ko5 ko5Var2 = (ko5) r21Var2.x;
                                        ko5Var2.getClass();
                                        i3 = -1;
                                        typefaceCreateFromAsset = ko5Var2.b(str5, new jo5(-1, i4), assets2);
                                    } else {
                                        eo3Var6 = eo3Var6;
                                        str2 = "\r\n";
                                        i3 = -1;
                                        typefaceCreateFromAsset = null;
                                    }
                                    typeface4 = mc2Var.d;
                                    if (typeface4 != null) {
                                        typefaceCreateFromAsset = typeface4;
                                    } else {
                                        if (typefaceCreateFromAsset == null) {
                                            typefaceCreateFromAsset = Typeface.createFromAsset((AssetManager) sa6VarI.B, "fonts/" + str7 + ((String) sa6VarI.D));
                                        }
                                        map2.put(str7, typefaceCreateFromAsset);
                                    }
                                }
                                zContains = str6.contains("Italic");
                                zContains2 = str6.contains("Bold");
                                if (!zContains) {
                                    if (zContains) {
                                        i5 = i2;
                                    } else if (zContains2) {
                                        i5 = 1;
                                    } else {
                                        i5 = 0;
                                    }
                                } else if (zContains) {
                                    i5 = i2;
                                } else if (zContains2) {
                                    i5 = 1;
                                } else {
                                    i5 = 0;
                                }
                                if (typefaceCreateFromAsset.getStyle() != i5) {
                                    typefaceCreateFromAsset = Typeface.create(typefaceCreateFromAsset, i5);
                                }
                                map.put(hi4Var, typefaceCreateFromAsset);
                                typeface = typefaceCreateFromAsset;
                            }
                        } else {
                            eo3Var8 = eo3Var8;
                            str = "\r";
                            eo3Var6 = eo3Var6;
                            str2 = "\r\n";
                            i3 = -1;
                            typeface = null;
                        }
                    }
                }
                typeface = typeface5;
                eo3Var8 = eo3Var8;
                str = "\r";
                eo3Var6 = eo3Var6;
                str2 = "\r\n";
                i3 = -1;
            }
            if (typeface == null) {
                typeface = mc2Var.d;
            }
        } else {
            eo3Var8 = eo3Var8;
            str8 = "\n";
            str9 = "\u0003";
            str = "\r";
            eo3Var6 = eo3Var6;
            str2 = "\r\n";
            i3 = -1;
        }
        if (typeface != null) {
            String str14 = mk1Var.a;
            t87 t87Var = oz3Var.J;
            if (t87Var != null) {
                String str15 = this.p.c;
                HashMap map6 = t87Var.a;
                boolean z = t87Var.c;
                if (z && map6.containsKey(str14)) {
                    str14 = (String) map6.get(str14);
                } else if (z) {
                    map6.put(str14, str14);
                }
            }
            eo3 eo3Var14 = eo3Var6;
            eo3Var14.setTypeface(typeface);
            nr7 nr7Var4 = this.c0;
            float fFloatValue4 = nr7Var4 != null ? ((Float) nr7Var4.e()).floatValue() : mk1Var.c;
            eo3Var14.setTextSize(cr7.c() * fFloatValue4);
            eo3 eo3Var15 = eo3Var8;
            eo3Var15.setTypeface(eo3Var14.getTypeface());
            eo3Var15.setTextSize(eo3Var14.getTextSize());
            float f10 = mk1Var.e / 10.0f;
            nr7 nr7Var5 = this.a0;
            if (nr7Var5 != null) {
                fFloatValue = ((Float) nr7Var5.e()).floatValue();
            } else {
                if (ob2Var != null) {
                    fFloatValue = ((Float) ob2Var.e()).floatValue();
                }
                fC = ((cr7.c() * f10) * fFloatValue4) / 100.0f;
                String str16 = str;
                listAsList = Arrays.asList(str14.replaceAll(str2, str16).replaceAll(str9, str16).replaceAll(str8, str16).split(str16));
                size = listAsList.size();
                i6 = i3;
                length = 0;
                i7 = 0;
                while (i7 < size) {
                    String str17 = (String) listAsList.get(i7);
                    pointF = mk1Var.m;
                    if (pointF == null) {
                        f = 0.0f;
                    } else {
                        f = pointF.x;
                    }
                    eo3Var = eo3Var15;
                    i8 = i2;
                    i9 = 0;
                    for (listZ = z(str17, f, mc2Var, 0.0f, fC, false); i9 < listZ.size(); listZ = listZ) {
                        i97Var = (i97) listZ.get(i9);
                        i6++;
                        canvas.save();
                        if (y(canvas, mk1Var, i6, eo3Var14.measureText(i97Var.a))) {
                            string = i97Var.a;
                            if (Bidi.requiresBidi(string.toCharArray(), 0, string.length())) {
                                bidi = new Bidi(string, -2);
                                runCount = bidi.getRunCount();
                                bArr = new byte[runCount];
                                numArr = new Integer[runCount];
                                i14 = 0;
                                while (i14 < runCount) {
                                    bArr[i14] = (byte) bidi.getRunLevel(i14);
                                    numArr[i14] = Integer.valueOf(i14);
                                    i14++;
                                    size = size;
                                }
                                i10 = size;
                                Bidi.reorderVisually(bArr, 0, numArr, 0, runCount);
                                sb2 = this.F;
                                sb2.setLength(0);
                                i15 = 0;
                                while (i15 < runCount) {
                                    int iIntValue = numArr[i15].intValue();
                                    int i30 = runCount;
                                    int runStart = bidi.getRunStart(iIntValue);
                                    Integer[] numArr2 = numArr;
                                    int runLimit = bidi.getRunLimit(iIntValue);
                                    runLevel = bidi.getRunLevel(iIntValue);
                                    strSubstring = string.substring(runStart, runLimit);
                                    if ((runLevel & 1) == 0) {
                                        sb2.append(strSubstring);
                                    } else {
                                        sb3 = this.G;
                                        length3 = 0;
                                        sb3.setLength(0);
                                        while (length3 < strSubstring.length()) {
                                            String strS = s(length3, strSubstring);
                                            sb3.insert(0, strS);
                                            length3 += strS.length();
                                            strSubstring = strSubstring;
                                        }
                                        sb2.append((CharSequence) sb3);
                                    }
                                    i15++;
                                    runCount = i30;
                                    numArr = numArr2;
                                    bidi = bidi;
                                }
                                string = sb2.toString();
                            } else {
                                i10 = size;
                            }
                            arrayList = this.N;
                            arrayList.clear();
                            length2 = 0;
                            while (length2 < string.length()) {
                                String strS2 = s(length2, string);
                                arrayList.add(strS2);
                                length2 += strS2.length();
                            }
                            i11 = 0;
                            while (i11 < arrayList.size()) {
                                sb = this.E;
                                sb.setLength(0);
                                sb.append((String) arrayList.get(i11));
                                i12 = i11 + 1;
                                while (i12 < arrayList.size()) {
                                    str3 = (String) arrayList.get(i12);
                                    i13 = 0;
                                    while (true) {
                                        if (i13 < str3.length()) {
                                            arrayList2 = arrayList;
                                            if (Character.getDirectionality(str3.codePointAt(i13)) == 2) {
                                                sb.insert(0, str3);
                                                i12++;
                                                arrayList = arrayList2;
                                            } else {
                                                i13++;
                                                arrayList = arrayList2;
                                            }
                                        } else {
                                            ArrayList arrayList5 = arrayList;
                                            string2 = sb.toString();
                                            t(mk1Var, i, i11 + length);
                                            if (mk1Var.k) {
                                                u(string2, eo3Var14, canvas);
                                                u(string2, eo3Var, canvas);
                                            } else {
                                                u(string2, eo3Var, canvas);
                                                u(string2, eo3Var14, canvas);
                                            }
                                            canvas.translate(eo3Var14.measureText(string2) + fC, 0.0f);
                                            i11 = i12;
                                            arrayList = arrayList5;
                                        }
                                    }
                                }
                                ArrayList arrayList6 = arrayList;
                                string2 = sb.toString();
                                t(mk1Var, i, i11 + length);
                                if (mk1Var.k) {
                                    u(string2, eo3Var14, canvas);
                                    u(string2, eo3Var, canvas);
                                } else {
                                    u(string2, eo3Var, canvas);
                                    u(string2, eo3Var14, canvas);
                                }
                                canvas.translate(eo3Var14.measureText(string2) + fC, 0.0f);
                                i11 = i12;
                                arrayList = arrayList6;
                            }
                        } else {
                            fC = fC;
                            listAsList = listAsList;
                            i10 = size;
                        }
                        length += i97Var.a.length();
                        canvas.restore();
                        i9++;
                        i8 = 2;
                        mc2Var = mc2Var;
                        fC = fC;
                        listAsList = listAsList;
                        size = i10;
                    }
                    i7++;
                    i2 = i8;
                    eo3Var15 = eo3Var;
                    mc2Var = mc2Var;
                    size = size;
                }
            }
            f10 += fFloatValue;
            fC = ((cr7.c() * f10) * fFloatValue4) / 100.0f;
            String str18 = str;
            listAsList = Arrays.asList(str14.replaceAll(str2, str18).replaceAll(str9, str18).replaceAll(str8, str18).split(str18));
            size = listAsList.size();
            i6 = i3;
            length = 0;
            i7 = 0;
            while (i7 < size) {
                String str19 = (String) listAsList.get(i7);
                pointF = mk1Var.m;
                if (pointF == null) {
                    f = 0.0f;
                } else {
                    f = pointF.x;
                }
                eo3Var = eo3Var15;
                i8 = i2;
                i9 = 0;
                while (i9 < listZ.size()) {
                    i97Var = (i97) listZ.get(i9);
                    i6++;
                    canvas.save();
                    if (y(canvas, mk1Var, i6, eo3Var14.measureText(i97Var.a))) {
                        string = i97Var.a;
                        if (Bidi.requiresBidi(string.toCharArray(), 0, string.length())) {
                            bidi = new Bidi(string, -2);
                            runCount = bidi.getRunCount();
                            bArr = new byte[runCount];
                            numArr = new Integer[runCount];
                            i14 = 0;
                            while (i14 < runCount) {
                                bArr[i14] = (byte) bidi.getRunLevel(i14);
                                numArr[i14] = Integer.valueOf(i14);
                                i14++;
                                size = size;
                            }
                            i10 = size;
                            Bidi.reorderVisually(bArr, 0, numArr, 0, runCount);
                            sb2 = this.F;
                            sb2.setLength(0);
                            i15 = 0;
                            while (i15 < runCount) {
                                int iIntValue2 = numArr[i15].intValue();
                                int i31 = runCount;
                                int runStart2 = bidi.getRunStart(iIntValue2);
                                Integer[] numArr3 = numArr;
                                int runLimit2 = bidi.getRunLimit(iIntValue2);
                                runLevel = bidi.getRunLevel(iIntValue2);
                                strSubstring = string.substring(runStart2, runLimit2);
                                if ((runLevel & 1) == 0) {
                                    sb2.append(strSubstring);
                                } else {
                                    sb3 = this.G;
                                    length3 = 0;
                                    sb3.setLength(0);
                                    while (length3 < strSubstring.length()) {
                                        String strS3 = s(length3, strSubstring);
                                        sb3.insert(0, strS3);
                                        length3 += strS3.length();
                                        strSubstring = strSubstring;
                                    }
                                    sb2.append((CharSequence) sb3);
                                }
                                i15++;
                                runCount = i31;
                                numArr = numArr3;
                                bidi = bidi;
                            }
                            string = sb2.toString();
                        } else {
                            i10 = size;
                        }
                        arrayList = this.N;
                        arrayList.clear();
                        length2 = 0;
                        while (length2 < string.length()) {
                            String strS4 = s(length2, string);
                            arrayList.add(strS4);
                            length2 += strS4.length();
                        }
                        i11 = 0;
                        while (i11 < arrayList.size()) {
                            sb = this.E;
                            sb.setLength(0);
                            sb.append((String) arrayList.get(i11));
                            i12 = i11 + 1;
                            while (i12 < arrayList.size()) {
                                str3 = (String) arrayList.get(i12);
                                i13 = 0;
                                while (true) {
                                    if (i13 < str3.length()) {
                                        arrayList2 = arrayList;
                                        if (Character.getDirectionality(str3.codePointAt(i13)) == 2) {
                                            sb.insert(0, str3);
                                            i12++;
                                            arrayList = arrayList2;
                                        } else {
                                            i13++;
                                            arrayList = arrayList2;
                                        }
                                    } else {
                                        ArrayList arrayList7 = arrayList;
                                        string2 = sb.toString();
                                        t(mk1Var, i, i11 + length);
                                        if (mk1Var.k) {
                                            u(string2, eo3Var14, canvas);
                                            u(string2, eo3Var, canvas);
                                        } else {
                                            u(string2, eo3Var, canvas);
                                            u(string2, eo3Var14, canvas);
                                        }
                                        canvas.translate(eo3Var14.measureText(string2) + fC, 0.0f);
                                        i11 = i12;
                                        arrayList = arrayList7;
                                    }
                                }
                            }
                            ArrayList arrayList8 = arrayList;
                            string2 = sb.toString();
                            t(mk1Var, i, i11 + length);
                            if (mk1Var.k) {
                                u(string2, eo3Var14, canvas);
                                u(string2, eo3Var, canvas);
                            } else {
                                u(string2, eo3Var, canvas);
                                u(string2, eo3Var14, canvas);
                            }
                            canvas.translate(eo3Var14.measureText(string2) + fC, 0.0f);
                            i11 = i12;
                            arrayList = arrayList8;
                        }
                    } else {
                        fC = fC;
                        listAsList = listAsList;
                        i10 = size;
                    }
                    length += i97Var.a.length();
                    canvas.restore();
                    i9++;
                    i8 = 2;
                    mc2Var = mc2Var;
                    fC = fC;
                    listAsList = listAsList;
                    size = i10;
                }
                i7++;
                i2 = i8;
                eo3Var15 = eo3Var;
                mc2Var = mc2Var;
                size = size;
            }
        }
        canvas.restore();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class oO00o0oOoo0.OOoOo000o000o$o00OO0OoO0O00o
    	at oO00o0oOoo0.OOoOo000o000o.OOO0OooOo0O000(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:17)
    	at ooO0OOo0oo00Oo0.O0OO00O0oooo0o.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:3)
    	at OoOOoOO00O0.o00O0Oo0o0O.o00oo0o0o000oOo(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:14)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.OOOO00oOO0O0o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:102)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.ooO0Oo0O0OOo0(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:74)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.OOoo0o0ooo0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:21)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.OOoooOoOo0OO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:1)
    	at oOoOOOOO000O.O0ooOOOO00OOOOO.apply(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:44)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.O0ooOOOO00OOOOO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:32)
     */
    public final String s(int i, String str) {
        int iCodePointAt = str.codePointAt(i);
        int iCharCount = Character.charCount(iCodePointAt) + i;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (Character.getType(iCodePointAt2) != 16 && Character.getType(iCodePointAt2) != 27 && Character.getType(iCodePointAt2) != 6 && Character.getType(iCodePointAt2) != 28 && Character.getType(iCodePointAt2) != 8 && Character.getType(iCodePointAt2) != 19) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j = iCodePointAt;
        ky3 ky3Var = this.M;
        if (ky3Var.c(j) >= 0) {
            return (String) ky3Var.b(j);
        }
        StringBuilder sb = this.D;
        sb.setLength(0);
        while (i < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i);
            sb.appendCodePoint(iCodePointAt3);
            i += Character.charCount(iCodePointAt3);
        }
        String string = sb.toString();
        ky3Var.e(j, string);
        return string;
    }

    public final void t(mk1 mk1Var, int i, int i2) {
        nr7 nr7Var = this.U;
        eo3 eo3Var = this.J;
        if (nr7Var != null) {
            eo3Var.setColor(((Integer) nr7Var.e()).intValue());
        } else {
            tl0 tl0Var = this.T;
            if (tl0Var == null || !x(i2)) {
                eo3Var.setColor(mk1Var.h);
            } else {
                eo3Var.setColor(((Integer) tl0Var.e()).intValue());
            }
        }
        nr7 nr7Var2 = this.W;
        eo3 eo3Var2 = this.K;
        if (nr7Var2 != null) {
            eo3Var2.setColor(((Integer) nr7Var2.e()).intValue());
        } else {
            tl0 tl0Var2 = this.V;
            if (tl0Var2 == null || !x(i2)) {
                eo3Var2.setColor(mk1Var.i);
            } else {
                eo3Var2.setColor(((Integer) tl0Var2.e()).intValue());
            }
        }
        tx txVar = this.w.p;
        int iIntValue = 100;
        int iIntValue2 = txVar == null ? 100 : ((Integer) txVar.e()).intValue();
        tl0 tl0Var3 = this.b0;
        if (tl0Var3 != null && x(i2)) {
            iIntValue = ((Integer) tl0Var3.e()).intValue();
        }
        int iRound = Math.round((((iIntValue / 100.0f) * ((iIntValue2 * 255.0f) / 100.0f)) * i) / 255.0f);
        eo3Var.setAlpha(iRound);
        eo3Var2.setAlpha(iRound);
        nr7 nr7Var3 = this.Y;
        if (nr7Var3 != null) {
            eo3Var2.setStrokeWidth(((Float) nr7Var3.e()).floatValue());
            return;
        }
        ob2 ob2Var = this.X;
        if (ob2Var == null || !x(i2)) {
            eo3Var2.setStrokeWidth(cr7.c() * mk1Var.j);
        } else {
            eo3Var2.setStrokeWidth(((Float) ob2Var.e()).floatValue());
        }
    }

    public final i97 w(int i) {
        ArrayList arrayList = this.O;
        for (int size = arrayList.size(); size < i; size++) {
            i97 i97Var = new i97();
            i97Var.a = "";
            i97Var.b = 0.0f;
            arrayList.add(i97Var);
        }
        return (i97) arrayList.get(i - 1);
    }

    public final boolean x(int i) {
        tl0 tl0Var;
        int length = ((mk1) this.P.e()).a.length();
        tl0 tl0Var2 = this.e0;
        if (tl0Var2 == null || (tl0Var = this.f0) == null) {
            return true;
        }
        int iMin = Math.min(((Integer) tl0Var2.e()).intValue(), ((Integer) tl0Var.e()).intValue());
        int iMax = Math.max(((Integer) tl0Var2.e()).intValue(), ((Integer) tl0Var.e()).intValue());
        tl0 tl0Var3 = this.g0;
        if (tl0Var3 != null) {
            int iIntValue = ((Integer) tl0Var3.e()).intValue();
            iMin += iIntValue;
            iMax += iIntValue;
        }
        if (this.S == 2) {
            return i >= iMin && i < iMax;
        }
        float f = (i / length) * 100.0f;
        return f >= ((float) iMin) && f < ((float) iMax);
    }

    public final boolean y(Canvas canvas, mk1 mk1Var, int i, float f) {
        PointF pointF = mk1Var.l;
        PointF pointF2 = mk1Var.m;
        float fC = cr7.c();
        float f2 = (i * mk1Var.f * fC) + (pointF == null ? 0.0f : (mk1Var.f * fC) + pointF.y);
        if (this.Q.T && pointF2 != null && pointF != null && f2 >= pointF.y + pointF2.y + mk1Var.c) {
            return false;
        }
        float f3 = pointF == null ? 0.0f : pointF.x;
        float f4 = pointF2 != null ? pointF2.x : 0.0f;
        int iY = bv0.y(mk1Var.d);
        if (iY == 0) {
            canvas.translate(f3, f2);
            return true;
        }
        if (iY == 1) {
            canvas.translate((f3 + f4) - f, f2);
            return true;
        }
        if (iY != 2) {
            return true;
        }
        canvas.translate(((f4 / 2.0f) + f3) - (f / 2.0f), f2);
        return true;
    }

    public final List z(String str, float f, mc2 mc2Var, float f2, float f3, boolean z) {
        float fMeasureText;
        int i = 0;
        int i2 = 0;
        boolean z2 = false;
        int i3 = 0;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        for (int i4 = 0; i4 < str.length(); i4++) {
            char cCharAt = str.charAt(i4);
            if (z) {
                oc2 oc2Var = (oc2) this.R.h.b(oc2.a(cCharAt, mc2Var.a, mc2Var.c));
                if (oc2Var != null) {
                    fMeasureText = (cr7.c() * ((float) oc2Var.c) * f2) + f3;
                }
            } else {
                fMeasureText = this.J.measureText(str.substring(i4, i4 + 1)) + f3;
            }
            if (cCharAt == ' ') {
                z2 = true;
                f6 = fMeasureText;
            } else if (z2) {
                z2 = false;
                i3 = i4;
                f5 = fMeasureText;
            } else {
                f5 += fMeasureText;
            }
            f4 += fMeasureText;
            if (f > 0.0f && f4 >= f && cCharAt != ' ') {
                i++;
                i97 i97VarW = w(i);
                if (i3 == i2) {
                    String strSubstring = str.substring(i2, i4);
                    String strTrim = strSubstring.trim();
                    float length = (f4 - fMeasureText) - ((strTrim.length() - strSubstring.length()) * f6);
                    i97VarW.a = strTrim;
                    i97VarW.b = length;
                    i2 = i4;
                    i3 = i2;
                    f4 = fMeasureText;
                    f5 = f4;
                } else {
                    String strSubstring2 = str.substring(i2, i3 - 1);
                    String strTrim2 = strSubstring2.trim();
                    float length2 = ((f4 - f5) - ((strSubstring2.length() - strTrim2.length()) * f6)) - f6;
                    i97VarW.a = strTrim2;
                    i97VarW.b = length2;
                    f4 = f5;
                    i2 = i3;
                }
            }
        }
        if (f4 > 0.0f) {
            i++;
            i97 i97VarW2 = w(i);
            i97VarW2.a = str.substring(i2);
            i97VarW2.b = f4;
        }
        return this.O.subList(0, i);
    }
}
