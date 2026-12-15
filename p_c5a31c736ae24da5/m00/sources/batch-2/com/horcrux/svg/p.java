package com.horcrux.svg;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class p extends RenderableView {
    public ua6 A;
    public ua6 B;
    public ua6 C;
    public ua6 x;
    public ua6 y;
    public ua6 z;

    /* JADX WARN: Code duplicated, block: B:17:0x005c */
    /* JADX WARN: Code duplicated, block: B:20:0x0064 */
    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public final Path getPath(Canvas canvas, Paint paint) {
        double dRelativeOnWidth;
        double dRelativeOnHeight;
        double d;
        double d2;
        Path path = new Path();
        double dRelativeOnWidth2 = relativeOnWidth(this.x);
        double dRelativeOnHeight2 = relativeOnHeight(this.y);
        double dRelativeOnWidth3 = relativeOnWidth(this.z);
        double dRelativeOnHeight3 = relativeOnHeight(this.A);
        ua6 ua6Var = this.B;
        if (ua6Var == null && this.C == null) {
            path.addRect((float) dRelativeOnWidth2, (float) dRelativeOnHeight2, (float) (dRelativeOnWidth2 + dRelativeOnWidth3), (float) (dRelativeOnHeight2 + dRelativeOnHeight3), Path.Direction.CW);
            path.close();
        } else {
            ua6 ua6Var2 = this.C;
            if (ua6Var == null) {
                dRelativeOnWidth = relativeOnHeight(ua6Var2);
            } else {
                if (ua6Var2 == null) {
                    dRelativeOnWidth = relativeOnWidth(ua6Var);
                } else {
                    dRelativeOnWidth = relativeOnWidth(ua6Var);
                    dRelativeOnHeight = relativeOnHeight(this.C);
                }
                d = dRelativeOnWidth3 / 2.0d;
                if (dRelativeOnWidth > d) {
                    dRelativeOnWidth = d;
                }
                d2 = dRelativeOnHeight3 / 2.0d;
                if (dRelativeOnHeight > d2) {
                    dRelativeOnHeight = d2;
                }
                path.addRoundRect((float) dRelativeOnWidth2, (float) dRelativeOnHeight2, (float) (dRelativeOnWidth2 + dRelativeOnWidth3), (float) (dRelativeOnHeight2 + dRelativeOnHeight3), (float) dRelativeOnWidth, (float) dRelativeOnHeight, Path.Direction.CW);
            }
            dRelativeOnHeight = dRelativeOnWidth;
            d = dRelativeOnWidth3 / 2.0d;
            if (dRelativeOnWidth > d) {
                dRelativeOnWidth = d;
            }
            d2 = dRelativeOnHeight3 / 2.0d;
            if (dRelativeOnHeight > d2) {
                dRelativeOnHeight = d2;
            }
            path.addRoundRect((float) dRelativeOnWidth2, (float) dRelativeOnHeight2, (float) (dRelativeOnWidth2 + dRelativeOnWidth3), (float) (dRelativeOnHeight2 + dRelativeOnHeight3), (float) dRelativeOnWidth, (float) dRelativeOnHeight, Path.Direction.CW);
        }
        ArrayList<r15> arrayList = new ArrayList<>();
        this.elements = arrayList;
        arrayList.add(new r15(3, new u75[]{new u75(dRelativeOnWidth2, dRelativeOnHeight2)}));
        double d3 = dRelativeOnWidth3 + dRelativeOnWidth2;
        this.elements.add(new r15(4, new u75[]{new u75(d3, dRelativeOnHeight2)}));
        double d4 = dRelativeOnHeight2 + dRelativeOnHeight3;
        this.elements.add(new r15(4, new u75[]{new u75(d3, d4)}));
        this.elements.add(new r15(4, new u75[]{new u75(dRelativeOnWidth2, d4)}));
        this.elements.add(new r15(4, new u75[]{new u75(dRelativeOnWidth2, dRelativeOnHeight2)}));
        return path;
    }
}
