package io.github.expo.modules.v2.async;

import defpackage.nv0;
import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.modules.v2.args.Bridge;
import io.github.expo.modules.v2.args.Trampoline;
import io.github.expo.modules.v2.core.ExpoModulesV2;
import io.github.expo.modules.v2.errors.ThrowableHelper;
import io.github.expo.modules.v2.types.TypeDescriptor;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 E2\u00020\u0001:\u0001EB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u001c\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00172\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00028\u00000\u0018H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\bH\u0007¢\u0006\u0004\b\u001d\u0010\u0011J1\u0010%\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u00012\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0000¢\u0006\u0004\b#\u0010$J1\u0010,\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010&H\u0000¢\u0006\u0004\b*\u0010+R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010-\u001a\u0004\b.\u0010/R\u0017\u00101\u001a\u0002008\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0017\u00106\u001a\u0002058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001a\u0010:\u001a\u0002058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b:\u00107\u001a\u0004\b;\u00109R$\u0010<\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00068\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0018\u0010@\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010C\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010D\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006F"},
    d2 = {"Lio/github/expo/modules/v2/async/AsyncContext;", "", "Lio/github/expo/modules/v2/async/JSScheduler;", "scheduler", "<init>", "(Lio/github/expo/modules/v2/async/JSScheduler;)V", "", "pointer", "", "attach$react_release", "(J)V", "attach", "id", "Lio/github/expo/modules/v2/async/PromiseHandle;", "createPromise", "(J)Lio/github/expo/modules/v2/async/PromiseHandle;", "invalidate", "()V", "Ljava/lang/Runnable;", "job", "postSettle$react_release", "(Ljava/lang/Runnable;)V", "postSettle", "T", "Lkotlin/Function1;", "body", "inlineWindow$react_release", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "inlineWindow", "drainInlineSettles", "value", "Lio/github/expo/modules/v2/types/TypeDescriptor;", "type", "", "buffered", "resolveOnJSThread$react_release", "(JLjava/lang/Object;Lio/github/expo/modules/v2/types/TypeDescriptor;Z)V", "resolveOnJSThread", "", "code", "message", "stack", "rejectOnJSThread$react_release", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "rejectOnJSThread", "Lio/github/expo/modules/v2/async/JSScheduler;", "getScheduler", "()Lio/github/expo/modules/v2/async/JSScheduler;", "Lio/github/expo/modules/v2/async/JSDispatcher;", "dispatcher", "Lio/github/expo/modules/v2/async/JSDispatcher;", "getDispatcher", "()Lio/github/expo/modules/v2/async/JSDispatcher;", "Lnv0;", "scope", "Lnv0;", "getScope", "()Lnv0;", "exportScope", "getExportScope$react_release", "runtimePointer", "J", "getRuntimePointer$react_release", "()J", "inlineSettle", "Ljava/lang/Runnable;", "Ljava/lang/Thread;", "inlineThread", "Ljava/lang/Thread;", "Companion", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public final class AsyncContext {
    private static final Companion Companion = new Companion(null);
    private final JSDispatcher dispatcher;
    private final nv0 exportScope;
    private Runnable inlineSettle;
    private volatile Thread inlineThread;
    private volatile long runtimePointer;
    private final JSScheduler scheduler;
    private final nv0 scope;

    static {
        ExpoModulesV2.INSTANCE.load();
    }

    public AsyncContext(JSScheduler jSScheduler) {
        jSScheduler.getClass();
        this.scheduler = jSScheduler;
        JSDispatcher jSDispatcher = new JSDispatcher(jSScheduler);
        this.dispatcher = jSDispatcher;
        nt0 nt0VarC = zj4.c(u53.D(a51.a(), jSDispatcher).plus(new jv0("expo-modules-v2")));
        this.scope = nt0VarC;
        this.exportScope = new nt0(nt0VarC.x.plus(xj1.b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void nativeReject(long j, long j2, String str, String str2, String str3);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void nativeResolve(long j, long j2, Object obj);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void nativeResolveBoolean(long j, long j2, boolean z);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void nativeResolveBuffered(long j, long j2, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void nativeResolveNumber(long j, long j2, double d);

    public final void attach$react_release(long pointer) {
        this.runtimePointer = pointer;
    }

    public final PromiseHandle createPromise(long id) {
        return new PromiseHandle(id, this);
    }

    public final void drainInlineSettles() {
        Runnable runnable = this.inlineSettle;
        if (runnable == null) {
            return;
        }
        this.inlineSettle = null;
        runnable.run();
    }

    public final JSDispatcher getDispatcher() {
        return this.dispatcher;
    }

    /* JADX INFO: renamed from: getExportScope$react_release, reason: from getter */
    public final nv0 getExportScope() {
        return this.exportScope;
    }

    /* JADX INFO: renamed from: getRuntimePointer$react_release, reason: from getter */
    public final long getRuntimePointer() {
        return this.runtimePointer;
    }

    public final JSScheduler getScheduler() {
        return this.scheduler;
    }

    public final nv0 getScope() {
        return this.scope;
    }

    public final <T> T inlineWindow$react_release(Function1 body) {
        body.getClass();
        try {
            this.inlineThread = Thread.currentThread();
            return (T) body.invoke(this);
        } finally {
            this.inlineThread = null;
        }
    }

    public final void invalidate() {
        this.runtimePointer = 0L;
        zj4.j(this.scope, new CancellationException("The JavaScript runtime was closed"));
        this.scheduler.close();
    }

    public final void postSettle$react_release(Runnable job) {
        job.getClass();
        if (this.inlineThread == Thread.currentThread() && this.inlineSettle == null) {
            this.inlineSettle = job;
        } else {
            this.scheduler.post(job);
        }
    }

    public final void rejectOnJSThread$react_release(long id, String code, String message, String stack) {
        code.getClass();
        message.getClass();
        long j = this.runtimePointer;
        if (j == 0) {
            return;
        }
        Companion.nativeReject(j, id, code, message, stack);
    }

    public final void resolveOnJSThread$react_release(long id, Object value, TypeDescriptor type, boolean buffered) {
        Throwable th;
        type.getClass();
        long j = this.runtimePointer;
        long j2 = 0;
        if (j == 0) {
            return;
        }
        try {
            if (buffered) {
                try {
                    Companion.nativeResolveBuffered(j, id, Trampoline.writeResult(value, type));
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    j2 = id;
                    Throwable th3 = th;
                    ThrowableHelper throwableHelper = ThrowableHelper.INSTANCE;
                    rejectOnJSThread$react_release(j2, throwableHelper.codeOf(th3), throwableHelper.messageOf(th3), hl0.b0(th3));
                    return;
                }
            }
            if (type == TypeDescriptor.Bool.INSTANCE) {
                Companion companion = Companion;
                value.getClass();
                companion.nativeResolveBoolean(j, id, ((Boolean) value).booleanValue());
            } else {
                if (!(type instanceof TypeDescriptor.Primitive)) {
                    Companion.nativeResolve(j, id, Bridge.toJni(value, type));
                    return;
                }
                Companion companion2 = Companion;
                value.getClass();
                companion2.nativeResolveNumber(j, id, ((Number) value).doubleValue());
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0083 J#\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0083 J!\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000eH\u0083 J!\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0010H\u0083 J3\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0013H\u0083 ¨\u0006\u0016"}, d2 = {"Lio/github/expo/modules/v2/async/AsyncContext$Companion;", "", "<init>", "()V", "nativeResolveBuffered", "", "runtimePointer", "", "id", "payloadLength", "", "nativeResolve", "value", "nativeResolveNumber", "", "nativeResolveBoolean", "", "nativeReject", "code", "", "message", "stack", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void nativeReject(long runtimePointer, long id, String code, String message, String stack) {
            AsyncContext.nativeReject(runtimePointer, id, code, message, stack);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void nativeResolve(long runtimePointer, long id, Object value) {
            AsyncContext.nativeResolve(runtimePointer, id, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void nativeResolveBoolean(long runtimePointer, long id, boolean value) {
            AsyncContext.nativeResolveBoolean(runtimePointer, id, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void nativeResolveBuffered(long runtimePointer, long id, int payloadLength) {
            AsyncContext.nativeResolveBuffered(runtimePointer, id, payloadLength);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void nativeResolveNumber(long runtimePointer, long id, double value) {
            AsyncContext.nativeResolveNumber(runtimePointer, id, value);
        }

        private Companion() {
        }
    }

    public AsyncContext() {
        this(null, 1, null);
    }

    public /* synthetic */ AsyncContext(JSScheduler jSScheduler, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new DefaultJSScheduler() : jSScheduler);
    }
}
