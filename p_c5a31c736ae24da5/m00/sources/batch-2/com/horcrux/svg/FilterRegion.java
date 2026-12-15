package com.horcrux.svg;

import android.graphics.Rect;
import android.graphics.RectF;
import com.facebook.react.bridge.Dynamic;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class FilterRegion {
    ua6 mH;
    ua6 mW;
    ua6 mX;
    ua6 mY;

    private double getRelativeOrDefault(VirtualView virtualView, ua6 ua6Var, float f, double d) {
        return (ua6Var == null || ua6Var.b == SVGLength$UnitType.UNKNOWN) ? d : virtualView.relativeOn(ua6Var, f);
    }

    public Rect getCropRect(VirtualView virtualView, t82 t82Var, RectF rectF) {
        double relativeOrDefault;
        double dRelativeOnFraction;
        double dRelativeOnFraction2;
        double relativeOrDefault2;
        if (rectF == null) {
            return new Rect(0, 0, 0, 0);
        }
        if (t82Var == t82.y) {
            dRelativeOnFraction2 = virtualView.relativeOnFraction(this.mX, rectF.width()) + ((double) rectF.left);
            dRelativeOnFraction = virtualView.relativeOnFraction(this.mY, rectF.height()) + ((double) rectF.top);
            relativeOrDefault = virtualView.relativeOnFraction(this.mW, rectF.width());
            relativeOrDefault2 = virtualView.relativeOnFraction(this.mH, rectF.height());
        } else {
            float canvasWidth = virtualView.getSvgView().getCanvasWidth();
            float canvasHeight = virtualView.getSvgView().getCanvasHeight();
            double relativeOrDefault3 = getRelativeOrDefault(virtualView, this.mX, canvasWidth, rectF.left);
            double relativeOrDefault4 = getRelativeOrDefault(virtualView, this.mY, canvasHeight, rectF.top);
            relativeOrDefault = getRelativeOrDefault(virtualView, this.mW, canvasWidth, rectF.width());
            dRelativeOnFraction = relativeOrDefault4;
            dRelativeOnFraction2 = relativeOrDefault3;
            relativeOrDefault2 = getRelativeOrDefault(virtualView, this.mH, canvasHeight, rectF.height());
        }
        return new Rect((int) dRelativeOnFraction2, (int) dRelativeOnFraction, (int) (dRelativeOnFraction2 + relativeOrDefault), (int) (dRelativeOnFraction + relativeOrDefault2));
    }

    public void setHeight(Dynamic dynamic) {
        this.mH = ua6.b(dynamic);
    }

    public void setWidth(Dynamic dynamic) {
        this.mW = ua6.b(dynamic);
    }

    public void setX(Dynamic dynamic) {
        this.mX = ua6.b(dynamic);
    }

    public void setY(Dynamic dynamic) {
        this.mY = ua6.b(dynamic);
    }
}
