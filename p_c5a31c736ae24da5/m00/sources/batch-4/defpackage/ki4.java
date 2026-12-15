package defpackage;

import android.text.Layout;
import android.text.SpannableString;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ki4 extends Layout {
    public static final /* synthetic */ int b = 0;
    public final Layout a;

    public ki4(Layout layout, SpannableString spannableString) {
        super(spannableString, layout.getPaint(), layout.getWidth(), layout.getAlignment(), layout.getSpacingMultiplier(), layout.getSpacingAdd());
        this.a = layout;
    }

    @Override // android.text.Layout
    public final int getBottomPadding() {
        return this.a.getBottomPadding();
    }

    @Override // android.text.Layout
    public final int getEllipsisCount(int i) {
        return this.a.getEllipsisCount(i);
    }

    @Override // android.text.Layout
    public final int getEllipsisStart(int i) {
        return this.a.getEllipsisStart(i);
    }

    @Override // android.text.Layout
    public final int getEllipsizedWidth() {
        return this.a.getEllipsizedWidth();
    }

    @Override // android.text.Layout
    public final boolean getLineContainsTab(int i) {
        return this.a.getLineContainsTab(i);
    }

    @Override // android.text.Layout
    public final int getLineCount() {
        return this.a.getLineCount();
    }

    @Override // android.text.Layout
    public final int getLineDescent(int i) {
        return this.a.getLineDescent(i);
    }

    @Override // android.text.Layout
    public final Layout.Directions getLineDirections(int i) {
        Layout.Directions lineDirections = this.a.getLineDirections(i);
        lineDirections.getClass();
        return lineDirections;
    }

    @Override // android.text.Layout
    public final float getLineLeft(int i) {
        return this.a.getLineLeft(i);
    }

    @Override // android.text.Layout
    public final float getLineMax(int i) {
        return this.a.getLineMax(i);
    }

    @Override // android.text.Layout
    public final float getLineRight(int i) {
        return this.a.getLineRight(i);
    }

    @Override // android.text.Layout
    public final int getLineStart(int i) {
        return this.a.getLineStart(i);
    }

    @Override // android.text.Layout
    public final int getLineTop(int i) {
        return this.a.getLineTop(i);
    }

    @Override // android.text.Layout
    public final float getLineWidth(int i) {
        return this.a.getLineWidth(i);
    }

    @Override // android.text.Layout
    public final int getParagraphDirection(int i) {
        return this.a.getParagraphDirection(i);
    }

    @Override // android.text.Layout
    public final int getTopPadding() {
        return this.a.getTopPadding();
    }

    @Override // android.text.Layout
    public final boolean isFallbackLineSpacingEnabled() {
        return this.a.isFallbackLineSpacingEnabled();
    }
}
