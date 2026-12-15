package defpackage;

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qy0 extends ContentObserver {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qy0(f37 f37Var) {
        super(new Handler());
        this.b = f37Var;
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.deliverSelfNotifications();
        }
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        Cursor cursor;
        switch (this.a) {
            case 0:
                f37 f37Var = (f37) this.b;
                if (!((sy0) f37Var).y || (cursor = ((sy0) f37Var).z) == null || cursor.isClosed()) {
                    return;
                }
                ((sy0) f37Var).x = ((sy0) f37Var).z.requery();
                return;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                ((AtomicBoolean) ((oc7) this.b).b).set(true);
                return;
            default:
                yj8 yj8Var = (yj8) this.b;
                synchronized (yj8Var.f) {
                    yj8Var.g = null;
                    yj8Var.c.run();
                    break;
                }
                synchronized (yj8Var) {
                    try {
                        Iterator it = yj8Var.h.iterator();
                        if (it.hasNext()) {
                            if (it.next() != null) {
                                throw new ClassCastException();
                            }
                            throw null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qy0(yj8 yj8Var) {
        super(null);
        this.b = yj8Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qy0(oc7 oc7Var) {
        super(null);
        Objects.requireNonNull(oc7Var);
        this.b = oc7Var;
    }
}
