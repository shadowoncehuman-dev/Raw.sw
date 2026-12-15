package defpackage;

import android.view.MenuInflater;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class lr7 {
    public final /* synthetic */ int x = 2;
    public Object y;
    public boolean z;

    public lr7(String str, boolean z) {
        this.y = str;
        this.z = z;
    }

    public Integer a(lr7 lr7Var) {
        lr7Var.getClass();
        k14 k14Var = vz7.a;
        if (this == lr7Var) {
            return 0;
        }
        k14 k14Var2 = vz7.a;
        Integer num = (Integer) k14Var2.get(this);
        Integer num2 = (Integer) k14Var2.get(lr7Var);
        if (num == null || num2 == null || num.equals(num2)) {
            return null;
        }
        return Integer.valueOf(num.intValue() - num2.intValue());
    }

    public abstract void b();

    public abstract View c();

    public String d() {
        return (String) this.y;
    }

    public abstract jb4 e();

    public abstract MenuInflater f();

    public abstract CharSequence h();

    public abstract CharSequence i();

    public abstract void j();

    public abstract boolean k();

    public abstract void m(View view);

    public abstract void n(int i);

    public abstract void p(CharSequence charSequence);

    public abstract void q(int i);

    public abstract void r(CharSequence charSequence);

    public abstract void s(boolean z);

    public String toString() {
        switch (this.x) {
            case 1:
                return d();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ lr7() {
    }

    public lr7(boolean z, String str) {
        this.z = z;
        this.y = str;
    }

    public lr7 l() {
        return this;
    }
}
