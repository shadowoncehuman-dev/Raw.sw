package defpackage;

import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fc7 extends ViewGroup.MarginLayoutParams {
    public int a;
    public int b;

    public fc7(int i) {
        this(i, (Object) null);
        this.b = 0;
        this.a = 8388627;
    }

    public fc7(fc7 fc7Var) {
        super((ViewGroup.MarginLayoutParams) fc7Var);
        this.a = 0;
        this.a = fc7Var.a;
    }

    public fc7(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.a = 0;
    }

    public fc7(int i, Object obj) {
        super(-2, i);
        this.a = 8388627;
    }

    public fc7(int i, int i2) {
        this(-2, (Object) null);
        this.b = 0;
        this.a = i;
    }
}
