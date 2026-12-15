package defpackage;

import android.content.Context;
import com.google.android.material.appbar.MaterialToolbar;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kw6 extends lw6 {
    public final MaterialToolbar c0;
    public bh d0;

    public kw6(Context context) {
        super(context);
        MaterialToolbar materialToolbar = new MaterialToolbar(context);
        materialToolbar.setElevation(0.0f);
        materialToolbar.setLayoutParams(new me(-2));
        this.c0 = materialToolbar;
        addView(getToolbar());
    }

    public final bh getManagedTitleView$react_native_screens_release() {
        return this.d0;
    }

    @Override // defpackage.lw6
    public MaterialToolbar getToolbar() {
        return this.c0;
    }

    public final void setManagedTitleView$react_native_screens_release(bh bhVar) {
        this.d0 = bhVar;
    }
}
