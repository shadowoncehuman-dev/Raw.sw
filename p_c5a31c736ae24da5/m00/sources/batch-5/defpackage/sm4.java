package defpackage;

import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.Network;
import android.provider.Settings;
import com.facebook.react.bridge.ReactApplicationContext;
import java.net.Inet4Address;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sm4 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ um4 y;

    public /* synthetic */ sm4(um4 um4Var, int i) {
        this.x = i;
        this.y = um4Var;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00e5 */
    public final Object invoke(Object obj) throws yv1 {
        LinkProperties linkProperties;
        Inet4Address inet4Address;
        String hostAddress;
        int i = this.x;
        Object obj2 = null;
        um4 um4Var = this.y;
        switch (i) {
            case 0:
                ((Object[]) obj).getClass();
                Network activeNetwork = um4Var.c().getActiveNetwork();
                if (activeNetwork != null && (linkProperties = um4Var.c().getLinkProperties(activeNetwork)) != null) {
                    List<LinkAddress> linkAddresses = linkProperties.getLinkAddresses();
                    linkAddresses.getClass();
                    ArrayList arrayList = new ArrayList(il0.j0(linkAddresses, 10));
                    Iterator<T> it = linkAddresses.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((LinkAddress) it.next()).getAddress());
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj3 : arrayList) {
                        if (obj3 instanceof Inet4Address) {
                            arrayList2.add(obj3);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj4 : arrayList2) {
                        Inet4Address inet4Address2 = (Inet4Address) obj4;
                        if (!inet4Address2.isLoopbackAddress() && !inet4Address2.isMulticastAddress() && !inet4Address2.isAnyLocalAddress()) {
                            arrayList3.add(obj4);
                        }
                    }
                    for (Object obj5 : arrayList3) {
                        if (!((Inet4Address) obj5).isLinkLocalAddress()) {
                            obj2 = obj5;
                            inet4Address = (Inet4Address) obj2;
                            if (inet4Address == null) {
                                inet4Address = (Inet4Address) gl0.D0(arrayList3);
                            }
                            if (inet4Address == null && (hostAddress = inet4Address.getHostAddress()) != null) {
                                return hostAddress;
                            }
                        }
                    }
                    inet4Address = (Inet4Address) obj2;
                    if (inet4Address == null) {
                        inet4Address = (Inet4Address) gl0.D0(arrayList3);
                    }
                    if (inet4Address == null) {
                    }
                }
                return "0.0.0.0";
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                ((Object[]) obj).getClass();
                ReactApplicationContext reactApplicationContextF = um4Var.getAppContext().b.f();
                if (reactApplicationContextF != null) {
                    return Boolean.valueOf(Settings.Global.getInt(reactApplicationContextF.getContentResolver(), "airplane_mode_on", 0) != 0);
                }
                of7.o();
                return null;
            default:
                ((Object[]) obj).getClass();
                return um4Var.b();
        }
    }
}
