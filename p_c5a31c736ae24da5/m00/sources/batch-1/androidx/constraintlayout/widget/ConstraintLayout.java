package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.imageutils.TiffUtil;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import defpackage.aq2;
import defpackage.ar0;
import defpackage.as3;
import defpackage.w28;
import defpackage.xq0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ConstraintLayout extends ViewGroup {
    public static do6 M;
    public int A;
    public int B;
    public int C;
    public int D;
    public boolean E;
    public int F;
    public kr0 G;
    public s58 H;
    public int I;
    public HashMap J;
    public final SparseArray K;
    public final yc5 L;
    public final SparseArray x;
    public final ArrayList y;
    public final pr0 z;

    public ConstraintLayout(Context context) {
        super(context);
        this.x = new SparseArray();
        this.y = new ArrayList(4);
        this.z = new pr0();
        this.A = 0;
        this.B = 0;
        this.C = Integer.MAX_VALUE;
        this.D = Integer.MAX_VALUE;
        this.E = true;
        this.F = 257;
        this.G = null;
        this.H = null;
        this.I = -1;
        this.J = new HashMap();
        this.K = new SparseArray();
        this.L = new yc5(this, this);
        c(null, 0, 0);
    }

    public static zq0 a() {
        zq0 zq0Var = new zq0(-2, -2);
        zq0Var.a = -1;
        zq0Var.b = -1;
        zq0Var.c = -1.0f;
        zq0Var.d = true;
        zq0Var.e = -1;
        zq0Var.f = -1;
        zq0Var.g = -1;
        zq0Var.h = -1;
        zq0Var.i = -1;
        zq0Var.j = -1;
        zq0Var.k = -1;
        zq0Var.l = -1;
        zq0Var.m = -1;
        zq0Var.n = -1;
        zq0Var.o = -1;
        zq0Var.p = -1;
        zq0Var.q = 0;
        zq0Var.r = 0.0f;
        zq0Var.s = -1;
        zq0Var.t = -1;
        zq0Var.u = -1;
        zq0Var.v = -1;
        zq0Var.w = Integer.MIN_VALUE;
        zq0Var.x = Integer.MIN_VALUE;
        zq0Var.y = Integer.MIN_VALUE;
        zq0Var.z = Integer.MIN_VALUE;
        zq0Var.A = Integer.MIN_VALUE;
        zq0Var.B = Integer.MIN_VALUE;
        zq0Var.C = Integer.MIN_VALUE;
        zq0Var.D = 0;
        zq0Var.E = 0.5f;
        zq0Var.F = 0.5f;
        zq0Var.G = null;
        zq0Var.H = -1.0f;
        zq0Var.I = -1.0f;
        zq0Var.J = 0;
        zq0Var.K = 0;
        zq0Var.L = 0;
        zq0Var.M = 0;
        zq0Var.N = 0;
        zq0Var.O = 0;
        zq0Var.P = 0;
        zq0Var.Q = 0;
        zq0Var.R = 1.0f;
        zq0Var.S = 1.0f;
        zq0Var.T = -1;
        zq0Var.U = -1;
        zq0Var.V = -1;
        zq0Var.W = false;
        zq0Var.X = false;
        zq0Var.Y = null;
        zq0Var.Z = 0;
        zq0Var.a0 = true;
        zq0Var.b0 = true;
        zq0Var.c0 = false;
        zq0Var.d0 = false;
        zq0Var.e0 = false;
        zq0Var.f0 = -1;
        zq0Var.g0 = -1;
        zq0Var.h0 = -1;
        zq0Var.i0 = -1;
        zq0Var.j0 = Integer.MIN_VALUE;
        zq0Var.k0 = Integer.MIN_VALUE;
        zq0Var.l0 = 0.5f;
        zq0Var.p0 = new or0();
        return zq0Var;
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int iMax2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public static do6 getSharedValues() {
        if (M == null) {
            do6 do6Var = new do6();
            new SparseIntArray();
            new HashMap();
            M = do6Var;
        }
        return M;
    }

    public final or0 b(View view) {
        if (view == this) {
            return this.z;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof zq0) {
            return ((zq0) view.getLayoutParams()).p0;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof zq0) {
            return ((zq0) view.getLayoutParams()).p0;
        }
        return null;
    }

    public final void c(AttributeSet attributeSet, int i, int i2) {
        pr0 pr0Var = this.z;
        ((or0) pr0Var).f0 = this;
        yc5 yc5Var = this.L;
        pr0Var.u0 = yc5Var;
        pr0Var.s0.g = yc5Var;
        this.x.put(getId(), this);
        this.G = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, wh5.b, i, i2);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == 16) {
                    this.A = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.A);
                } else if (index == 17) {
                    this.B = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.B);
                } else if (index == 14) {
                    this.C = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.C);
                } else if (index == 15) {
                    this.D = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.D);
                } else if (index == 113) {
                    this.F = typedArrayObtainStyledAttributes.getInt(index, this.F);
                } else if (index == 56) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            j(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.H = null;
                        }
                    }
                } else if (index == 34) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        kr0 kr0Var = new kr0();
                        this.G = kr0Var;
                        kr0Var.e(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.G = null;
                    }
                    this.I = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        pr0Var.D0 = this.F;
        as3.q = pr0Var.W(IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof zq0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList arrayList = this.y;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i = 0; i < size; i++) {
                ((xq0) arrayList.get(i)).getClass();
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i3 = Integer.parseInt(strArrSplit[0]);
                        int i4 = Integer.parseInt(strArrSplit[1]);
                        int i5 = Integer.parseInt(strArrSplit[2]);
                        int i6 = (int) ((i3 / 1080.0f) * width);
                        int i7 = (int) ((i4 / 1920.0f) * height);
                        int i8 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f = i6;
                        float f2 = i7;
                        float f3 = i6 + ((int) ((i5 / 1080.0f) * width));
                        canvas.drawLine(f, f2, f3, f2, paint);
                        float f4 = i7 + i8;
                        canvas.drawLine(f3, f2, f3, f4, paint);
                        canvas.drawLine(f3, f4, f, f4, paint);
                        canvas.drawLine(f, f4, f, f2, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f, f2, f3, f4, paint);
                        canvas.drawLine(f, f4, f3, f2, paint);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final void forceLayout() {
        this.E = true;
        super.forceLayout();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return a();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        zq0 zq0Var = new zq0(context, attributeSet);
        zq0Var.a = -1;
        zq0Var.b = -1;
        zq0Var.c = -1.0f;
        zq0Var.d = true;
        zq0Var.e = -1;
        zq0Var.f = -1;
        zq0Var.g = -1;
        zq0Var.h = -1;
        zq0Var.i = -1;
        zq0Var.j = -1;
        zq0Var.k = -1;
        zq0Var.l = -1;
        zq0Var.m = -1;
        zq0Var.n = -1;
        zq0Var.o = -1;
        zq0Var.p = -1;
        zq0Var.q = 0;
        zq0Var.r = 0.0f;
        zq0Var.s = -1;
        zq0Var.t = -1;
        zq0Var.u = -1;
        zq0Var.v = -1;
        zq0Var.w = Integer.MIN_VALUE;
        zq0Var.x = Integer.MIN_VALUE;
        zq0Var.y = Integer.MIN_VALUE;
        zq0Var.z = Integer.MIN_VALUE;
        zq0Var.A = Integer.MIN_VALUE;
        zq0Var.B = Integer.MIN_VALUE;
        zq0Var.C = Integer.MIN_VALUE;
        zq0Var.D = 0;
        zq0Var.E = 0.5f;
        zq0Var.F = 0.5f;
        zq0Var.G = null;
        zq0Var.H = -1.0f;
        zq0Var.I = -1.0f;
        zq0Var.J = 0;
        zq0Var.K = 0;
        zq0Var.L = 0;
        zq0Var.M = 0;
        zq0Var.N = 0;
        zq0Var.O = 0;
        zq0Var.P = 0;
        zq0Var.Q = 0;
        zq0Var.R = 1.0f;
        zq0Var.S = 1.0f;
        zq0Var.T = -1;
        zq0Var.U = -1;
        zq0Var.V = -1;
        zq0Var.W = false;
        zq0Var.X = false;
        zq0Var.Y = null;
        zq0Var.Z = 0;
        zq0Var.a0 = true;
        zq0Var.b0 = true;
        zq0Var.c0 = false;
        zq0Var.d0 = false;
        zq0Var.e0 = false;
        zq0Var.f0 = -1;
        zq0Var.g0 = -1;
        zq0Var.h0 = -1;
        zq0Var.i0 = -1;
        zq0Var.j0 = Integer.MIN_VALUE;
        zq0Var.k0 = Integer.MIN_VALUE;
        zq0Var.l0 = 0.5f;
        zq0Var.p0 = new or0();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, wh5.b);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            int i2 = yq0.a.get(index);
            switch (i2) {
                case 1:
                    zq0Var.V = typedArrayObtainStyledAttributes.getInt(index, zq0Var.V);
                    break;
                case 2:
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, zq0Var.p);
                    zq0Var.p = resourceId;
                    if (resourceId == -1) {
                        zq0Var.p = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                    zq0Var.q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, zq0Var.q);
                    break;
                case 4:
                    float f = typedArrayObtainStyledAttributes.getFloat(index, zq0Var.r) % 360.0f;
                    zq0Var.r = f;
                    if (f < 0.0f) {
                        zq0Var.r = (360.0f - f) % 360.0f;
                    }
                    break;
                case 5:
                    zq0Var.a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, zq0Var.a);
                    break;
                case 6:
                    zq0Var.b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, zq0Var.b);
                    break;
                case 7:
                    zq0Var.c = typedArrayObtainStyledAttributes.getFloat(index, zq0Var.c);
                    break;
                case 8:
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, zq0Var.e);
                    zq0Var.e = resourceId2;
                    if (resourceId2 == -1) {
                        zq0Var.e = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 9:
                    int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, zq0Var.f);
                    zq0Var.f = resourceId3;
                    if (resourceId3 == -1) {
                        zq0Var.f = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 10:
                    int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, zq0Var.g);
                    zq0Var.g = resourceId4;
                    if (resourceId4 == -1) {
                        zq0Var.g = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 11:
                    int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, zq0Var.h);
                    zq0Var.h = resourceId5;
                    if (resourceId5 == -1) {
                        zq0Var.h = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 12:
                    int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, zq0Var.i);
                    zq0Var.i = resourceId6;
                    if (resourceId6 == -1) {
                        zq0Var.i = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 13:
                    int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, zq0Var.j);
                    zq0Var.j = resourceId7;
                    if (resourceId7 == -1) {
                        zq0Var.j = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 14:
                    int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, zq0Var.k);
                    zq0Var.k = resourceId8;
                    if (resourceId8 == -1) {
                        zq0Var.k = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 15:
                    int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, zq0Var.l);
                    zq0Var.l = resourceId9;
                    if (resourceId9 == -1) {
                        zq0Var.l = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                    int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, zq0Var.m);
                    zq0Var.m = resourceId10;
                    if (resourceId10 == -1) {
                        zq0Var.m = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 17:
                    int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, zq0Var.s);
                    zq0Var.s = resourceId11;
                    if (resourceId11 == -1) {
                        zq0Var.s = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 18:
                    int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, zq0Var.t);
                    zq0Var.t = resourceId12;
                    if (resourceId12 == -1) {
                        zq0Var.t = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 19:
                    int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, zq0Var.u);
                    zq0Var.u = resourceId13;
                    if (resourceId13 == -1) {
                        zq0Var.u = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 20:
                    int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, zq0Var.v);
                    zq0Var.v = resourceId14;
                    if (resourceId14 == -1) {
                        zq0Var.v = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 21:
                    zq0Var.w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, zq0Var.w);
                    break;
                case 22:
                    zq0Var.x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, zq0Var.x);
                    break;
                case 23:
                    zq0Var.y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, zq0Var.y);
                    break;
                case 24:
                    zq0Var.z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, zq0Var.z);
                    break;
                case 25:
                    zq0Var.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, zq0Var.A);
                    break;
                case 26:
                    zq0Var.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, zq0Var.B);
                    break;
                case 27:
                    zq0Var.W = typedArrayObtainStyledAttributes.getBoolean(index, zq0Var.W);
                    break;
                case 28:
                    zq0Var.X = typedArrayObtainStyledAttributes.getBoolean(index, zq0Var.X);
                    break;
                case 29:
                    zq0Var.E = typedArrayObtainStyledAttributes.getFloat(index, zq0Var.E);
                    break;
                case 30:
                    zq0Var.F = typedArrayObtainStyledAttributes.getFloat(index, zq0Var.F);
                    break;
                case 31:
                    int i3 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    zq0Var.L = i3;
                    if (i3 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                    }
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                    int i4 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    zq0Var.M = i4;
                    if (i4 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                    }
                    break;
                case 33:
                    try {
                        zq0Var.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, zq0Var.N);
                    } catch (Exception unused) {
                        if (typedArrayObtainStyledAttributes.getInt(index, zq0Var.N) == -2) {
                            zq0Var.N = -2;
                        }
                    }
                    break;
                case 34:
                    try {
                        zq0Var.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, zq0Var.P);
                    } catch (Exception unused2) {
                        if (typedArrayObtainStyledAttributes.getInt(index, zq0Var.P) == -2) {
                            zq0Var.P = -2;
                        }
                    }
                    break;
                case 35:
                    zq0Var.R = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, zq0Var.R));
                    zq0Var.L = 2;
                    break;
                case 36:
                    try {
                        zq0Var.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, zq0Var.O);
                    } catch (Exception unused3) {
                        if (typedArrayObtainStyledAttributes.getInt(index, zq0Var.O) == -2) {
                            zq0Var.O = -2;
                        }
                    }
                    break;
                case 37:
                    try {
                        zq0Var.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, zq0Var.Q);
                    } catch (Exception unused4) {
                        if (typedArrayObtainStyledAttributes.getInt(index, zq0Var.Q) == -2) {
                            zq0Var.Q = -2;
                        }
                    }
                    break;
                case 38:
                    zq0Var.S = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, zq0Var.S));
                    zq0Var.M = 2;
                    break;
                default:
                    switch (i2) {
                        case 44:
                            kr0.h(zq0Var, typedArrayObtainStyledAttributes.getString(index));
                            break;
                        case 45:
                            zq0Var.H = typedArrayObtainStyledAttributes.getFloat(index, zq0Var.H);
                            break;
                        case 46:
                            zq0Var.I = typedArrayObtainStyledAttributes.getFloat(index, zq0Var.I);
                            break;
                        case 47:
                            zq0Var.J = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 48:
                            zq0Var.K = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 49:
                            zq0Var.T = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, zq0Var.T);
                            break;
                        case 50:
                            zq0Var.U = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, zq0Var.U);
                            break;
                        case 51:
                            zq0Var.Y = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 52:
                            int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, zq0Var.n);
                            zq0Var.n = resourceId15;
                            if (resourceId15 == -1) {
                                zq0Var.n = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            break;
                        case 53:
                            int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, zq0Var.o);
                            zq0Var.o = resourceId16;
                            if (resourceId16 == -1) {
                                zq0Var.o = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            break;
                        case 54:
                            zq0Var.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, zq0Var.D);
                            break;
                        case 55:
                            zq0Var.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, zq0Var.C);
                            break;
                        default:
                            switch (i2) {
                                case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
                                    kr0.g(zq0Var, typedArrayObtainStyledAttributes, index, 0);
                                    break;
                                case 65:
                                    kr0.g(zq0Var, typedArrayObtainStyledAttributes, index, 1);
                                    break;
                                case 66:
                                    zq0Var.Z = typedArrayObtainStyledAttributes.getInt(index, zq0Var.Z);
                                    break;
                                case 67:
                                    zq0Var.d = typedArrayObtainStyledAttributes.getBoolean(index, zq0Var.d);
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        zq0Var.a();
        return zq0Var;
    }

    public int getMaxHeight() {
        return this.D;
    }

    public int getMaxWidth() {
        return this.C;
    }

    public int getMinHeight() {
        return this.B;
    }

    public int getMinWidth() {
        return this.A;
    }

    public int getOptimizationLevel() {
        return this.z.D0;
    }

    public String getSceneString() {
        int id;
        StringBuilder sb = new StringBuilder();
        pr0 pr0Var = this.z;
        if (((or0) pr0Var).j == null) {
            int id2 = getId();
            if (id2 != -1) {
                ((or0) pr0Var).j = getContext().getResources().getResourceEntryName(id2);
            } else {
                ((or0) pr0Var).j = "parent";
            }
        }
        if (((or0) pr0Var).h0 == null) {
            ((or0) pr0Var).h0 = ((or0) pr0Var).j;
            Log.v("ConstraintLayout", " setDebugName " + ((or0) pr0Var).h0);
        }
        for (or0 or0Var : pr0Var.q0) {
            View view = or0Var.f0;
            if (view != null) {
                if (or0Var.j == null && (id = view.getId()) != -1) {
                    or0Var.j = getContext().getResources().getResourceEntryName(id);
                }
                if (or0Var.h0 == null) {
                    or0Var.h0 = or0Var.j;
                    Log.v("ConstraintLayout", " setDebugName " + or0Var.h0);
                }
            }
        }
        pr0Var.n(sb);
        return sb.toString();
    }

    public final void j(int i) {
        String str;
        Context context = getContext();
        s58 s58Var = new s58(8, false);
        s58Var.y = new SparseArray();
        s58Var.z = new SparseArray();
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            qv4 qv4Var = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                s58Var.r(context, xml);
                            }
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                qv4 qv4Var2 = new qv4(context, xml);
                                ((SparseArray) s58Var.y).put(qv4Var2.x, qv4Var2);
                                qv4Var = qv4Var2;
                            }
                            break;
                        case 1382829617:
                            str = "StateSet";
                            name.equals(str);
                            break;
                        case 1657696882:
                            str = "layoutDescription";
                            name.equals(str);
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                ar0 ar0Var = new ar0(context, xml);
                                if (qv4Var != null) {
                                    ((ArrayList) qv4Var.z).add(ar0Var);
                                }
                            }
                            break;
                    }
                }
            }
        } catch (IOException e) {
            Log.e("ConstraintLayoutStates", "Error parsing resource: " + i, e);
        } catch (XmlPullParserException e2) {
            Log.e("ConstraintLayoutStates", "Error parsing resource: " + i, e2);
        }
        this.H = s58Var;
    }

    /* JADX WARN: Code duplicated, block: B:162:0x030e */
    /* JADX WARN: Code duplicated, block: B:164:0x032a */
    /* JADX WARN: Code duplicated, block: B:166:0x032d */
    /* JADX WARN: Code duplicated, block: B:171:0x0351 */
    /* JADX WARN: Code duplicated, block: B:180:0x036e */
    /* JADX WARN: Code duplicated, block: B:405:0x039d */
    public final void k(pr0 pr0Var, int i, int i2, int i3) {
        int iMin;
        int iMax;
        int iMin2;
        int iMax2;
        int i4;
        char c;
        boolean z;
        int i5;
        int i6;
        boolean z2;
        yc5 yc5Var;
        int i7;
        boolean zT;
        int i8;
        int i9;
        boolean zY;
        yc5 yc5Var2;
        boolean z3;
        boolean z4;
        yc5 yc5Var3;
        boolean z5;
        int i10;
        ut2 ut2Var;
        jt7 jt7Var;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z6;
        Iterator it;
        w28 w28Var;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        int iMax3 = Math.max(0, getPaddingTop());
        int iMax4 = Math.max(0, getPaddingBottom());
        int i17 = iMax3 + iMax4;
        int paddingWidth = getPaddingWidth();
        yc5 yc5Var4 = this.L;
        yc5Var4.a = iMax3;
        yc5Var4.b = iMax4;
        yc5Var4.c = paddingWidth;
        yc5Var4.d = i17;
        yc5Var4.e = i2;
        yc5Var4.f = i3;
        int iMax5 = Math.max(0, getPaddingStart());
        int iMax6 = Math.max(0, getPaddingEnd());
        int i18 = 1;
        if (iMax5 <= 0 && iMax6 <= 0) {
            iMax5 = Math.max(0, getPaddingLeft());
        } else if ((getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection()) {
            iMax5 = iMax6;
        }
        int i19 = size - paddingWidth;
        int i20 = size2 - i17;
        int i21 = yc5Var4.d;
        int i22 = yc5Var4.c;
        int childCount = getChildCount();
        if (mode == Integer.MIN_VALUE) {
            if (childCount == 0) {
                iMax = Math.max(0, this.A);
                iMin = iMax;
            } else {
                iMin = i19;
            }
            i18 = 2;
        } else if (mode == 0) {
            if (childCount == 0) {
                iMax = Math.max(0, this.A);
                iMin = iMax;
            } else {
                iMin = 0;
            }
            i18 = 2;
        } else if (mode != 1073741824) {
            iMin = 0;
        } else {
            iMin = Math.min(this.C - i22, i19);
            i18 = 1;
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (childCount == 0) {
                iMax2 = Math.max(0, this.B);
                iMin2 = iMax2;
            } else {
                iMin2 = i20;
            }
            i4 = 2;
        } else if (mode2 != 0) {
            iMin2 = mode2 != 1073741824 ? 0 : Math.min(this.D - i21, i20);
            i4 = 1;
        } else {
            if (childCount == 0) {
                iMax2 = Math.max(0, this.B);
                iMin2 = iMax2;
            } else {
                iMin2 = 0;
            }
            i4 = 2;
        }
        int iQ = pr0Var.q();
        de1 de1Var = pr0Var.s0;
        int[] iArr = ((or0) pr0Var).C;
        int i23 = iMin;
        if (i23 == iQ && iMin2 == pr0Var.k()) {
            c = 1;
        } else {
            de1Var.b = true;
            c = 1;
        }
        ((or0) pr0Var).Y = 0;
        ((or0) pr0Var).Z = 0;
        iArr[0] = this.C - i22;
        iArr[c] = this.D - i21;
        ((or0) pr0Var).b0 = 0;
        ((or0) pr0Var).c0 = 0;
        pr0Var.M(i18);
        pr0Var.O(i23);
        pr0Var.N(i4);
        pr0Var.L(iMin2);
        int i24 = this.A - i22;
        if (i24 < 0) {
            ((or0) pr0Var).b0 = 0;
        } else {
            ((or0) pr0Var).b0 = i24;
        }
        int i25 = this.B - i21;
        if (i25 < 0) {
            ((or0) pr0Var).c0 = 0;
        } else {
            ((or0) pr0Var).c0 = i25;
        }
        pr0Var.x0 = iMax5;
        pr0Var.y0 = iMax3;
        n21 n21Var = pr0Var.r0;
        pr0 pr0Var2 = (pr0) n21Var.z;
        ArrayList arrayList = (ArrayList) n21Var.x;
        yc5 yc5Var5 = pr0Var.u0;
        int size3 = pr0Var.q0.size();
        int iQ2 = pr0Var.q();
        int iK = pr0Var.k();
        boolean zH = tn2.h(i, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
        boolean z7 = zH || tn2.h(i, 64);
        if (z7) {
            int i26 = 0;
            while (true) {
                if (i26 < size3) {
                    boolean z8 = z7;
                    or0 or0Var = (or0) pr0Var.q0.get(i26);
                    i5 = size3;
                    int[] iArr2 = or0Var.p0;
                    int i27 = i26;
                    boolean z9 = (iArr2[0] == 3) && (iArr2[1] == 3) && or0Var.W > 0.0f;
                    if ((or0Var.x() && z9) || ((or0Var.y() && z9) || (or0Var instanceof tb2) || or0Var.x() || or0Var.y())) {
                        i6 = 1073741824;
                        z = false;
                    } else {
                        i26 = i27 + 1;
                        z7 = z8;
                        size3 = i5;
                    }
                } else {
                    z = z7;
                    i5 = size3;
                    i6 = 1073741824;
                }
            }
        } else {
            z = z7;
            i5 = size3;
            i6 = 1073741824;
        }
        boolean z10 = z & ((mode == i6 && mode2 == i6) || zH);
        if (z10) {
            int iMin3 = Math.min(iArr[0], i19);
            int iMin4 = Math.min(iArr[1], i20);
            int i28 = 1073741824;
            if (mode == 1073741824) {
                if (pr0Var.q() != iMin3) {
                    pr0Var.O(iMin3);
                    de1Var.a = true;
                }
                i28 = 1073741824;
            }
            if (mode2 == i28 && pr0Var.k() != iMin4) {
                pr0Var.L(iMin4);
                de1Var.a = true;
            }
            if (mode == i28 && mode2 == i28) {
                ArrayList<w28> arrayList2 = (ArrayList) de1Var.e;
                pr0 pr0Var3 = (pr0) de1Var.c;
                if (de1Var.a || de1Var.b) {
                    for (or0 or0Var2 : pr0Var3.q0) {
                        or0Var2.h();
                        or0Var2.a = false;
                        or0Var2.d.n();
                        or0Var2.e.m();
                        z10 = z10;
                    }
                    z2 = z10;
                    pr0Var3.h();
                    i13 = 0;
                    ((or0) pr0Var3).a = false;
                    ((or0) pr0Var3).d.n();
                    ((or0) pr0Var3).e.m();
                    de1Var.b = false;
                } else {
                    z2 = z10;
                    i13 = 0;
                }
                de1Var.c((pr0) de1Var.d);
                ((or0) pr0Var3).Y = i13;
                int[] iArr3 = ((or0) pr0Var3).p0;
                ((or0) pr0Var3).Z = i13;
                int iJ = pr0Var3.j(i13);
                int iJ2 = pr0Var3.j(1);
                if (de1Var.a) {
                    de1Var.d();
                }
                int iR = pr0Var3.r();
                int iS = pr0Var3.s();
                yc5Var = yc5Var5;
                ((or0) pr0Var3).d.h.d(iR);
                ((or0) pr0Var3).e.h.d(iS);
                de1Var.i();
                if (iJ == 2 || iJ2 == 2) {
                    if (zH) {
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            if (!((w28) it2.next()).k()) {
                                zH = false;
                                break;
                            }
                        }
                    }
                    if (zH && iJ == 2) {
                        pr0Var3.M(1);
                        pr0Var3.O(de1Var.e(pr0Var3, 0));
                        ((or0) pr0Var3).d.e.d(pr0Var3.q());
                    }
                    if (zH && iJ2 == 2) {
                        i14 = 1;
                        pr0Var3.N(1);
                        pr0Var3.L(de1Var.e(pr0Var3, 1));
                        ((or0) pr0Var3).e.e.d(pr0Var3.k());
                    }
                    i15 = iArr3[0];
                    if (i15 != i14 || i15 == 4) {
                        int iQ3 = pr0Var3.q() + iR;
                        ((or0) pr0Var3).d.i.d(iQ3);
                        ((or0) pr0Var3).d.e.d(iQ3 - iR);
                        de1Var.i();
                        i16 = iArr3[1];
                        if (i16 != 1 || i16 == 4) {
                            int iK2 = pr0Var3.k() + iS;
                            ((or0) pr0Var3).e.i.d(iK2);
                            ((or0) pr0Var3).e.e.d(iK2 - iS);
                        }
                        de1Var.i();
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    for (w28 w28Var2 : arrayList2) {
                        if (w28Var2.b == pr0Var3 || w28Var2.g) {
                            w28Var2.e();
                        }
                    }
                    it = arrayList2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            zT = true;
                            break;
                        }
                        w28Var = (w28) it.next();
                        if (!z6 || w28Var.b != pr0Var3) {
                            if (w28Var.h.j || ((!w28Var.i.j && !(w28Var instanceof aq2)) || (!((ee1) w28Var.e).j && !(w28Var instanceof je0) && !(w28Var instanceof aq2)))) {
                                zT = false;
                                break;
                            }
                        }
                    }
                    pr0Var3.M(iJ);
                    pr0Var3.N(iJ2);
                    i7 = 2;
                    i12 = 1073741824;
                } else {
                    iS = iS;
                }
                i14 = 1;
                i15 = iArr3[0];
                if (i15 != i14) {
                    int iQ4 = pr0Var3.q() + iR;
                    ((or0) pr0Var3).d.i.d(iQ4);
                    ((or0) pr0Var3).d.e.d(iQ4 - iR);
                    de1Var.i();
                    i16 = iArr3[1];
                    if (i16 != 1) {
                        int iK3 = pr0Var3.k() + iS;
                        ((or0) pr0Var3).e.i.d(iK3);
                        ((or0) pr0Var3).e.e.d(iK3 - iS);
                    } else {
                        int iK4 = pr0Var3.k() + iS;
                        ((or0) pr0Var3).e.i.d(iK4);
                        ((or0) pr0Var3).e.e.d(iK4 - iS);
                    }
                    de1Var.i();
                    z6 = true;
                } else {
                    int iQ5 = pr0Var3.q() + iR;
                    ((or0) pr0Var3).d.i.d(iQ5);
                    ((or0) pr0Var3).d.e.d(iQ5 - iR);
                    de1Var.i();
                    i16 = iArr3[1];
                    if (i16 != 1) {
                        int iK5 = pr0Var3.k() + iS;
                        ((or0) pr0Var3).e.i.d(iK5);
                        ((or0) pr0Var3).e.e.d(iK5 - iS);
                    } else {
                        int iK6 = pr0Var3.k() + iS;
                        ((or0) pr0Var3).e.i.d(iK6);
                        ((or0) pr0Var3).e.e.d(iK6 - iS);
                    }
                    de1Var.i();
                    z6 = true;
                }
                while (r8.hasNext()) {
                    if (w28Var2.b == pr0Var3) {
                    }
                    w28Var2.e();
                }
                it = arrayList2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        zT = true;
                        break;
                    }
                    w28Var = (w28) it.next();
                    if (!z6) {
                    }
                    if (w28Var.h.j) {
                    }
                    zT = false;
                    break;
                }
                pr0Var3.M(iJ);
                pr0Var3.N(iJ2);
                i7 = 2;
                i12 = 1073741824;
            } else {
                z2 = z10;
                yc5Var = yc5Var5;
                pr0 pr0Var4 = (pr0) de1Var.c;
                if (de1Var.a) {
                    for (or0 or0Var3 : pr0Var4.q0) {
                        or0Var3.h();
                        or0Var3.a = false;
                        ut2 ut2Var2 = or0Var3.d;
                        ((ee1) ut2Var2.e).j = false;
                        ut2Var2.g = false;
                        ut2Var2.n();
                        jt7 jt7Var2 = or0Var3.e;
                        ((ee1) jt7Var2.e).j = false;
                        jt7Var2.g = false;
                        jt7Var2.m();
                    }
                    i11 = 0;
                    pr0Var4.h();
                    ((or0) pr0Var4).a = false;
                    ut2 ut2Var3 = ((or0) pr0Var4).d;
                    ((ee1) ut2Var3.e).j = false;
                    ut2Var3.g = false;
                    ut2Var3.n();
                    jt7 jt7Var3 = ((or0) pr0Var4).e;
                    ((ee1) jt7Var3.e).j = false;
                    jt7Var3.g = false;
                    jt7Var3.m();
                    de1Var.d();
                } else {
                    i11 = 0;
                }
                de1Var.c((pr0) de1Var.d);
                ((or0) pr0Var4).Y = i11;
                ((or0) pr0Var4).Z = i11;
                ((or0) pr0Var4).d.h.d(i11);
                ((or0) pr0Var4).e.h.d(i11);
                i12 = 1073741824;
                if (mode == 1073741824) {
                    zT = pr0Var.T(i11, zH);
                    i7 = 1;
                } else {
                    i7 = 0;
                    zT = true;
                }
                if (mode2 == 1073741824) {
                    zT &= pr0Var.T(1, zH);
                    i7++;
                }
            }
            if (zT) {
                pr0Var.P(mode == i12, mode2 == i12);
            }
        } else {
            z2 = z10;
            yc5Var = yc5Var5;
            i7 = 0;
            zT = false;
        }
        if (zT && i7 == 2) {
            return;
        }
        int i29 = pr0Var.D0;
        if (i5 > 0) {
            int size4 = pr0Var.q0.size();
            boolean zW = pr0Var.W(64);
            yc5 yc5Var6 = pr0Var.u0;
            int i30 = 0;
            while (i30 < size4) {
                or0 or0Var4 = (or0) pr0Var.q0.get(i30);
                if ((or0Var4 instanceof zp2) || (or0Var4 instanceof pw) || or0Var4.F || (zW && (ut2Var = or0Var4.d) != null && (jt7Var = or0Var4.e) != null && ((ee1) ut2Var.e).j && ((ee1) jt7Var.e).j)) {
                    i10 = size4;
                } else {
                    int iJ3 = or0Var4.j(0);
                    int iJ4 = or0Var4.j(1);
                    i10 = size4;
                    boolean z11 = iJ3 == 3 && or0Var4.r != 1 && iJ4 == 3 && or0Var4.s != 1;
                    if (!z11 && pr0Var.W(1) && !(or0Var4 instanceof tb2)) {
                        if (iJ3 == 3 && or0Var4.r == 0 && iJ4 != 3 && !or0Var4.x()) {
                            z11 = true;
                        }
                        if (iJ4 == 3 && or0Var4.s == 0 && iJ3 != 3 && !or0Var4.x()) {
                            z11 = true;
                        }
                        if ((iJ3 == 3 || iJ4 == 3) && or0Var4.W > 0.0f) {
                            z11 = true;
                        }
                    }
                    if (!z11) {
                        n21Var.y(0, or0Var4, yc5Var6);
                    }
                }
                i30++;
                size4 = i10;
            }
            ConstraintLayout constraintLayout = (ConstraintLayout) yc5Var6.g;
            int childCount2 = constraintLayout.getChildCount();
            ArrayList arrayList3 = constraintLayout.y;
            for (int i31 = 0; i31 < childCount2; i31++) {
                constraintLayout.getChildAt(i31);
            }
            int size5 = arrayList3.size();
            if (size5 > 0) {
                for (int i32 = 0; i32 < size5; i32++) {
                    ((xq0) arrayList3.get(i32)).getClass();
                }
            }
        }
        n21Var.I(pr0Var);
        int size6 = arrayList.size();
        if (i5 > 0) {
            n21Var.H(pr0Var, 0, iQ2, iK);
        }
        if (size6 > 0) {
            int[] iArr4 = ((or0) pr0Var).p0;
            boolean z12 = iArr4[0] == 2;
            boolean z13 = iArr4[1] == 2;
            int iMax7 = Math.max(pr0Var.q(), ((or0) pr0Var2).b0);
            int iMax8 = Math.max(pr0Var.k(), ((or0) pr0Var2).c0);
            int i33 = 0;
            boolean z14 = false;
            while (i33 < size6) {
                or0 or0Var5 = (or0) arrayList.get(i33);
                if (or0Var5 instanceof tb2) {
                    int iQ6 = or0Var5.q();
                    int iK7 = or0Var5.k();
                    z3 = z13;
                    z4 = z12;
                    yc5Var3 = yc5Var;
                    boolean zY2 = z14 | n21Var.y(1, or0Var5, yc5Var3);
                    int iQ7 = or0Var5.q();
                    int iK8 = or0Var5.k();
                    if (iQ7 != iQ6) {
                        or0Var5.O(iQ7);
                        if (z4 && or0Var5.r() + or0Var5.U > iMax7) {
                            iMax7 = Math.max(iMax7, or0Var5.i(4).e() + or0Var5.r() + or0Var5.U);
                        }
                        z5 = true;
                    } else {
                        z5 = zY2;
                    }
                    if (iK8 != iK7) {
                        or0Var5.L(iK8);
                        if (z3 && or0Var5.s() + or0Var5.V > iMax8) {
                            iMax8 = Math.max(iMax8, or0Var5.i(5).e() + or0Var5.s() + or0Var5.V);
                        }
                        z5 = true;
                    }
                    z14 = ((tb2) or0Var5).y0 | z5;
                } else {
                    z3 = z13;
                    z4 = z12;
                    yc5Var3 = yc5Var;
                }
                i33++;
                yc5Var = yc5Var3;
                z12 = z4;
                z13 = z3;
            }
            boolean z15 = z13;
            boolean z16 = z12;
            int i34 = 0;
            while (true) {
                yc5 yc5Var7 = yc5Var;
                if (i34 >= 2) {
                    break;
                }
                int i35 = 0;
                while (i35 < size6) {
                    or0 or0Var6 = (or0) arrayList.get(i35);
                    if (((or0Var6 instanceof zr2) && !(or0Var6 instanceof tb2)) || (or0Var6 instanceof zp2) || or0Var6.g0 == 8 || ((z2 && ((ee1) or0Var6.d.e).j && ((ee1) or0Var6.e.e).j) || (or0Var6 instanceof tb2))) {
                        i8 = size6;
                        yc5Var2 = yc5Var7;
                        i9 = i35;
                        zY = z14;
                    } else {
                        int iQ8 = or0Var6.q();
                        int iK9 = or0Var6.k();
                        i8 = size6;
                        int i36 = or0Var6.a0;
                        i9 = i35;
                        zY = n21Var.y(i34 == 1 ? 2 : 1, or0Var6, yc5Var7) | z14;
                        int iQ9 = or0Var6.q();
                        yc5Var2 = yc5Var7;
                        int iK10 = or0Var6.k();
                        if (iQ9 != iQ8) {
                            or0Var6.O(iQ9);
                            if (z16 && or0Var6.r() + or0Var6.U > iMax7) {
                                iMax7 = Math.max(iMax7, or0Var6.i(4).e() + or0Var6.r() + or0Var6.U);
                            }
                            zY = true;
                        }
                        if (iK10 != iK9) {
                            or0Var6.L(iK10);
                            if (z15 && or0Var6.s() + or0Var6.V > iMax8) {
                                iMax8 = Math.max(iMax8, or0Var6.i(5).e() + or0Var6.s() + or0Var6.V);
                            }
                            zY = true;
                        }
                        if (or0Var6.E && i36 != or0Var6.a0) {
                            zY = true;
                        }
                    }
                    z14 = zY;
                    yc5Var7 = yc5Var2;
                    i35 = i9 + 1;
                    size6 = i8;
                }
                int i37 = size6;
                yc5Var = yc5Var7;
                if (!z14) {
                    break;
                }
                i34++;
                n21Var.H(pr0Var, i34, iQ2, iK);
                size6 = i37;
                z14 = false;
            }
        }
        pr0Var.D0 = i29;
        as3.q = pr0Var.W(IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING);
    }

    public final void l(or0 or0Var, zq0 zq0Var, SparseArray sparseArray, int i, int i2) {
        View view = (View) this.x.get(i);
        or0 or0Var2 = (or0) sparseArray.get(i);
        if (or0Var2 == null || view == null || !(view.getLayoutParams() instanceof zq0)) {
            return;
        }
        zq0Var.c0 = true;
        if (i2 == 6) {
            zq0 zq0Var2 = (zq0) view.getLayoutParams();
            zq0Var2.c0 = true;
            zq0Var2.p0.E = true;
        }
        or0Var.i(6).b(or0Var2.i(i2), zq0Var.D, zq0Var.C, true);
        or0Var.E = true;
        or0Var.i(3).j();
        or0Var.i(5).j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            zq0 zq0Var = (zq0) childAt.getLayoutParams();
            or0 or0Var = zq0Var.p0;
            if (childAt.getVisibility() != 8 || zq0Var.d0 || zq0Var.e0 || zIsInEditMode) {
                int iR = or0Var.r();
                int iS = or0Var.s();
                childAt.layout(iR, iS, or0Var.q() + iR, or0Var.k() + iS);
            }
        }
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        if (size > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                ((xq0) arrayList.get(i6)).getClass();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:0x01cf */
    /* JADX WARN: Code duplicated, block: B:125:0x0229 */
    /* JADX WARN: Code duplicated, block: B:287:0x054c */
    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        boolean z;
        int i3;
        boolean z2;
        or0 or0Var;
        int i4;
        or0 or0Var2;
        int i5;
        int i6;
        or0 or0Var3;
        int i7;
        int i8;
        int i9;
        or0 or0Var4;
        int i10;
        or0 or0Var5;
        zq0 zq0Var;
        or0 or0Var6;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        float fAbs;
        int i16;
        byte b;
        SparseArray sparseArray;
        ArrayList arrayList;
        String str;
        int iF;
        int i17;
        or0 or0Var7;
        ConstraintLayout constraintLayout = this;
        boolean z3 = constraintLayout.E;
        constraintLayout.E = z3;
        int i18 = 1;
        int i19 = 0;
        if (!z3) {
            int childCount = constraintLayout.getChildCount();
            for (int i20 = 0; i20 < childCount; i20++) {
                if (constraintLayout.getChildAt(i20).isLayoutRequested()) {
                    constraintLayout.E = true;
                    break;
                }
            }
        }
        boolean z4 = (constraintLayout.getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == constraintLayout.getLayoutDirection();
        pr0 pr0Var = constraintLayout.z;
        pr0Var.v0 = z4;
        if (constraintLayout.E) {
            constraintLayout.E = false;
            int childCount2 = constraintLayout.getChildCount();
            int i21 = 0;
            while (true) {
                if (i21 >= childCount2) {
                    z = false;
                    break;
                } else {
                    if (constraintLayout.getChildAt(i21).isLayoutRequested()) {
                        z = true;
                        break;
                    }
                    i21++;
                }
            }
            if (z) {
                boolean zIsInEditMode = constraintLayout.isInEditMode();
                int childCount3 = constraintLayout.getChildCount();
                for (int i22 = 0; i22 < childCount3; i22++) {
                    or0 or0VarB = constraintLayout.b(constraintLayout.getChildAt(i22));
                    if (or0VarB != null) {
                        or0VarB.C();
                    }
                }
                SparseArray sparseArray2 = constraintLayout.x;
                if (zIsInEditMode) {
                    int i23 = 0;
                    while (i23 < childCount3) {
                        View childAt = constraintLayout.getChildAt(i23);
                        try {
                            String resourceName = constraintLayout.getResources().getResourceName(childAt.getId());
                            Integer numValueOf = Integer.valueOf(childAt.getId());
                            try {
                                if (resourceName != null) {
                                    i17 = i18;
                                    if (constraintLayout.J == null) {
                                        constraintLayout.J = new HashMap();
                                    }
                                    int iIndexOf = resourceName.indexOf("/");
                                    constraintLayout.J.put(iIndexOf != -1 ? resourceName.substring(iIndexOf + 1) : resourceName, numValueOf);
                                } else {
                                    i17 = i18;
                                }
                                int iIndexOf2 = resourceName.indexOf(47);
                                if (iIndexOf2 != -1) {
                                    resourceName = resourceName.substring(iIndexOf2 + 1);
                                }
                                int id = childAt.getId();
                                if (id != 0) {
                                    View viewFindViewById = (View) sparseArray2.get(id);
                                    if (viewFindViewById == null && (viewFindViewById = constraintLayout.findViewById(id)) != null && viewFindViewById != constraintLayout && viewFindViewById.getParent() == constraintLayout) {
                                        constraintLayout.onViewAdded(viewFindViewById);
                                    }
                                    if (viewFindViewById == constraintLayout) {
                                        or0Var7 = pr0Var;
                                    } else {
                                        or0Var7 = viewFindViewById == null ? null : ((zq0) viewFindViewById.getLayoutParams()).p0;
                                    }
                                } else {
                                    or0Var7 = pr0Var;
                                }
                                or0Var7.h0 = resourceName;
                            } catch (Resources.NotFoundException unused) {
                            }
                        } catch (Resources.NotFoundException unused2) {
                            i17 = i18;
                        }
                        i23++;
                        i18 = i17;
                    }
                }
                int i24 = i18;
                if (constraintLayout.I != -1) {
                    for (int i25 = 0; i25 < childCount3; i25++) {
                        constraintLayout.getChildAt(i25).getId();
                    }
                }
                kr0 kr0Var = constraintLayout.G;
                if (kr0Var != null) {
                    kr0Var.a(constraintLayout);
                }
                pr0Var.q0.clear();
                ArrayList arrayList2 = constraintLayout.y;
                int size = arrayList2.size();
                if (size > 0) {
                    int i26 = 0;
                    while (i26 < size) {
                        xq0 xq0Var = (xq0) arrayList2.get(i26);
                        HashMap map = xq0Var.D;
                        if (xq0Var.isInEditMode()) {
                            xq0Var.setIds(xq0Var.B);
                        }
                        zr2 zr2Var = xq0Var.A;
                        if (zr2Var == null) {
                            sparseArray = sparseArray2;
                            arrayList = arrayList2;
                        } else {
                            zr2Var.r0 = i19;
                            Arrays.fill(zr2Var.q0, (Object) null);
                            int i27 = i19;
                            while (i27 < xq0Var.y) {
                                int i28 = xq0Var.x[i27];
                                View view = (View) sparseArray2.get(i28);
                                if (view == null && (iF = xq0Var.f(constraintLayout, (str = (String) map.get(Integer.valueOf(i28))))) != 0) {
                                    xq0Var.x[i27] = iF;
                                    map.put(Integer.valueOf(iF), str);
                                    view = (View) sparseArray2.get(iF);
                                }
                                View view2 = view;
                                if (view2 != null) {
                                    zr2 zr2Var2 = xq0Var.A;
                                    or0 or0VarB2 = constraintLayout.b(view2);
                                    zr2Var2.getClass();
                                    if (or0VarB2 != zr2Var2 && or0VarB2 != null) {
                                        int i29 = zr2Var2.r0 + 1;
                                        or0[] or0VarArr = zr2Var2.q0;
                                        if (i29 > or0VarArr.length) {
                                            zr2Var2.q0 = (or0[]) Arrays.copyOf(or0VarArr, or0VarArr.length * 2);
                                        }
                                        or0[] or0VarArr2 = zr2Var2.q0;
                                        int i30 = zr2Var2.r0;
                                        or0VarArr2[i30] = or0VarB2;
                                        zr2Var2.r0 = i30 + 1;
                                    }
                                }
                                i27++;
                                sparseArray2 = sparseArray2;
                                arrayList2 = arrayList2;
                            }
                            sparseArray = sparseArray2;
                            arrayList = arrayList2;
                            xq0Var.A.S();
                        }
                        i26++;
                        sparseArray2 = sparseArray;
                        arrayList2 = arrayList;
                        i19 = 0;
                    }
                }
                int i31 = 2;
                for (int i32 = 0; i32 < childCount3; i32++) {
                    constraintLayout.getChildAt(i32);
                }
                SparseArray sparseArray3 = constraintLayout.K;
                sparseArray3.clear();
                sparseArray3.put(0, pr0Var);
                sparseArray3.put(constraintLayout.getId(), pr0Var);
                for (int i33 = 0; i33 < childCount3; i33++) {
                    View childAt2 = constraintLayout.getChildAt(i33);
                    sparseArray3.put(childAt2.getId(), constraintLayout.b(childAt2));
                }
                int i34 = 0;
                while (i34 < childCount3) {
                    View childAt3 = constraintLayout.getChildAt(i34);
                    or0 or0VarB3 = constraintLayout.b(childAt3);
                    if (or0VarB3 == null) {
                        i3 = i34;
                        z2 = z;
                        i13 = i31;
                    } else {
                        zq0 zq0Var2 = (zq0) childAt3.getLayoutParams();
                        pr0Var.q0.add(or0VarB3);
                        or0 or0Var8 = or0VarB3.T;
                        if (or0Var8 != null) {
                            ((pr0) or0Var8).q0.remove(or0VarB3);
                            or0VarB3.C();
                        }
                        or0VarB3.T = pr0Var;
                        zq0Var2.a();
                        or0VarB3.g0 = childAt3.getVisibility();
                        or0VarB3.f0 = childAt3;
                        if (childAt3 instanceof xq0) {
                            ((xq0) childAt3).h(or0VarB3, pr0Var.v0);
                        }
                        if (zq0Var2.d0) {
                            zp2 zp2Var = (zp2) or0VarB3;
                            int i35 = zq0Var2.m0;
                            int i36 = zq0Var2.n0;
                            float f = zq0Var2.o0;
                            if (f == -1.0f) {
                                b = -1;
                                if (i35 != -1) {
                                    if (i35 > -1) {
                                        zp2Var.q0 = -1.0f;
                                        zp2Var.r0 = i35;
                                        zp2Var.s0 = -1;
                                    }
                                    i3 = i34;
                                    z2 = z;
                                    i13 = i31;
                                } else if (i36 == -1 || i36 <= -1) {
                                    i3 = i34;
                                    z2 = z;
                                    i13 = i31;
                                } else {
                                    zp2Var.q0 = -1.0f;
                                    zp2Var.r0 = -1;
                                    zp2Var.s0 = i36;
                                    i3 = i34;
                                    z2 = z;
                                    i13 = i31;
                                }
                            } else if (f > -1.0f) {
                                zp2Var.q0 = f;
                                b = -1;
                                zp2Var.r0 = -1;
                                zp2Var.s0 = -1;
                                i3 = i34;
                                z2 = z;
                                i13 = i31;
                            } else {
                                i3 = i34;
                                z2 = z;
                                i13 = i31;
                            }
                        } else {
                            int i37 = zq0Var2.f0;
                            int i38 = zq0Var2.g0;
                            int i39 = zq0Var2.h0;
                            int i40 = zq0Var2.i0;
                            int i41 = zq0Var2.j0;
                            int i42 = zq0Var2.k0;
                            i3 = i34;
                            float f2 = zq0Var2.l0;
                            int i43 = zq0Var2.p;
                            z2 = z;
                            if (i43 != -1) {
                                or0 or0Var9 = (or0) sparseArray3.get(i43);
                                if (or0Var9 != null) {
                                    float f3 = zq0Var2.r;
                                    or0VarB3.v(7, 7, zq0Var2.q, 0, or0Var9);
                                    or0VarB3.D = f3;
                                }
                                constraintLayout = this;
                                or0Var6 = or0VarB3;
                                zq0Var = zq0Var2;
                                i7 = 4;
                                i6 = 2;
                            } else {
                                if (i37 != -1) {
                                    or0 or0Var10 = (or0) sparseArray3.get(i37);
                                    if (or0Var10 != null) {
                                        or0Var = or0VarB3;
                                        i4 = 2;
                                        or0Var.v(2, 2, ((ViewGroup.MarginLayoutParams) zq0Var2).leftMargin, i41, or0Var10);
                                    } else {
                                        or0Var = or0VarB3;
                                        i4 = 2;
                                    }
                                    i5 = i4;
                                } else {
                                    or0Var = or0VarB3;
                                    i4 = 2;
                                    if (i38 == -1 || (or0Var2 = (or0) sparseArray3.get(i38)) == null) {
                                        i5 = i4;
                                    } else {
                                        or0Var.v(2, 4, ((ViewGroup.MarginLayoutParams) zq0Var2).leftMargin, i41, or0Var2);
                                        i5 = 2;
                                    }
                                }
                                if (i39 != -1) {
                                    or0 or0Var11 = (or0) sparseArray3.get(i39);
                                    if (or0Var11 != null) {
                                        or0Var.v(4, i5, ((ViewGroup.MarginLayoutParams) zq0Var2).rightMargin, i42, or0Var11);
                                    }
                                    i6 = i5;
                                } else {
                                    i6 = i5;
                                    if (i40 != -1 && (or0Var3 = (or0) sparseArray3.get(i40)) != null) {
                                        or0Var.v(4, 4, ((ViewGroup.MarginLayoutParams) zq0Var2).rightMargin, i42, or0Var3);
                                    }
                                }
                                i7 = 4;
                                int i44 = zq0Var2.i;
                                if (i44 != -1) {
                                    or0 or0Var12 = (or0) sparseArray3.get(i44);
                                    if (or0Var12 != null) {
                                        i11 = 3;
                                        or0Var.v(3, 3, ((ViewGroup.MarginLayoutParams) zq0Var2).topMargin, zq0Var2.x, or0Var12);
                                    } else {
                                        i11 = 3;
                                    }
                                    i9 = i11;
                                    i8 = -1;
                                } else {
                                    int i45 = zq0Var2.j;
                                    i8 = -1;
                                    if (i45 == -1 || (or0Var4 = (or0) sparseArray3.get(i45)) == null) {
                                        i9 = 3;
                                    } else {
                                        or0Var.v(3, 5, ((ViewGroup.MarginLayoutParams) zq0Var2).topMargin, zq0Var2.x, or0Var4);
                                        i9 = 3;
                                    }
                                }
                                int i46 = zq0Var2.k;
                                if (i46 != i8) {
                                    or0 or0Var13 = (or0) sparseArray3.get(i46);
                                    if (or0Var13 != null) {
                                        int i47 = i9;
                                        or0Var.v(5, i47, ((ViewGroup.MarginLayoutParams) zq0Var2).bottomMargin, zq0Var2.z, or0Var13);
                                        i10 = i47;
                                    } else {
                                        i10 = i9;
                                    }
                                } else {
                                    i10 = i9;
                                    int i48 = zq0Var2.l;
                                    if (i48 != i8 && (or0Var5 = (or0) sparseArray3.get(i48)) != null) {
                                        or0Var.v(5, 5, ((ViewGroup.MarginLayoutParams) zq0Var2).bottomMargin, zq0Var2.z, or0Var5);
                                    }
                                }
                                zq0Var = zq0Var2;
                                int i49 = zq0Var.m;
                                if (i49 != -1) {
                                    constraintLayout = this;
                                    or0Var6 = or0Var;
                                    constraintLayout.l(or0Var6, zq0Var, sparseArray3, i49, 6);
                                } else {
                                    int i50 = zq0Var.n;
                                    if (i50 != -1) {
                                        constraintLayout = this;
                                        or0Var6 = or0Var;
                                        constraintLayout.l(or0Var6, zq0Var, sparseArray3, i50, i10);
                                    } else {
                                        int i51 = zq0Var.o;
                                        constraintLayout = this;
                                        or0Var6 = or0Var;
                                        if (i51 != -1) {
                                            constraintLayout.l(or0Var6, zq0Var, sparseArray3, i51, 5);
                                        }
                                    }
                                }
                                if (f2 >= 0.0f) {
                                    or0Var6.d0 = f2;
                                }
                                float f4 = zq0Var.F;
                                if (f4 >= 0.0f) {
                                    or0Var6.e0 = f4;
                                }
                            }
                            if (zIsInEditMode && ((i16 = zq0Var.T) != -1 || zq0Var.U != -1)) {
                                int i52 = zq0Var.U;
                                or0Var6.Y = i16;
                                or0Var6.Z = i52;
                            }
                            if (zq0Var.a0) {
                                or0Var6.M(i24);
                                or0Var6.O(((ViewGroup.MarginLayoutParams) zq0Var).width);
                                if (((ViewGroup.MarginLayoutParams) zq0Var).width == -2) {
                                    or0Var6.M(i31);
                                }
                            } else if (((ViewGroup.MarginLayoutParams) zq0Var).width == -1) {
                                if (zq0Var.W) {
                                    or0Var6.M(3);
                                } else {
                                    or0Var6.M(4);
                                }
                                or0Var6.i(i6).g = ((ViewGroup.MarginLayoutParams) zq0Var).leftMargin;
                                or0Var6.i(i7).g = ((ViewGroup.MarginLayoutParams) zq0Var).rightMargin;
                            } else {
                                or0Var6.M(3);
                                or0Var6.O(0);
                            }
                            if (zq0Var.b0) {
                                i12 = -1;
                                or0Var6.N(1);
                                or0Var6.L(((ViewGroup.MarginLayoutParams) zq0Var).height);
                                if (((ViewGroup.MarginLayoutParams) zq0Var).height == -2) {
                                    or0Var6.N(2);
                                }
                            } else {
                                i12 = -1;
                                if (((ViewGroup.MarginLayoutParams) zq0Var).height == -1) {
                                    if (zq0Var.X) {
                                        or0Var6.N(3);
                                    } else {
                                        or0Var6.N(4);
                                    }
                                    or0Var6.i(3).g = ((ViewGroup.MarginLayoutParams) zq0Var).topMargin;
                                    or0Var6.i(5).g = ((ViewGroup.MarginLayoutParams) zq0Var).bottomMargin;
                                } else {
                                    or0Var6.N(3);
                                    or0Var6.L(0);
                                }
                            }
                            String str2 = zq0Var.G;
                            if (str2 == null || str2.length() == 0) {
                                or0Var6.W = 0.0f;
                            } else {
                                int length = str2.length();
                                int iIndexOf3 = str2.indexOf(44);
                                if (iIndexOf3 <= 0 || iIndexOf3 >= length - 1) {
                                    i14 = i12;
                                    i15 = 0;
                                } else {
                                    String strSubstring = str2.substring(0, iIndexOf3);
                                    i14 = strSubstring.equalsIgnoreCase("W") ? 0 : strSubstring.equalsIgnoreCase("H") ? 1 : i12;
                                    i15 = iIndexOf3 + 1;
                                }
                                int iIndexOf4 = str2.indexOf(58);
                                try {
                                    if (iIndexOf4 < 0 || iIndexOf4 >= length - 1) {
                                        String strSubstring2 = str2.substring(i15);
                                        if (strSubstring2.length() > 0) {
                                            fAbs = Float.parseFloat(strSubstring2);
                                        } else {
                                            fAbs = 0.0f;
                                        }
                                    } else {
                                        String strSubstring3 = str2.substring(i15, iIndexOf4);
                                        String strSubstring4 = str2.substring(iIndexOf4 + 1);
                                        if (strSubstring3.length() <= 0 || strSubstring4.length() <= 0) {
                                            fAbs = 0.0f;
                                        } else {
                                            float f5 = Float.parseFloat(strSubstring3);
                                            float f6 = Float.parseFloat(strSubstring4);
                                            if (f5 <= 0.0f || f6 <= 0.0f) {
                                                fAbs = 0.0f;
                                            } else {
                                                fAbs = i14 == 1 ? Math.abs(f6 / f5) : Math.abs(f5 / f6);
                                            }
                                        }
                                    }
                                } catch (NumberFormatException unused3) {
                                }
                                if (fAbs > 0.0f) {
                                    or0Var6.W = fAbs;
                                    or0Var6.X = i14;
                                }
                            }
                            float f7 = zq0Var.H;
                            float[] fArr = or0Var6.k0;
                            fArr[0] = f7;
                            i24 = 1;
                            fArr[1] = zq0Var.I;
                            or0Var6.i0 = zq0Var.J;
                            or0Var6.j0 = zq0Var.K;
                            int i53 = zq0Var.Z;
                            if (i53 >= 0 && i53 <= 3) {
                                or0Var6.q = i53;
                            }
                            int i54 = zq0Var.L;
                            int i55 = zq0Var.N;
                            int i56 = zq0Var.P;
                            float f8 = zq0Var.R;
                            or0Var6.r = i54;
                            or0Var6.u = i55;
                            if (i56 == Integer.MAX_VALUE) {
                                i56 = 0;
                            }
                            or0Var6.v = i56;
                            or0Var6.w = f8;
                            if (f8 > 0.0f && f8 < 1.0f && i54 == 0) {
                                or0Var6.r = 2;
                            }
                            int i57 = zq0Var.M;
                            int i58 = zq0Var.O;
                            int i59 = zq0Var.Q;
                            float f9 = zq0Var.S;
                            or0Var6.s = i57;
                            or0Var6.x = i58;
                            if (i59 == Integer.MAX_VALUE) {
                                i59 = 0;
                            }
                            or0Var6.y = i59;
                            or0Var6.z = f9;
                            if (f9 <= 0.0f || f9 >= 1.0f || i57 != 0) {
                                i13 = 2;
                            } else {
                                i13 = 2;
                                or0Var6.s = 2;
                            }
                        }
                    }
                    i34 = i3 + 1;
                    i31 = i13;
                    z = z2;
                }
            }
            if (z) {
                pr0Var.r0.I(pr0Var);
            }
        }
        pr0Var.w0.getClass();
        constraintLayout.k(pr0Var, constraintLayout.F, i, i2);
        int iQ = pr0Var.q();
        int iK = pr0Var.k();
        boolean z5 = pr0Var.E0;
        boolean z6 = pr0Var.F0;
        yc5 yc5Var = constraintLayout.L;
        int i60 = yc5Var.d;
        int iResolveSizeAndState = View.resolveSizeAndState(iQ + yc5Var.c, i, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(iK + i60, i2, 0) & 16777215;
        int iMin = Math.min(constraintLayout.C, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(constraintLayout.D, iResolveSizeAndState2);
        if (z5) {
            iMin |= 16777216;
        }
        if (z6) {
            iMin2 |= 16777216;
        }
        constraintLayout.setMeasuredDimension(iMin, iMin2);
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        or0 or0VarB = b(view);
        if ((view instanceof Guideline) && !(or0VarB instanceof zp2)) {
            zq0 zq0Var = (zq0) view.getLayoutParams();
            zp2 zp2Var = new zp2();
            zq0Var.p0 = zp2Var;
            zq0Var.d0 = true;
            zp2Var.S(zq0Var.V);
        }
        if (view instanceof xq0) {
            xq0 xq0Var = (xq0) view;
            xq0Var.i();
            ((zq0) view.getLayoutParams()).e0 = true;
            ArrayList arrayList = this.y;
            if (!arrayList.contains(xq0Var)) {
                arrayList.add(xq0Var);
            }
        }
        this.x.put(view.getId(), view);
        this.E = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.x.remove(view.getId());
        or0 or0VarB = b(view);
        this.z.q0.remove(or0VarB);
        or0VarB.C();
        this.y.remove(view);
        this.E = true;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.E = true;
        super.requestLayout();
    }

    public void setConstraintSet(kr0 kr0Var) {
        this.G = kr0Var;
    }

    @Override // android.view.View
    public void setId(int i) {
        int id = getId();
        SparseArray sparseArray = this.x;
        sparseArray.remove(id);
        super.setId(i);
        sparseArray.put(getId(), this);
    }

    public void setMaxHeight(int i) {
        if (i == this.D) {
            return;
        }
        this.D = i;
        requestLayout();
    }

    public void setMaxWidth(int i) {
        if (i == this.C) {
            return;
        }
        this.C = i;
        requestLayout();
    }

    public void setMinHeight(int i) {
        if (i == this.B) {
            return;
        }
        this.B = i;
        requestLayout();
    }

    public void setMinWidth(int i) {
        if (i == this.A) {
            return;
        }
        this.A = i;
        requestLayout();
    }

    public void setOnConstraintsChanged(sr0 sr0Var) {
        s58 s58Var = this.H;
        if (s58Var != null) {
            s58Var.getClass();
        }
    }

    public void setOptimizationLevel(int i) {
        this.F = i;
        pr0 pr0Var = this.z;
        pr0Var.D0 = i;
        as3.q = pr0Var.W(IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.x = new SparseArray();
        this.y = new ArrayList(4);
        this.z = new pr0();
        this.A = 0;
        this.B = 0;
        this.C = Integer.MAX_VALUE;
        this.D = Integer.MAX_VALUE;
        this.E = true;
        this.F = 257;
        this.G = null;
        this.H = null;
        this.I = -1;
        this.J = new HashMap();
        this.K = new SparseArray();
        this.L = new yc5(this, this);
        c(attributeSet, 0, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.x = new SparseArray();
        this.y = new ArrayList(4);
        this.z = new pr0();
        this.A = 0;
        this.B = 0;
        this.C = Integer.MAX_VALUE;
        this.D = Integer.MAX_VALUE;
        this.E = true;
        this.F = 257;
        this.G = null;
        this.H = null;
        this.I = -1;
        this.J = new HashMap();
        this.K = new SparseArray();
        this.L = new yc5(this, this);
        c(attributeSet, i, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.x = new SparseArray();
        this.y = new ArrayList(4);
        this.z = new pr0();
        this.A = 0;
        this.B = 0;
        this.C = Integer.MAX_VALUE;
        this.D = Integer.MAX_VALUE;
        this.E = true;
        this.F = 257;
        this.G = null;
        this.H = null;
        this.I = -1;
        this.J = new HashMap();
        this.K = new SparseArray();
        this.L = new yc5(this, this);
        c(attributeSet, i, i2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        zq0 zq0Var = new zq0(layoutParams);
        zq0Var.a = -1;
        zq0Var.b = -1;
        zq0Var.c = -1.0f;
        zq0Var.d = true;
        zq0Var.e = -1;
        zq0Var.f = -1;
        zq0Var.g = -1;
        zq0Var.h = -1;
        zq0Var.i = -1;
        zq0Var.j = -1;
        zq0Var.k = -1;
        zq0Var.l = -1;
        zq0Var.m = -1;
        zq0Var.n = -1;
        zq0Var.o = -1;
        zq0Var.p = -1;
        zq0Var.q = 0;
        zq0Var.r = 0.0f;
        zq0Var.s = -1;
        zq0Var.t = -1;
        zq0Var.u = -1;
        zq0Var.v = -1;
        zq0Var.w = Integer.MIN_VALUE;
        zq0Var.x = Integer.MIN_VALUE;
        zq0Var.y = Integer.MIN_VALUE;
        zq0Var.z = Integer.MIN_VALUE;
        zq0Var.A = Integer.MIN_VALUE;
        zq0Var.B = Integer.MIN_VALUE;
        zq0Var.C = Integer.MIN_VALUE;
        zq0Var.D = 0;
        zq0Var.E = 0.5f;
        zq0Var.F = 0.5f;
        zq0Var.G = null;
        zq0Var.H = -1.0f;
        zq0Var.I = -1.0f;
        zq0Var.J = 0;
        zq0Var.K = 0;
        zq0Var.L = 0;
        zq0Var.M = 0;
        zq0Var.N = 0;
        zq0Var.O = 0;
        zq0Var.P = 0;
        zq0Var.Q = 0;
        zq0Var.R = 1.0f;
        zq0Var.S = 1.0f;
        zq0Var.T = -1;
        zq0Var.U = -1;
        zq0Var.V = -1;
        zq0Var.W = false;
        zq0Var.X = false;
        zq0Var.Y = null;
        zq0Var.Z = 0;
        zq0Var.a0 = true;
        zq0Var.b0 = true;
        zq0Var.c0 = false;
        zq0Var.d0 = false;
        zq0Var.e0 = false;
        zq0Var.f0 = -1;
        zq0Var.g0 = -1;
        zq0Var.h0 = -1;
        zq0Var.i0 = -1;
        zq0Var.j0 = Integer.MIN_VALUE;
        zq0Var.k0 = Integer.MIN_VALUE;
        zq0Var.l0 = 0.5f;
        zq0Var.p0 = new or0();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            ((ViewGroup.MarginLayoutParams) zq0Var).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) zq0Var).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) zq0Var).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) zq0Var).bottomMargin = marginLayoutParams.bottomMargin;
            zq0Var.setMarginStart(marginLayoutParams.getMarginStart());
            zq0Var.setMarginEnd(marginLayoutParams.getMarginEnd());
        }
        if (!(layoutParams instanceof zq0)) {
            return zq0Var;
        }
        zq0 zq0Var2 = (zq0) layoutParams;
        zq0Var.a = zq0Var2.a;
        zq0Var.b = zq0Var2.b;
        zq0Var.c = zq0Var2.c;
        zq0Var.d = zq0Var2.d;
        zq0Var.e = zq0Var2.e;
        zq0Var.f = zq0Var2.f;
        zq0Var.g = zq0Var2.g;
        zq0Var.h = zq0Var2.h;
        zq0Var.i = zq0Var2.i;
        zq0Var.j = zq0Var2.j;
        zq0Var.k = zq0Var2.k;
        zq0Var.l = zq0Var2.l;
        zq0Var.m = zq0Var2.m;
        zq0Var.n = zq0Var2.n;
        zq0Var.o = zq0Var2.o;
        zq0Var.p = zq0Var2.p;
        zq0Var.q = zq0Var2.q;
        zq0Var.r = zq0Var2.r;
        zq0Var.s = zq0Var2.s;
        zq0Var.t = zq0Var2.t;
        zq0Var.u = zq0Var2.u;
        zq0Var.v = zq0Var2.v;
        zq0Var.w = zq0Var2.w;
        zq0Var.x = zq0Var2.x;
        zq0Var.y = zq0Var2.y;
        zq0Var.z = zq0Var2.z;
        zq0Var.A = zq0Var2.A;
        zq0Var.B = zq0Var2.B;
        zq0Var.C = zq0Var2.C;
        zq0Var.D = zq0Var2.D;
        zq0Var.E = zq0Var2.E;
        zq0Var.F = zq0Var2.F;
        zq0Var.G = zq0Var2.G;
        zq0Var.H = zq0Var2.H;
        zq0Var.I = zq0Var2.I;
        zq0Var.J = zq0Var2.J;
        zq0Var.K = zq0Var2.K;
        zq0Var.W = zq0Var2.W;
        zq0Var.X = zq0Var2.X;
        zq0Var.L = zq0Var2.L;
        zq0Var.M = zq0Var2.M;
        zq0Var.N = zq0Var2.N;
        zq0Var.P = zq0Var2.P;
        zq0Var.O = zq0Var2.O;
        zq0Var.Q = zq0Var2.Q;
        zq0Var.R = zq0Var2.R;
        zq0Var.S = zq0Var2.S;
        zq0Var.T = zq0Var2.T;
        zq0Var.U = zq0Var2.U;
        zq0Var.V = zq0Var2.V;
        zq0Var.a0 = zq0Var2.a0;
        zq0Var.b0 = zq0Var2.b0;
        zq0Var.c0 = zq0Var2.c0;
        zq0Var.d0 = zq0Var2.d0;
        zq0Var.f0 = zq0Var2.f0;
        zq0Var.g0 = zq0Var2.g0;
        zq0Var.h0 = zq0Var2.h0;
        zq0Var.i0 = zq0Var2.i0;
        zq0Var.j0 = zq0Var2.j0;
        zq0Var.k0 = zq0Var2.k0;
        zq0Var.l0 = zq0Var2.l0;
        zq0Var.Y = zq0Var2.Y;
        zq0Var.Z = zq0Var2.Z;
        zq0Var.p0 = zq0Var2.p0;
        return zq0Var;
    }
}
