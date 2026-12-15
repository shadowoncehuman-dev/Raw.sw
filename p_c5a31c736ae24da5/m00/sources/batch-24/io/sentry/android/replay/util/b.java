package io.sentry.android.replay.util;

import androidx.compose.ui.text.TextLayoutResult;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b implements m {
    public final TextLayoutResult x;

    static {
        int i = TextLayoutResult.$stable;
    }

    public b(TextLayoutResult textLayoutResult) {
        this.x = textLayoutResult;
    }

    @Override // io.sentry.android.replay.util.m
    public final int a(int i) {
        return vl8.K(this.x.getLineTop(i));
    }

    public final boolean b() {
        return this.x.getMultiParagraph().getWidth() > ((float) ((int) (this.x.getSize-YbymL2g() >> 32)));
    }

    @Override // io.sentry.android.replay.util.m
    public final int k(int i) {
        return vl8.K(this.x.getLineBottom(i));
    }

    @Override // io.sentry.android.replay.util.m
    public final int m() {
        return this.x.getLineCount();
    }

    @Override // io.sentry.android.replay.util.m
    public final float o(int i) {
        boolean zB = b();
        TextLayoutResult textLayoutResult = this.x;
        return zB ? textLayoutResult.getMultiParagraph().getLineWidth(i) : textLayoutResult.getLineRight(i);
    }

    @Override // io.sentry.android.replay.util.m
    public final Integer r() {
        return null;
    }

    @Override // io.sentry.android.replay.util.m
    public final float t(int i) {
        if (b()) {
            return 0.0f;
        }
        return this.x.getLineLeft(i);
    }
}
