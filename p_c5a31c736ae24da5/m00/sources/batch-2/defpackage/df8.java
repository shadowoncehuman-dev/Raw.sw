package defpackage;

import android.app.Activity;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class df8 extends cf8 {
    public final /* synthetic */ int B;
    public final /* synthetic */ Activity C;
    public final /* synthetic */ o22 D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public df8(o22 o22Var, Activity activity, int i) {
        super((hf8) o22Var.y, true);
        this.B = i;
        switch (i) {
            case 1:
                this.C = activity;
                this.D = o22Var;
                super((hf8) o22Var.y, true);
                break;
            case 2:
                this.C = activity;
                this.D = o22Var;
                super((hf8) o22Var.y, true);
                break;
            case 3:
                this.C = activity;
                this.D = o22Var;
                super((hf8) o22Var.y, true);
                break;
            case 4:
                this.C = activity;
                this.D = o22Var;
                super((hf8) o22Var.y, true);
                break;
            default:
                this.C = activity;
                this.D = o22Var;
                break;
        }
    }

    public final void a() {
        switch (this.B) {
            case 0:
                sd8 sd8Var = ((hf8) this.D.y).e;
                lq7.l(sd8Var);
                sd8Var.onActivityStartedByScionActivityInfo(me8.b(this.C), ((cf8) this).y);
                break;
            case 1:
                sd8 sd8Var2 = ((hf8) this.D.y).e;
                lq7.l(sd8Var2);
                sd8Var2.onActivityResumedByScionActivityInfo(me8.b(this.C), ((cf8) this).y);
                break;
            case 2:
                sd8 sd8Var3 = ((hf8) this.D.y).e;
                lq7.l(sd8Var3);
                sd8Var3.onActivityPausedByScionActivityInfo(me8.b(this.C), ((cf8) this).y);
                break;
            case 3:
                sd8 sd8Var4 = ((hf8) this.D.y).e;
                lq7.l(sd8Var4);
                sd8Var4.onActivityStoppedByScionActivityInfo(me8.b(this.C), ((cf8) this).y);
                break;
            default:
                sd8 sd8Var5 = ((hf8) this.D.y).e;
                lq7.l(sd8Var5);
                sd8Var5.onActivityDestroyedByScionActivityInfo(me8.b(this.C), ((cf8) this).y);
                break;
        }
    }
}
