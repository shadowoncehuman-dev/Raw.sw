package com.horcrux.svg;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.ViewParent;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableMap;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class z0 extends g {
    public ua6 C;
    public ua6 D;
    public String E;
    public int F;
    public p97 G;
    public ArrayList H;
    public ArrayList I;
    public ArrayList J;
    public ArrayList K;
    public ArrayList L;
    public double M;

    public z0(ReactContext reactContext) {
        super(reactContext);
        this.C = null;
        this.D = null;
        this.E = null;
        this.F = 1;
        this.M = Double.NaN;
    }

    @Override // com.horcrux.svg.VirtualView
    public void clearCache() {
        this.M = Double.NaN;
        super.clearCache();
    }

    @Override // com.horcrux.svg.g, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public void draw(Canvas canvas, Paint paint, float f) {
        o(canvas);
        clip(canvas, paint);
        p(canvas, paint);
        n();
        i(canvas, paint, f);
        m();
    }

    @Override // com.horcrux.svg.g, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public Path getPath(Canvas canvas, Paint paint) {
        Path path = this.mPath;
        if (path != null) {
            return path;
        }
        o(canvas);
        return p(canvas, paint);
    }

    @Override // com.horcrux.svg.VirtualView, android.view.View
    public void invalidate() {
        if (this.mPath == null) {
            return;
        }
        super.invalidate();
        ViewParent parent = getParent();
        while (parent instanceof z0) {
            this = (z0) parent;
            parent = this.getParent();
        }
        this.clearChildCache();
    }

    @Override // com.horcrux.svg.g
    public final Path k(Canvas canvas, Paint paint) {
        return getPath(canvas, paint);
    }

    @Override // com.horcrux.svg.g
    public void n() {
        boolean z = ((this instanceof o97) || (this instanceof y0)) ? false : true;
        ro2 ro2VarL = l();
        ReadableMap readableMap = this.x;
        ArrayList arrayList = this.H;
        ArrayList arrayList2 = this.I;
        ArrayList arrayList3 = this.K;
        ArrayList arrayList4 = this.L;
        ArrayList arrayList5 = this.J;
        if (z) {
            ro2VarL.F = 0;
            ro2VarL.E = 0;
            ro2VarL.D = 0;
            ro2VarL.C = 0;
            ro2VarL.B = 0;
            ro2VarL.K = -1;
            ro2VarL.J = -1;
            ro2VarL.I = -1;
            ro2VarL.H = -1;
            ro2VarL.G = -1;
            ro2VarL.v = 0.0d;
            ro2VarL.u = 0.0d;
            ro2VarL.t = 0.0d;
            ro2VarL.s = 0.0d;
        }
        ro2VarL.f(this, readableMap);
        if (arrayList != null && arrayList.size() != 0) {
            ro2VarL.B++;
            ro2VarL.G = -1;
            ro2VarL.g.add(-1);
            ua6[] ua6VarArrA = ro2.a(arrayList);
            ro2VarL.w = ua6VarArrA;
            ro2VarL.b.add(ua6VarArrA);
        }
        if (arrayList2 != null && arrayList2.size() != 0) {
            ro2VarL.C++;
            ro2VarL.H = -1;
            ro2VarL.h.add(-1);
            ua6[] ua6VarArrA2 = ro2.a(arrayList2);
            ro2VarL.x = ua6VarArrA2;
            ro2VarL.c.add(ua6VarArrA2);
        }
        if (arrayList3 != null && arrayList3.size() != 0) {
            ro2VarL.D++;
            ro2VarL.I = -1;
            ro2VarL.i.add(-1);
            ua6[] ua6VarArrA3 = ro2.a(arrayList3);
            ro2VarL.y = ua6VarArrA3;
            ro2VarL.d.add(ua6VarArrA3);
        }
        if (arrayList4 != null && arrayList4.size() != 0) {
            ro2VarL.E++;
            ro2VarL.J = -1;
            ro2VarL.j.add(-1);
            ua6[] ua6VarArrA4 = ro2.a(arrayList4);
            ro2VarL.z = ua6VarArrA4;
            ro2VarL.e.add(ua6VarArrA4);
        }
        if (arrayList5 != null && arrayList5.size() != 0) {
            ro2VarL.F++;
            ro2VarL.K = -1;
            ro2VarL.k.add(-1);
            int size = arrayList5.size();
            double[] dArr = new double[size];
            for (int i = 0; i < size; i++) {
                dArr[i] = ((ua6) arrayList5.get(i)).a;
            }
            ro2VarL.A = dArr;
            ro2VarL.f.add(dArr);
        }
        ro2VarL.e();
    }

    public final Path p(Canvas canvas, Paint paint) {
        Path path = this.mPath;
        if (path != null) {
            return path;
        }
        n();
        this.mPath = super.getPath(canvas, paint);
        m();
        return this.mPath;
    }

    public double q(Paint paint) {
        if (!Double.isNaN(this.M)) {
            return this.M;
        }
        double dQ = 0.0d;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof z0) {
                dQ = ((z0) childAt).q(paint) + dQ;
            }
        }
        this.M = dQ;
        return dQ;
    }

    public void r(String str) {
        this.G = p97.a(str);
        invalidate();
    }
}
