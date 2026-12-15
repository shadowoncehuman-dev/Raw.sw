package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class x73 extends yk2 implements Function2 {
    public final /* synthetic */ int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x73(int i, Object obj, Class cls, String str, String str2, int i2, int i3) {
        super(i, obj, cls, str, str2, i2);
        this.x = i3;
    }

    public final Object invoke(Object obj, Object obj2) {
        boolean z = false;
        switch (this.x) {
            case 0:
                obj.getClass();
                cz4 cz4Var = (cz4) ((hb0) this).receiver;
                cz4Var.e.__pika$PropertySet(obj, cz4Var.d, obj2);
                return Unit.INSTANCE;
            case 1:
                pj6 pj6Var = (pj6) obj;
                int iIntValue = ((Number) obj2).intValue();
                pj6Var.getClass();
                pd3 pd3Var = (pd3) ((hb0) this).receiver;
                pd3Var.getClass();
                if (!pj6Var.h(iIntValue) && pj6Var.g(iIntValue).isNullable()) {
                    z = true;
                }
                pd3Var.b = z;
                return Boolean.valueOf(z);
            case 2:
                return t73.i((rt0) obj2, (e66) ((hb0) this).receiver, (Function1) obj);
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                return t73.i((rt0) obj2, (e66) ((hb0) this).receiver, (Function1) obj);
            case 4:
                vn3 vn3Var = (vn3) obj;
                vn3 vn3Var2 = (vn3) obj2;
                vn3Var.getClass();
                vn3Var2.getClass();
                ((xh7) ((hb0) this).receiver).getClass();
                jo4.b.getClass();
                ko4 ko4Var = io4.b;
                if (ko4Var.b(vn3Var, vn3Var2) && !ko4Var.b(vn3Var2, vn3Var)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                vn3 vn3Var3 = (vn3) obj;
                vn3 vn3Var4 = (vn3) obj2;
                vn3Var3.getClass();
                vn3Var4.getClass();
                return Boolean.valueOf(((ko4) ((hb0) this).receiver).a(vn3Var3, vn3Var4));
        }
    }
}
