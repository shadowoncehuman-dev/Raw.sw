package com.horcrux.svg;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a extends RenderableView {
    public ua6 x;
    public ua6 y;
    public ua6 z;

    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public final Path getPath(Canvas canvas, Paint paint) {
        Path path = new Path();
        double dRelativeOnWidth = relativeOnWidth(this.x);
        double dRelativeOnHeight = relativeOnHeight(this.y);
        double dRelativeOnOther = relativeOnOther(this.z);
        path.addCircle((float) dRelativeOnWidth, (float) dRelativeOnHeight, (float) dRelativeOnOther, Path.Direction.CW);
        ArrayList<r15> arrayList = new ArrayList<>();
        this.elements = arrayList;
        double d = dRelativeOnHeight - dRelativeOnOther;
        arrayList.add(new r15(3, new u75[]{new u75(dRelativeOnWidth, d)}));
        double d2 = dRelativeOnWidth + dRelativeOnOther;
        this.elements.add(new r15(4, new u75[]{new u75(dRelativeOnWidth, d), new u75(d2, dRelativeOnHeight)}));
        double d3 = dRelativeOnHeight + dRelativeOnOther;
        this.elements.add(new r15(4, new u75[]{new u75(d2, dRelativeOnHeight), new u75(dRelativeOnWidth, d3)}));
        double d4 = dRelativeOnWidth - dRelativeOnOther;
        this.elements.add(new r15(4, new u75[]{new u75(dRelativeOnWidth, d3), new u75(d4, dRelativeOnHeight)}));
        this.elements.add(new r15(4, new u75[]{new u75(d4, dRelativeOnHeight), new u75(dRelativeOnWidth, d)}));
        return path;
    }
}
