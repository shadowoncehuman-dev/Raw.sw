package defpackage;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ne8 extends cf8 {
    public final /* synthetic */ int B = 2;
    public final /* synthetic */ String C;
    public final /* synthetic */ String D;
    public final /* synthetic */ boolean E;
    public final /* synthetic */ hf8 F;
    public final /* synthetic */ Object G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ne8(hf8 hf8Var, String str, String str2, Object obj, boolean z) {
        super(hf8Var, true);
        this.C = str;
        this.D = str2;
        this.G = obj;
        this.E = z;
        Objects.requireNonNull(hf8Var);
        this.F = hf8Var;
    }

    public final void a() {
        switch (this.B) {
            case 0:
                sd8 sd8Var = this.F.e;
                lq7.l(sd8Var);
                sd8Var.setUserProperty(this.C, this.D, new yu4(this.G), this.E, ((cf8) this).x);
                break;
            case 1:
                sd8 sd8Var2 = this.F.e;
                lq7.l(sd8Var2);
                sd8Var2.getUserProperties(this.C, this.D, this.E, (pd8) this.G);
                break;
            default:
                long j = ((cf8) this).x;
                sd8 sd8Var3 = this.F.e;
                lq7.l(sd8Var3);
                sd8Var3.logEvent(this.C, this.D, (Bundle) this.G, this.E, true, j);
                break;
        }
    }

    public void b() {
        switch (this.B) {
            case 1:
                ((pd8) this.G).w(null);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ne8(hf8 hf8Var, String str, String str2, Bundle bundle, boolean z) {
        super(hf8Var, true);
        this.C = str;
        this.D = str2;
        this.G = bundle;
        this.E = z;
        this.F = hf8Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ne8(hf8 hf8Var, String str, String str2, boolean z, pd8 pd8Var) {
        super(hf8Var, true);
        this.C = str;
        this.D = str2;
        this.E = z;
        this.G = pd8Var;
        this.F = hf8Var;
    }
}
