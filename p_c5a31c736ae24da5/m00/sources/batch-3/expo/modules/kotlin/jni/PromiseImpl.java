package expo.modules.kotlin.jni;

import expo.modules.kotlin.exception.CodedException;
import expo.modules.notifications.service.NotificationsService;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lexpo/modules/kotlin/jni/PromiseImpl;", "Lcd5;", "Lexpo/modules/kotlin/jni/JavaCallback;", "callback", "<init>", "(Lexpo/modules/kotlin/jni/JavaCallback;)V", "Lexpo/modules/kotlin/jni/JavaCallback;", "i", "()Lexpo/modules/kotlin/jni/JavaCallback;", "expo-modules-core_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class PromiseImpl implements cd5 {
    public final AtomicBoolean a;
    private final JavaCallback callback;

    public PromiseImpl(JavaCallback javaCallback) {
        javaCallback.getClass();
        this.callback = javaCallback;
        this.a = new AtomicBoolean(false);
    }

    public final void a(boolean z) {
        AtomicBoolean atomicBoolean = this.a;
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                this.callback.k(z);
            } catch (Throwable th) {
                atomicBoolean.set(false);
                throw th;
            }
        }
    }

    public final void b(int i) {
        AtomicBoolean atomicBoolean = this.a;
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                this.callback.d(i);
            } catch (Throwable th) {
                atomicBoolean.set(false);
                throw th;
            }
        }
    }

    public final void c(double d) {
        AtomicBoolean atomicBoolean = this.a;
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                this.callback.b(d);
            } catch (Throwable th) {
                atomicBoolean.set(false);
                throw th;
            }
        }
    }

    public final void d(float f) {
        AtomicBoolean atomicBoolean = this.a;
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                this.callback.c(f);
            } catch (Throwable th) {
                atomicBoolean.set(false);
                throw th;
            }
        }
    }

    public final void e() {
        AtomicBoolean atomicBoolean = this.a;
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                this.callback.a();
            } catch (Throwable th) {
                atomicBoolean.set(false);
                throw th;
            }
        }
    }

    public final void f(List list) {
        list.getClass();
        AtomicBoolean atomicBoolean = this.a;
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                this.callback.i(list);
            } catch (Throwable th) {
                atomicBoolean.set(false);
                throw th;
            }
        }
    }

    public final void g(CodedException codedException) {
        reject(codedException.getCode(), codedException.getLocalizedMessage(), codedException.getCause());
    }

    public final void h(Map map) {
        map.getClass();
        AtomicBoolean atomicBoolean = this.a;
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                this.callback.j(map);
            } catch (Throwable th) {
                atomicBoolean.set(false);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final JavaCallback getCallback() {
        return this.callback;
    }

    public final void reject(String str, String str2, Throwable th) {
        AtomicBoolean atomicBoolean = this.a;
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                JavaCallback javaCallback = this.callback;
                if (str2 == null) {
                    str2 = th != null ? th.getMessage() : null;
                    if (str2 == null) {
                        str2 = "unknown";
                    }
                }
                javaCallback.h(str, str2);
            } catch (Throwable th2) {
                atomicBoolean.set(false);
                throw th2;
            }
        }
    }

    public final void resolve(String str) {
        str.getClass();
        AtomicBoolean atomicBoolean = this.a;
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                this.callback.g(str);
            } catch (Throwable th) {
                atomicBoolean.set(false);
                throw th;
            }
        }
    }

    public final void resolve(Object obj) {
        AtomicBoolean atomicBoolean = this.a;
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                this.callback.f(obj);
            } catch (Throwable th) {
                atomicBoolean.set(false);
                throw th;
            }
        }
    }
}
