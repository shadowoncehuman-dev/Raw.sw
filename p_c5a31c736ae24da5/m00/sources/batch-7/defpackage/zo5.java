package defpackage;

import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class zo5 implements Function2 {
    public final /* synthetic */ String A;
    public final /* synthetic */ ReactHostImpl x;
    public final /* synthetic */ String y;
    public final /* synthetic */ String z;

    public /* synthetic */ zo5(ReactHostImpl reactHostImpl, String str, String str2, String str3) {
        this.x = reactHostImpl;
        this.y = str;
        this.z = str2;
        this.A = str3;
    }

    public final Object invoke(Object obj, Object obj2) {
        o77 o77Var = (o77) obj;
        String str = (String) obj2;
        AtomicInteger atomicInteger = ReactHostImpl.y;
        o77Var.getClass();
        str.getClass();
        ReactInstance reactInstance = (ReactInstance) o77Var.d();
        ReactHostImpl reactHostImpl = this.x;
        ReactInstance reactInstance2 = reactHostImpl.j;
        String strConcat = "Stage: ".concat(str);
        String str2 = this.y;
        String strI = bv0.i(str2, " reason: ", this.z);
        boolean zF = o77Var.f();
        String str3 = this.A;
        if (zF) {
            Exception excC = o77Var.c();
            if (excC == null) {
                a66.m("Required value was null.");
                return null;
            }
            String strI2 = dr0.i("Fault reason: ", excC.getMessage());
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            sb.append(": ReactInstance task faulted. ");
            sb.append(strConcat);
            sb.append(". ");
            sb.append(strI2);
            reactHostImpl.i(str3, bv0.j(sb, ". ", strI), null);
            return reactInstance2;
        }
        if (o77Var.e()) {
            reactHostImpl.i(str3, str2 + ": ReactInstance task cancelled. " + strConcat + ". " + strI, null);
            return reactInstance2;
        }
        if (reactInstance == null) {
            reactHostImpl.i(str3, str2 + ": ReactInstance task returned null. " + strConcat + ". " + strI, null);
            return reactInstance2;
        }
        if (reactInstance2 != null && reactInstance != reactInstance2) {
            reactHostImpl.i(str3, str2 + ": Detected two different ReactInstances. Returning old. " + strConcat + ". " + strI, null);
        }
        return reactInstance;
    }
}
