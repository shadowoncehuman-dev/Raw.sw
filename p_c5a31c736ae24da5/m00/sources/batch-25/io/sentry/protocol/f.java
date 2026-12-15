package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.l2;
import io.sentry.n3;
import io.sentry.r6;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f implements l2 {
    public t x;
    public List y;
    public HashMap z;

    public static f a(f fVar, r6 r6Var) {
        DebugImage debugImage;
        ArrayList<DebugImage> arrayList = new ArrayList();
        if (r6Var.getProguardUuid() != null) {
            DebugImage debugImage2 = new DebugImage();
            debugImage2.setType(DebugImage.PROGUARD);
            debugImage2.setUuid(r6Var.getProguardUuid());
            arrayList.add(debugImage2);
        }
        for (String str : r6Var.getBundleIds()) {
            DebugImage debugImage3 = new DebugImage();
            debugImage3.setType(DebugImage.JVM);
            debugImage3.setDebugId(str);
            arrayList.add(debugImage3);
        }
        if (fVar == null && arrayList.isEmpty()) {
            return null;
        }
        if (fVar == null) {
            fVar = new f();
        }
        if (!arrayList.isEmpty()) {
            if (fVar.y == null) {
                fVar.b(new ArrayList());
            }
            List list = fVar.y;
            if (list != null) {
                for (DebugImage debugImage4 : arrayList) {
                    Iterator it = list.iterator();
                    do {
                        if (!it.hasNext()) {
                            list.add(debugImage4);
                            break;
                        }
                        debugImage = (DebugImage) it.next();
                    } while (!(DebugImage.PROGUARD.equals(debugImage4.getType()) ? DebugImage.PROGUARD.equals(debugImage.getType()) : DebugImage.JVM.equals(debugImage4.getType()) && DebugImage.JVM.equals(debugImage.getType()) && debugImage4.getDebugId() != null && debugImage4.getDebugId().equals(debugImage.getDebugId())));
                }
            }
        }
        return fVar;
    }

    public final void b(List list) {
        this.y = list != null ? new ArrayList(list) : null;
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        if (this.x != null) {
            n3Var.y("sdk_info").v(iLogger, this.x);
        }
        if (this.y != null) {
            n3Var.y("images").v(iLogger, this.y);
        }
        HashMap map = this.z;
        if (map != null) {
            for (String str : map.keySet()) {
                n3Var.y(str).v(iLogger, this.z.get(str));
            }
        }
        n3Var.j();
    }
}
