package expo.modules.kotlin.types;

import com.facebook.react.bridge.Dynamic;
import expo.modules.notifications.service.NotificationsService;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0017\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001¨\u0006\u0004"}, d2 = {"Lexpo/modules/kotlin/types/Either;", "", "FirstType", "SecondType", "expo-modules-core_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public class Either<FirstType, SecondType> {
    public final Object a;
    public final ArrayList b;
    public final List c;

    public Either(Object obj, ArrayList arrayList, List list) {
        this.a = obj;
        this.b = arrayList;
        this.c = list;
    }

    public final Object a(int i) {
        ArrayList arrayList = this.b;
        qc1 qc1Var = (qc1) arrayList.get(i);
        if (qc1Var instanceof xt0) {
            return ((xt0) qc1Var).a;
        }
        a43 a43Var = a43.a;
        boolean zD = t73.d(qc1Var, a43Var);
        Object obj = this.a;
        List list = this.c;
        if (zD) {
            throw new ah7("Cannot cast '" + obj + "' to '" + list.get(i) + "'");
        }
        Object objValueOf = null;
        if (!(qc1Var instanceof kl7)) {
            c82.b();
            return null;
        }
        try {
            Object objA = ((kl7) qc1Var).a();
            arrayList.set(i, new xt0(objA));
            return objA;
        } catch (Throwable th) {
            arrayList.set(i, a43Var);
            if (!(obj instanceof Dynamic)) {
                throw new ah7("Cannot cast '" + obj + "' to '" + list.get(i) + "' - " + th.getMessage());
            }
            Dynamic dynamic = (Dynamic) obj;
            switch (po1.a[dynamic.getType().ordinal()]) {
                case NotificationsService.ERROR_CODE /* 1 */:
                    break;
                case 2:
                    objValueOf = Boolean.valueOf(dynamic.asBoolean());
                    break;
                case 3:
                    objValueOf = Double.valueOf(dynamic.asDouble());
                    break;
                case 4:
                    objValueOf = dynamic.asString();
                    break;
                case 5:
                    objValueOf = dynamic.asArray();
                    break;
                case 6:
                    objValueOf = dynamic.asMap();
                    break;
                default:
                    c82.b();
                    return null;
            }
            throw new ah7("Cannot cast '[" + obj + "] " + objValueOf + "' to '" + list.get(i) + "' - " + th.getMessage());
        }
    }

    public final boolean b(int i) {
        ArrayList arrayList = this.b;
        qc1 qc1Var = (qc1) arrayList.get(i);
        if (qc1Var instanceof xt0) {
            return true;
        }
        a43 a43Var = a43.a;
        if (t73.d(qc1Var, a43Var)) {
            return false;
        }
        if (!(qc1Var instanceof kl7)) {
            c82.b();
            return false;
        }
        try {
            arrayList.set(i, new xt0(((kl7) qc1Var).a()));
            return true;
        } catch (Throwable unused) {
            arrayList.set(i, a43Var);
            return false;
        }
    }
}
