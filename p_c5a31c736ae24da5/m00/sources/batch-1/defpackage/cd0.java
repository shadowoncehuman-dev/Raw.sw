package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.text.BidiFormatter;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class cd0 extends View implements a37 {
    public float A;
    public dd0 B;
    public float C;
    public final ArrayList x;
    public List y;
    public int z;

    public cd0(Context context, int i) {
        super(context, null);
        this.x = new ArrayList();
        this.y = Collections.EMPTY_LIST;
        this.z = 0;
        this.A = 0.0533f;
        this.B = dd0.g;
        this.C = 0.08f;
    }

    @Override // defpackage.a37
    public final void a(List list, dd0 dd0Var, float f, int i, float f2) {
        this.y = list;
        this.B = dd0Var;
        this.A = f;
        this.z = i;
        this.C = f2;
        while (true) {
            ArrayList arrayList = this.x;
            if (arrayList.size() >= list.size()) {
                invalidate();
                return;
            }
            arrayList.add(new s27(getContext()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:258:0x05f9 */
    /* JADX WARN: Code duplicated, block: B:260:0x05fc */
    /* JADX WARN: Code duplicated, block: B:262:0x05ff */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v21, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v8, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v19, types: [qi2] */
    /* JADX WARN: Type inference failed for: r7v6, types: [qi2] */
    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        int i2;
        Object[] objArr;
        int[] iArr;
        Spanned spanned;
        int[] iArr2;
        List listY;
        int i3;
        int i4;
        int i5;
        int i6;
        float f2;
        int i7;
        float f3;
        int i8;
        int iMax;
        int iMin;
        int iRound;
        int i9;
        cd0 cd0Var = this;
        Canvas canvas2 = canvas;
        List list = cd0Var.y;
        if (list.isEmpty()) {
            return;
        }
        int height = cd0Var.getHeight();
        int paddingLeft = cd0Var.getPaddingLeft();
        int paddingTop = cd0Var.getPaddingTop();
        int width = cd0Var.getWidth() - cd0Var.getPaddingRight();
        int paddingBottom = height - cd0Var.getPaddingBottom();
        if (paddingBottom <= paddingTop || width <= paddingLeft) {
            return;
        }
        int i10 = paddingBottom - paddingTop;
        float fB = l70.B(cd0Var.z, cd0Var.A, height, i10);
        float f4 = 0.0f;
        if (fB <= 0.0f) {
            return;
        }
        int size = list.size();
        int i11 = 0;
        while (i11 < size) {
            ly0 ly0VarA = (ly0) list.get(i11);
            float f5 = f4;
            if (ly0VarA.p != Integer.MIN_VALUE) {
                ky0 ky0VarA = ly0VarA.a();
                ky0VarA.h = -3.4028235E38f;
                ky0VarA.i = Integer.MIN_VALUE;
                ky0VarA.c = null;
                int i12 = ly0VarA.f;
                float f6 = ly0VarA.e;
                if (i12 == 0) {
                    ky0VarA.e = 1.0f - f6;
                    i9 = 0;
                    ky0VarA.f = 0;
                } else {
                    i9 = 0;
                    ky0VarA.e = (-f6) - 1.0f;
                    ky0VarA.f = 1;
                }
                int i13 = ly0VarA.g;
                if (i13 == 0) {
                    ky0VarA.g = 2;
                } else if (i13 == 2) {
                    ky0VarA.g = i9;
                }
                ly0VarA = ky0VarA.a();
            }
            float fB2 = l70.B(ly0VarA.n, ly0VarA.o, height, i10);
            s27 s27Var = (s27) cd0Var.x.get(i11);
            dd0 dd0Var = cd0Var.B;
            List list2 = list;
            float f7 = cd0Var.C;
            TextPaint textPaint = s27Var.f;
            int i14 = height;
            Bitmap bitmap = ly0VarA.d;
            int i15 = i10;
            float f8 = ly0VarA.k;
            int i16 = size;
            float f9 = ly0VarA.j;
            int i17 = i11;
            int i18 = ly0VarA.i;
            float f10 = ly0VarA.h;
            int i19 = ly0VarA.g;
            fB = fB;
            int i20 = ly0VarA.f;
            float f11 = ly0VarA.e;
            Layout.Alignment alignment = ly0VarA.b;
            ?? spannableStringBuilder = ly0VarA.a;
            boolean z = bitmap == null;
            if (z) {
                if (TextUtils.isEmpty(spannableStringBuilder)) {
                    i6 = paddingBottom;
                } else {
                    f = f10;
                    i = ly0VarA.l ? ly0VarA.m : dd0Var.c;
                }
                i11 = i17 + 1;
                cd0Var = this;
                paddingBottom = i6;
                f4 = f5;
                list = list2;
                height = i14;
                i10 = i15;
                size = i16;
                fB = fB;
            } else {
                f = f10;
                i = -16777216;
            }
            ?? r14 = s27Var.i;
            if ((r14 == spannableStringBuilder || (r14 != 0 && r14.equals(spannableStringBuilder))) && Objects.equals(s27Var.j, alignment) && s27Var.k == bitmap && s27Var.l == f11 && s27Var.m == i20) {
                i2 = i19;
                if (Integer.valueOf(s27Var.n).equals(Integer.valueOf(i2)) && s27Var.o == f && Integer.valueOf(s27Var.p).equals(Integer.valueOf(i18)) && s27Var.q == f9 && s27Var.r == f8 && s27Var.s == dd0Var.a && s27Var.t == dd0Var.b && s27Var.u == i && s27Var.w == dd0Var.d && s27Var.v == dd0Var.e && Objects.equals(textPaint.getTypeface(), dd0Var.f) && s27Var.x == fB && s27Var.y == fB2 && s27Var.z == f7 && s27Var.A == paddingLeft && s27Var.B == paddingTop && s27Var.C == width && s27Var.D == paddingBottom) {
                    s27Var.a(canvas2, z);
                    i6 = paddingBottom;
                }
                i11 = i17 + 1;
                cd0Var = this;
                paddingBottom = i6;
                f4 = f5;
                list = list2;
                height = i14;
                i10 = i15;
                size = i16;
                fB = fB;
            } else {
                i2 = i19;
            }
            qi2 qi2Var = sz.a;
            if (spannableStringBuilder == 0) {
                i4 = width;
                paddingBottom = paddingBottom;
                z = z;
            } else {
                int length = spannableStringBuilder.length();
                int iCharCount = 0;
                while (true) {
                    if (iCharCount < length) {
                        int iCodePointAt = Character.codePointAt((CharSequence) spannableStringBuilder, iCharCount);
                        int i21 = length;
                        byte directionality = Character.getDirectionality(iCodePointAt);
                        int i22 = iCharCount;
                        if (directionality == 1 || directionality == 2 || directionality == 16 || directionality == 17) {
                            BidiFormatter bidiFormatter = BidiFormatter.getInstance();
                            if (spannableStringBuilder instanceof Spanned) {
                                spanned = (Spanned) spannableStringBuilder;
                                Object[] spans = spanned.getSpans(0, spannableStringBuilder.length(), Object.class);
                                int[] iArr3 = new int[spans.length];
                                iArr = new int[spans.length];
                                Arrays.fill(iArr3, -1);
                                Arrays.fill(iArr, -1);
                                objArr = spans;
                                iArr2 = iArr3;
                            } else {
                                objArr = null;
                                iArr = null;
                                spanned = null;
                                iArr2 = null;
                            }
                            int[] iArr4 = iArr;
                            if (spannableStringBuilder.toString().contains("\r\n")) {
                                listY = sz.b.Y(spannableStringBuilder);
                                i3 = 2;
                            } else {
                                listY = sz.a.Y(spannableStringBuilder);
                                i3 = 1;
                            }
                            List<String> list3 = listY;
                            ArrayList arrayList = new ArrayList(list3.size());
                            int i23 = 0;
                            int i24 = 0;
                            for (String str : list3) {
                                int i25 = i3;
                                int i26 = width;
                                String strUnicodeWrap = bidiFormatter.unicodeWrap(str, TextDirectionHeuristics.LTR);
                                if (objArr != null) {
                                    spanned.getClass();
                                    iArr2.getClass();
                                    iArr4.getClass();
                                    int length2 = strUnicodeWrap.length() - str.length();
                                    if (length2 > 0) {
                                        i24++;
                                    }
                                    for (int i27 = 0; i27 < objArr.length; i27 = i5 + 1) {
                                        if (iArr2[i27] >= 0 || spanned.getSpanStart(objArr[i27]) < i23) {
                                            i5 = i27;
                                        } else {
                                            i5 = i27;
                                            if (spanned.getSpanStart(objArr[i27]) < str.length() + i23) {
                                                iArr2[i5] = i24;
                                            }
                                        }
                                        if (iArr4[i5] < 0 && spanned.getSpanEnd(objArr[i5]) - 1 >= i23 && spanned.getSpanEnd(objArr[i5]) - 1 < str.length() + i23) {
                                            iArr4[i5] = i24;
                                        }
                                    }
                                    int length3 = str.length() + i25 + i23;
                                    if (length2 > 0) {
                                        i24++;
                                    }
                                    i23 = length3;
                                }
                                arrayList.add(strUnicodeWrap);
                                width = i26;
                                i3 = i25;
                                bidiFormatter = bidiFormatter;
                            }
                            i4 = width;
                            spannableStringBuilder = new SpannableStringBuilder(sz.c.b(arrayList));
                            if (objArr != null) {
                                spanned.getClass();
                                iArr2.getClass();
                                iArr4.getClass();
                                int i28 = 0;
                                while (i28 < objArr.length) {
                                    int spanStart = spanned.getSpanStart(objArr[i28]) + iArr2[i28];
                                    int spanEnd = spanned.getSpanEnd(objArr[i28]) + iArr4[i28];
                                    int spanFlags = spanned.getSpanFlags(objArr[i28]);
                                    Object[] objArr2 = objArr;
                                    if (spanStart < 0 || spanStart >= spannableStringBuilder.length() || spanEnd < 0 || spanEnd > spannableStringBuilder.length()) {
                                        StringBuilder sbN = dr0.n(spanStart, "Span out of bounds: start=", spanEnd, ",end=", ",len=");
                                        sbN.append(spannableStringBuilder.length());
                                        q40.I("BidiUtils", sbN.toString());
                                    } else {
                                        spannableStringBuilder.setSpan(objArr2[i28], spanStart, spanEnd, spanFlags);
                                    }
                                    i28++;
                                    objArr = objArr2;
                                }
                            }
                        } else {
                            iCharCount = Character.charCount(iCodePointAt) + i22;
                            length = i21;
                        }
                    } else {
                        i4 = width;
                        paddingBottom = paddingBottom;
                        z = z;
                    }
                }
            }
            s27Var.i = spannableStringBuilder;
            s27Var.j = alignment;
            s27Var.k = bitmap;
            s27Var.l = f11;
            s27Var.m = i20;
            s27Var.n = i2;
            s27Var.o = f;
            s27Var.p = i18;
            s27Var.q = f9;
            s27Var.r = f8;
            s27Var.s = dd0Var.a;
            s27Var.t = dd0Var.b;
            s27Var.u = i;
            s27Var.w = dd0Var.d;
            s27Var.v = dd0Var.e;
            textPaint.setTypeface(dd0Var.f);
            s27Var.x = fB;
            s27Var.y = fB2;
            s27Var.z = f7;
            s27Var.A = paddingLeft;
            s27Var.B = paddingTop;
            width = i4;
            s27Var.C = width;
            i6 = paddingBottom;
            s27Var.D = i6;
            if (z) {
                s27Var.i.getClass();
                CharSequence charSequence = s27Var.i;
                SpannableStringBuilder spannableStringBuilder2 = charSequence instanceof SpannableStringBuilder ? (SpannableStringBuilder) charSequence : new SpannableStringBuilder(s27Var.i);
                int i29 = s27Var.C - s27Var.A;
                int i30 = s27Var.D - s27Var.B;
                textPaint.setTextSize(s27Var.x);
                int i31 = (int) ((s27Var.x * 0.125f) + 0.5f);
                int i32 = i31 * 2;
                int i33 = i29 - i32;
                float f12 = s27Var.q;
                if (f12 != -3.4028235E38f) {
                    i33 = (int) (i33 * f12);
                }
                int i34 = i33;
                if (i34 <= 0) {
                    q40.I("SubtitlePainter", "Skipped drawing subtitle cue (insufficient space)");
                    fB = fB;
                } else {
                    if (s27Var.y > f5) {
                        i8 = 0;
                        spannableStringBuilder2.setSpan(new AbsoluteSizeSpan((int) s27Var.y), 0, spannableStringBuilder2.length(), 16711680);
                    } else {
                        i8 = 0;
                    }
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(spannableStringBuilder2);
                    if (s27Var.w == 1) {
                        ForegroundColorSpan[] foregroundColorSpanArr = (ForegroundColorSpan[]) spannableStringBuilder3.getSpans(i8, spannableStringBuilder3.length(), ForegroundColorSpan.class);
                        int i35 = 0;
                        for (int length4 = foregroundColorSpanArr.length; i35 < length4; length4 = length4) {
                            spannableStringBuilder3.removeSpan(foregroundColorSpanArr[i35]);
                            i35++;
                        }
                    }
                    if (Color.alpha(s27Var.t) > 0) {
                        int i36 = s27Var.w;
                        if (i36 == 0 || i36 == 2) {
                            spannableStringBuilder2.setSpan(new BackgroundColorSpan(s27Var.t), 0, spannableStringBuilder2.length(), 16711680);
                        } else {
                            spannableStringBuilder3.setSpan(new BackgroundColorSpan(s27Var.t), 0, spannableStringBuilder3.length(), 16711680);
                        }
                    }
                    Layout.Alignment alignment2 = s27Var.j;
                    if (alignment2 == null) {
                        alignment2 = Layout.Alignment.ALIGN_CENTER;
                    }
                    Layout.Alignment alignment3 = alignment2;
                    SpannableStringBuilder spannableStringBuilder4 = spannableStringBuilder2;
                    StaticLayout staticLayout = new StaticLayout(spannableStringBuilder4, textPaint, i34, alignment3, s27Var.d, s27Var.e, true);
                    s27Var.E = staticLayout;
                    int height2 = staticLayout.getHeight();
                    int i37 = 0;
                    int iMax2 = 0;
                    for (int lineCount = s27Var.E.getLineCount(); i37 < lineCount; lineCount = lineCount) {
                        iMax2 = Math.max((int) Math.ceil(s27Var.E.getLineWidth(i37)), iMax2);
                        i37++;
                        height2 = height2;
                    }
                    int i38 = height2;
                    int i39 = ((s27Var.q == -3.4028235E38f || iMax2 >= i34) ? iMax2 : i34) + i32;
                    float f13 = s27Var.o;
                    if (f13 != -3.4028235E38f) {
                        int iRound2 = Math.round(i29 * f13);
                        int i40 = s27Var.A;
                        int i41 = iRound2 + i40;
                        int i42 = s27Var.p;
                        if (i42 == 1) {
                            i41 = ((i41 * 2) - i39) / 2;
                        } else if (i42 == 2) {
                            i41 -= i39;
                        }
                        iMax = Math.max(i41, i40);
                        iMin = Math.min(iMax + i39, s27Var.C);
                    } else {
                        iMax = s27Var.A + ((i29 - i39) / 2);
                        iMin = iMax + i39;
                    }
                    int i43 = iMin - iMax;
                    if (i43 <= 0) {
                        q40.I("SubtitlePainter", "Skipped drawing subtitle cue (invalid horizontal positioning)");
                    } else {
                        float f14 = s27Var.l;
                        if (f14 != -3.4028235E38f) {
                            if (s27Var.m == 0) {
                                iRound = Math.round(i30 * f14) + s27Var.B;
                                int i44 = s27Var.n;
                                if (i44 == 2) {
                                    iRound -= i38;
                                } else if (i44 == 1) {
                                    iRound = ((iRound * 2) - i38) / 2;
                                }
                            } else {
                                int lineBottom = s27Var.E.getLineBottom(0) - s27Var.E.getLineTop(0);
                                float f15 = s27Var.l;
                                iRound = f15 >= f5 ? Math.round(f15 * lineBottom) + s27Var.B : (Math.round((f15 + 1.0f) * lineBottom) + s27Var.D) - i38;
                            }
                            int i45 = iRound + i38;
                            int i46 = s27Var.D;
                            if (i45 > i46) {
                                iRound = i46 - i38;
                            } else {
                                int i47 = s27Var.B;
                                if (iRound < i47) {
                                    iRound = i47;
                                }
                            }
                        } else {
                            iRound = (s27Var.D - i38) - ((int) (i30 * s27Var.z));
                        }
                        s27Var.E = new StaticLayout(spannableStringBuilder4, textPaint, i43, alignment3, s27Var.d, s27Var.e, true);
                        s27Var.F = new StaticLayout(spannableStringBuilder3, textPaint, i43, alignment3, s27Var.d, s27Var.e, true);
                        s27Var.G = iMax;
                        s27Var.H = iRound;
                        s27Var.I = i31;
                    }
                }
            } else {
                fB = fB;
                s27Var.k.getClass();
                Bitmap bitmap2 = s27Var.k;
                int i48 = s27Var.C;
                int i49 = s27Var.A;
                int i50 = s27Var.D;
                int i51 = s27Var.B;
                float f16 = i48 - i49;
                float f17 = (s27Var.o * f16) + i49;
                float f18 = i50 - i51;
                float f19 = (s27Var.l * f18) + i51;
                int iRound3 = Math.round(f16 * s27Var.q);
                float f20 = s27Var.r;
                int iRound4 = f20 != -3.4028235E38f ? Math.round(f18 * f20) : Math.round((bitmap2.getHeight() / bitmap2.getWidth()) * iRound3);
                int i52 = s27Var.p;
                if (i52 == 2) {
                    f2 = iRound3;
                } else {
                    if (i52 == 1) {
                        f2 = iRound3 / 2;
                    }
                    int iRound5 = Math.round(f17);
                    i7 = s27Var.n;
                    if (i7 == 2) {
                        f3 = iRound4;
                    } else {
                        if (i7 == 1) {
                            f3 = iRound4 / 2;
                        }
                        int iRound6 = Math.round(f19);
                        s27Var.J = new Rect(iRound5, iRound6, iRound3 + iRound5, iRound4 + iRound6);
                    }
                    f19 -= f3;
                    int iRound7 = Math.round(f19);
                    s27Var.J = new Rect(iRound5, iRound7, iRound3 + iRound5, iRound4 + iRound7);
                }
                f17 -= f2;
                int iRound8 = Math.round(f17);
                i7 = s27Var.n;
                if (i7 == 2) {
                    f3 = iRound4;
                } else {
                    if (i7 == 1) {
                        f3 = iRound4 / 2;
                    }
                    int iRound9 = Math.round(f19);
                    s27Var.J = new Rect(iRound8, iRound9, iRound3 + iRound8, iRound4 + iRound9);
                }
                f19 -= f3;
                int iRound10 = Math.round(f19);
                s27Var.J = new Rect(iRound8, iRound10, iRound3 + iRound8, iRound4 + iRound10);
            }
            canvas2 = canvas;
            s27Var.a(canvas2, z);
            i11 = i17 + 1;
            cd0Var = this;
            paddingBottom = i6;
            f4 = f5;
            list = list2;
            height = i14;
            i10 = i15;
            size = i16;
            fB = fB;
        }
    }
}
