package expo.modules.kotlin.jni;

import com.facebook.jni.HybridData;
import expo.modules.notifications.service.NotificationsService;
import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001\bJ\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lexpo/modules/kotlin/jni/JNIDeallocator;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Lexpo/modules/kotlin/jni/Destructible;", "destructible", "", "addReference", "(Lexpo/modules/kotlin/jni/Destructible;)V", "i93", "expo-modules-core_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class JNIDeallocator implements AutoCloseable {
    public final ReferenceQueue x = new ReferenceQueue();
    public final LinkedHashMap y = new LinkedHashMap();
    public final i93 z;

    public JNIDeallocator() {
        i93 i93Var = new i93(this);
        i93Var.start();
        this.z = i93Var;
    }

    public final void addReference(Destructible destructible) {
        destructible.getClass();
        synchronized (this) {
            this.y.put(new PhantomReference(destructible, this.x), destructible.e());
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        e();
    }

    public final void e() {
        synchronized (this) {
            try {
                Iterator it = this.y.values().iterator();
                while (it.hasNext()) {
                    ((HybridData) it.next()).resetNative();
                }
                this.y.clear();
                i93 i93Var = this.z;
                if (i93Var != null) {
                    i93Var.interrupt();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
