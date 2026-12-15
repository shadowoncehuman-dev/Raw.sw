package io.github.expo.modules.v2.jsi;

import defpackage.bg4;
import defpackage.pj2;
import io.github.expo.kolibri.NativeObject;
import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.modules.v2.ExpoContext;
import io.github.expo.modules.v2.ExpoObject;
import io.github.expo.modules.v2.async.AsyncContext;
import io.github.expo.modules.v2.async.JSScheduler;
import io.github.expo.modules.v2.modules.ModuleRegistry;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 >2\u00020\u00012\u00060\u0002j\u0002`\u0003:\u0001>B)\b\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ(\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0082 ¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u000eH\u0082 ¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u000eH\u0082 ¢\u0006\u0004\b\u0018\u0010\u0017J\"\u0010\u001b\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0019H\u0082 ¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u000eH\u0082 ¢\u0006\u0004\b\u001d\u0010\u001eJ\"\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000fH\u0087 ¢\u0006\u0004\b\u0013\u0010\u001fJ\u0010\u0010\u0016\u001a\u00020\u0015H\u0087 ¢\u0006\u0004\b\u0016\u0010 J\u0010\u0010\u0018\u001a\u00020\u0015H\u0087 ¢\u0006\u0004\b\u0018\u0010 J\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001a\u001a\u00020\u0019H\u0087 ¢\u0006\u0004\b\u001b\u0010!J\u0010\u0010\u001d\u001a\u00020\nH\u0087 ¢\u0006\u0004\b\u001d\u0010\"J\r\u0010#\u001a\u00020\n¢\u0006\u0004\b#\u0010\"J%\u0010+\u001a\u00020(2\b\b\u0002\u0010%\u001a\u00020$2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\n0&¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020(H\u0016¢\u0006\u0004\b,\u0010-R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u00101\u001a\u0004\b2\u00103R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00104R\u0014\u00106\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R$\u00109\u001a\u00020\n2\u0006\u00108\u001a\u00020\n8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b9\u00104\u001a\u0004\b9\u0010\"R\u0011\u0010=\u001a\u00020:8F¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006?"},
    d2 = {"Lio/github/expo/modules/v2/jsi/JavaScriptRuntime;", "Lio/github/expo/kolibri/NativeObject;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Lio/github/expo/modules/v2/async/AsyncContext;", "asyncContext", "Lio/github/expo/kolibri/NativePointer;", "pointer", "Lio/github/expo/modules/v2/ExpoContext;", "context", "", "ownsContext", "<init>", "(Lio/github/expo/modules/v2/async/AsyncContext;JLio/github/expo/modules/v2/ExpoContext;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "", "script", "sourceURL", "Lio/github/expo/modules/v2/jsi/JavaScriptValue;", "evaluate", "(JLjava/lang/String;Ljava/lang/String;)Lio/github/expo/modules/v2/jsi/JavaScriptValue;", "Lio/github/expo/modules/v2/jsi/JavaScriptObject;", "global", "(J)Lio/github/expo/modules/v2/jsi/JavaScriptObject;", "createObject", "Lio/github/expo/modules/v2/ExpoObject;", "instance", "jsObjectOf", "(JLio/github/expo/modules/v2/ExpoObject;)Lio/github/expo/modules/v2/jsi/JavaScriptObject;", "drainMicrotasks", "(J)Z", "(Ljava/lang/String;Ljava/lang/String;)Lio/github/expo/modules/v2/jsi/JavaScriptValue;", "()Lio/github/expo/modules/v2/jsi/JavaScriptObject;", "(Lio/github/expo/modules/v2/ExpoObject;)Lio/github/expo/modules/v2/jsi/JavaScriptObject;", "()Z", "drainJobs", "Lyn1;", "timeout", "Lkotlin/Function0;", "until", "", "runEventLoop-VtjQ1oo", "(JLpj2;)V", "runEventLoop", "close", "()V", "Lio/github/expo/modules/v2/async/AsyncContext;", "getAsyncContext", "()Lio/github/expo/modules/v2/async/AsyncContext;", "Lio/github/expo/modules/v2/ExpoContext;", "getContext", "()Lio/github/expo/modules/v2/ExpoContext;", "Z", "Ljava/lang/Thread;", "jsThread", "Ljava/lang/Thread;", "value", "isClosed", "Lio/github/expo/modules/v2/modules/ModuleRegistry;", "getModuleRegistry", "()Lio/github/expo/modules/v2/modules/ModuleRegistry;", "moduleRegistry", "Companion", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public abstract class JavaScriptRuntime extends NativeObject implements AutoCloseable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AsyncContext asyncContext;
    private final ExpoContext context;
    private volatile boolean isClosed;
    private final Thread jsThread;
    private final boolean ownsContext;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private JavaScriptRuntime(AsyncContext asyncContext, long j, ExpoContext expoContext, boolean z) {
        super(j, null);
        asyncContext.getClass();
        expoContext.getClass();
        this.asyncContext = asyncContext;
        this.context = expoContext;
        this.ownsContext = z;
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getClass();
        this.jsThread = threadCurrentThread;
        asyncContext.attach$react_release(j);
        CurrentRuntime.INSTANCE.set(new WeakReference<>(this));
    }

    private final native JavaScriptObject createObject(long pointer);

    private final native boolean drainMicrotasks(long pointer);

    private final native JavaScriptValue evaluate(long pointer, String script, String sourceURL);

    public static /* synthetic */ JavaScriptValue evaluate$default(JavaScriptRuntime javaScriptRuntime, String str, String str2, int i, Object obj) {
        if (obj != null) {
            c82.r("Super calls with default arguments not supported in this target, function: evaluate");
            return null;
        }
        if ((i & 2) != 0) {
            str2 = "<eval>";
        }
        return javaScriptRuntime.evaluate(str, str2);
    }

    public static final JavaScriptRuntime getCurrent() {
        return INSTANCE.getCurrent();
    }

    private final native JavaScriptObject global(long pointer);

    private final native JavaScriptObject jsObjectOf(long pointer, ExpoObject instance);

    /* JADX INFO: renamed from: runEventLoop-VtjQ1oo$default, reason: not valid java name */
    public static /* synthetic */ void m163runEventLoopVtjQ1oo$default(JavaScriptRuntime javaScriptRuntime, long j, pj2 pj2Var, int i, Object obj) {
        if (obj != null) {
            c82.r("Super calls with default arguments not supported in this target, function: runEventLoop-VtjQ1oo");
            return;
        }
        if ((i & 1) != 0) {
            int i2 = yn1.A;
            j = ak4.C(5, bo1.B);
        }
        javaScriptRuntime.m164runEventLoopVtjQ1oo(j, pj2Var);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.isClosed = true;
        if (Thread.currentThread() == this.jsThread) {
            CurrentRuntime currentRuntime = CurrentRuntime.INSTANCE;
            WeakReference<JavaScriptRuntime> weakReferenceRaw = currentRuntime.raw();
            if ((weakReferenceRaw != null ? weakReferenceRaw.get() : null) == this) {
                currentRuntime.set(null);
            }
        }
        if (this.ownsContext) {
            this.context.close();
        }
        this.asyncContext.invalidate();
        destroy();
    }

    public final JavaScriptObject createObject() {
        return createObject(this.nativePointer);
    }

    public final boolean drainJobs() {
        int iDrainPending;
        boolean z = false;
        do {
            iDrainPending = this.asyncContext.getScheduler().drainPending();
            z = z || iDrainPending > 0;
            drainMicrotasks();
        } while (iDrainPending != 0);
        return z;
    }

    public final boolean drainMicrotasks() {
        return drainMicrotasks(this.nativePointer);
    }

    public final JavaScriptValue evaluate(String script, String sourceURL) {
        script.getClass();
        sourceURL.getClass();
        return evaluate(this.nativePointer, script, sourceURL);
    }

    public final AsyncContext getAsyncContext() {
        return this.asyncContext;
    }

    public final ExpoContext getContext() {
        return this.context;
    }

    public final ModuleRegistry getModuleRegistry() {
        return this.context.getModuleRegistry();
    }

    public final JavaScriptObject global() {
        return global(this.nativePointer);
    }

    /* JADX INFO: renamed from: isClosed, reason: from getter */
    public final boolean getIsClosed() {
        return this.isClosed;
    }

    public final JavaScriptObject jsObjectOf(ExpoObject instance) {
        instance.getClass();
        return jsObjectOf(this.nativePointer, instance);
    }

    /* JADX INFO: renamed from: runEventLoop-VtjQ1oo, reason: not valid java name */
    public final void m164runEventLoopVtjQ1oo(long timeout, pj2 until) {
        long jD;
        until.getClass();
        int i = bg4.b;
        long jNanoTime = System.nanoTime() - bg4.a;
        while (true) {
            drainJobs();
            if (((Boolean) until.invoke()).booleanValue()) {
                return;
            }
            int i2 = bg4.b;
            long jNanoTime2 = System.nanoTime() - bg4.a;
            long j = Long.MAX_VALUE;
            if ((1 | (jNanoTime - 1)) == Long.MAX_VALUE) {
                jD = yn1.k(jNanoTime < 0 ? yn1.z : yn1.y);
            } else {
                long j2 = jNanoTime2 - jNanoTime;
                long j3 = (j2 ^ jNanoTime2) & (~(j2 ^ jNanoTime));
                bo1 bo1Var = bo1.y;
                if (j3 < 0) {
                    bo1 bo1Var2 = bo1.A;
                    if (bo1Var.compareTo(bo1Var2) < 0) {
                        int i3 = yn1.A;
                        jD = yn1.g(ak4.D((jNanoTime2 / 1000000) - (jNanoTime / 1000000), bo1Var2), ak4.D((jNanoTime2 % 1000000) - (jNanoTime % 1000000), bo1Var));
                    } else {
                        jD = yn1.k(j2 < 0 ? yn1.z : yn1.y);
                    }
                } else {
                    jD = ak4.D(j2, bo1Var);
                }
            }
            long jG = yn1.g(timeout, yn1.k(jD));
            if (yn1.c(jG, 0L) <= 0) {
                x61.e(yn1.j(timeout), " with the condition still unmet", "runEventLoop timed out after ");
                return;
            }
            JSScheduler scheduler = this.asyncContext.getScheduler();
            long j4 = jG >> 1;
            if ((((int) jG) & 1) == 0) {
                j = j4;
            } else if (j4 <= 9223372036854L) {
                j = j4 < -9223372036854L ? Long.MIN_VALUE : j4 * 1000000;
            }
            scheduler.awaitJob(j);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00058FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lio/github/expo/modules/v2/jsi/JavaScriptRuntime$Companion;", "", "<init>", "()V", "current", "Lio/github/expo/modules/v2/jsi/JavaScriptRuntime;", "getCurrent$annotations", "getCurrent", "()Lio/github/expo/modules/v2/jsi/JavaScriptRuntime;", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final JavaScriptRuntime getCurrent() {
            return CurrentRuntime.INSTANCE.get();
        }

        private Companion() {
        }

        public static /* synthetic */ void getCurrent$annotations() {
        }
    }

    public /* synthetic */ JavaScriptRuntime(AsyncContext asyncContext, long j, ExpoContext expoContext, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(asyncContext, j, expoContext, z);
    }
}
