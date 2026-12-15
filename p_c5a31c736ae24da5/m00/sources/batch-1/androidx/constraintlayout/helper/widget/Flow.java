package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import defpackage.az7;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class Flow extends az7 {
    public tb2 G;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.x = new int[32];
        this.D = new HashMap();
        this.z = context;
        g(attributeSet);
    }

    @Override // defpackage.az7, defpackage.xq0
    public final void g(AttributeSet attributeSet) {
        super.g(attributeSet);
        tb2 tb2Var = new tb2();
        tb2Var.s0 = 0;
        tb2Var.t0 = 0;
        tb2Var.u0 = 0;
        tb2Var.v0 = 0;
        tb2Var.w0 = 0;
        tb2Var.x0 = 0;
        tb2Var.y0 = false;
        tb2Var.z0 = 0;
        tb2Var.A0 = 0;
        tb2Var.B0 = new gz();
        tb2Var.C0 = null;
        tb2Var.D0 = -1;
        tb2Var.E0 = -1;
        tb2Var.F0 = -1;
        tb2Var.G0 = -1;
        tb2Var.H0 = -1;
        tb2Var.I0 = -1;
        tb2Var.J0 = 0.5f;
        tb2Var.K0 = 0.5f;
        tb2Var.L0 = 0.5f;
        tb2Var.M0 = 0.5f;
        tb2Var.N0 = 0.5f;
        tb2Var.O0 = 0.5f;
        tb2Var.P0 = 0;
        tb2Var.Q0 = 0;
        tb2Var.R0 = 2;
        tb2Var.S0 = 2;
        tb2Var.T0 = 0;
        tb2Var.U0 = -1;
        tb2Var.V0 = 0;
        tb2Var.W0 = new ArrayList();
        tb2Var.X0 = null;
        tb2Var.Y0 = null;
        tb2Var.Z0 = null;
        tb2Var.b1 = 0;
        this.G = tb2Var;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, wh5.b);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == 0) {
                    this.G.V0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 1) {
                    tb2 tb2Var2 = this.G;
                    int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    tb2Var2.s0 = dimensionPixelSize;
                    tb2Var2.t0 = dimensionPixelSize;
                    tb2Var2.u0 = dimensionPixelSize;
                    tb2Var2.v0 = dimensionPixelSize;
                } else if (index == 18) {
                    tb2 tb2Var3 = this.G;
                    int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    tb2Var3.u0 = dimensionPixelSize2;
                    tb2Var3.w0 = dimensionPixelSize2;
                    tb2Var3.x0 = dimensionPixelSize2;
                } else if (index == 19) {
                    this.G.v0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 2) {
                    this.G.w0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 3) {
                    this.G.s0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 4) {
                    this.G.x0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 5) {
                    this.G.t0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 54) {
                    this.G.T0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 44) {
                    this.G.D0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 53) {
                    this.G.E0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 38) {
                    this.G.F0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 46) {
                    this.G.H0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 40) {
                    this.G.G0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 48) {
                    this.G.I0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 42) {
                    this.G.J0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 37) {
                    this.G.L0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 45) {
                    this.G.N0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 39) {
                    this.G.M0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 47) {
                    this.G.O0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 51) {
                    this.G.K0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 41) {
                    this.G.R0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == 50) {
                    this.G.S0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == 43) {
                    this.G.P0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 52) {
                    this.G.Q0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 49) {
                    this.G.U0 = typedArrayObtainStyledAttributes.getInt(index, -1);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.A = this.G;
        i();
    }

    @Override // defpackage.xq0
    public final void h(or0 or0Var, boolean z) {
        tb2 tb2Var = this.G;
        int i = tb2Var.u0;
        if (i > 0 || tb2Var.v0 > 0) {
            if (z) {
                tb2Var.w0 = tb2Var.v0;
                tb2Var.x0 = i;
            } else {
                tb2Var.w0 = i;
                tb2Var.x0 = tb2Var.v0;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01dd */
    /* JADX WARN: Code duplicated, block: B:109:0x01fa */
    /* JADX WARN: Code duplicated, block: B:111:0x0202 */
    /* JADX WARN: Code duplicated, block: B:114:0x0217 */
    /* JADX WARN: Code duplicated, block: B:116:0x021f */
    /* JADX WARN: Code duplicated, block: B:118:0x0230 */
    /* JADX WARN: Code duplicated, block: B:134:0x0253 */
    /* JADX WARN: Code duplicated, block: B:136:0x026c */
    /* JADX WARN: Code duplicated, block: B:138:0x0270 */
    /* JADX WARN: Code duplicated, block: B:147:0x0299 */
    /* JADX WARN: Code duplicated, block: B:152:0x02a2 */
    /* JADX WARN: Code duplicated, block: B:154:0x02aa */
    /* JADX WARN: Code duplicated, block: B:155:0x02b4 */
    /* JADX WARN: Code duplicated, block: B:159:0x02d5 */
    /* JADX WARN: Code duplicated, block: B:161:0x02dd */
    /* JADX WARN: Code duplicated, block: B:163:0x02e1 */
    /* JADX WARN: Code duplicated, block: B:164:0x02f2 */
    /* JADX WARN: Code duplicated, block: B:167:0x0314 */
    /* JADX WARN: Code duplicated, block: B:169:0x031d */
    /* JADX WARN: Code duplicated, block: B:171:0x0321 */
    /* JADX WARN: Code duplicated, block: B:172:0x0332 */
    /* JADX WARN: Code duplicated, block: B:175:0x0354 */
    /* JADX WARN: Code duplicated, block: B:180:0x036b */
    /* JADX WARN: Code duplicated, block: B:182:0x0381 */
    /* JADX WARN: Code duplicated, block: B:183:0x0383 */
    /* JADX WARN: Code duplicated, block: B:185:0x0388 */
    /* JADX WARN: Code duplicated, block: B:186:0x038a */
    /* JADX WARN: Code duplicated, block: B:190:0x0392 */
    /* JADX WARN: Code duplicated, block: B:193:0x039a */
    /* JADX WARN: Code duplicated, block: B:196:0x03a2 */
    /* JADX WARN: Code duplicated, block: B:197:0x03a4 */
    /* JADX WARN: Code duplicated, block: B:198:0x03a6 */
    /* JADX WARN: Code duplicated, block: B:200:0x03ab */
    /* JADX WARN: Code duplicated, block: B:201:0x03ad */
    /* JADX WARN: Code duplicated, block: B:205:0x03b5 */
    /* JADX WARN: Code duplicated, block: B:208:0x03bd */
    /* JADX WARN: Code duplicated, block: B:214:0x03c9 */
    /* JADX WARN: Code duplicated, block: B:223:0x03dd */
    /* JADX WARN: Code duplicated, block: B:224:0x03df */
    /* JADX WARN: Code duplicated, block: B:225:0x03e9 */
    /* JADX WARN: Code duplicated, block: B:230:0x03f9 */
    /* JADX WARN: Code duplicated, block: B:239:0x0410 */
    /* JADX WARN: Code duplicated, block: B:242:0x0417 */
    /* JADX WARN: Code duplicated, block: B:244:0x041a */
    /* JADX WARN: Code duplicated, block: B:246:0x0420 */
    /* JADX WARN: Code duplicated, block: B:257:0x043c */
    /* JADX WARN: Code duplicated, block: B:262:0x0450 */
    /* JADX WARN: Code duplicated, block: B:267:0x045e */
    /* JADX WARN: Code duplicated, block: B:269:0x0464 */
    /* JADX WARN: Code duplicated, block: B:270:0x0466 */
    /* JADX WARN: Code duplicated, block: B:275:0x0476 */
    /* JADX WARN: Code duplicated, block: B:277:0x047c */
    /* JADX WARN: Code duplicated, block: B:278:0x047e */
    /* JADX WARN: Code duplicated, block: B:291:0x04b1 */
    /* JADX WARN: Code duplicated, block: B:294:0x04cb */
    /* JADX WARN: Code duplicated, block: B:296:0x04e0 */
    /* JADX WARN: Code duplicated, block: B:298:0x04e5 */
    /* JADX WARN: Code duplicated, block: B:300:0x04f4 */
    /* JADX WARN: Code duplicated, block: B:317:0x0517 */
    /* JADX WARN: Code duplicated, block: B:319:0x052c */
    /* JADX WARN: Code duplicated, block: B:320:0x052e */
    /* JADX WARN: Code duplicated, block: B:322:0x053c */
    /* JADX WARN: Code duplicated, block: B:324:0x0541 */
    /* JADX WARN: Code duplicated, block: B:326:0x054f */
    /* JADX WARN: Code duplicated, block: B:343:0x0572 */
    /* JADX WARN: Code duplicated, block: B:345:0x0589 */
    /* JADX WARN: Code duplicated, block: B:347:0x058d */
    /* JADX WARN: Code duplicated, block: B:355:0x05b6 */
    /* JADX WARN: Code duplicated, block: B:360:0x05be */
    /* JADX WARN: Code duplicated, block: B:362:0x05c6 */
    /* JADX WARN: Code duplicated, block: B:363:0x05d0 */
    /* JADX WARN: Code duplicated, block: B:367:0x05f1 */
    /* JADX WARN: Code duplicated, block: B:369:0x05f9 */
    /* JADX WARN: Code duplicated, block: B:371:0x05fd */
    /* JADX WARN: Code duplicated, block: B:372:0x060e */
    /* JADX WARN: Code duplicated, block: B:375:0x0630 */
    /* JADX WARN: Code duplicated, block: B:377:0x0639 */
    /* JADX WARN: Code duplicated, block: B:379:0x063d */
    /* JADX WARN: Code duplicated, block: B:380:0x064e */
    /* JADX WARN: Code duplicated, block: B:383:0x0670 */
    /* JADX WARN: Code duplicated, block: B:387:0x0686 */
    /* JADX WARN: Code duplicated, block: B:390:0x069c */
    /* JADX WARN: Code duplicated, block: B:392:0x06a2 */
    /* JADX WARN: Code duplicated, block: B:393:0x06b3 */
    /* JADX WARN: Code duplicated, block: B:396:0x06f7 */
    /* JADX WARN: Code duplicated, block: B:39:0x00c9 */
    /* JADX WARN: Code duplicated, block: B:401:0x0721 */
    /* JADX WARN: Code duplicated, block: B:402:0x0723 */
    /* JADX WARN: Code duplicated, block: B:403:0x0728 */
    /* JADX WARN: Code duplicated, block: B:404:0x072a */
    /* JADX WARN: Code duplicated, block: B:405:0x072c */
    /* JADX WARN: Code duplicated, block: B:407:0x072f */
    /* JADX WARN: Code duplicated, block: B:408:0x0732 */
    /* JADX WARN: Code duplicated, block: B:409:0x0734 */
    /* JADX WARN: Code duplicated, block: B:410:0x073b */
    /* JADX WARN: Code duplicated, block: B:411:0x073d */
    /* JADX WARN: Code duplicated, block: B:412:0x073f */
    /* JADX WARN: Code duplicated, block: B:415:0x074e */
    /* JADX WARN: Code duplicated, block: B:416:0x0750 */
    /* JADX WARN: Code duplicated, block: B:426:0x0108 */
    /* JADX WARN: Code duplicated, block: B:428:0x0103 */
    /* JADX WARN: Code duplicated, block: B:42:0x00d4 */
    /* JADX WARN: Code duplicated, block: B:431:0x0125 */
    /* JADX WARN: Code duplicated, block: B:445:0x03a0 */
    /* JADX WARN: Code duplicated, block: B:447:0x039d */
    /* JADX WARN: Code duplicated, block: B:448:0x049e */
    /* JADX WARN: Code duplicated, block: B:44:0x00d7 */
    /* JADX WARN: Code duplicated, block: B:454:0x0493 */
    /* JADX WARN: Code duplicated, block: B:470:0x046f */
    /* JADX WARN: Code duplicated, block: B:473:0x0487 */
    /* JADX WARN: Code duplicated, block: B:475:0x03c3 */
    /* JADX WARN: Code duplicated, block: B:477:0x03c0 */
    /* JADX WARN: Code duplicated, block: B:47:0x00dd */
    /* JADX WARN: Code duplicated, block: B:48:0x00e0 */
    /* JADX WARN: Code duplicated, block: B:50:0x00e3 */
    /* JADX WARN: Code duplicated, block: B:53:0x00e9 */
    /* JADX WARN: Code duplicated, block: B:57:0x00f9 */
    /* JADX WARN: Code duplicated, block: B:59:0x0101 */
    /* JADX WARN: Code duplicated, block: B:62:0x010a */
    /* JADX WARN: Code duplicated, block: B:65:0x0113 */
    /* JADX WARN: Code duplicated, block: B:67:0x0121 */
    /* JADX WARN: Code duplicated, block: B:70:0x012e */
    /* JADX WARN: Code duplicated, block: B:73:0x0139 */
    /* JADX WARN: Code duplicated, block: B:75:0x013c */
    /* JADX WARN: Code duplicated, block: B:77:0x013f */
    /* JADX WARN: Code duplicated, block: B:79:0x0142 */
    /* JADX WARN: Code duplicated, block: B:82:0x0153 */
    /* JADX WARN: Code duplicated, block: B:84:0x0158 */
    /* JADX WARN: Code duplicated, block: B:85:0x0168 */
    /* JADX WARN: Code duplicated, block: B:87:0x019f */
    /* JADX WARN: Code duplicated, block: B:89:0x01a5 */
    /* JADX WARN: Code duplicated, block: B:91:0x01ba */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.az7
    public final void j(tb2 tb2Var, int i, int i2) {
        sq0 sq0Var;
        sq0 sq0Var2;
        sq0 sq0Var3;
        ArrayList arrayList;
        int i3;
        int i4;
        int i5;
        int i6;
        int[] iArr;
        int i7;
        int i8;
        int i9;
        int i10;
        or0[] or0VarArr;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        or0[] or0VarArr2;
        int i16;
        or0[] or0VarArr3;
        int i17;
        int[] iArr2;
        int i18;
        int i19;
        rb2 rb2Var;
        int i20;
        char c;
        char c2;
        int i21;
        int i22;
        int iMin;
        boolean z;
        int i23;
        or0[] or0VarArr4;
        int i24;
        rb2 rb2Var2;
        int i25;
        int i26;
        int i27;
        or0 or0Var;
        int iT;
        boolean z2;
        int i28;
        int size;
        boolean z3;
        int i29;
        int i30;
        int i31;
        int i32;
        sq0 sq0Var4;
        sq0 sq0Var5;
        sq0 sq0Var6;
        sq0 sq0Var7;
        int i33;
        int iMax;
        int i34;
        rb2 rb2Var3;
        int iD;
        int iC;
        int i35;
        rb2 rb2Var4;
        int i36;
        int i37;
        or0 or0Var2;
        int iU;
        boolean z4;
        int i38;
        or0[] or0VarArr5;
        int i39;
        int i40;
        int iCeil;
        int iCeil2;
        int i41;
        int i42;
        int i43;
        or0 or0Var3;
        int iT2;
        boolean z5;
        or0[] or0VarArr6;
        Object obj;
        or0[] or0VarArr7;
        int i44;
        int i45;
        int iU2;
        int i46;
        int iT3;
        or0 or0Var4;
        or0 or0Var5;
        int i47;
        int i48;
        or0 or0Var6;
        or0 or0Var7;
        or0 or0Var8;
        int i49;
        int i50;
        or0 or0Var9;
        int iU3;
        int i51;
        int i52;
        or0[] or0VarArr8;
        rb2 rb2Var5;
        char c3;
        int i53;
        int i54;
        int i55;
        int i56;
        int i57;
        or0 or0Var10;
        int iT4;
        int i58;
        boolean z6;
        int i59;
        int size2;
        boolean z7;
        int i60;
        int i61;
        int i62;
        int i63;
        sq0 sq0Var8;
        sq0 sq0Var9;
        sq0 sq0Var10;
        sq0 sq0Var11;
        int i64;
        int iMax2;
        int i65;
        rb2 rb2Var6;
        int iD2;
        int iC2;
        int i66;
        rb2 rb2Var7;
        int i67;
        int i68;
        int i69;
        or0 or0Var11;
        int iU4;
        int i70;
        int i71;
        boolean z8;
        int i72;
        int i73;
        int i74;
        int i75;
        int i76;
        or0 or0Var12;
        or0[] or0VarArr9;
        sq0 sq0Var12;
        sq0 sq0Var13;
        sq0 sq0Var14;
        ArrayList arrayList2;
        int i77;
        int mode = View.MeasureSpec.getMode(i);
        int size3 = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size4 = View.MeasureSpec.getSize(i2);
        if (tb2Var == null) {
            setMeasuredDimension(0, 0);
            return;
        }
        int[] iArr3 = ((or0) tb2Var).p0;
        sq0 sq0Var15 = ((or0) tb2Var).J;
        sq0 sq0Var16 = ((or0) tb2Var).I;
        sq0 sq0Var17 = ((or0) tb2Var).K;
        sq0 sq0Var18 = ((or0) tb2Var).L;
        ArrayList arrayList3 = tb2Var.W0;
        if (((zr2) tb2Var).r0 > 0) {
            gz gzVar = tb2Var.B0;
            or0 or0Var13 = ((or0) tb2Var).T;
            yc5 yc5Var = or0Var13 != null ? ((pr0) or0Var13).u0 : null;
            if (yc5Var == null) {
                tb2Var.z0 = 0;
                tb2Var.A0 = 0;
                tb2Var.y0 = false;
            } else {
                int i78 = 0;
                while (i78 < ((zr2) tb2Var).r0) {
                    or0 or0Var14 = ((zr2) tb2Var).q0[i78];
                    if (or0Var14 == null) {
                        sq0Var12 = sq0Var16;
                    } else {
                        sq0Var12 = sq0Var16;
                        if (!(or0Var14 instanceof zp2)) {
                            sq0Var13 = sq0Var17;
                            int iJ = or0Var14.j(0);
                            sq0Var14 = sq0Var18;
                            int iJ2 = or0Var14.j(1);
                            arrayList2 = arrayList3;
                            if (iJ == 3) {
                                i77 = i78;
                                if (or0Var14.r == 1 || iJ2 != 3 || or0Var14.s == 1) {
                                }
                            } else {
                                i77 = i78;
                            }
                            if (iJ == 3) {
                                iJ = 2;
                            }
                            if (iJ2 == 3) {
                                iJ2 = 2;
                            }
                            gzVar.a = iJ;
                            gzVar.b = iJ2;
                            gzVar.c = or0Var14.q();
                            gzVar.d = or0Var14.k();
                            yc5Var.d(or0Var14, gzVar);
                            or0Var14.O(gzVar.e);
                            or0Var14.L(gzVar.f);
                            or0Var14.I(gzVar.g);
                        }
                        i78 = i77 + 1;
                        sq0Var16 = sq0Var12;
                        sq0Var17 = sq0Var13;
                        sq0Var18 = sq0Var14;
                        arrayList3 = arrayList2;
                    }
                    sq0Var13 = sq0Var17;
                    sq0Var14 = sq0Var18;
                    arrayList2 = arrayList3;
                    i77 = i78;
                    i78 = i77 + 1;
                    sq0Var16 = sq0Var12;
                    sq0Var17 = sq0Var13;
                    sq0Var18 = sq0Var14;
                    arrayList3 = arrayList2;
                }
                sq0Var = sq0Var16;
                sq0Var2 = sq0Var17;
                sq0Var3 = sq0Var18;
                arrayList = arrayList3;
                i3 = tb2Var.w0;
                i4 = tb2Var.x0;
                i5 = tb2Var.s0;
                i6 = tb2Var.t0;
                iArr = new int[2];
                i7 = (size3 - i3) - i4;
                i8 = tb2Var.V0;
                if (i8 == 1) {
                    i7 = (size4 - i5) - i6;
                }
                i9 = i7;
                i10 = tb2Var.D0;
                if (i8 == 0) {
                    if (i10 == -1) {
                        tb2Var.D0 = 0;
                    }
                    if (tb2Var.E0 == -1) {
                        tb2Var.E0 = 0;
                    }
                } else {
                    if (i10 == -1) {
                        tb2Var.D0 = 0;
                    }
                    if (tb2Var.E0 == -1) {
                        tb2Var.E0 = 0;
                    }
                }
                or0VarArr = ((zr2) tb2Var).q0;
                i11 = 0;
                i12 = 0;
                while (true) {
                    i13 = ((zr2) tb2Var).r0;
                    i14 = i5;
                    if (i11 < i13) {
                        break;
                    }
                    if (((zr2) tb2Var).q0[i11].g0 == 8) {
                        i12++;
                    }
                    i11++;
                    i5 = i14;
                }
                if (i12 > 0) {
                    or0VarArr2 = new or0[i13 - i12];
                    i75 = 0;
                    i76 = 0;
                    while (i75 < ((zr2) tb2Var).r0) {
                        or0Var12 = ((zr2) tb2Var).q0[i75];
                        or0VarArr9 = or0VarArr2;
                        if (or0Var12.g0 != 8) {
                            or0VarArr9[i76] = or0Var12;
                            i76++;
                        }
                        i75++;
                        or0VarArr2 = or0VarArr9;
                    }
                    i15 = i76;
                } else {
                    i15 = i13;
                    or0VarArr2 = or0VarArr;
                }
                tb2Var.a1 = or0VarArr2;
                tb2Var.b1 = i15;
                i16 = tb2Var.T0;
                if (i16 != 0) {
                    or0VarArr3 = or0VarArr2;
                    i17 = i15;
                    i6 = i6;
                    iArr2 = iArr;
                    i18 = size4;
                    i3 = i3;
                    i4 = i4;
                    i5 = i14;
                    i19 = tb2Var.V0;
                    if (i17 == 0) {
                        if (arrayList.size() == 0) {
                            rb2Var = new rb2(tb2Var, i19, ((or0) tb2Var).I, ((or0) tb2Var).J, ((or0) tb2Var).K, ((or0) tb2Var).L, i9);
                            arrayList.add(rb2Var);
                        } else {
                            rb2 rb2Var8 = (rb2) arrayList.get(0);
                            rb2Var8.c = 0;
                            rb2Var8.b = null;
                            rb2Var8.l = 0;
                            rb2Var8.m = 0;
                            rb2Var8.n = 0;
                            rb2Var8.o = 0;
                            rb2Var8.p = 0;
                            rb2Var8.f(i19, ((or0) tb2Var).I, ((or0) tb2Var).J, ((or0) tb2Var).K, ((or0) tb2Var).L, tb2Var.w0, tb2Var.s0, tb2Var.x0, tb2Var.t0, i9);
                            rb2Var = rb2Var8;
                        }
                        for (i20 = 0; i20 < i17; i20++) {
                            rb2Var.a(or0VarArr3[i20]);
                        }
                        c = 0;
                        iArr2[0] = rb2Var.d();
                        c2 = 1;
                        iArr2[1] = rb2Var.c();
                    }
                    i21 = iArr2[c] + i3 + i4;
                    i22 = iArr2[c2] + i5 + i6;
                    if (mode != 1073741824) {
                        if (mode == Integer.MIN_VALUE) {
                            size3 = Math.min(i21, size3);
                        } else if (mode == 0) {
                            size3 = i21;
                        } else {
                            size3 = 0;
                        }
                    }
                    if (mode2 == 1073741824) {
                        iMin = i18;
                    } else if (mode2 == Integer.MIN_VALUE) {
                        iMin = Math.min(i22, i18);
                    } else if (mode2 == 0) {
                        iMin = i22;
                    } else {
                        iMin = 0;
                    }
                    tb2Var.z0 = size3;
                    tb2Var.A0 = iMin;
                    tb2Var.O(size3);
                    tb2Var.L(iMin);
                    if (((zr2) tb2Var).r0 > 0) {
                        z = c2;
                    } else {
                        z = 0;
                    }
                    tb2Var.y0 = z;
                } else if (i16 != 1) {
                    if (i16 != 2) {
                        or0VarArr5 = or0VarArr2;
                        i39 = i15;
                        i6 = i6;
                        iArr2 = iArr;
                        i18 = size4;
                        i3 = i3;
                        i4 = i4;
                        i5 = i14;
                        i40 = tb2Var.V0;
                        iCeil = tb2Var.U0;
                        if (i40 == 0) {
                            if (iCeil <= 0) {
                                i50 = 0;
                                iCeil2 = 0;
                                for (i49 = 0; i49 < i39; i49++) {
                                    if (i49 > 0) {
                                        i50 += tb2Var.P0;
                                    }
                                    or0Var9 = or0VarArr5[i49];
                                    if (or0Var9 != null) {
                                        iU3 = tb2Var.U(or0Var9, i9) + i50;
                                        if (iU3 > i9) {
                                            break;
                                        }
                                        iCeil2++;
                                        i50 = iU3;
                                    }
                                }
                            } else {
                                iCeil2 = iCeil;
                            }
                            iCeil = 0;
                        } else {
                            if (iCeil <= 0) {
                                i42 = 0;
                                i43 = 0;
                                for (i41 = 0; i41 < i39; i41++) {
                                    if (i41 > 0) {
                                        i42 += tb2Var.Q0;
                                    }
                                    or0Var3 = or0VarArr5[i41];
                                    if (or0Var3 != null) {
                                        iT2 = tb2Var.T(or0Var3, i9) + i42;
                                        if (iT2 > i9) {
                                            break;
                                        }
                                        i43++;
                                        i42 = iT2;
                                    }
                                }
                                iCeil = i43;
                            }
                            iCeil2 = 0;
                        }
                        if (tb2Var.Z0 == null) {
                            tb2Var.Z0 = new int[2];
                        }
                        z5 = (iCeil != 0 && i40 == 1) || (iCeil2 == 0 && i40 == 0);
                        while (!z5) {
                            if (i40 == 0) {
                                iCeil = (int) Math.ceil(i39 / iCeil2);
                            } else {
                                iCeil2 = (int) Math.ceil(i39 / iCeil);
                            }
                            or0VarArr6 = tb2Var.Y0;
                            if (or0VarArr6 != null || or0VarArr6.length < iCeil2) {
                                obj = null;
                                tb2Var.Y0 = new or0[iCeil2];
                            } else {
                                obj = null;
                                Arrays.fill(or0VarArr6, (Object) null);
                            }
                            or0VarArr7 = tb2Var.X0;
                            if (or0VarArr7 != null || or0VarArr7.length < iCeil) {
                                tb2Var.X0 = new or0[iCeil];
                            } else {
                                Arrays.fill(or0VarArr7, obj);
                            }
                            for (i44 = 0; i44 < iCeil2; i44++) {
                                for (i47 = 0; i47 < iCeil; i47++) {
                                    i48 = (i47 * iCeil2) + i44;
                                    if (i40 == 1) {
                                        i48 = (i44 * iCeil) + i47;
                                    }
                                    if (i48 < or0VarArr5.length && (or0Var6 = or0VarArr5[i48]) != null) {
                                        int iU5 = tb2Var.U(or0Var6, i9);
                                        or0Var7 = tb2Var.Y0[i44];
                                        if (or0Var7 != null || or0Var7.q() < iU5) {
                                            tb2Var.Y0[i44] = or0Var6;
                                        }
                                        int iT5 = tb2Var.T(or0Var6, i9);
                                        or0Var8 = tb2Var.X0[i47];
                                        if (or0Var8 != null || or0Var8.k() < iT5) {
                                            tb2Var.X0[i47] = or0Var6;
                                        }
                                    }
                                }
                            }
                            iU2 = 0;
                            for (i45 = 0; i45 < iCeil2; i45++) {
                                or0Var5 = tb2Var.Y0[i45];
                                if (or0Var5 == null) {
                                    if (i45 > 0) {
                                        iU2 += tb2Var.P0;
                                    }
                                    iU2 = tb2Var.U(or0Var5, i9) + iU2;
                                }
                            }
                            iT3 = 0;
                            for (i46 = 0; i46 < iCeil; i46++) {
                                or0Var4 = tb2Var.X0[i46];
                                if (or0Var4 == null) {
                                    if (i46 > 0) {
                                        iT3 += tb2Var.Q0;
                                    }
                                    iT3 = tb2Var.T(or0Var4, i9) + iT3;
                                }
                            }
                            iArr2[0] = iU2;
                            iArr2[1] = iT3;
                            if (i40 == 0) {
                                if (iU2 > i9 || iCeil2 <= 1) {
                                    z5 = true;
                                } else {
                                    iCeil2--;
                                }
                            } else if (iT3 > i9 || iCeil <= 1) {
                                z5 = true;
                            } else {
                                iCeil--;
                            }
                        }
                        c2 = 1;
                        int[] iArr4 = tb2Var.Z0;
                        iArr4[0] = iCeil2;
                        iArr4[1] = iCeil;
                    } else if (i16 != 3) {
                        i6 = i6;
                        iArr2 = iArr;
                        i18 = size4;
                        i3 = i3;
                        i4 = i4;
                        i5 = i14;
                    } else {
                        i51 = i15;
                        i52 = tb2Var.V0;
                        if (i51 == 0) {
                            iArr2 = iArr;
                            i18 = size4;
                            c3 = 1;
                        } else {
                            arrayList.clear();
                            or0VarArr8 = or0VarArr2;
                            iArr2 = iArr;
                            c3 = 1;
                            rb2Var5 = new rb2(tb2Var, i52, ((or0) tb2Var).I, ((or0) tb2Var).J, ((or0) tb2Var).K, ((or0) tb2Var).L, i9);
                            arrayList.add(rb2Var5);
                            if (i52 == 0) {
                                i67 = 0;
                                i68 = 0;
                                i57 = 0;
                                i69 = 0;
                                while (i67 < i51) {
                                    i68++;
                                    or0Var11 = or0VarArr8[i67];
                                    iU4 = tb2Var.U(or0Var11, i9);
                                    i70 = i52;
                                    i71 = i67;
                                    if (or0Var11.p0[0] == 3) {
                                        i57++;
                                    }
                                    int i79 = i57;
                                    z8 = (i69 != i9 || (tb2Var.P0 + i69) + iU4 > i9) && rb2Var5.b != null;
                                    if (!z8 && i71 > 0 && (i74 = tb2Var.U0) > 0 && i68 > i74) {
                                        z8 = true;
                                    }
                                    if (z8) {
                                        i72 = size4;
                                        i52 = i70;
                                        i73 = i71;
                                        rb2Var5 = new rb2(tb2Var, i52, ((or0) tb2Var).I, ((or0) tb2Var).J, ((or0) tb2Var).K, ((or0) tb2Var).L, i9);
                                        rb2Var5.n = i73;
                                        arrayList.add(rb2Var5);
                                        i68 = 1;
                                    } else {
                                        i72 = size4;
                                        i52 = i70;
                                        i73 = i71;
                                        if (i73 > 0) {
                                            i69 = tb2Var.P0 + iU4 + i69;
                                        }
                                        rb2Var5.a(or0Var11);
                                        i67 = i73 + 1;
                                        i57 = i79;
                                        size4 = i72;
                                    }
                                    i69 = iU4;
                                    rb2Var5.a(or0Var11);
                                    i67 = i73 + 1;
                                    i57 = i79;
                                    size4 = i72;
                                }
                                i18 = size4;
                            } else {
                                i18 = size4;
                                i53 = 0;
                                i54 = 0;
                                i55 = 0;
                                i56 = 0;
                                while (i53 < i51) {
                                    i54++;
                                    or0Var10 = or0VarArr8[i53];
                                    iT4 = tb2Var.T(or0Var10, i9);
                                    i58 = i52;
                                    if (or0Var10.p0[1] == 3) {
                                        i55++;
                                    }
                                    int i80 = i55;
                                    z6 = (i56 != i9 || (tb2Var.Q0 + i56) + iT4 > i9) && rb2Var5.b != null;
                                    if (!z6 && i53 > 0 && (i59 = tb2Var.U0) > 0 && i54 > i59) {
                                        z6 = true;
                                    }
                                    if (z6) {
                                        i52 = i58;
                                        rb2Var5 = new rb2(tb2Var, i52, ((or0) tb2Var).I, ((or0) tb2Var).J, ((or0) tb2Var).K, ((or0) tb2Var).L, i9);
                                        rb2Var5.n = i53;
                                        arrayList.add(rb2Var5);
                                        i54 = 1;
                                    } else {
                                        i52 = i58;
                                        if (i53 > 0) {
                                            i56 = tb2Var.Q0 + iT4 + i56;
                                        }
                                        rb2Var5.a(or0Var10);
                                        i53++;
                                        i55 = i80;
                                    }
                                    i56 = iT4;
                                    rb2Var5.a(or0Var10);
                                    i53++;
                                    i55 = i80;
                                }
                                i57 = i55;
                            }
                            size2 = arrayList.size();
                            int i81 = tb2Var.w0;
                            int i82 = tb2Var.s0;
                            int i83 = tb2Var.x0;
                            int i84 = tb2Var.t0;
                            if (iArr3[0] != 2 || iArr3[1] == 2) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (i57 > 0 && z7) {
                                for (i66 = 0; i66 < size2; i66++) {
                                    rb2Var7 = (rb2) arrayList.get(i66);
                                    if (i52 == 0) {
                                        rb2Var7.e(i9 - rb2Var7.d());
                                    } else {
                                        rb2Var7.e(i9 - rb2Var7.c());
                                    }
                                }
                            }
                            i60 = i81;
                            i61 = i82;
                            i62 = i83;
                            i63 = i84;
                            sq0Var8 = sq0Var;
                            sq0Var9 = sq0Var2;
                            sq0Var10 = sq0Var3;
                            sq0Var11 = sq0Var15;
                            iMax2 = 0;
                            i65 = 0;
                            for (i64 = 0; i64 < size2; i64++) {
                                rb2Var6 = (rb2) arrayList.get(i64);
                                if (i52 == 0) {
                                    if (i64 < size2 - 1) {
                                        sq0Var10 = ((rb2) arrayList.get(i64 + 1)).b.J;
                                        i63 = 0;
                                    } else {
                                        i63 = tb2Var.t0;
                                        sq0Var10 = sq0Var3;
                                    }
                                    sq0 sq0Var19 = rb2Var6.b.L;
                                    rb2Var6.f(i52, sq0Var8, sq0Var11, sq0Var9, sq0Var10, i60, i61, i62, i63, i9);
                                    iMax2 = Math.max(iMax2, rb2Var6.d());
                                    iC2 = rb2Var6.c() + i65;
                                    if (i64 > 0) {
                                        iC2 += tb2Var.Q0;
                                    }
                                    i65 = iC2;
                                    sq0Var11 = sq0Var19;
                                    i61 = 0;
                                } else {
                                    if (i64 < size2 - 1) {
                                        sq0Var9 = ((rb2) arrayList.get(i64 + 1)).b.I;
                                        i62 = 0;
                                    } else {
                                        i62 = tb2Var.x0;
                                        sq0Var9 = sq0Var2;
                                    }
                                    sq0 sq0Var20 = rb2Var6.b.K;
                                    rb2Var6.f(i52, sq0Var8, sq0Var11, sq0Var9, sq0Var10, i60, i61, i62, i63, i9);
                                    iD2 = rb2Var6.d() + iMax2;
                                    int iMax3 = Math.max(i65, rb2Var6.c());
                                    if (i64 > 0) {
                                        iD2 += tb2Var.P0;
                                    }
                                    i65 = iMax3;
                                    iMax2 = iD2;
                                    sq0Var8 = sq0Var20;
                                    i60 = 0;
                                }
                            }
                            iArr2[0] = iMax2;
                            iArr2[1] = i65;
                        }
                        c2 = c3;
                    }
                    c = 0;
                    i21 = iArr2[c] + i3 + i4;
                    i22 = iArr2[c2] + i5 + i6;
                    if (mode != 1073741824) {
                        if (mode == Integer.MIN_VALUE) {
                            size3 = Math.min(i21, size3);
                        } else if (mode == 0) {
                            size3 = i21;
                        } else {
                            size3 = 0;
                        }
                    }
                    if (mode2 == 1073741824) {
                        iMin = i18;
                    } else if (mode2 == Integer.MIN_VALUE) {
                        iMin = Math.min(i22, i18);
                    } else if (mode2 == 0) {
                        iMin = i22;
                    } else {
                        iMin = 0;
                    }
                    tb2Var.z0 = size3;
                    tb2Var.A0 = iMin;
                    tb2Var.O(size3);
                    tb2Var.L(iMin);
                    if (((zr2) tb2Var).r0 > 0) {
                        z = c2;
                    } else {
                        z = 0;
                    }
                    tb2Var.y0 = z;
                } else {
                    i6 = i6;
                    iArr2 = iArr;
                    i18 = size4;
                    i3 = i3;
                    i4 = i4;
                    i5 = i14;
                    i23 = i15;
                    or0VarArr4 = or0VarArr2;
                    i24 = tb2Var.V0;
                    if (i23 != 0) {
                        arrayList.clear();
                        rb2Var2 = new rb2(tb2Var, i24, ((or0) tb2Var).I, ((or0) tb2Var).J, ((or0) tb2Var).K, ((or0) tb2Var).L, i9);
                        arrayList.add(rb2Var2);
                        if (i24 == 0) {
                            i36 = 0;
                            i26 = 0;
                            i37 = 0;
                            while (i36 < i23) {
                                or0Var2 = or0VarArr4[i36];
                                iU = tb2Var.U(or0Var2, i9);
                                if (or0Var2.p0[0] == 3) {
                                    i26++;
                                }
                                int i85 = i26;
                                z4 = (i37 != i9 || (tb2Var.P0 + i37) + iU > i9) && rb2Var2.b != null;
                                if (!z4 && i36 > 0 && (i38 = tb2Var.U0) > 0 && i36 % i38 == 0) {
                                    z4 = true;
                                }
                                if (z4) {
                                    rb2Var2 = new rb2(tb2Var, i24, ((or0) tb2Var).I, ((or0) tb2Var).J, ((or0) tb2Var).K, ((or0) tb2Var).L, i9);
                                    rb2Var2.n = i36;
                                    arrayList.add(rb2Var2);
                                } else {
                                    if (i36 > 0) {
                                        i37 = tb2Var.P0 + iU + i37;
                                    }
                                    rb2Var2.a(or0Var2);
                                    i36++;
                                    i26 = i85;
                                }
                                i37 = iU;
                                rb2Var2.a(or0Var2);
                                i36++;
                                i26 = i85;
                            }
                        } else {
                            i25 = 0;
                            i26 = 0;
                            i27 = 0;
                            while (i25 < i23) {
                                or0Var = or0VarArr4[i25];
                                iT = tb2Var.T(or0Var, i9);
                                if (or0Var.p0[1] == 3) {
                                    i26++;
                                }
                                int i86 = i26;
                                z2 = (i27 != i9 || (tb2Var.Q0 + i27) + iT > i9) && rb2Var2.b != null;
                                if (!z2 && i25 > 0 && (i28 = tb2Var.U0) > 0 && i25 % i28 == 0) {
                                    z2 = true;
                                }
                                if (z2) {
                                    rb2Var2 = new rb2(tb2Var, i24, ((or0) tb2Var).I, ((or0) tb2Var).J, ((or0) tb2Var).K, ((or0) tb2Var).L, i9);
                                    rb2Var2.n = i25;
                                    arrayList.add(rb2Var2);
                                } else {
                                    if (i25 > 0) {
                                        i27 = tb2Var.Q0 + iT + i27;
                                    }
                                    rb2Var2.a(or0Var);
                                    i25++;
                                    i26 = i86;
                                }
                                i27 = iT;
                                rb2Var2.a(or0Var);
                                i25++;
                                i26 = i86;
                            }
                        }
                        size = arrayList.size();
                        int i87 = tb2Var.w0;
                        int i88 = tb2Var.s0;
                        int i89 = tb2Var.x0;
                        int i90 = tb2Var.t0;
                        if (iArr3[0] != 2 || iArr3[1] == 2) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (i26 > 0 && z3) {
                            for (i35 = 0; i35 < size; i35++) {
                                rb2Var4 = (rb2) arrayList.get(i35);
                                if (i24 == 0) {
                                    rb2Var4.e(i9 - rb2Var4.d());
                                } else {
                                    rb2Var4.e(i9 - rb2Var4.c());
                                }
                            }
                        }
                        i29 = i87;
                        i30 = i88;
                        i31 = i89;
                        i32 = i90;
                        sq0Var4 = sq0Var;
                        sq0Var5 = sq0Var2;
                        sq0Var6 = sq0Var3;
                        sq0Var7 = sq0Var15;
                        iMax = 0;
                        i34 = 0;
                        for (i33 = 0; i33 < size; i33++) {
                            rb2Var3 = (rb2) arrayList.get(i33);
                            if (i24 == 0) {
                                if (i33 < size - 1) {
                                    sq0Var6 = ((rb2) arrayList.get(i33 + 1)).b.J;
                                    i32 = 0;
                                } else {
                                    i32 = tb2Var.t0;
                                    sq0Var6 = sq0Var3;
                                }
                                sq0 sq0Var21 = rb2Var3.b.L;
                                rb2Var3.f(i24, sq0Var4, sq0Var7, sq0Var5, sq0Var6, i29, i30, i31, i32, i9);
                                iMax = Math.max(iMax, rb2Var3.d());
                                iC = rb2Var3.c() + i34;
                                if (i33 > 0) {
                                    iC += tb2Var.Q0;
                                }
                                i34 = iC;
                                sq0Var7 = sq0Var21;
                                i30 = 0;
                            } else {
                                if (i33 < size - 1) {
                                    sq0Var5 = ((rb2) arrayList.get(i33 + 1)).b.I;
                                    i31 = 0;
                                } else {
                                    i31 = tb2Var.x0;
                                    sq0Var5 = sq0Var2;
                                }
                                sq0 sq0Var22 = rb2Var3.b.K;
                                rb2Var3.f(i24, sq0Var4, sq0Var7, sq0Var5, sq0Var6, i29, i30, i31, i32, i9);
                                iD = rb2Var3.d() + iMax;
                                int iMax4 = Math.max(i34, rb2Var3.c());
                                if (i33 > 0) {
                                    iD += tb2Var.P0;
                                }
                                i34 = iMax4;
                                iMax = iD;
                                sq0Var4 = sq0Var22;
                                i29 = 0;
                            }
                        }
                        iArr2[0] = iMax;
                        iArr2[1] = i34;
                    }
                }
                c2 = 1;
                c = 0;
                i21 = iArr2[c] + i3 + i4;
                i22 = iArr2[c2] + i5 + i6;
                if (mode != 1073741824) {
                    if (mode == Integer.MIN_VALUE) {
                        size3 = Math.min(i21, size3);
                    } else if (mode == 0) {
                        size3 = i21;
                    } else {
                        size3 = 0;
                    }
                }
                if (mode2 == 1073741824) {
                    iMin = i18;
                } else if (mode2 == Integer.MIN_VALUE) {
                    iMin = Math.min(i22, i18);
                } else if (mode2 == 0) {
                    iMin = i22;
                } else {
                    iMin = 0;
                }
                tb2Var.z0 = size3;
                tb2Var.A0 = iMin;
                tb2Var.O(size3);
                tb2Var.L(iMin);
                if (((zr2) tb2Var).r0 > 0) {
                    z = c2;
                } else {
                    z = 0;
                }
                tb2Var.y0 = z;
            }
        } else {
            sq0Var = sq0Var16;
            sq0Var2 = sq0Var17;
            sq0Var3 = sq0Var18;
            arrayList = arrayList3;
            i3 = tb2Var.w0;
            i4 = tb2Var.x0;
            i5 = tb2Var.s0;
            i6 = tb2Var.t0;
            iArr = new int[2];
            i7 = (size3 - i3) - i4;
            i8 = tb2Var.V0;
            if (i8 == 1) {
                i7 = (size4 - i5) - i6;
            }
            i9 = i7;
            i10 = tb2Var.D0;
            if (i8 == 0) {
                if (i10 == -1) {
                    tb2Var.D0 = 0;
                }
                if (tb2Var.E0 == -1) {
                    tb2Var.E0 = 0;
                }
            } else {
                if (i10 == -1) {
                    tb2Var.D0 = 0;
                }
                if (tb2Var.E0 == -1) {
                    tb2Var.E0 = 0;
                }
            }
            or0VarArr = ((zr2) tb2Var).q0;
            i11 = 0;
            i12 = 0;
            while (true) {
                i13 = ((zr2) tb2Var).r0;
                i14 = i5;
                if (i11 < i13) {
                    break;
                    break;
                }
                if (((zr2) tb2Var).q0[i11].g0 == 8) {
                    i12++;
                }
                i11++;
                i5 = i14;
            }
            if (i12 > 0) {
                or0VarArr2 = new or0[i13 - i12];
                i75 = 0;
                i76 = 0;
                while (i75 < ((zr2) tb2Var).r0) {
                    or0Var12 = ((zr2) tb2Var).q0[i75];
                    or0VarArr9 = or0VarArr2;
                    if (or0Var12.g0 != 8) {
                        or0VarArr9[i76] = or0Var12;
                        i76++;
                    }
                    i75++;
                    or0VarArr2 = or0VarArr9;
                }
                i15 = i76;
            } else {
                i15 = i13;
                or0VarArr2 = or0VarArr;
            }
            tb2Var.a1 = or0VarArr2;
            tb2Var.b1 = i15;
            i16 = tb2Var.T0;
            if (i16 != 0) {
                or0VarArr3 = or0VarArr2;
                i17 = i15;
                i6 = i6;
                iArr2 = iArr;
                i18 = size4;
                i3 = i3;
                i4 = i4;
                i5 = i14;
                i19 = tb2Var.V0;
                if (i17 == 0) {
                    if (arrayList.size() == 0) {
                        rb2Var = new rb2(tb2Var, i19, ((or0) tb2Var).I, ((or0) tb2Var).J, ((or0) tb2Var).K, ((or0) tb2Var).L, i9);
                        arrayList.add(rb2Var);
                    } else {
                        rb2 rb2Var9 = (rb2) arrayList.get(0);
                        rb2Var9.c = 0;
                        rb2Var9.b = null;
                        rb2Var9.l = 0;
                        rb2Var9.m = 0;
                        rb2Var9.n = 0;
                        rb2Var9.o = 0;
                        rb2Var9.p = 0;
                        rb2Var9.f(i19, ((or0) tb2Var).I, ((or0) tb2Var).J, ((or0) tb2Var).K, ((or0) tb2Var).L, tb2Var.w0, tb2Var.s0, tb2Var.x0, tb2Var.t0, i9);
                        rb2Var = rb2Var9;
                    }
                    while (i20 < i17) {
                        rb2Var.a(or0VarArr3[i20]);
                    }
                    c = 0;
                    iArr2[0] = rb2Var.d();
                    c2 = 1;
                    iArr2[1] = rb2Var.c();
                }
                i21 = iArr2[c] + i3 + i4;
                i22 = iArr2[c2] + i5 + i6;
                if (mode != 1073741824) {
                    if (mode == Integer.MIN_VALUE) {
                        size3 = Math.min(i21, size3);
                    } else if (mode == 0) {
                        size3 = i21;
                    } else {
                        size3 = 0;
                    }
                }
                if (mode2 == 1073741824) {
                    iMin = i18;
                } else if (mode2 == Integer.MIN_VALUE) {
                    iMin = Math.min(i22, i18);
                } else if (mode2 == 0) {
                    iMin = i22;
                } else {
                    iMin = 0;
                }
                tb2Var.z0 = size3;
                tb2Var.A0 = iMin;
                tb2Var.O(size3);
                tb2Var.L(iMin);
                if (((zr2) tb2Var).r0 > 0) {
                    z = c2;
                } else {
                    z = 0;
                }
                tb2Var.y0 = z;
            } else if (i16 != 1) {
                if (i16 != 2) {
                    or0VarArr5 = or0VarArr2;
                    i39 = i15;
                    i6 = i6;
                    iArr2 = iArr;
                    i18 = size4;
                    i3 = i3;
                    i4 = i4;
                    i5 = i14;
                    i40 = tb2Var.V0;
                    iCeil = tb2Var.U0;
                    if (i40 == 0) {
                        if (iCeil <= 0) {
                            i50 = 0;
                            iCeil2 = 0;
                            while (i49 < i39) {
                                if (i49 > 0) {
                                    i50 += tb2Var.P0;
                                }
                                or0Var9 = or0VarArr5[i49];
                                if (or0Var9 != null) {
                                    iU3 = tb2Var.U(or0Var9, i9) + i50;
                                    if (iU3 > i9) {
                                        break;
                                        break;
                                    } else {
                                        iCeil2++;
                                        i50 = iU3;
                                    }
                                }
                            }
                        } else {
                            iCeil2 = iCeil;
                        }
                        iCeil = 0;
                    } else {
                        if (iCeil <= 0) {
                            i42 = 0;
                            i43 = 0;
                            while (i41 < i39) {
                                if (i41 > 0) {
                                    i42 += tb2Var.Q0;
                                }
                                or0Var3 = or0VarArr5[i41];
                                if (or0Var3 != null) {
                                    iT2 = tb2Var.T(or0Var3, i9) + i42;
                                    if (iT2 > i9) {
                                        break;
                                        break;
                                    } else {
                                        i43++;
                                        i42 = iT2;
                                    }
                                }
                            }
                            iCeil = i43;
                        }
                        iCeil2 = 0;
                    }
                    if (tb2Var.Z0 == null) {
                        tb2Var.Z0 = new int[2];
                    }
                    if (iCeil != 0) {
                    }
                    while (!z5) {
                        if (i40 == 0) {
                            iCeil = (int) Math.ceil(i39 / iCeil2);
                        } else {
                            iCeil2 = (int) Math.ceil(i39 / iCeil);
                        }
                        or0VarArr6 = tb2Var.Y0;
                        if (or0VarArr6 != null) {
                            obj = null;
                            tb2Var.Y0 = new or0[iCeil2];
                        } else {
                            obj = null;
                            tb2Var.Y0 = new or0[iCeil2];
                        }
                        or0VarArr7 = tb2Var.X0;
                        if (or0VarArr7 != null) {
                            tb2Var.X0 = new or0[iCeil];
                        } else {
                            tb2Var.X0 = new or0[iCeil];
                        }
                        while (i44 < iCeil2) {
                            while (i47 < iCeil) {
                                i48 = (i47 * iCeil2) + i44;
                                if (i40 == 1) {
                                    i48 = (i44 * iCeil) + i47;
                                }
                                if (i48 < or0VarArr5.length) {
                                    int iU6 = tb2Var.U(or0Var6, i9);
                                    or0Var7 = tb2Var.Y0[i44];
                                    if (or0Var7 != null) {
                                        tb2Var.Y0[i44] = or0Var6;
                                    } else {
                                        tb2Var.Y0[i44] = or0Var6;
                                    }
                                    int iT6 = tb2Var.T(or0Var6, i9);
                                    or0Var8 = tb2Var.X0[i47];
                                    if (or0Var8 != null) {
                                        tb2Var.X0[i47] = or0Var6;
                                    } else {
                                        tb2Var.X0[i47] = or0Var6;
                                    }
                                }
                            }
                        }
                        iU2 = 0;
                        while (i45 < iCeil2) {
                            or0Var5 = tb2Var.Y0[i45];
                            if (or0Var5 == null) {
                                if (i45 > 0) {
                                    iU2 += tb2Var.P0;
                                }
                                iU2 = tb2Var.U(or0Var5, i9) + iU2;
                            }
                        }
                        iT3 = 0;
                        while (i46 < iCeil) {
                            or0Var4 = tb2Var.X0[i46];
                            if (or0Var4 == null) {
                                if (i46 > 0) {
                                    iT3 += tb2Var.Q0;
                                }
                                iT3 = tb2Var.T(or0Var4, i9) + iT3;
                            }
                        }
                        iArr2[0] = iU2;
                        iArr2[1] = iT3;
                        if (i40 == 0) {
                            if (iU2 > i9) {
                            }
                            z5 = true;
                        } else {
                            if (iT3 > i9) {
                            }
                            z5 = true;
                        }
                    }
                    c2 = 1;
                    int[] iArr5 = tb2Var.Z0;
                    iArr5[0] = iCeil2;
                    iArr5[1] = iCeil;
                } else if (i16 != 3) {
                    i6 = i6;
                    iArr2 = iArr;
                    i18 = size4;
                    i3 = i3;
                    i4 = i4;
                    i5 = i14;
                } else {
                    i51 = i15;
                    i52 = tb2Var.V0;
                    if (i51 == 0) {
                        iArr2 = iArr;
                        i18 = size4;
                        c3 = 1;
                    } else {
                        arrayList.clear();
                        or0VarArr8 = or0VarArr2;
                        iArr2 = iArr;
                        c3 = 1;
                        rb2Var5 = new rb2(tb2Var, i52, ((or0) tb2Var).I, ((or0) tb2Var).J, ((or0) tb2Var).K, ((or0) tb2Var).L, i9);
                        arrayList.add(rb2Var5);
                        if (i52 == 0) {
                            i67 = 0;
                            i68 = 0;
                            i57 = 0;
                            i69 = 0;
                            while (i67 < i51) {
                                i68++;
                                or0Var11 = or0VarArr8[i67];
                                iU4 = tb2Var.U(or0Var11, i9);
                                i70 = i52;
                                i71 = i67;
                                if (or0Var11.p0[0] == 3) {
                                    i57++;
                                }
                                int i710 = i57;
                                if (i69 != i9) {
                                }
                                if (!z8) {
                                    z8 = true;
                                }
                                if (z8) {
                                    i72 = size4;
                                    i52 = i70;
                                    i73 = i71;
                                    rb2Var5 = new rb2(tb2Var, i52, ((or0) tb2Var).I, ((or0) tb2Var).J, ((or0) tb2Var).K, ((or0) tb2Var).L, i9);
                                    rb2Var5.n = i73;
                                    arrayList.add(rb2Var5);
                                    i68 = 1;
                                } else {
                                    i72 = size4;
                                    i52 = i70;
                                    i73 = i71;
                                    if (i73 > 0) {
                                        i69 = tb2Var.P0 + iU4 + i69;
                                    }
                                    rb2Var5.a(or0Var11);
                                    i67 = i73 + 1;
                                    i57 = i710;
                                    size4 = i72;
                                }
                                i69 = iU4;
                                rb2Var5.a(or0Var11);
                                i67 = i73 + 1;
                                i57 = i710;
                                size4 = i72;
                            }
                            i18 = size4;
                        } else {
                            i18 = size4;
                            i53 = 0;
                            i54 = 0;
                            i55 = 0;
                            i56 = 0;
                            while (i53 < i51) {
                                i54++;
                                or0Var10 = or0VarArr8[i53];
                                iT4 = tb2Var.T(or0Var10, i9);
                                i58 = i52;
                                if (or0Var10.p0[1] == 3) {
                                    i55++;
                                }
                                int i810 = i55;
                                if (i56 != i9) {
                                }
                                if (!z6) {
                                    z6 = true;
                                }
                                if (z6) {
                                    i52 = i58;
                                    rb2Var5 = new rb2(tb2Var, i52, ((or0) tb2Var).I, ((or0) tb2Var).J, ((or0) tb2Var).K, ((or0) tb2Var).L, i9);
                                    rb2Var5.n = i53;
                                    arrayList.add(rb2Var5);
                                    i54 = 1;
                                } else {
                                    i52 = i58;
                                    if (i53 > 0) {
                                        i56 = tb2Var.Q0 + iT4 + i56;
                                    }
                                    rb2Var5.a(or0Var10);
                                    i53++;
                                    i55 = i810;
                                }
                                i56 = iT4;
                                rb2Var5.a(or0Var10);
                                i53++;
                                i55 = i810;
                            }
                            i57 = i55;
                        }
                        size2 = arrayList.size();
                        int i811 = tb2Var.w0;
                        int i812 = tb2Var.s0;
                        int i813 = tb2Var.x0;
                        int i814 = tb2Var.t0;
                        if (iArr3[0] != 2) {
                            z7 = true;
                        } else {
                            z7 = true;
                        }
                        if (i57 > 0) {
                            while (i66 < size2) {
                                rb2Var7 = (rb2) arrayList.get(i66);
                                if (i52 == 0) {
                                    rb2Var7.e(i9 - rb2Var7.d());
                                } else {
                                    rb2Var7.e(i9 - rb2Var7.c());
                                }
                            }
                        }
                        i60 = i811;
                        i61 = i812;
                        i62 = i813;
                        i63 = i814;
                        sq0Var8 = sq0Var;
                        sq0Var9 = sq0Var2;
                        sq0Var10 = sq0Var3;
                        sq0Var11 = sq0Var15;
                        iMax2 = 0;
                        i65 = 0;
                        while (i64 < size2) {
                            rb2Var6 = (rb2) arrayList.get(i64);
                            if (i52 == 0) {
                                if (i64 < size2 - 1) {
                                    sq0Var10 = ((rb2) arrayList.get(i64 + 1)).b.J;
                                    i63 = 0;
                                } else {
                                    i63 = tb2Var.t0;
                                    sq0Var10 = sq0Var3;
                                }
                                sq0 sq0Var110 = rb2Var6.b.L;
                                rb2Var6.f(i52, sq0Var8, sq0Var11, sq0Var9, sq0Var10, i60, i61, i62, i63, i9);
                                iMax2 = Math.max(iMax2, rb2Var6.d());
                                iC2 = rb2Var6.c() + i65;
                                if (i64 > 0) {
                                    iC2 += tb2Var.Q0;
                                }
                                i65 = iC2;
                                sq0Var11 = sq0Var110;
                                i61 = 0;
                            } else {
                                if (i64 < size2 - 1) {
                                    sq0Var9 = ((rb2) arrayList.get(i64 + 1)).b.I;
                                    i62 = 0;
                                } else {
                                    i62 = tb2Var.x0;
                                    sq0Var9 = sq0Var2;
                                }
                                sq0 sq0Var23 = rb2Var6.b.K;
                                rb2Var6.f(i52, sq0Var8, sq0Var11, sq0Var9, sq0Var10, i60, i61, i62, i63, i9);
                                iD2 = rb2Var6.d() + iMax2;
                                int iMax5 = Math.max(i65, rb2Var6.c());
                                if (i64 > 0) {
                                    iD2 += tb2Var.P0;
                                }
                                i65 = iMax5;
                                iMax2 = iD2;
                                sq0Var8 = sq0Var23;
                                i60 = 0;
                            }
                        }
                        iArr2[0] = iMax2;
                        iArr2[1] = i65;
                    }
                    c2 = c3;
                }
                c = 0;
                i21 = iArr2[c] + i3 + i4;
                i22 = iArr2[c2] + i5 + i6;
                if (mode != 1073741824) {
                    if (mode == Integer.MIN_VALUE) {
                        size3 = Math.min(i21, size3);
                    } else if (mode == 0) {
                        size3 = i21;
                    } else {
                        size3 = 0;
                    }
                }
                if (mode2 == 1073741824) {
                    iMin = i18;
                } else if (mode2 == Integer.MIN_VALUE) {
                    iMin = Math.min(i22, i18);
                } else if (mode2 == 0) {
                    iMin = i22;
                } else {
                    iMin = 0;
                }
                tb2Var.z0 = size3;
                tb2Var.A0 = iMin;
                tb2Var.O(size3);
                tb2Var.L(iMin);
                if (((zr2) tb2Var).r0 > 0) {
                    z = c2;
                } else {
                    z = 0;
                }
                tb2Var.y0 = z;
            } else {
                i6 = i6;
                iArr2 = iArr;
                i18 = size4;
                i3 = i3;
                i4 = i4;
                i5 = i14;
                i23 = i15;
                or0VarArr4 = or0VarArr2;
                i24 = tb2Var.V0;
                if (i23 != 0) {
                    arrayList.clear();
                    rb2Var2 = new rb2(tb2Var, i24, ((or0) tb2Var).I, ((or0) tb2Var).J, ((or0) tb2Var).K, ((or0) tb2Var).L, i9);
                    arrayList.add(rb2Var2);
                    if (i24 == 0) {
                        i36 = 0;
                        i26 = 0;
                        i37 = 0;
                        while (i36 < i23) {
                            or0Var2 = or0VarArr4[i36];
                            iU = tb2Var.U(or0Var2, i9);
                            if (or0Var2.p0[0] == 3) {
                                i26++;
                            }
                            int i815 = i26;
                            if (i37 != i9) {
                            }
                            if (!z4) {
                                z4 = true;
                            }
                            if (z4) {
                                rb2Var2 = new rb2(tb2Var, i24, ((or0) tb2Var).I, ((or0) tb2Var).J, ((or0) tb2Var).K, ((or0) tb2Var).L, i9);
                                rb2Var2.n = i36;
                                arrayList.add(rb2Var2);
                            } else {
                                if (i36 > 0) {
                                    i37 = tb2Var.P0 + iU + i37;
                                }
                                rb2Var2.a(or0Var2);
                                i36++;
                                i26 = i815;
                            }
                            i37 = iU;
                            rb2Var2.a(or0Var2);
                            i36++;
                            i26 = i815;
                        }
                    } else {
                        i25 = 0;
                        i26 = 0;
                        i27 = 0;
                        while (i25 < i23) {
                            or0Var = or0VarArr4[i25];
                            iT = tb2Var.T(or0Var, i9);
                            if (or0Var.p0[1] == 3) {
                                i26++;
                            }
                            int i816 = i26;
                            if (i27 != i9) {
                            }
                            if (!z2) {
                                z2 = true;
                            }
                            if (z2) {
                                rb2Var2 = new rb2(tb2Var, i24, ((or0) tb2Var).I, ((or0) tb2Var).J, ((or0) tb2Var).K, ((or0) tb2Var).L, i9);
                                rb2Var2.n = i25;
                                arrayList.add(rb2Var2);
                            } else {
                                if (i25 > 0) {
                                    i27 = tb2Var.Q0 + iT + i27;
                                }
                                rb2Var2.a(or0Var);
                                i25++;
                                i26 = i816;
                            }
                            i27 = iT;
                            rb2Var2.a(or0Var);
                            i25++;
                            i26 = i816;
                        }
                    }
                    size = arrayList.size();
                    int i817 = tb2Var.w0;
                    int i818 = tb2Var.s0;
                    int i819 = tb2Var.x0;
                    int i91 = tb2Var.t0;
                    if (iArr3[0] != 2) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (i26 > 0) {
                        while (i35 < size) {
                            rb2Var4 = (rb2) arrayList.get(i35);
                            if (i24 == 0) {
                                rb2Var4.e(i9 - rb2Var4.d());
                            } else {
                                rb2Var4.e(i9 - rb2Var4.c());
                            }
                        }
                    }
                    i29 = i817;
                    i30 = i818;
                    i31 = i819;
                    i32 = i91;
                    sq0Var4 = sq0Var;
                    sq0Var5 = sq0Var2;
                    sq0Var6 = sq0Var3;
                    sq0Var7 = sq0Var15;
                    iMax = 0;
                    i34 = 0;
                    while (i33 < size) {
                        rb2Var3 = (rb2) arrayList.get(i33);
                        if (i24 == 0) {
                            if (i33 < size - 1) {
                                sq0Var6 = ((rb2) arrayList.get(i33 + 1)).b.J;
                                i32 = 0;
                            } else {
                                i32 = tb2Var.t0;
                                sq0Var6 = sq0Var3;
                            }
                            sq0 sq0Var24 = rb2Var3.b.L;
                            rb2Var3.f(i24, sq0Var4, sq0Var7, sq0Var5, sq0Var6, i29, i30, i31, i32, i9);
                            iMax = Math.max(iMax, rb2Var3.d());
                            iC = rb2Var3.c() + i34;
                            if (i33 > 0) {
                                iC += tb2Var.Q0;
                            }
                            i34 = iC;
                            sq0Var7 = sq0Var24;
                            i30 = 0;
                        } else {
                            if (i33 < size - 1) {
                                sq0Var5 = ((rb2) arrayList.get(i33 + 1)).b.I;
                                i31 = 0;
                            } else {
                                i31 = tb2Var.x0;
                                sq0Var5 = sq0Var2;
                            }
                            sq0 sq0Var25 = rb2Var3.b.K;
                            rb2Var3.f(i24, sq0Var4, sq0Var7, sq0Var5, sq0Var6, i29, i30, i31, i32, i9);
                            iD = rb2Var3.d() + iMax;
                            int iMax6 = Math.max(i34, rb2Var3.c());
                            if (i33 > 0) {
                                iD += tb2Var.P0;
                            }
                            i34 = iMax6;
                            iMax = iD;
                            sq0Var4 = sq0Var25;
                            i29 = 0;
                        }
                    }
                    iArr2[0] = iMax;
                    iArr2[1] = i34;
                }
            }
            c2 = 1;
            c = 0;
            i21 = iArr2[c] + i3 + i4;
            i22 = iArr2[c2] + i5 + i6;
            if (mode != 1073741824) {
                if (mode == Integer.MIN_VALUE) {
                    size3 = Math.min(i21, size3);
                } else if (mode == 0) {
                    size3 = i21;
                } else {
                    size3 = 0;
                }
            }
            if (mode2 == 1073741824) {
                iMin = i18;
            } else if (mode2 == Integer.MIN_VALUE) {
                iMin = Math.min(i22, i18);
            } else if (mode2 == 0) {
                iMin = i22;
            } else {
                iMin = 0;
            }
            tb2Var.z0 = size3;
            tb2Var.A0 = iMin;
            tb2Var.O(size3);
            tb2Var.L(iMin);
            if (((zr2) tb2Var).r0 > 0) {
                z = c2;
            } else {
                z = 0;
            }
            tb2Var.y0 = z;
        }
        setMeasuredDimension(tb2Var.z0, tb2Var.A0);
    }

    @Override // defpackage.xq0, android.view.View
    public final void onMeasure(int i, int i2) {
        j(this.G, i, i2);
    }

    public void setFirstHorizontalBias(float f) {
        this.G.L0 = f;
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i) {
        this.G.F0 = i;
        requestLayout();
    }

    public void setFirstVerticalBias(float f) {
        this.G.M0 = f;
        requestLayout();
    }

    public void setFirstVerticalStyle(int i) {
        this.G.G0 = i;
        requestLayout();
    }

    public void setHorizontalAlign(int i) {
        this.G.R0 = i;
        requestLayout();
    }

    public void setHorizontalBias(float f) {
        this.G.J0 = f;
        requestLayout();
    }

    public void setHorizontalGap(int i) {
        this.G.P0 = i;
        requestLayout();
    }

    public void setHorizontalStyle(int i) {
        this.G.D0 = i;
        requestLayout();
    }

    public void setLastHorizontalBias(float f) {
        this.G.N0 = f;
        requestLayout();
    }

    public void setLastHorizontalStyle(int i) {
        this.G.H0 = i;
        requestLayout();
    }

    public void setLastVerticalBias(float f) {
        this.G.O0 = f;
        requestLayout();
    }

    public void setLastVerticalStyle(int i) {
        this.G.I0 = i;
        requestLayout();
    }

    public void setMaxElementsWrap(int i) {
        this.G.U0 = i;
        requestLayout();
    }

    public void setOrientation(int i) {
        this.G.V0 = i;
        requestLayout();
    }

    public void setPadding(int i) {
        tb2 tb2Var = this.G;
        tb2Var.s0 = i;
        tb2Var.t0 = i;
        tb2Var.u0 = i;
        tb2Var.v0 = i;
        requestLayout();
    }

    public void setPaddingBottom(int i) {
        this.G.t0 = i;
        requestLayout();
    }

    public void setPaddingLeft(int i) {
        this.G.w0 = i;
        requestLayout();
    }

    public void setPaddingRight(int i) {
        this.G.x0 = i;
        requestLayout();
    }

    public void setPaddingTop(int i) {
        this.G.s0 = i;
        requestLayout();
    }

    public void setVerticalAlign(int i) {
        this.G.S0 = i;
        requestLayout();
    }

    public void setVerticalBias(float f) {
        this.G.K0 = f;
        requestLayout();
    }

    public void setVerticalGap(int i) {
        this.G.Q0 = i;
        requestLayout();
    }

    public void setVerticalStyle(int i) {
        this.G.E0 = i;
        requestLayout();
    }

    public void setWrapMode(int i) {
        this.G.T0 = i;
        requestLayout();
    }

    public Flow(Context context) {
        super(context);
    }

    public Flow(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.x = new int[32];
        this.D = new HashMap();
        this.z = context;
        g(attributeSet);
    }
}
