package defpackage;

import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.imageutils.TiffUtil;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.fabric.FabricUIManager;
import com.horcrux.svg.SvgView;
import com.horcrux.svg.VirtualView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class mm2 {
    public static MotionEvent.PointerProperties[] O;
    public static MotionEvent.PointerCoords[] P;
    public static short Q;
    public boolean A;
    public float B;
    public float C;
    public int D;
    public boolean E;
    public om2 F;
    public jx4 G;
    public qj5 H;
    public int I;
    public int J;
    public int K;
    public boolean L;
    public boolean M;
    public boolean N;
    public final int[] a = new int[17];
    public int b;
    public final int[] c;
    public int d;
    public String e;
    public View f;
    public lj5 g;
    public int h;
    public float i;
    public float j;
    public boolean k;
    public boolean l;
    public int m;
    public WritableArray n;
    public WritableArray o;
    public int p;
    public int q;
    public final lm2[] r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public float[] w;
    public short x;
    public float y;
    public float z;

    public mm2() {
        int[] iArr = new int[2];
        for (int i = 0; i < 2; i++) {
            iArr[i] = 0;
        }
        this.c = iArr;
        this.l = true;
        lm2[] lm2VarArr = new lm2[17];
        for (int i2 = 0; i2 < 17; i2++) {
            lm2VarArr[i2] = null;
        }
        this.r = lm2VarArr;
        this.v = true;
        this.I = 4;
    }

    public static WritableMap f(lm2 lm2Var) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("id", lm2Var.a);
        writableMapCreateMap.putDouble("x", ak4.A(lm2Var.b));
        writableMapCreateMap.putDouble("y", ak4.A(lm2Var.c));
        writableMapCreateMap.putDouble("absoluteX", ak4.A(lm2Var.d));
        writableMapCreateMap.putDouble("absoluteY", ak4.A(lm2Var.e));
        return writableMapCreateMap;
    }

    public void B() {
        this.e = null;
        this.s = false;
        this.A = false;
        this.E = false;
        D(true);
        this.w = null;
        this.J = 0;
        this.t = false;
        this.u = false;
        this.v = true;
    }

    public final void D(boolean z) {
        if (this.f != null && this.l != z) {
            UiThreadUtil.runOnUiThread(new jm2(0, this));
        }
        this.l = z;
    }

    public final void E(float f, float f2, float f3, float f4, float f5, float f6) {
        if (this.w == null) {
            this.w = new float[6];
        }
        float[] fArr = this.w;
        fArr.getClass();
        fArr[0] = f;
        float[] fArr2 = this.w;
        fArr2.getClass();
        fArr2[1] = f2;
        float[] fArr3 = this.w;
        fArr3.getClass();
        fArr3[2] = f3;
        float[] fArr4 = this.w;
        fArr4.getClass();
        fArr4[3] = f4;
        float[] fArr5 = this.w;
        fArr5.getClass();
        fArr5[4] = f5;
        float[] fArr6 = this.w;
        fArr6.getClass();
        fArr6[5] = f6;
    }

    public boolean F(mm2 mm2Var) {
        mm2Var.getClass();
        if (mm2Var != this && this.H != null) {
            if (mm2Var instanceof fl4) {
                return !((fl4) mm2Var).L(this);
            }
            if (mm2Var instanceof uj5) {
                return true;
            }
        }
        return false;
    }

    public boolean G(ArrayList arrayList) {
        arrayList.getClass();
        return true;
    }

    public boolean H(mm2 mm2Var) {
        int[] iArr;
        mm2Var.getClass();
        if (mm2Var == this) {
            return true;
        }
        qj5 qj5Var = this.H;
        if (qj5Var != null && (iArr = (int[]) qj5Var.b.get(this.d)) != null) {
            for (int i : iArr) {
                if (i == mm2Var.d) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean I(mm2 mm2Var) {
        qj5 qj5Var;
        int[] iArr;
        mm2Var.getClass();
        if (mm2Var != this && (qj5Var = this.H) != null && (iArr = (int[]) qj5Var.c.get(this.d)) != null) {
            for (int i : iArr) {
                if (i == mm2Var.d) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean J(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (motionEvent.getToolType(0) == 3) {
            if (motionEvent.getActionMasked() != 0 && motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 6 && motionEvent.getActionMasked() != 5) {
                if (motionEvent.getActionMasked() != 2) {
                    int actionButton = motionEvent.getActionButton();
                    int i = this.J;
                    if (i != 0 ? (actionButton & i) != 0 : actionButton == 1) {
                    }
                }
                if (motionEvent.getActionMasked() == 2) {
                    int buttonState = motionEvent.getButtonState();
                    int i2 = this.J;
                    if (i2 != 0 ? (i2 & buttonState) == 0 : buttonState != 1) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final void K(int i) {
        int[] iArr = this.a;
        if (iArr[i] != -1) {
            return;
        }
        int i2 = 0;
        while (i2 < this.b) {
            int i3 = 0;
            while (i3 < iArr.length && iArr[i3] != i2) {
                i3++;
            }
            if (i3 == iArr.length) {
                break;
            } else {
                i2++;
            }
        }
        iArr[i] = i2;
        this.b++;
    }

    public void a(boolean z) {
        if (!this.A || z) {
            int i = this.h;
            if (i == 0 || i == 2) {
                t(4);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002e */
    /* JADX WARN: Code duplicated, block: B:19:0x003a */
    /* JADX WARN: Code duplicated, block: B:21:0x003e */
    /* JADX WARN: Code duplicated, block: B:22:0x0040 */
    /* JADX WARN: Code duplicated, block: B:23:0x0042 */
    /* JADX WARN: Code duplicated, block: B:25:0x004e */
    /* JADX WARN: Code duplicated, block: B:27:0x0052 */
    /* JADX WARN: Code duplicated, block: B:28:0x0054 */
    public final MotionEvent b(MotionEvent motionEvent) throws km2 {
        int actionIndex;
        int pointerCount = motionEvent.getPointerCount();
        int i = this.b;
        int[] iArr = this.a;
        if (pointerCount == i) {
            int length = iArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                int i3 = iArr[i2];
                if (i3 == -1 || i3 == i2) {
                }
            }
            return motionEvent;
        }
        int actionMasked = motionEvent.getActionMasked();
        int i4 = 2;
        if (actionMasked == 0) {
            actionIndex = motionEvent.getActionIndex();
            if (iArr[motionEvent.getPointerId(actionIndex)] != -1) {
                if (this.b == 1) {
                    i4 = 0;
                } else {
                    i4 = 5;
                }
            }
        } else if (actionMasked == 1) {
            actionIndex = motionEvent.getActionIndex();
            if (iArr[motionEvent.getPointerId(actionIndex)] != -1) {
                if (this.b == 1) {
                    i4 = 1;
                } else {
                    i4 = 6;
                }
            }
        } else if (actionMasked == 5) {
            actionIndex = motionEvent.getActionIndex();
            if (iArr[motionEvent.getPointerId(actionIndex)] != -1) {
                if (this.b == 1) {
                    i4 = 0;
                } else {
                    i4 = 5;
                }
            }
        } else if (actionMasked != 6) {
            i4 = actionMasked;
            actionIndex = -1;
        } else {
            actionIndex = motionEvent.getActionIndex();
            if (iArr[motionEvent.getPointerId(actionIndex)] != -1) {
                if (this.b == 1) {
                    i4 = 1;
                } else {
                    i4 = 6;
                }
            }
        }
        if (O == null) {
            O = new MotionEvent.PointerProperties[17];
            P = new MotionEvent.PointerCoords[17];
        }
        for (int i5 = this.b; i5 > 0; i5--) {
            MotionEvent.PointerProperties[] pointerPropertiesArr = O;
            if (pointerPropertiesArr == null) {
                t73.J("pointerProps");
                throw null;
            }
            int i6 = i5 - 1;
            if (pointerPropertiesArr[i6] != null) {
                break;
            }
            pointerPropertiesArr[i6] = new MotionEvent.PointerProperties();
            MotionEvent.PointerCoords[] pointerCoordsArr = P;
            if (pointerCoordsArr == null) {
                t73.J("pointerCoords");
                throw null;
            }
            pointerCoordsArr[i6] = new MotionEvent.PointerCoords();
        }
        float rawX = motionEvent.getRawX() - motionEvent.getX();
        float rawY = motionEvent.getRawY() - motionEvent.getY();
        motionEvent.offsetLocation(rawX, rawY);
        int pointerCount2 = motionEvent.getPointerCount();
        int i7 = i4;
        int i8 = 0;
        for (int i9 = 0; i9 < pointerCount2; i9++) {
            int pointerId = motionEvent.getPointerId(i9);
            if (iArr[pointerId] != -1) {
                MotionEvent.PointerProperties[] pointerPropertiesArr2 = O;
                if (pointerPropertiesArr2 == null) {
                    t73.J("pointerProps");
                    throw null;
                }
                motionEvent.getPointerProperties(i9, pointerPropertiesArr2[i8]);
                MotionEvent.PointerProperties[] pointerPropertiesArr3 = O;
                if (pointerPropertiesArr3 == null) {
                    t73.J("pointerProps");
                    throw null;
                }
                MotionEvent.PointerProperties pointerProperties = pointerPropertiesArr3[i8];
                pointerProperties.getClass();
                pointerProperties.id = iArr[pointerId];
                MotionEvent.PointerCoords[] pointerCoordsArr2 = P;
                if (pointerCoordsArr2 == null) {
                    t73.J("pointerCoords");
                    throw null;
                }
                motionEvent.getPointerCoords(i9, pointerCoordsArr2[i8]);
                if (i9 == actionIndex) {
                    i7 |= i8 << 8;
                }
                i8++;
            }
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr4 = O;
        if (pointerPropertiesArr4 == null) {
            t73.J("pointerProps");
            throw null;
        }
        if (pointerPropertiesArr4.length != 0) {
            MotionEvent.PointerCoords[] pointerCoordsArr3 = P;
            if (pointerCoordsArr3 == null) {
                t73.J("pointerCoords");
                throw null;
            }
            if (pointerCoordsArr3.length != 0) {
                try {
                    long downTime = motionEvent.getDownTime();
                    long eventTime = motionEvent.getEventTime();
                    MotionEvent.PointerProperties[] pointerPropertiesArr5 = O;
                    if (pointerPropertiesArr5 == null) {
                        t73.J("pointerProps");
                        throw null;
                    }
                    MotionEvent.PointerCoords[] pointerCoordsArr4 = P;
                    if (pointerCoordsArr4 == null) {
                        t73.J("pointerCoords");
                        throw null;
                    }
                    MotionEvent motionEventObtain = MotionEvent.obtain(downTime, eventTime, i7, i8, pointerPropertiesArr5, pointerCoordsArr4, motionEvent.getMetaState(), motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
                    motionEventObtain.getClass();
                    float f = -rawX;
                    float f2 = -rawY;
                    motionEvent.offsetLocation(f, f2);
                    motionEventObtain.offsetLocation(f, f2);
                    return motionEventObtain;
                } catch (IllegalArgumentException e) {
                    throw new km2(n17.T("\n    handler: " + iz5.a.b(getClass()).j() + "\n    state: " + this.h + "\n    view: " + this.f + "\n    orchestrator: " + this.F + "\n    isEnabled: " + this.l + "\n    isActive: " + this.L + "\n    isAwaiting: " + this.M + "\n    trackedPointersCount: " + this.b + "\n    trackedPointers: " + zk.i0(62, iArr) + "\n    while handling event: " + motionEvent + "\n      "), e);
                }
            }
        }
        MotionEvent.PointerCoords[] pointerCoordsArr5 = P;
        if (pointerCoordsArr5 != null) {
            throw new IllegalStateException(bv0.f("pointerCoords.size=", pointerCoordsArr5.length, pointerPropertiesArr4.length, ", pointerProps.size="));
        }
        t73.J("pointerCoords");
        throw null;
    }

    public final void c(lm2 lm2Var) {
        if (this.n == null) {
            this.n = Arguments.createArray();
        }
        WritableArray writableArray = this.n;
        writableArray.getClass();
        writableArray.pushMap(f(lm2Var));
    }

    public final void d() {
        if (this.h == 0) {
            t(2);
        }
    }

    public final void e() {
        int i = this.h;
        if (i == 4 || i == 0 || i == 2 || this.M) {
            u();
            t(3);
        }
    }

    public void g(MotionEvent motionEvent) {
        l70 l70Var;
        jx4 jx4Var = this.G;
        if (jx4Var != null) {
            oj5 oj5Var = (oj5) jx4Var;
            if (this.d < 0 || this.h != 4) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= 9) {
                    l70Var = null;
                    break;
                }
                l70Var = pj5.a[i];
                if (l70Var.r().equals(getClass())) {
                    break;
                } else {
                    i++;
                }
            }
            if (l70Var == null) {
                return;
            }
            int i2 = this.m;
            su1 su1Var = su1.x;
            su1 su1Var2 = su1.z;
            switch (i2) {
                case 1:
                    d95 d95Var = nj5.e;
                    oj5Var.b(sn2.w(this, i2, l70Var.g(this), su1Var));
                    break;
                case 2:
                    d95 d95Var2 = nj5.e;
                    nj5 nj5VarW = sn2.w(this, i2, l70Var.g(this), su1Var2);
                    UIManager uIManagerT = t73.t(oj5Var.a);
                    uIManagerT.getClass();
                    ((FabricUIManager) uIManagerT).getEventDispatcher().e(nj5VarW);
                    break;
                case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                    d95 d95Var3 = nj5.e;
                    oj5Var.a("onGestureHandlerEvent", sn2.g(l70Var.g(this)));
                    break;
                case 4:
                    d95 d95Var4 = nj5.e;
                    oj5Var.a("onGestureHandlerEvent", sn2.g(l70Var.g(this)));
                    break;
                case 5:
                case 6:
                    if (this.t) {
                        su1Var = su1Var2;
                    } else if (this.u) {
                        su1Var = su1.y;
                    }
                    d95 d95Var5 = nj5.e;
                    nj5 nj5VarW2 = sn2.w(this, i2, l70Var.g(this), su1Var);
                    lj5 lj5Var = this.g;
                    if (lj5Var != null) {
                        lj5Var.m(nj5VarW2);
                    }
                    break;
            }
        }
    }

    public void h(int i, int i2) {
        l70 l70Var;
        jx4 jx4Var = this.G;
        if (jx4Var != null) {
            oj5 oj5Var = (oj5) jx4Var;
            if (this.d < 0) {
                return;
            }
            int i3 = 0;
            while (true) {
                if (i3 >= 9) {
                    l70Var = null;
                    break;
                }
                l70Var = pj5.a[i3];
                if (l70Var.r().equals(getClass())) {
                    break;
                } else {
                    i3++;
                }
            }
            if (l70Var == null) {
                return;
            }
            int i4 = this.m;
            su1 su1Var = su1.x;
            switch (i4) {
                case 1:
                    d95 d95Var = yj5.f;
                    oj5Var.b(un2.I(this, i, i2, i4, l70Var.g(this), su1Var));
                    break;
                case 2:
                case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                    d95 d95Var2 = yj5.f;
                    oj5Var.a("onGestureHandlerStateChange", un2.j(l70Var.g(this), i, i2));
                    break;
                case 4:
                    d95 d95Var3 = yj5.f;
                    oj5Var.a("onGestureHandlerStateChange", un2.j(l70Var.g(this), i, i2));
                    break;
                case 5:
                case 6:
                    if (this.u) {
                        su1Var = su1.y;
                    }
                    d95 d95Var4 = yj5.f;
                    yj5 yj5VarI = un2.I(this, i, i2, i4, l70Var.g(this), su1Var);
                    lj5 lj5Var = this.g;
                    if (lj5Var != null) {
                        lj5Var.m(yj5VarI);
                    }
                    break;
            }
        }
    }

    public final void i() {
        jx4 jx4Var;
        if (this.n == null || (jx4Var = this.G) == null) {
            return;
        }
        oj5 oj5Var = (oj5) jx4Var;
        if (this.d < 0) {
            return;
        }
        int i = this.h;
        if (i == 2 || i == 4 || i == 0 || this.f != null) {
            int i2 = this.m;
            su1 su1Var = su1.x;
            if (i2 == 1) {
                d95 d95Var = zj5.e;
                oj5Var.b(q23.D(this, i2, su1Var));
                return;
            }
            if (i2 == 4) {
                d95 d95Var2 = zj5.e;
                oj5Var.a("onGestureHandlerEvent", q23.m(this));
                return;
            }
            if (i2 == 5 || i2 == 6) {
                if (this.u) {
                    su1Var = su1.y;
                }
                d95 d95Var3 = zj5.e;
                zj5 zj5VarD = q23.D(this, i2, su1Var);
                lj5 lj5Var = this.g;
                if (lj5Var != null) {
                    lj5Var.m(zj5VarD);
                }
            }
        }
    }

    public final void j(MotionEvent motionEvent, MotionEvent motionEvent2) {
        this.n = null;
        this.p = 2;
        float rawX = motionEvent2.getRawX() - motionEvent2.getX();
        float rawY = motionEvent2.getRawY() - motionEvent2.getY();
        int pointerCount = motionEvent.getPointerCount();
        int i = 0;
        for (int i2 = 0; i2 < pointerCount; i2++) {
            lm2 lm2Var = this.r[motionEvent.getPointerId(i2)];
            if (lm2Var != null && (lm2Var.b != motionEvent.getX(i2) || lm2Var.c != motionEvent.getY(i2))) {
                lm2Var.b = motionEvent.getX(i2);
                lm2Var.c = motionEvent.getY(i2);
                float x = motionEvent2.getX(i2) + rawX;
                int[] iArr = this.c;
                lm2Var.d = x - iArr[0];
                lm2Var.e = (motionEvent2.getY(i2) + rawY) - iArr[1];
                c(lm2Var);
                i++;
            }
        }
        if (i > 0) {
            l();
            i();
        }
    }

    public final void k() {
        int i = this.h;
        if (i == 2 || i == 4) {
            t(5);
        }
    }

    public final void l() {
        this.o = null;
        for (lm2 lm2Var : this.r) {
            if (lm2Var != null) {
                if (this.o == null) {
                    this.o = Arguments.createArray();
                }
                WritableArray writableArray = this.o;
                writableArray.getClass();
                writableArray.pushMap(f(lm2Var));
            }
        }
    }

    public final void m() {
        int i = this.h;
        if (i == 4 || i == 0 || i == 2) {
            v();
            t(1);
        }
    }

    public final View n() {
        View view = this.f;
        if (!(view instanceof lj5)) {
            return view;
        }
        lj5 lj5Var = (lj5) view;
        return lj5Var.getChildCount() == 1 ? lj5Var.getChildAt(0) : view;
    }

    public final float o() {
        return (this.y + this.B) - this.c[0];
    }

    public final float p() {
        return (this.z + this.C) - this.c[1];
    }

    public final View q() {
        int i = this.m;
        if (i == 5 || i == 6) {
            lj5 lj5Var = this.g;
            lj5Var.getClass();
            return lj5Var;
        }
        View view = this.f;
        view.getClass();
        return view;
    }

    public boolean r() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x00ff */
    /* JADX WARN: Code duplicated, block: B:94:0x014a */
    /* JADX WARN: Code duplicated, block: B:95:0x014b */
    public final boolean s(View view, float f, float f2) {
        SvgView svgView;
        boolean z;
        float f3;
        view.getClass();
        boolean z2 = view instanceof VirtualView;
        if (!z2 && !(view instanceof SvgView)) {
            float width = view.getWidth();
            float height = view.getHeight();
            float[] fArr = this.w;
            float f4 = 0.0f;
            if (fArr != null) {
                float f5 = fArr[0];
                float f6 = fArr[1];
                float f7 = fArr[2];
                float f8 = fArr[3];
                float f9 = !Float.isNaN(f5) ? 0.0f - f5 : 0.0f;
                f4 = Float.isNaN(f6) ? 0.0f : 0.0f - f6;
                if (!Float.isNaN(f7)) {
                    width += f7;
                }
                if (!Float.isNaN(f8)) {
                    height += f8;
                }
                float f10 = fArr[4];
                float f11 = fArr[5];
                if (!Float.isNaN(f10)) {
                    if (Float.isNaN(f5)) {
                        f9 = width - f10;
                    } else if (Float.isNaN(f7)) {
                        width = f10 + f9;
                    }
                }
                if (!Float.isNaN(f11)) {
                    if (Float.isNaN(f6)) {
                        f4 = height - f11;
                    } else if (Float.isNaN(f8)) {
                        height = f11 + f4;
                    }
                }
                f3 = f4;
                f4 = f9;
            } else {
                f3 = 0.0f;
            }
            if (f4 > f || f > width || f3 > f2 || f2 > height) {
                return false;
            }
            return true;
        }
        if (z2) {
            svgView = ((VirtualView) view).getSvgView();
            svgView.getClass();
        } else {
            svgView = (SvgView) view;
        }
        while (true) {
            ViewParent parent = svgView.getParent();
            parent.getClass();
            if (!(parent instanceof VirtualView) && !(parent instanceof SvgView)) {
                break;
            }
            if (svgView.getParent() instanceof VirtualView) {
                ViewParent parent2 = svgView.getParent();
                parent2.getClass();
                svgView = ((VirtualView) parent2).getSvgView();
                svgView.getClass();
            } else {
                ViewParent parent3 = svgView.getParent();
                parent3.getClass();
                svgView = (SvgView) parent3;
            }
        }
        int[] iArr = {0, 0};
        int[] iArr2 = {0, 0};
        view.getLocationOnScreen(iArr);
        svgView.getLocationOnScreen(iArr2);
        int iReactTagForTouch = svgView.reactTagForTouch((iArr[0] + f) - iArr2[0], (iArr[1] + f2) - iArr2[1]);
        boolean z3 = view.getId() == iReactTagForTouch;
        double width2 = view.getWidth();
        double d = f;
        if (0.0d > d || d > width2) {
            z = false;
        } else {
            double height2 = view.getHeight();
            double d2 = f2;
            if (0.0d > d2 || d2 > height2) {
                z = false;
            } else {
                z = true;
            }
        }
        if (!(view instanceof SvgView)) {
            if (z3 && z) {
                return true;
            }
            return false;
        }
        Integer numValueOf = Integer.valueOf(iReactTagForTouch);
        a3 a3Var = new a3(7, (ViewGroup) view);
        int i = 0;
        while (true) {
            if (!a3Var.hasNext()) {
                i = -1;
                break;
            }
            View view2 = (View) a3Var.next();
            view2.getClass();
            Integer numValueOf2 = Integer.valueOf(view2.getId());
            if (i < 0) {
                hl0.c0();
                throw null;
            }
            if (numValueOf.equals(numValueOf2)) {
                break;
            }
            i++;
        }
        boolean z4 = i >= 0;
        if ((z3 || z4) && z) {
            return true;
        }
        return false;
    }

    public final void t(int i) {
        UiThreadUtil.assertOnUiThread();
        if (this.h == i) {
            return;
        }
        if (this.q > 0 && (i == 5 || i == 3 || i == 1)) {
            this.p = 4;
            this.n = null;
            l();
            lm2[] lm2VarArr = this.r;
            for (lm2 lm2Var : lm2VarArr) {
                if (lm2Var != null) {
                    c(lm2Var);
                }
            }
            this.q = 0;
            zk.Z(lm2VarArr, null, 0, lm2VarArr.length);
            i();
        }
        int i2 = this.h;
        this.h = i;
        if (i == 4) {
            short s = Q;
            Q = (short) (s + 1);
            this.x = s;
        }
        lj5 lj5Var = this.g;
        if (lj5Var == null && this.F == null) {
            a66.m("Manually handled gesture had not been assigned to any detector");
            return;
        }
        if (this.F == null && lj5Var != null) {
            lj5Var.n(this);
        }
        om2 om2Var = this.F;
        om2Var.getClass();
        PointF pointF = om2.p;
        om2Var.m++;
        if (this.M && (i == 3 || i == 1)) {
            this.M = false;
        }
        if (o71.c(i)) {
            for (mm2 mm2Var : gl0.b1(om2Var.g)) {
                if (o71.h(mm2Var, this) && om2Var.k.contains(Integer.valueOf(mm2Var.d))) {
                    if (i == 5) {
                        mm2Var.e();
                        if (mm2Var.h == 5) {
                            mm2Var.h(3, 2);
                        }
                        mm2Var.M = false;
                    } else {
                        om2Var.o(mm2Var);
                    }
                }
            }
            om2Var.a();
        }
        if (i == 4) {
            om2Var.o(this);
        } else if (i2 == 4 || i2 == 5) {
            if (this.L) {
                h(i, i2);
            } else if (i == 3 || i == 1) {
                h(i, 2);
            }
        } else if (i2 != 0 || i != 3) {
            h(i, i2);
        }
        om2Var.m--;
        om2Var.i();
        A();
    }

    public final String toString() {
        String simpleName = this.e;
        if (simpleName == null) {
            View view = this.f;
            simpleName = view != null ? view.getClass().getSimpleName() : null;
        }
        return getClass().getSimpleName() + "@[" + this.d + "]:" + simpleName;
    }

    public abstract void w(MotionEvent motionEvent, MotionEvent motionEvent2);

    public void x(MotionEvent motionEvent, MotionEvent motionEvent2) {
        motionEvent2.getClass();
    }

    public void A() {
    }

    public void C() {
    }

    public void u() {
    }

    public void v() {
    }

    public void y() {
    }

    public void z() {
    }
}
