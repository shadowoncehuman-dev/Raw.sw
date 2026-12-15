package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t46 {
    public final ArrayList a;
    public boolean b;

    public t46(int i) {
        switch (i) {
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                this.a = new ArrayList();
                break;
            default:
                this.a = new ArrayList();
                break;
        }
    }

    public void a(Function1 function1) {
        if (this.b) {
            a66.m("[RNScreens] Recursive emission on TabsNavigationStateObserverRegistry");
            return;
        }
        this.b = true;
        try {
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                function1.invoke((m67) it.next());
            }
            this.b = false;
        } catch (Throwable th) {
            this.b = false;
            throw th;
        }
    }

    public ByteBuffer b(boolean z) {
        ArrayList arrayList = this.a;
        Iterator it = arrayList.iterator();
        int length = 0;
        while (it.hasNext()) {
            length += ((byte[]) it.next()).length;
        }
        ByteBuffer byteBufferAllocateDirect = z ? ByteBuffer.allocateDirect(length) : ByteBuffer.allocate(length);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            byteBufferAllocateDirect.put((byte[]) it2.next());
        }
        arrayList.clear();
        this.b = true;
        byteBufferAllocateDirect.getClass();
        return byteBufferAllocateDirect;
    }
}
