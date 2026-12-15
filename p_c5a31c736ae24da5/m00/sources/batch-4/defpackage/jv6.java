package defpackage;

import android.media.MediaCodec;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;
import com.facebook.react.uimanager.UIManagerModule;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jv6 implements kv6, j44, hb4, rj7, lx {
    public Object x;

    public /* synthetic */ jv6(Object obj) {
        this.x = obj;
    }

    public void b(int i, hp0 hp0Var, long j, int i2) {
        ((MediaCodec) this.x).queueSecureInputBuffer(i, 0, (MediaCodec.CryptoInfo) hp0Var.i, j, i2);
    }

    public void c(Bundle bundle) {
        ((MediaCodec) this.x).setParameters(bundle);
    }

    public void d(int i, int i2, long j, int i3) {
        ((MediaCodec) this.x).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // defpackage.lx
    public void e(int i) {
        ((xo2) this.x).e(i);
    }

    @Override // defpackage.lx
    public void f() {
        ((xo2) this.x).f();
    }

    public boolean g(jb4 jb4Var, MenuItem menuItem) {
        return false;
    }

    public Iterator h(qi2 qi2Var, CharSequence charSequence) {
        return new iv6(this, qi2Var, charSequence, 0);
    }

    public boolean i() {
        ni8 ni8Var = (ni8) this.x;
        try {
            l11 l11VarA = m68.a(ni8Var.x);
            if (l11VarA != null) {
                return l11VarA.c(128, "com.android.vending").versionCode >= 80837300;
            }
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.L.b("Failed to get PackageManager for Install Referrer Play Store compatibility check");
            return false;
        } catch (Exception e) {
            yg8 yg8Var2 = ni8Var.C;
            ni8.g(yg8Var2);
            yg8Var2.L.c(e, "Failed to retrieve Play Store version for Install Referrer");
            return false;
        }
    }

    public void j(int i, Object obj, pn8 pn8Var) {
        uk8 uk8Var = (uk8) obj;
        hl8 hl8Var = (hl8) this.x;
        hl8Var.l((i << 3) | 2);
        hl8Var.l(uk8Var.b(pn8Var));
        pn8Var.e(uk8Var, hl8Var.a);
    }

    public void k(int i, Object obj, pn8 pn8Var) {
        hl8 hl8Var = (hl8) this.x;
        hl8Var.c(i, 3);
        pn8Var.e((uk8) obj, hl8Var.a);
        hl8Var.c(i, 4);
    }

    public void o(jb4 jb4Var) {
        Toolbar toolbar = (Toolbar) this.x;
        v6 v6Var = toolbar.x.Q;
        if (v6Var == null || !v6Var.k()) {
            Iterator it = ((CopyOnWriteArrayList) toolbar.g0.z).iterator();
            while (it.hasNext()) {
                ((dg2) it.next()).a.t(jb4Var);
            }
        }
        ax5 ax5Var = toolbar.o0;
        if (ax5Var != null) {
            ax5Var.o(jb4Var);
        }
    }

    public String resolveCustomEventName(String str) {
        str.getClass();
        return ((UIManagerModule) this.x).resolveCustomDirectEventName(str);
    }

    public void a() {
    }

    public void flush() {
    }

    public void shutdown() {
    }

    public void start() {
    }
}
