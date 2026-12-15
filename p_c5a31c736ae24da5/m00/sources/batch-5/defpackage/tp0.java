package defpackage;

import android.database.SQLException;
import io.github.expo.modules.v2.types.TypeConverterRegistry;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class tp0 implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ Object z;

    public /* synthetic */ tp0(Object obj, boolean z, int i) {
        this.x = i;
        this.z = obj;
        this.y = z;
    }

    public final Object invoke() {
        int i = this.x;
        boolean z = this.y;
        Object obj = this.z;
        switch (i) {
            case 0:
                vp0 vp0Var = (vp0) obj;
                String str = z ? "reader" : "writer";
                StringBuilder sb = new StringBuilder();
                sb.append("Timed out attempting to acquire a " + str + " connection.");
                sb.append("\n\nWriter pool:\n");
                vp0Var.y.d(sb);
                sb.append("Reader pool:");
                sb.append('\n');
                vp0Var.x.d(sb);
                try {
                    v05.b0(5, sb.toString());
                    throw null;
                } catch (SQLException e) {
                    int i2 = vp0Var.D;
                    if (i2 == 1) {
                        throw e;
                    }
                    if (i2 == 2) {
                        e.printStackTrace();
                    }
                    return Unit.INSTANCE;
                }
            default:
                return TypeConverterRegistry.a((Class) obj, z);
        }
    }
}
