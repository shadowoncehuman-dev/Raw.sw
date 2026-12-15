package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import expo.modules.notifications.service.NotificationsService;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fk implements ee2 {
    public final /* synthetic */ int a;
    public int b;
    public int c;
    public int d;
    public boolean e;
    public int f;
    public final Object g;
    public final Object h;
    public Object i;
    public Object j;
    public Object k;

    public fk(sk skVar, n21 n21Var) {
        this.a = 0;
        this.b = 0;
        this.c = 8;
        this.i = new int[8];
        this.j = new int[8];
        this.k = new float[8];
        this.d = -1;
        this.f = -1;
        this.e = false;
        this.g = skVar;
        this.h = n21Var;
    }

    public void a(ts6 ts6Var, float f, boolean z) {
        sk skVar = (sk) this.g;
        if (f <= -0.001f || f >= 0.001f) {
            int i = this.d;
            if (i == -1) {
                this.d = 0;
                ((float[]) this.k)[0] = f;
                ((int[]) this.i)[0] = ts6Var.y;
                ((int[]) this.j)[0] = -1;
                ts6Var.H++;
                ts6Var.a(skVar);
                this.b++;
                if (this.e) {
                    return;
                }
                int i2 = this.f + 1;
                this.f = i2;
                int[] iArr = (int[]) this.i;
                if (i2 >= iArr.length) {
                    this.e = true;
                    this.f = iArr.length - 1;
                    return;
                }
                return;
            }
            int i3 = -1;
            for (int i4 = 0; i != -1 && i4 < this.b; i4++) {
                int i5 = ((int[]) this.i)[i];
                int i6 = ts6Var.y;
                if (i5 == i6) {
                    float[] fArr = (float[]) this.k;
                    float f2 = fArr[i] + f;
                    if (f2 > -0.001f && f2 < 0.001f) {
                        f2 = 0.0f;
                    }
                    fArr[i] = f2;
                    if (f2 == 0.0f) {
                        int i7 = this.d;
                        int[] iArr2 = (int[]) this.j;
                        if (i == i7) {
                            this.d = iArr2[i];
                        } else {
                            iArr2[i3] = iArr2[i];
                        }
                        if (z) {
                            ts6Var.b(skVar);
                        }
                        if (this.e) {
                            this.f = i;
                        }
                        ts6Var.H--;
                        this.b--;
                        return;
                    }
                    return;
                }
                if (i5 < i6) {
                    i3 = i;
                }
                i = ((int[]) this.j)[i];
            }
            int length = this.f;
            int i8 = length + 1;
            if (this.e) {
                int[] iArr3 = (int[]) this.i;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i8;
            }
            int[] iArr4 = (int[]) this.i;
            if (length >= iArr4.length && this.b < iArr4.length) {
                int i9 = 0;
                while (true) {
                    int[] iArr5 = (int[]) this.i;
                    if (i9 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i9] == -1) {
                        length = i9;
                        break;
                    }
                    i9++;
                }
            }
            int[] iArr6 = (int[]) this.i;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i10 = this.c * 2;
                this.c = i10;
                this.e = false;
                this.f = length - 1;
                this.k = Arrays.copyOf((float[]) this.k, i10);
                this.i = Arrays.copyOf((int[]) this.i, this.c);
                this.j = Arrays.copyOf((int[]) this.j, this.c);
            }
            ((int[]) this.i)[length] = ts6Var.y;
            ((float[]) this.k)[length] = f;
            int[] iArr7 = (int[]) this.j;
            if (i3 != -1) {
                iArr7[length] = iArr7[i3];
                iArr7[i3] = length;
            } else {
                iArr7[length] = this.d;
                this.d = length;
            }
            ts6Var.H++;
            ts6Var.a(skVar);
            this.b++;
            if (!this.e) {
                this.f++;
            }
            int i11 = this.f;
            int[] iArr8 = (int[]) this.i;
            if (i11 >= iArr8.length) {
                this.e = true;
                this.f = iArr8.length - 1;
            }
        }
    }

    public void b() {
        int i = this.d;
        for (int i2 = 0; i != -1 && i2 < this.b; i2++) {
            ts6 ts6Var = ((ts6[]) ((n21) this.h).z)[((int[]) this.i)[i]];
            if (ts6Var != null) {
                ts6Var.b((sk) this.g);
            }
            i = ((int[]) this.j)[i];
        }
        this.d = -1;
        this.f = -1;
        this.e = false;
        this.b = 0;
    }

    public float c(ts6 ts6Var) {
        int i = this.d;
        for (int i2 = 0; i != -1 && i2 < this.b; i2++) {
            if (((int[]) this.i)[i] == ts6Var.y) {
                return ((float[]) this.k)[i];
            }
            i = ((int[]) this.j)[i];
        }
        return 0.0f;
    }

    public int d() {
        return this.b;
    }

    public ts6 e(int i) {
        int i2 = this.d;
        for (int i3 = 0; i2 != -1 && i3 < this.b; i3++) {
            if (i3 == i) {
                return ((ts6[]) ((n21) this.h).z)[((int[]) this.i)[i2]];
            }
            i2 = ((int[]) this.j)[i2];
        }
        return null;
    }

    public float f(int i) {
        int i2 = this.d;
        for (int i3 = 0; i2 != -1 && i3 < this.b; i3++) {
            if (i3 == i) {
                return ((float[]) this.k)[i2];
            }
            i2 = ((int[]) this.j)[i2];
        }
        return 0.0f;
    }

    public void g(ts6 ts6Var, float f) {
        sk skVar = (sk) this.g;
        if (f == 0.0f) {
            h(ts6Var, true);
            return;
        }
        int i = this.d;
        if (i == -1) {
            this.d = 0;
            ((float[]) this.k)[0] = f;
            ((int[]) this.i)[0] = ts6Var.y;
            ((int[]) this.j)[0] = -1;
            ts6Var.H++;
            ts6Var.a(skVar);
            this.b++;
            if (this.e) {
                return;
            }
            int i2 = this.f + 1;
            this.f = i2;
            int[] iArr = (int[]) this.i;
            if (i2 >= iArr.length) {
                this.e = true;
                this.f = iArr.length - 1;
                return;
            }
            return;
        }
        int i3 = -1;
        for (int i4 = 0; i != -1 && i4 < this.b; i4++) {
            int i5 = ((int[]) this.i)[i];
            int i6 = ts6Var.y;
            if (i5 == i6) {
                ((float[]) this.k)[i] = f;
                return;
            }
            if (i5 < i6) {
                i3 = i;
            }
            i = ((int[]) this.j)[i];
        }
        int length = this.f;
        int i7 = length + 1;
        if (this.e) {
            int[] iArr2 = (int[]) this.i;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i7;
        }
        int[] iArr3 = (int[]) this.i;
        if (length >= iArr3.length && this.b < iArr3.length) {
            int i8 = 0;
            while (true) {
                int[] iArr4 = (int[]) this.i;
                if (i8 >= iArr4.length) {
                    break;
                }
                if (iArr4[i8] == -1) {
                    length = i8;
                    break;
                }
                i8++;
            }
        }
        int[] iArr5 = (int[]) this.i;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i9 = this.c * 2;
            this.c = i9;
            this.e = false;
            this.f = length - 1;
            this.k = Arrays.copyOf((float[]) this.k, i9);
            this.i = Arrays.copyOf((int[]) this.i, this.c);
            this.j = Arrays.copyOf((int[]) this.j, this.c);
        }
        ((int[]) this.i)[length] = ts6Var.y;
        ((float[]) this.k)[length] = f;
        int[] iArr6 = (int[]) this.j;
        if (i3 != -1) {
            iArr6[length] = iArr6[i3];
            iArr6[i3] = length;
        } else {
            iArr6[length] = this.d;
            this.d = length;
        }
        ts6Var.H++;
        ts6Var.a(skVar);
        int i10 = this.b + 1;
        this.b = i10;
        if (!this.e) {
            this.f++;
        }
        int[] iArr7 = (int[]) this.i;
        if (i10 >= iArr7.length) {
            this.e = true;
        }
        if (this.f >= iArr7.length) {
            this.e = true;
            this.f = iArr7.length - 1;
        }
    }

    public float h(ts6 ts6Var, boolean z) {
        int i = this.d;
        if (i == -1) {
            return 0.0f;
        }
        int i2 = 0;
        int i3 = -1;
        while (i != -1 && i2 < this.b) {
            if (((int[]) this.i)[i] == ts6Var.y) {
                int i4 = this.d;
                int[] iArr = (int[]) this.j;
                if (i == i4) {
                    this.d = iArr[i];
                } else {
                    iArr[i3] = iArr[i];
                }
                if (z) {
                    ts6Var.b((sk) this.g);
                }
                ts6Var.H--;
                this.b--;
                ((int[]) this.i)[i] = -1;
                if (this.e) {
                    this.f = i;
                }
                return ((float[]) this.k)[i];
            }
            i2++;
            i3 = i;
            i = ((int[]) this.j)[i];
        }
        return 0.0f;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x014c */
    /* JADX WARN: Code duplicated, block: B:64:0x0153 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v1, types: [int] */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [int] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    public void i() {
        boolean z;
        ?? r3;
        int i;
        View decorView;
        de2 de2Var = (de2) this.h;
        Window window = ((ie2) this.g).getWindow();
        int height = (window == null || (decorView = window.getDecorView()) == null) ? 0 : decorView.getHeight();
        if (height <= 0) {
            return;
        }
        r21 r21Var = (r21) this.k;
        if (r21Var != null) {
            List list = (List) r21Var.x;
            c71 c71Var = (c71) this.j;
            if (c71Var != null) {
                int i2 = this.f;
                int i3 = this.c;
                int i4 = this.d;
                boolean z2 = this.e;
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) c71Var.e;
                c71Var.a = list.size();
                if (height > 0) {
                    if (r21Var.v()) {
                        bottomSheetBehavior.K = true;
                        bottomSheetBehavior.O(true);
                        if (i2 <= 0 || (i = i2 + i3) > height) {
                            i = height;
                        }
                        bottomSheetBehavior.m = i;
                        bottomSheetBehavior.S(3);
                    } else {
                        int size = list.size();
                        if (size == 1) {
                            bottomSheetBehavior.K = true;
                            bottomSheetBehavior.O(true);
                            bottomSheetBehavior.m = r21Var.x(height);
                            bottomSheetBehavior.S(3);
                        } else if (size == 2) {
                            bottomSheetBehavior.K = false;
                            bottomSheetBehavior.O(true);
                            bottomSheetBehavior.R((int) (((Number) list.get(0)).doubleValue() * ((double) height)));
                            bottomSheetBehavior.m = r21Var.x(height);
                            if (z2) {
                                bottomSheetBehavior.S(c71.n(i4, list.size()));
                            }
                        } else {
                            if (size != 3) {
                                a66.m(bv0.g("[RNScreens] Unsupported detent count ", list.size(), "."));
                                return;
                            }
                            bottomSheetBehavior.K = false;
                            bottomSheetBehavior.O(false);
                            double d = height;
                            bottomSheetBehavior.R((int) (((Number) list.get(0)).doubleValue() * d));
                            if (list.size() != 3) {
                                a66.m("[RNScreens] Exactly 3 detents are required for halfExpandedRatio.");
                                return;
                            }
                            bottomSheetBehavior.P((float) (((Number) list.get(1)).doubleValue() / ((Number) list.get(2)).doubleValue()));
                            if (list.size() != 3) {
                                a66.m("[RNScreens] Exactly 3 detents are required for expandedOffsetFromTop.");
                                return;
                            }
                            bottomSheetBehavior.N((int) ((1.0d - ((Number) list.get(2)).doubleValue()) * d));
                            bottomSheetBehavior.m = r21Var.x(height);
                            if (z2) {
                                bottomSheetBehavior.S(c71.n(i4, list.size()));
                            }
                        }
                    }
                    ((FrameLayout) c71Var.c).requestLayout();
                }
                z = false;
            } else {
                z = false;
            }
            this.e = z;
        } else {
            z = false;
        }
        r21 r21Var2 = (r21) this.k;
        int i5 = this.b;
        int i6 = this.c;
        if (r21Var2 != null) {
            int iX = this.f;
            if (r21Var2.v()) {
                if (iX <= 0) {
                    height = (height - i5) - i6;
                    if (height < 0) {
                        r3 = z;
                    }
                } else if (iX <= height) {
                    r3 = iX;
                }
                r3 = height;
            } else {
                int iX2 = i5 - (height - r21Var2.x(height));
                ?? r17 = iX2;
                if (iX2 < 0) {
                    r17 = z;
                }
                iX = (r21Var2.x(height) - r17) - i6;
                if (iX < 0) {
                    r3 = z;
                } else {
                    r3 = iX;
                }
            }
        } else {
            height = (height - i5) - i6;
            if (height < 0) {
                r3 = z;
            } else {
                r3 = height;
            }
        }
        ViewGroup.LayoutParams layoutParams = de2Var.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(-1, (int) r3);
        }
        if (layoutParams.width == -1 && layoutParams.height == r3) {
            return;
        }
        layoutParams.width = -1;
        layoutParams.height = r3;
        de2Var.setLayoutParams(layoutParams);
    }

    public String toString() {
        switch (this.a) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                int i = this.d;
                String string = "";
                for (int i2 = 0; i != -1 && i2 < this.b; i2++) {
                    StringBuilder sbM = bv0.m(string.concat(" -> "));
                    sbM.append(((float[]) this.k)[i]);
                    sbM.append(" : ");
                    StringBuilder sbM2 = bv0.m(sbM.toString());
                    sbM2.append(((ts6[]) ((n21) this.h).z)[((int[]) this.i)[i]]);
                    string = sbM2.toString();
                    i = ((int[]) this.j)[i];
                }
                return string;
            default:
                return super.toString();
        }
    }

    public fk(ie2 ie2Var, de2 de2Var, FrameLayout frameLayout, c71 c71Var) {
        this.a = 1;
        this.g = ie2Var;
        this.h = de2Var;
        this.i = frameLayout;
        this.j = c71Var;
    }
}
