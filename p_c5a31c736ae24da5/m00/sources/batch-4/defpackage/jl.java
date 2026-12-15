package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jl {
    public int a;
    public int b;

    public /* synthetic */ jl(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public void a(int i) {
        int i2;
        int i3 = this.b;
        if (i3 < i || (i2 = this.a) <= 0) {
            g12.w("com.facebook.imagepipeline.memory.BasePool.Counter", "Unexpected decrement of %d. Current numBytes = %d, count = %d", new Object[]{Integer.valueOf(i), Integer.valueOf(this.b), Integer.valueOf(this.a)});
        } else {
            this.a = i2 - 1;
            this.b = i3 - i;
        }
    }

    public int b() {
        int i = this.b;
        if (i == 2) {
            return 10;
        }
        if (i == 5) {
            return 11;
        }
        if (i == 29) {
            return 12;
        }
        if (i == 42) {
            return 16;
        }
        if (i != 22) {
            return i != 23 ? 0 : 15;
        }
        return 1073741824;
    }

    public void c(rx5 rx5Var) {
        View view = rx5Var.a;
        this.a = view.getLeft();
        this.b = view.getTop();
        view.getRight();
        view.getBottom();
    }
}
