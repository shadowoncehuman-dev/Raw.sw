package com.horcrux.svg;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c extends RenderableView {
    public ua6 A;
    public ua6 x;
    public ua6 y;
    public ua6 z;

    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public final Path getPath(Canvas canvas, Paint paint) {
        Path path = new Path();
        double dRelativeOnWidth = relativeOnWidth(this.x);
        double dRelativeOnHeight = relativeOnHeight(this.y);
        double dRelativeOnWidth2 = relativeOnWidth(this.z);
        double dRelativeOnHeight2 = relativeOnHeight(this.A);
        double d = dRelativeOnWidth - dRelativeOnWidth2;
        double d2 = dRelativeOnHeight - dRelativeOnHeight2;
        double d3 = dRelativeOnWidth + dRelativeOnWidth2;
        double d4 = dRelativeOnHeight + dRelativeOnHeight2;
        path.addOval(new RectF((float) d, (float) d2, (float) d3, (float) d4), Path.Direction.CW);
        ArrayList<r15> arrayList = new ArrayList<>();
        this.elements = arrayList;
        arrayList.add(new r15(3, new u75[]{new u75(dRelativeOnWidth, d2)}));
        this.elements.add(new r15(4, new u75[]{new u75(dRelativeOnWidth, d2), new u75(d3, dRelativeOnHeight)}));
        this.elements.add(new r15(4, new u75[]{new u75(d3, dRelativeOnHeight), new u75(dRelativeOnWidth, d4)}));
        this.elements.add(new r15(4, new u75[]{new u75(dRelativeOnWidth, d4), new u75(d, dRelativeOnHeight)}));
        this.elements.add(new r15(4, new u75[]{new u75(d, dRelativeOnHeight), new u75(dRelativeOnWidth, d2)}));
        return path;
    }
}
