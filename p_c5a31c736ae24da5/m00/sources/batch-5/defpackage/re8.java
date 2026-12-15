package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class re8 extends cf8 {
    public final /* synthetic */ int B = 1;
    public final /* synthetic */ hf8 C;
    public final /* synthetic */ Object D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public re8(hf8 hf8Var, Boolean bool) {
        super(hf8Var, true);
        this.D = bool;
        Objects.requireNonNull(hf8Var);
        this.C = hf8Var;
    }

    public final void a() {
        switch (this.B) {
            case 0:
                sd8 sd8Var = this.C.e;
                lq7.l(sd8Var);
                sd8Var.setMeasurementEnabled(((Boolean) this.D).booleanValue(), ((cf8) this).x);
                break;
            default:
                sd8 sd8Var2 = this.C.e;
                lq7.l(sd8Var2);
                sd8Var2.retrieveAndUploadBatches(new ve8(this, (e98) this.D));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public re8(hf8 hf8Var, e98 e98Var) {
        super(hf8Var, true);
        this.D = e98Var;
        this.C = hf8Var;
    }
}
