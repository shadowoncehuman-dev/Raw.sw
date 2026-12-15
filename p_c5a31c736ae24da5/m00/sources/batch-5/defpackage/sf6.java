package defpackage;

import android.view.View;
import android.view.ViewParent;
import com.facebook.react.bridge.WritableNativeMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sf6 extends i12 {
    public int C;
    public int D;
    public boolean E;
    public rf6 F;
    public boolean G;

    public final of6 getConfig() {
        ViewParent parent = getParent();
        tz0 tz0Var = parent instanceof tz0 ? (tz0) parent : null;
        if (tz0Var != null) {
            return tz0Var.getConfig();
        }
        return null;
    }

    public final rf6 getType() {
        return this.F;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (z) {
            int i5 = i3 - i;
            int i6 = i4 - i2;
            if (this.E) {
                float fU = ve2.u(this, i5);
                float fU2 = ve2.u(this, i6);
                float fU3 = ve2.u(this, i);
                float fU4 = ve2.u(this, i2);
                if (Math.abs(((i12) this).y - fU) >= 0.9f || Math.abs(((i12) this).z - fU2) >= 0.9f || Math.abs(((i12) this).A - fU3) >= 0.9f || Math.abs(((i12) this).B - fU4) >= 0.9f) {
                    ((i12) this).y = fU;
                    ((i12) this).z = fU2;
                    ((i12) this).A = fU3;
                    ((i12) this).B = fU4;
                    WritableNativeMap writableNativeMap = new WritableNativeMap();
                    writableNativeMap.putDouble("frameWidth", fU);
                    writableNativeMap.putDouble("frameHeight", fU2);
                    writableNativeMap.putDouble("contentOffsetX", fU3);
                    writableNativeMap.putDouble("contentOffsetY", fU4);
                    zz6 zz6Var = ((i12) this).x;
                    if (zz6Var != null) {
                        zz6Var.updateState(writableNativeMap);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getMode(i) == 1073741824 && View.MeasureSpec.getMode(i2) == 1073741824) {
            this.C = View.MeasureSpec.getSize(i);
            this.D = View.MeasureSpec.getSize(i2);
            this.E = true;
            Object parent = getParent();
            if (parent != null) {
                forceLayout();
                ((View) parent).requestLayout();
            }
        }
        setMeasuredDimension(this.C, this.D);
    }

    public final void setHiddenBySearchBar$react_native_screens_release(boolean z) {
        this.G = z;
        super.setVisibility(z ? 8 : 0);
    }

    public final void setType(rf6 rf6Var) {
        rf6Var.getClass();
        this.F = rf6Var;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (!this.G || i == 8) {
            super.setVisibility(i);
        }
    }
}
