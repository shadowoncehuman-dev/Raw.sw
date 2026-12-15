package defpackage;

import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dr4 implements sg7 {
    public final /* synthetic */ int x;
    public final /* synthetic */ rg7 y;

    public /* synthetic */ dr4(rg7 rg7Var, int i) {
        this.x = i;
        this.y = rg7Var;
    }

    @Override // defpackage.sg7
    public final rg7 a(vp2 vp2Var, li7 li7Var) {
        int i = this.x;
        rg7 rg7Var = this.y;
        switch (i) {
            case 0:
                if (li7Var.a == Number.class) {
                    return (er4) rg7Var;
                }
                return null;
            default:
                Class cls = li7Var.a;
                if (cls == Calendar.class || cls == GregorianCalendar.class) {
                    return (er4) rg7Var;
                }
                return null;
        }
    }

    public String toString() {
        switch (this.x) {
            case 1:
                return "Factory[type=" + Calendar.class.getName() + "+" + GregorianCalendar.class.getName() + ",adapter=" + ((er4) this.y) + "]";
            default:
                return super.toString();
        }
    }
}
