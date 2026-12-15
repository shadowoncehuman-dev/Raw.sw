package com.horcrux.svg;

import android.content.res.AssetManager;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Region;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import defpackage.dr0;
import defpackage.to;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y0 extends z0 {
    public Path N;
    public String O;
    public o97 P;
    public final ArrayList Q;
    public final ArrayList R;
    public final AssetManager S;

    public y0(z97 z97Var) {
        super(z97Var);
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.S = this.mContext.getResources().getAssets();
    }

    @Override // com.horcrux.svg.z0, com.horcrux.svg.VirtualView
    public final void clearCache() {
        this.N = null;
        super.clearCache();
    }

    @Override // com.horcrux.svg.z0, com.horcrux.svg.g, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public final void draw(Canvas canvas, Paint paint, float f) {
        if (this.O == null) {
            clip(canvas, paint);
            i(canvas, paint, f);
            return;
        }
        ua6 ua6Var = this.C;
        if (ua6Var != null && ua6Var.a != 0.0d) {
            if (setupFillPaint(paint, this.fillOpacity * f)) {
                u(canvas, paint);
            }
            if (setupStrokePaint(paint, f * this.strokeOpacity)) {
                u(canvas, paint);
                return;
            }
            return;
        }
        ArrayList arrayList = this.Q;
        int size = arrayList.size();
        if (size > 0) {
            t(paint, l().r);
            for (int i = 0; i < size; i++) {
                String str = (String) arrayList.get(i);
                Matrix matrix = (Matrix) this.R.get(i);
                canvas.save();
                canvas.concat(matrix);
                canvas.drawText(str, 0.0f, 0.0f, paint);
                canvas.restore();
            }
        }
        j(canvas, paint, f);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x0227 */
    /* JADX WARN: Code duplicated, block: B:102:0x0236 */
    /* JADX WARN: Code duplicated, block: B:103:0x0243 */
    /* JADX WARN: Code duplicated, block: B:106:0x0259 */
    /* JADX WARN: Code duplicated, block: B:108:0x026f */
    /* JADX WARN: Code duplicated, block: B:110:0x027a */
    /* JADX WARN: Code duplicated, block: B:111:0x0283 */
    /* JADX WARN: Code duplicated, block: B:112:0x0285 */
    /* JADX WARN: Code duplicated, block: B:113:0x0288 */
    /* JADX WARN: Code duplicated, block: B:117:0x02b9 */
    /* JADX WARN: Code duplicated, block: B:119:0x02bf */
    /* JADX WARN: Code duplicated, block: B:125:0x02d6 */
    /* JADX WARN: Code duplicated, block: B:128:0x02de */
    /* JADX WARN: Code duplicated, block: B:130:0x02e4 */
    /* JADX WARN: Code duplicated, block: B:136:0x02f7 */
    /* JADX WARN: Code duplicated, block: B:138:0x02fb */
    /* JADX WARN: Code duplicated, block: B:141:0x0303 */
    /* JADX WARN: Code duplicated, block: B:143:0x030a */
    /* JADX WARN: Code duplicated, block: B:145:0x030e */
    /* JADX WARN: Code duplicated, block: B:147:0x0316 */
    /* JADX WARN: Code duplicated, block: B:148:0x0318 */
    /* JADX WARN: Code duplicated, block: B:149:0x031b */
    /* JADX WARN: Code duplicated, block: B:150:0x031e */
    /* JADX WARN: Code duplicated, block: B:151:0x0321 */
    /* JADX WARN: Code duplicated, block: B:152:0x0324 */
    /* JADX WARN: Code duplicated, block: B:153:0x0329 */
    /* JADX WARN: Code duplicated, block: B:154:0x033d */
    /* JADX WARN: Code duplicated, block: B:155:0x0340 */
    /* JADX WARN: Code duplicated, block: B:165:0x035e */
    /* JADX WARN: Code duplicated, block: B:206:0x0432 */
    /* JADX WARN: Code duplicated, block: B:208:0x043e */
    /* JADX WARN: Code duplicated, block: B:210:0x0449 */
    /* JADX WARN: Code duplicated, block: B:213:0x0455 */
    /* JADX WARN: Code duplicated, block: B:219:0x0483 */
    /* JADX WARN: Code duplicated, block: B:220:0x048f */
    /* JADX WARN: Code duplicated, block: B:223:0x0495 */
    /* JADX WARN: Code duplicated, block: B:224:0x0497 */
    /* JADX WARN: Code duplicated, block: B:226:0x049a */
    /* JADX WARN: Code duplicated, block: B:227:0x049d */
    /* JADX WARN: Code duplicated, block: B:230:0x04a5 */
    /* JADX WARN: Code duplicated, block: B:231:0x04a9 */
    /* JADX WARN: Code duplicated, block: B:234:0x04ce */
    /* JADX WARN: Code duplicated, block: B:237:0x0500 */
    /* JADX WARN: Code duplicated, block: B:240:0x0540 */
    /* JADX WARN: Code duplicated, block: B:241:0x0542 */
    /* JADX WARN: Code duplicated, block: B:300:0x02d6 */
    /* JADX WARN: Code duplicated, block: B:304:0x02f7 */
    /* JADX WARN: Code duplicated, block: B:312:0x045b */
    /* JADX WARN: Code duplicated, block: B:66:0x016a */
    /* JADX WARN: Code duplicated, block: B:87:0x01ed */
    /* JADX WARN: Code duplicated, block: B:89:0x01f6 */
    /* JADX WARN: Code duplicated, block: B:90:0x01f8 */
    /* JADX WARN: Code duplicated, block: B:93:0x0200 */
    /* JADX WARN: Code duplicated, block: B:94:0x0202 */
    /* JADX WARN: Code duplicated, block: B:97:0x021c */
    /* JADX WARN: Code duplicated, block: B:99:0x0225 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r25v10 */
    /* JADX WARN: Type inference failed for: r25v11 */
    /* JADX WARN: Type inference failed for: r25v12 */
    /* JADX WARN: Type inference failed for: r25v8 */
    /* JADX WARN: Type inference failed for: r25v9 */
    /*  JADX ERROR: OOOO000oooO0O in pass: RegionMakerVisitor
        ooo0oOOo0o0Oo.OOOO000oooO0O: Not found exit edge by exit block: B:68:0x019f
        	at oO0oooOO000.o0o0oOO0O00O00o.OooO0o0O00OOO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:3)
        	at O0oooOooOOO.o00OO0OoO0O00o.o00OO0OoO0O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:99)
        	at O0oooOooOOO.o00OO0OoO0O00o.O0Oo00Oo00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:181)
        	at O0oooOooOOO.o00OO0OoO0O00o.o000O0OOoo0(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:73)
        	at O0oooOooOOO.OOoooOoOo0OO.o00OO0OoO0O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:45)
        	at O0oooOooOOO.OOoooOoOo0OO.OOOO000oooO0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:64)
        	at O0oooOooOOO.O0OOo00OooOo0.OOO0OooOo0O000(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:135)
        	at O0oooOooOOO.OOoooOoOo0OO.o00OO0OoO0O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:148)
        	at O0oooOooOOO.OOoooOoOo0OO.OOOO000oooO0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:64)
        	at O0oooOooOOO.O0OOo00OooOo0.OOO0OooOo0O000(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:157)
        	at O0oooOooOOO.OOoooOoOo0OO.o00OO0OoO0O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:148)
        	at O0oooOooOOO.OOoooOoOo0OO.OOOO000oooO0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:64)
        	at O0oooOooOOO.O0OOo00OooOo0.OOO0OooOo0O000(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:157)
        	at O0oooOooOOO.OOoooOoOo0OO.o00OO0OoO0O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:148)
        	at O0oooOooOOO.OOoooOoOo0OO.OOOO000oooO0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:64)
        	at O0oooOooOOO.OOoooOoOo0OO.oOooOO00oo0(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:7)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.O0ooOOOO00OOOOO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:23)
        */
    @Override // com.horcrux.svg.z0, com.horcrux.svg.g, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public final android.graphics.Path getPath(android.graphics.Canvas r79, android.graphics.Paint r80) {
        /*
            Method dump skipped, instruction units count: 1870
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.horcrux.svg.y0.getPath(android.graphics.Canvas, android.graphics.Paint):android.graphics.Path");
    }

    @Override // com.horcrux.svg.g, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public final int hitTest(float[] fArr) {
        Region region;
        if (this.O == null) {
            return super.hitTest(fArr);
        }
        if (this.mPath != null && this.mInvertible) {
            float[] fArr2 = new float[2];
            this.mInvMatrix.mapPoints(fArr2, fArr);
            int iRound = Math.round(fArr2[0]);
            int iRound2 = Math.round(fArr2[1]);
            initBounds();
            Region region2 = this.mRegion;
            if ((region2 != null && region2.contains(iRound, iRound2)) || ((region = this.mStrokeRegion) != null && region.contains(iRound, iRound2))) {
                if (getClipPath() == null || this.mClipRegion.contains(iRound, iRound2)) {
                    return getId();
                }
                return -1;
            }
        }
        return -1;
    }

    @Override // com.horcrux.svg.z0, com.horcrux.svg.VirtualView, android.view.View
    public final void invalidate() {
        this.N = null;
        super.invalidate();
    }

    @Override // com.horcrux.svg.z0
    public final double q(Paint paint) {
        if (!Double.isNaN(this.M)) {
            return this.M;
        }
        String str = this.O;
        double dQ = 0.0d;
        if (str == null) {
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (childAt instanceof z0) {
                    dQ = ((z0) childAt).q(paint) + dQ;
                }
            }
            this.M = dQ;
            return dQ;
        }
        if (str.length() == 0) {
            this.M = 0.0d;
            return 0.0d;
        }
        rc2 rc2Var = l().r;
        t(paint, rc2Var);
        s(paint, rc2Var);
        double dMeasureText = paint.measureText(str);
        this.M = dMeasureText;
        return dMeasureText;
    }

    public final void s(Paint paint, rc2 rc2Var) {
        double d = rc2Var.n;
        String str = rc2Var.g;
        paint.setLetterSpacing((float) (d / (rc2Var.a * ((double) this.mScale))));
        if (d == 0.0d && rc2Var.i == 1) {
            paint.setFontFeatureSettings("'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk','kern', 'hlig', 'cala', " + str);
        } else {
            paint.setFontFeatureSettings("'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk','kern', 'liga' 0, 'clig' 0, 'dlig' 0, 'hlig' 0, 'cala' 0, " + str);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            gu5.D(paint, "'wght' " + rc2Var.f + rc2Var.h);
        }
    }

    public final void t(Paint paint, rc2 rc2Var) {
        Typeface typefaceCreateFromAsset;
        q97 q97Var = rc2Var.e;
        String str = rc2Var.h;
        int i = 0;
        boolean z = q97Var == q97.z || rc2Var.f >= 550;
        boolean z2 = rc2Var.c == 2;
        if (z && z2) {
            i = 3;
        } else if (z) {
            i = 1;
        } else if (z2) {
            i = 2;
        }
        int i2 = rc2Var.f;
        String str2 = rc2Var.b;
        Typeface typefaceB = null;
        AssetManager assetManager = this.S;
        if (str2 != null && str2.length() > 0) {
            String strJ = dr0.j("fonts/", str2, ".otf");
            String strJ2 = dr0.j("fonts/", str2, ".ttf");
            if (Build.VERSION.SDK_INT >= 26) {
                gu5.h();
                Typeface.Builder builderC = gu5.c(assetManager, strJ);
                gu5.q(builderC, "'wght' " + i2 + str);
                gu5.p(builderC, i2);
                gu5.r(builderC, z2);
                typefaceB = gu5.d(builderC);
                if (typefaceB == null) {
                    gu5.h();
                    Typeface.Builder builderC2 = gu5.c(assetManager, strJ2);
                    gu5.q(builderC2, "'wght' " + i2 + str);
                    gu5.p(builderC2, i2);
                    gu5.r(builderC2, z2);
                    typefaceCreateFromAsset = gu5.d(builderC2);
                    typefaceB = typefaceCreateFromAsset;
                }
            } else {
                try {
                    typefaceB = Typeface.create(Typeface.createFromAsset(assetManager, strJ), i);
                } catch (Exception unused) {
                    try {
                        typefaceCreateFromAsset = Typeface.createFromAsset(assetManager, strJ2);
                        try {
                            typefaceB = Typeface.create(typefaceCreateFromAsset, i);
                        } catch (Exception unused2) {
                            typefaceB = typefaceCreateFromAsset;
                        }
                    } catch (Exception unused3) {
                    }
                }
            }
        }
        if (typefaceB == null) {
            try {
                r21 r21Var = r21.A;
                if (r21Var == null) {
                    r21Var = new r21(ko5.e);
                    r21.A = r21Var;
                }
                str2.getClass();
                assetManager.getClass();
                ko5 ko5Var = (ko5) r21Var.x;
                ko5Var.getClass();
                typefaceB = ko5Var.b(str2, new jo5(i, -1), assetManager);
            } catch (Exception unused4) {
            }
        }
        if (Build.VERSION.SDK_INT >= 28) {
            typefaceB = vv3.e(typefaceB, i2, z2);
        }
        paint.setLinearText(true);
        paint.setSubpixelText(true);
        paint.setTypeface(typefaceB);
        paint.setTextSize((float) (rc2Var.a * ((double) this.mScale)));
        paint.setLetterSpacing(0.0f);
    }

    public final void u(Canvas canvas, Paint paint) {
        Layout.Alignment alignment;
        ro2 ro2VarL = l();
        n();
        rc2 rc2Var = ro2VarL.r;
        TextPaint textPaint = new TextPaint(paint);
        t(textPaint, rc2Var);
        s(textPaint, rc2Var);
        double d = ro2VarL.q;
        int iY = bv0.y(rc2Var.j);
        if (iY != 1) {
            alignment = iY != 2 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
        } else {
            alignment = Layout.Alignment.ALIGN_CENTER;
        }
        SpannableString spannableString = new SpannableString(this.O);
        StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(spannableString, 0, spannableString.length(), textPaint, (int) to.i(this.C, canvas.getWidth(), this.mScale, d)).setAlignment(alignment).setLineSpacing(0.0f, 1.0f).setIncludePad(true).setBreakStrategy(1).setHyphenationFrequency(1).build();
        int lineAscent = staticLayoutBuild.getLineAscent(0);
        float fC = (float) ro2VarL.c(0.0d);
        float fD = (float) (ro2VarL.d() + ((double) lineAscent));
        m();
        canvas.save();
        canvas.translate(fC, fD);
        staticLayoutBuild.draw(canvas);
        canvas.restore();
    }
}
