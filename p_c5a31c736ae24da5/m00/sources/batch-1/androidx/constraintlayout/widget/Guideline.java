package androidx.constraintlayout.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class Guideline extends View {
    public boolean x;

    public Guideline(Context context) {
        super(context);
        this.x = true;
        super.setVisibility(8);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public void setFilterRedundantCalls(boolean z) {
        this.x = z;
    }

    public void setGuidelineBegin(int i) {
        zq0 zq0Var = (zq0) getLayoutParams();
        if (this.x && zq0Var.a == i) {
            return;
        }
        zq0Var.a = i;
        setLayoutParams(zq0Var);
    }

    public void setGuidelineEnd(int i) {
        zq0 zq0Var = (zq0) getLayoutParams();
        if (this.x && zq0Var.b == i) {
            return;
        }
        zq0Var.b = i;
        setLayoutParams(zq0Var);
    }

    public void setGuidelinePercent(float f) {
        zq0 zq0Var = (zq0) getLayoutParams();
        if (this.x && zq0Var.c == f) {
            return;
        }
        zq0Var.c = f;
        setLayoutParams(zq0Var);
    }

    public Guideline(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.x = true;
        super.setVisibility(8);
    }

    public Guideline(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.x = true;
        super.setVisibility(8);
    }

    public Guideline(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        this.x = true;
        super.setVisibility(8);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public void setVisibility(int i) {
    }
}
