package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.facebook.imageutils.JfifUtil;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class c84 implements v84, bs0, ix4 {
    public final /* synthetic */ int x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ Object z;

    public /* synthetic */ c84(Object obj, boolean z, int i) {
        this.x = i;
        this.z = obj;
        this.y = z;
    }

    @Override // defpackage.bs0
    public void accept(Object obj) {
        ((p75) obj).h0((yn) this.z, this.y);
    }

    @Override // defpackage.v84
    public Object m(l74 l74Var, r64 r64Var, int i) {
        int i2 = this.x;
        boolean z = this.y;
        Object obj = this.z;
        switch (i2) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return l74Var.q(r64Var, e33.o((y54) obj), z ? -1 : l74Var.t.l0(), z ? -9223372036854775807L : l74Var.t.Q0());
            default:
                return l74Var.q(r64Var, (List) obj, z ? -1 : l74Var.t.l0(), z ? -9223372036854775807L : l74Var.t.Q0());
        }
    }

    @Override // defpackage.ix4
    public void onSuccess(Object obj) {
        SharedPreferences.Editor editorEdit = ve2.m((Context) this.z).edit();
        editorEdit.putBoolean("proxy_retention", this.y);
        editorEdit.apply();
    }
}
