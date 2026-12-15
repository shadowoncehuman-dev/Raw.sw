package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c61 implements bt6 {
    public final double A;
    public final Drawable x;
    public final int y;
    public final int z;

    public c61(Drawable drawable) {
        drawable.getClass();
        this.x = drawable;
        this.y = drawable.getIntrinsicWidth();
        this.z = drawable.getIntrinsicHeight();
        this.A = 1.0d;
    }

    @Override // defpackage.bt6
    public final co2 createGlideModelProvider(Context context) {
        return new b61(this.x);
    }

    @Override // defpackage.bt6
    public final c36 createGlideOptions(Context context) {
        qy qyVarD = ((c36) new c36().o(true)).d(qi1.b);
        qyVarD.getClass();
        return (c36) qyVarD;
    }

    @Override // defpackage.bt6
    public final int getHeight() {
        return this.z;
    }

    @Override // defpackage.bt6
    public final double getPixelCount() {
        return getScale() * getScale() * ((double) (getHeight() * getWidth()));
    }

    @Override // defpackage.bt6
    public final double getScale() {
        return this.A;
    }

    @Override // defpackage.bt6
    public final int getWidth() {
        return this.y;
    }

    @Override // defpackage.bt6
    public final boolean usesPlaceholderContentFit() {
        return true;
    }
}
