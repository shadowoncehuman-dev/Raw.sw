package defpackage;

import android.os.Handler;
import com.swmansion.rnscreens.ScreenStackFragment;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zp0 implements il2 {
    public Object A;
    public boolean x = true;
    public boolean y;
    public Object z;

    public aq0 a() {
        return new aq0(this.x, this.y, (String[]) this.z, (String[]) this.A);
    }

    public void b(ug0... ug0VarArr) {
        if (!this.x) {
            p70.s("no cipher suites for cleartext connections");
            return;
        }
        ArrayList arrayList = new ArrayList(ug0VarArr.length);
        for (ug0 ug0Var : ug0VarArr) {
            arrayList.add(ug0Var.a);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        c((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public void c(String... strArr) {
        if (!this.x) {
            p70.s("no cipher suites for cleartext connections");
        } else if (strArr.length != 0) {
            this.z = (String[]) strArr.clone();
        } else {
            p70.s("At least one cipher suite is required");
        }
    }

    public void d() {
        tw4 tw4VarA;
        ScreenStackFragment screenStackFragment = (ScreenStackFragment) this.z;
        if (this.x || !this.y) {
            return;
        }
        xf2 xf2VarO = screenStackFragment.o();
        if (xf2VarO != null && (tw4VarA = xf2VarO.a()) != null) {
            tw4VarA.a(screenStackFragment, (fz0) this.A);
        }
        this.x = true;
    }

    public void e(wb7... wb7VarArr) {
        if (!this.x) {
            p70.s("no TLS versions for cleartext connections");
            return;
        }
        ArrayList arrayList = new ArrayList(wb7VarArr.length);
        for (wb7 wb7Var : wb7VarArr) {
            arrayList.add(wb7Var.x);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        f((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public void f(String... strArr) {
        if (!this.x) {
            p70.s("no TLS versions for cleartext connections");
        } else if (strArr.length != 0) {
            this.A = (String[]) strArr.clone();
        } else {
            p70.s("At least one TLS version is required");
        }
    }

    public void onSuccess(Object obj) {
        s64 s64Var = (s64) obj;
        l74 l74Var = ((x74) this.A).g;
        Handler handler = l74Var.l;
        r64 r64Var = (r64) this.z;
        sq7.S(handler, new j03(l74Var, r64Var, new t74(this, s64Var, this.x, this.y, r64Var)));
    }

    public void g(Throwable th) {
    }
}
