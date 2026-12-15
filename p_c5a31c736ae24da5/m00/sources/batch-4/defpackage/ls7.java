package defpackage;

import android.content.res.ColorStateList;
import android.graphics.Paint;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ls7 extends os7 {
    public qi2 d;
    public float e;
    public qi2 f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public Paint.Cap l;
    public Paint.Join m;
    public float n;

    @Override // defpackage.ns7
    public final boolean a() {
        return this.f.F() || this.d.F();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003a */
    /* JADX WARN: Code duplicated, block: B:7:0x001e */
    @Override // defpackage.ns7
    public final boolean b(int[] iArr) {
        boolean z;
        qi2 qi2Var = this.f;
        boolean z2 = true;
        if (qi2Var.F()) {
            ColorStateList colorStateList = (ColorStateList) qi2Var.A;
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (colorForState != qi2Var.y) {
                qi2Var.y = colorForState;
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        qi2 qi2Var2 = this.d;
        if (qi2Var2.F()) {
            ColorStateList colorStateList2 = (ColorStateList) qi2Var2.A;
            int colorForState2 = colorStateList2.getColorForState(iArr, colorStateList2.getDefaultColor());
            if (colorForState2 != qi2Var2.y) {
                qi2Var2.y = colorForState2;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        return z | z2;
    }

    public float getFillAlpha() {
        return this.h;
    }

    public int getFillColor() {
        return this.f.y;
    }

    public float getStrokeAlpha() {
        return this.g;
    }

    public int getStrokeColor() {
        return this.d.y;
    }

    public float getStrokeWidth() {
        return this.e;
    }

    public float getTrimPathEnd() {
        return this.j;
    }

    public float getTrimPathOffset() {
        return this.k;
    }

    public float getTrimPathStart() {
        return this.i;
    }

    public void setFillAlpha(float f) {
        this.h = f;
    }

    public void setFillColor(int i) {
        this.f.y = i;
    }

    public void setStrokeAlpha(float f) {
        this.g = f;
    }

    public void setStrokeColor(int i) {
        this.d.y = i;
    }

    public void setStrokeWidth(float f) {
        this.e = f;
    }

    public void setTrimPathEnd(float f) {
        this.j = f;
    }

    public void setTrimPathOffset(float f) {
        this.k = f;
    }

    public void setTrimPathStart(float f) {
        this.i = f;
    }
}
