package defpackage;

import android.view.View;
import kotlin.Unit;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class sw4 extends yk2 implements pj2 {
    public final /* synthetic */ int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sw4(int i, Object obj, Class cls, String str, String str2, int i2, int i3) {
        super(i, obj, cls, str, str2, i2);
        this.x = i3;
    }

    public final Object invoke() throws Exception {
        switch (this.x) {
            case 0:
                ((tw4) ((hb0) this).receiver).f();
                return Unit.INSTANCE;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                ((tw4) ((hb0) this).receiver).f();
                return Unit.INSTANCE;
            case 2:
                e66 e66Var = (e66) ((hb0) this).receiver;
                nt0 nt0Var = e66Var.a;
                if (nt0Var == null) {
                    t73.J("coroutineScope");
                    throw null;
                }
                zj4.j(nt0Var, null);
                e66Var.j();
                de1 de1Var = e66Var.e;
                if (de1Var == null) {
                    t73.J("connectionManager");
                    throw null;
                }
                ((rp0) de1Var.f).close();
                v37 v37Var = (v37) de1Var.g;
                if (v37Var != null) {
                    v37Var.close();
                }
                return Unit.INSTANCE;
            case 3:
                m67 m67Var = (m67) ((hb0) this).receiver;
                m67Var.measure(View.MeasureSpec.makeMeasureSpec(m67Var.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(m67Var.getHeight(), 1073741824));
                m67Var.layout(m67Var.getLeft(), m67Var.getTop(), m67Var.getRight(), m67Var.getBottom());
                return Unit.INSTANCE;
            case 4:
                v67 v67Var = (v67) ((hb0) this).receiver;
                v67Var.J = true;
                v67Var.e();
                return Unit.INSTANCE;
            default:
                v67 v67Var2 = (v67) ((hb0) this).receiver;
                v67Var2.J = true;
                v67Var2.e();
                return Unit.INSTANCE;
        }
    }
}
