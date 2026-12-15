package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class we8 extends cf8 {
    public final /* synthetic */ int B;
    public final /* synthetic */ pd8 C;
    public final /* synthetic */ hf8 D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public we8(hf8 hf8Var, pd8 pd8Var, int i) {
        super(hf8Var, true);
        this.B = i;
        switch (i) {
            case 6:
                this.C = pd8Var;
                Objects.requireNonNull(hf8Var);
                this.D = hf8Var;
                super(hf8Var, true);
                break;
            default:
                this.C = pd8Var;
                Objects.requireNonNull(hf8Var);
                this.D = hf8Var;
                break;
        }
    }

    public final void a() {
        switch (this.B) {
            case 0:
                sd8 sd8Var = this.D.e;
                lq7.l(sd8Var);
                sd8Var.getGmpAppId(this.C);
                break;
            case 1:
                sd8 sd8Var2 = this.D.e;
                lq7.l(sd8Var2);
                sd8Var2.getCachedAppInstanceId(this.C);
                break;
            case 2:
                sd8 sd8Var3 = this.D.e;
                lq7.l(sd8Var3);
                sd8Var3.generateEventId(this.C);
                break;
            case 3:
                sd8 sd8Var4 = this.D.e;
                lq7.l(sd8Var4);
                sd8Var4.getCurrentScreenName(this.C);
                break;
            case 4:
                sd8 sd8Var5 = this.D.e;
                lq7.l(sd8Var5);
                sd8Var5.getCurrentScreenClass(this.C);
                break;
            case 5:
                sd8 sd8Var6 = this.D.e;
                lq7.l(sd8Var6);
                sd8Var6.getAppInstanceId(this.C);
                break;
            default:
                sd8 sd8Var7 = this.D.e;
                lq7.l(sd8Var7);
                sd8Var7.getSessionId(this.C);
                break;
        }
    }

    public final void b() {
        int i = this.B;
        pd8 pd8Var = this.C;
        switch (i) {
            case 0:
                pd8Var.w(null);
                break;
            case 1:
                pd8Var.w(null);
                break;
            case 2:
                pd8Var.w(null);
                break;
            case 3:
                pd8Var.w(null);
                break;
            case 4:
                pd8Var.w(null);
                break;
            case 5:
                pd8Var.w(null);
                break;
            default:
                pd8Var.w(null);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ we8(hf8 hf8Var, pd8 pd8Var, int i, boolean z) {
        super(hf8Var, true);
        this.B = i;
        this.C = pd8Var;
        this.D = hf8Var;
    }
}
