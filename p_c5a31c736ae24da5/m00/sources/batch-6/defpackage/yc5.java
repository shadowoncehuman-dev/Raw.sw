package defpackage;

import android.opengl.GLES20;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yc5 {
    public static final float[] i = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};
    public static final float[] j = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};
    public static final float[] k = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public Object g;
    public Object h;

    public yc5(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2) {
        this.h = constraintLayout;
        this.g = constraintLayout2;
    }

    public static boolean b(int i2, int i3, int i4) {
        if (i2 == i3) {
            return true;
        }
        int mode = View.MeasureSpec.getMode(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        if (mode2 == 1073741824) {
            return (mode == Integer.MIN_VALUE || mode == 0) && i4 == size;
        }
        return false;
    }

    public static boolean c(xc5 xc5Var) {
        wc5 wc5Var = xc5Var.a;
        wc5 wc5Var2 = xc5Var.b;
        z40[] z40VarArr = wc5Var.a;
        if (z40VarArr.length == 1 && z40VarArr[0].a == 0) {
            z40[] z40VarArr2 = wc5Var2.a;
            if (z40VarArr2.length == 1 && z40VarArr2[0].a == 0) {
                return true;
            }
        }
        return false;
    }

    public void a() {
        try {
            wd7 wd7Var = new wd7("uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n", "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n");
            this.h = wd7Var;
            this.b = GLES20.glGetUniformLocation(wd7Var.y, "uMvpMatrix");
            this.c = GLES20.glGetUniformLocation(((wd7) this.h).y, "uTexMatrix");
            this.d = ((wd7) this.h).s("aPosition");
            this.e = ((wd7) this.h).s("aTexCoords");
            this.f = GLES20.glGetUniformLocation(((wd7) this.h).y, "uTexture");
        } catch (qn2 e) {
            q40.m("ProjectionRenderer", "Failed to initialize the program", e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x019a */
    /* JADX WARN: Code duplicated, block: B:111:0x019c */
    /* JADX WARN: Code duplicated, block: B:113:0x019f */
    /* JADX WARN: Code duplicated, block: B:114:0x01a1 */
    /* JADX WARN: Code duplicated, block: B:120:0x01ab */
    /* JADX WARN: Code duplicated, block: B:125:0x01b3 */
    /* JADX WARN: Code duplicated, block: B:131:0x01bf */
    /* JADX WARN: Code duplicated, block: B:136:0x01ca */
    /* JADX WARN: Code duplicated, block: B:138:0x01cd */
    /* JADX WARN: Code duplicated, block: B:139:0x01ce */
    /* JADX WARN: Code duplicated, block: B:151:0x01f0 */
    /* JADX WARN: Code duplicated, block: B:153:0x01f4 */
    /* JADX WARN: Code duplicated, block: B:156:0x0202 */
    /* JADX WARN: Code duplicated, block: B:159:0x021c */
    /* JADX WARN: Code duplicated, block: B:160:0x0221 */
    /* JADX WARN: Code duplicated, block: B:163:0x0226 */
    /* JADX WARN: Code duplicated, block: B:166:0x022e */
    /* JADX WARN: Code duplicated, block: B:168:0x0235 */
    /* JADX WARN: Code duplicated, block: B:171:0x023b */
    /* JADX WARN: Code duplicated, block: B:174:0x0248 */
    /* JADX WARN: Code duplicated, block: B:176:0x024c */
    /* JADX WARN: Code duplicated, block: B:178:0x0256 */
    /* JADX WARN: Code duplicated, block: B:179:0x0258 */
    /* JADX WARN: Code duplicated, block: B:182:0x0263 */
    /* JADX WARN: Code duplicated, block: B:186:0x026a */
    /* JADX WARN: Code duplicated, block: B:188:0x026e */
    /* JADX WARN: Code duplicated, block: B:190:0x0274 */
    /* JADX WARN: Code duplicated, block: B:191:0x0279 */
    /* JADX WARN: Code duplicated, block: B:194:0x0296 */
    /* JADX WARN: Code duplicated, block: B:195:0x0298 */
    /* JADX WARN: Code duplicated, block: B:202:0x02a4 */
    /* JADX WARN: Code duplicated, block: B:205:0x02ab */
    /* JADX WARN: Code duplicated, block: B:51:0x00b6 */
    /* JADX WARN: Code duplicated, block: B:53:0x00b9 */
    /* JADX WARN: Code duplicated, block: B:55:0x00bc */
    /* JADX WARN: Code duplicated, block: B:57:0x00bf */
    /* JADX WARN: Code duplicated, block: B:58:0x00c2 */
    /* JADX WARN: Code duplicated, block: B:60:0x00c6 */
    /* JADX WARN: Code duplicated, block: B:61:0x00cb */
    /* JADX WARN: Code duplicated, block: B:63:0x00ce */
    /* JADX WARN: Code duplicated, block: B:65:0x00da */
    /* JADX WARN: Code duplicated, block: B:67:0x00e6 */
    /* JADX WARN: Code duplicated, block: B:68:0x00e8 */
    /* JADX WARN: Code duplicated, block: B:72:0x00f0 */
    /* JADX WARN: Code duplicated, block: B:74:0x00fa */
    /* JADX WARN: Code duplicated, block: B:75:0x00fc */
    /* JADX WARN: Code duplicated, block: B:78:0x0101 */
    /* JADX WARN: Code duplicated, block: B:83:0x010d */
    /* JADX WARN: Code duplicated, block: B:84:0x0118 */
    /* JADX WARN: Code duplicated, block: B:85:0x0122 */
    public void d(or0 or0Var, gz gzVar) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        int iY;
        int iMakeMeasureSpec3;
        pr0 pr0Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        zq0 zq0Var;
        int i2;
        int measuredWidth;
        int measuredHeight;
        int i3;
        int iMin;
        int i4;
        int i5;
        int iMin2;
        int i6;
        int i7;
        int iMakeMeasureSpec4;
        boolean z7;
        int baseline;
        int i8;
        boolean z8;
        boolean z9;
        boolean z10;
        int i9;
        boolean z11;
        int i10;
        ConstraintLayout constraintLayout = (ConstraintLayout) this.h;
        if (or0Var == null) {
            return;
        }
        sq0 sq0Var = or0Var.K;
        sq0 sq0Var2 = or0Var.I;
        if (or0Var.g0 == 8) {
            gzVar.e = 0;
            gzVar.f = 0;
            gzVar.g = 0;
            return;
        }
        if (or0Var.T == null) {
            return;
        }
        do6 do6Var = ConstraintLayout.M;
        int i11 = gzVar.a;
        int i12 = gzVar.b;
        int i13 = gzVar.c;
        int i14 = gzVar.d;
        int i15 = this.a + this.b;
        int i16 = this.c;
        View view = or0Var.f0;
        int iY2 = bv0.y(i11);
        if (iY2 == 0) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i13, 1073741824);
        } else {
            if (iY2 != 1) {
                if (iY2 == 2) {
                    iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.e, i16, -2);
                    boolean z12 = or0Var.r == 1;
                    int i17 = gzVar.j;
                    if (i17 == 1 || i17 == 2) {
                        boolean z13 = view.getMeasuredHeight() == or0Var.k();
                        if (gzVar.j == 2 || !z12 || ((z12 && z13) || or0Var.A())) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(or0Var.q(), 1073741824);
                        }
                    }
                } else if (iY2 != 3) {
                    iMakeMeasureSpec2 = 0;
                } else {
                    int i18 = this.e;
                    int i19 = sq0Var2 != null ? sq0Var2.g : 0;
                    if (sq0Var != null) {
                        i19 += sq0Var.g;
                    }
                    iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i18, i16 + i19, -1);
                }
                iY = bv0.y(i12);
                if (iY != 0) {
                    iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i14, 1073741824);
                } else if (iY != 1) {
                    iMakeMeasureSpec3 = ViewGroup.getChildMeasureSpec(this.f, i15, -2);
                } else if (iY != 2) {
                    iMakeMeasureSpec3 = ViewGroup.getChildMeasureSpec(this.f, i15, -2);
                    if (or0Var.s == 1) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    i9 = gzVar.j;
                    if (i9 != 1 || i9 == 2) {
                        if (view.getMeasuredWidth() == or0Var.q()) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (gzVar.j != 2 || !z10 || ((z10 && z11) || or0Var.B())) {
                            iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(or0Var.k(), 1073741824);
                        }
                    }
                } else if (iY != 3) {
                    iMakeMeasureSpec3 = 0;
                } else {
                    int i20 = this.f;
                    if (sq0Var2 != null) {
                        i10 = or0Var.J.g;
                    } else {
                        i10 = 0;
                    }
                    if (sq0Var != null) {
                        i10 += or0Var.L.g;
                    }
                    iMakeMeasureSpec3 = ViewGroup.getChildMeasureSpec(i20, i15 + i10, -1);
                }
                pr0Var = (pr0) or0Var.T;
                if (pr0Var == null && tn2.h(constraintLayout.F, 256) && view.getMeasuredWidth() == or0Var.q() && view.getMeasuredWidth() < pr0Var.q() && view.getMeasuredHeight() == or0Var.k() && view.getMeasuredHeight() < pr0Var.k() && view.getBaseline() == or0Var.a0 && !or0Var.z() && b(or0Var.G, iMakeMeasureSpec2, or0Var.q()) && b(or0Var.H, iMakeMeasureSpec3, or0Var.k())) {
                    gzVar.e = or0Var.q();
                    gzVar.f = or0Var.k();
                    gzVar.g = or0Var.a0;
                    return;
                }
                if (i11 == 3) {
                    z = true;
                } else {
                    z = false;
                }
                if (i12 == 3) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i12 != 4 || i12 == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i11 != 4 || i11 == 1) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z || or0Var.W <= 0.0f) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                if (z2 || or0Var.W <= 0.0f) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                if (view == null) {
                    return;
                }
                zq0Var = (zq0) view.getLayoutParams();
                i2 = gzVar.j;
                if (i2 == 1 && i2 != 2 && z && or0Var.r == 0 && z2 && or0Var.s == 0) {
                    z7 = false;
                    baseline = 0;
                    i8 = -1;
                    iMin = 0;
                    iMin2 = 0;
                } else {
                    if ((view instanceof az7) || !(or0Var instanceof tb2)) {
                        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec3);
                    } else {
                        ((az7) view).j((tb2) or0Var, iMakeMeasureSpec2, iMakeMeasureSpec3);
                    }
                    or0Var.G = iMakeMeasureSpec2;
                    or0Var.H = iMakeMeasureSpec3;
                    or0Var.g = false;
                    measuredWidth = view.getMeasuredWidth();
                    measuredHeight = view.getMeasuredHeight();
                    int baseline2 = view.getBaseline();
                    i3 = or0Var.u;
                    if (i3 > 0) {
                        iMin = Math.max(i3, measuredWidth);
                    } else {
                        iMin = measuredWidth;
                    }
                    i4 = or0Var.v;
                    if (i4 > 0) {
                        iMin = Math.min(i4, iMin);
                    }
                    i5 = or0Var.x;
                    if (i5 > 0) {
                        iMin2 = Math.max(i5, measuredHeight);
                    } else {
                        iMin2 = measuredHeight;
                    }
                    i6 = iMakeMeasureSpec3;
                    i7 = or0Var.y;
                    if (i7 > 0) {
                        iMin2 = Math.min(i7, iMin2);
                    }
                    if (!tn2.h(constraintLayout.F, 1)) {
                        if (!z5 && z3) {
                            iMin = (int) ((iMin2 * or0Var.W) + 0.5f);
                        } else if (z6 && z4) {
                            iMin2 = (int) ((iMin / or0Var.W) + 0.5f);
                        }
                    }
                    if (measuredWidth == iMin || measuredHeight != iMin2) {
                        if (measuredWidth != iMin) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                        }
                        if (measuredHeight != iMin2) {
                            iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
                        } else {
                            iMakeMeasureSpec4 = i6;
                        }
                        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec4);
                        or0Var.G = iMakeMeasureSpec2;
                        or0Var.H = iMakeMeasureSpec4;
                        z7 = false;
                        or0Var.g = false;
                        int measuredWidth2 = view.getMeasuredWidth();
                        int measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                        iMin = measuredWidth2;
                        iMin2 = measuredHeight2;
                    } else {
                        baseline = baseline2;
                        z7 = false;
                    }
                    i8 = -1;
                }
                if (baseline != i8) {
                    z8 = true;
                } else {
                    z8 = z7;
                }
                if (iMin == gzVar.c || iMin2 != gzVar.d) {
                    z9 = true;
                } else {
                    z9 = z7;
                }
                gzVar.i = z9;
                if (zq0Var.c0) {
                    z8 = true;
                }
                if (z8 && baseline != -1 && or0Var.a0 != baseline) {
                    gzVar.i = true;
                }
                gzVar.e = iMin;
                gzVar.f = iMin2;
                gzVar.h = z8;
                gzVar.g = baseline;
            }
            iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.e, i16, -2);
        }
        iMakeMeasureSpec2 = iMakeMeasureSpec;
        iY = bv0.y(i12);
        if (iY != 0) {
            iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i14, 1073741824);
        } else if (iY != 1) {
            iMakeMeasureSpec3 = ViewGroup.getChildMeasureSpec(this.f, i15, -2);
        } else if (iY != 2) {
            iMakeMeasureSpec3 = ViewGroup.getChildMeasureSpec(this.f, i15, -2);
            if (or0Var.s == 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            i9 = gzVar.j;
            if (i9 != 1) {
                if (view.getMeasuredWidth() == or0Var.q()) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (gzVar.j != 2) {
                    iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(or0Var.k(), 1073741824);
                } else {
                    iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(or0Var.k(), 1073741824);
                }
            } else {
                if (view.getMeasuredWidth() == or0Var.q()) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (gzVar.j != 2) {
                    iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(or0Var.k(), 1073741824);
                } else {
                    iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(or0Var.k(), 1073741824);
                }
            }
        } else if (iY != 3) {
            iMakeMeasureSpec3 = 0;
        } else {
            int i21 = this.f;
            if (sq0Var2 != null) {
                i10 = or0Var.J.g;
            } else {
                i10 = 0;
            }
            if (sq0Var != null) {
                i10 += or0Var.L.g;
            }
            iMakeMeasureSpec3 = ViewGroup.getChildMeasureSpec(i21, i15 + i10, -1);
        }
        pr0Var = (pr0) or0Var.T;
        if (pr0Var == null) {
        }
        if (i11 == 3) {
            z = true;
        } else {
            z = false;
        }
        if (i12 == 3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i12 != 4) {
            z3 = true;
        } else {
            z3 = true;
        }
        if (i11 != 4) {
            z4 = true;
        } else {
            z4 = true;
        }
        if (z) {
            z5 = false;
        } else {
            z5 = false;
        }
        if (z2) {
            z6 = false;
        } else {
            z6 = false;
        }
        if (view == null) {
            return;
        }
        zq0Var = (zq0) view.getLayoutParams();
        i2 = gzVar.j;
        if (i2 == 1) {
            if (view instanceof az7) {
                view.measure(iMakeMeasureSpec2, iMakeMeasureSpec3);
            } else {
                view.measure(iMakeMeasureSpec2, iMakeMeasureSpec3);
            }
            or0Var.G = iMakeMeasureSpec2;
            or0Var.H = iMakeMeasureSpec3;
            or0Var.g = false;
            measuredWidth = view.getMeasuredWidth();
            measuredHeight = view.getMeasuredHeight();
            int baseline3 = view.getBaseline();
            i3 = or0Var.u;
            if (i3 > 0) {
                iMin = Math.max(i3, measuredWidth);
            } else {
                iMin = measuredWidth;
            }
            i4 = or0Var.v;
            if (i4 > 0) {
                iMin = Math.min(i4, iMin);
            }
            i5 = or0Var.x;
            if (i5 > 0) {
                iMin2 = Math.max(i5, measuredHeight);
            } else {
                iMin2 = measuredHeight;
            }
            i6 = iMakeMeasureSpec3;
            i7 = or0Var.y;
            if (i7 > 0) {
                iMin2 = Math.min(i7, iMin2);
            }
            if (!tn2.h(constraintLayout.F, 1)) {
                if (!z5) {
                    if (z6) {
                        iMin2 = (int) ((iMin / or0Var.W) + 0.5f);
                    }
                } else if (z6) {
                    iMin2 = (int) ((iMin / or0Var.W) + 0.5f);
                }
            }
            if (measuredWidth == iMin) {
                if (measuredWidth != iMin) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                }
                if (measuredHeight != iMin2) {
                    iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
                } else {
                    iMakeMeasureSpec4 = i6;
                }
                view.measure(iMakeMeasureSpec2, iMakeMeasureSpec4);
                or0Var.G = iMakeMeasureSpec2;
                or0Var.H = iMakeMeasureSpec4;
                z7 = false;
                or0Var.g = false;
                int measuredWidth3 = view.getMeasuredWidth();
                int measuredHeight3 = view.getMeasuredHeight();
                baseline = view.getBaseline();
                iMin = measuredWidth3;
                iMin2 = measuredHeight3;
            } else {
                if (measuredWidth != iMin) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                }
                if (measuredHeight != iMin2) {
                    iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
                } else {
                    iMakeMeasureSpec4 = i6;
                }
                view.measure(iMakeMeasureSpec2, iMakeMeasureSpec4);
                or0Var.G = iMakeMeasureSpec2;
                or0Var.H = iMakeMeasureSpec4;
                z7 = false;
                or0Var.g = false;
                int measuredWidth4 = view.getMeasuredWidth();
                int measuredHeight4 = view.getMeasuredHeight();
                baseline = view.getBaseline();
                iMin = measuredWidth4;
                iMin2 = measuredHeight4;
            }
            i8 = -1;
        } else {
            if (view instanceof az7) {
                view.measure(iMakeMeasureSpec2, iMakeMeasureSpec3);
            } else {
                view.measure(iMakeMeasureSpec2, iMakeMeasureSpec3);
            }
            or0Var.G = iMakeMeasureSpec2;
            or0Var.H = iMakeMeasureSpec3;
            or0Var.g = false;
            measuredWidth = view.getMeasuredWidth();
            measuredHeight = view.getMeasuredHeight();
            int baseline4 = view.getBaseline();
            i3 = or0Var.u;
            if (i3 > 0) {
                iMin = Math.max(i3, measuredWidth);
            } else {
                iMin = measuredWidth;
            }
            i4 = or0Var.v;
            if (i4 > 0) {
                iMin = Math.min(i4, iMin);
            }
            i5 = or0Var.x;
            if (i5 > 0) {
                iMin2 = Math.max(i5, measuredHeight);
            } else {
                iMin2 = measuredHeight;
            }
            i6 = iMakeMeasureSpec3;
            i7 = or0Var.y;
            if (i7 > 0) {
                iMin2 = Math.min(i7, iMin2);
            }
            if (!tn2.h(constraintLayout.F, 1)) {
                if (!z5) {
                    if (z6) {
                        iMin2 = (int) ((iMin / or0Var.W) + 0.5f);
                    }
                } else if (z6) {
                    iMin2 = (int) ((iMin / or0Var.W) + 0.5f);
                }
            }
            if (measuredWidth == iMin) {
                if (measuredWidth != iMin) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                }
                if (measuredHeight != iMin2) {
                    iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
                } else {
                    iMakeMeasureSpec4 = i6;
                }
                view.measure(iMakeMeasureSpec2, iMakeMeasureSpec4);
                or0Var.G = iMakeMeasureSpec2;
                or0Var.H = iMakeMeasureSpec4;
                z7 = false;
                or0Var.g = false;
                int measuredWidth5 = view.getMeasuredWidth();
                int measuredHeight5 = view.getMeasuredHeight();
                baseline = view.getBaseline();
                iMin = measuredWidth5;
                iMin2 = measuredHeight5;
            } else {
                if (measuredWidth != iMin) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                }
                if (measuredHeight != iMin2) {
                    iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
                } else {
                    iMakeMeasureSpec4 = i6;
                }
                view.measure(iMakeMeasureSpec2, iMakeMeasureSpec4);
                or0Var.G = iMakeMeasureSpec2;
                or0Var.H = iMakeMeasureSpec4;
                z7 = false;
                or0Var.g = false;
                int measuredWidth6 = view.getMeasuredWidth();
                int measuredHeight6 = view.getMeasuredHeight();
                baseline = view.getBaseline();
                iMin = measuredWidth6;
                iMin2 = measuredHeight6;
            }
            i8 = -1;
        }
        if (baseline != i8) {
            z8 = true;
        } else {
            z8 = z7;
        }
        if (iMin == gzVar.c) {
            z9 = true;
        } else {
            z9 = true;
        }
        gzVar.i = z9;
        if (zq0Var.c0) {
            z8 = true;
        }
        if (z8) {
            gzVar.i = true;
        }
        gzVar.e = iMin;
        gzVar.f = iMin2;
        gzVar.h = z8;
        gzVar.g = baseline;
    }
}
