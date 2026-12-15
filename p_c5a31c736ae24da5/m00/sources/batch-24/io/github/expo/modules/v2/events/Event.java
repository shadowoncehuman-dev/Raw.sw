package io.github.expo.modules.v2.events;

import defpackage.pj2;
import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.modules.v2.ExpoObject;
import io.github.expo.modules.v2.async.AsyncContext;
import io.github.expo.modules.v2.types.TypeDescriptor;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0007\u0018\u0000 C*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001CB1\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00028\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u001b\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\"R\u001c\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\"R$\u0010#\u001a\u0004\u0018\u00010\u001c8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u001e\"\u0004\b&\u0010'R$\u0010)\u001a\u0004\u0018\u00010(8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00100\u001a\u00020/8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u0016\u00107\u001a\u0002068\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b7\u00108R$\u0010;\u001a\u0012\u0012\u0004\u0012\u00020\u001209j\b\u0012\u0004\u0012\u00020\u0012`:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u001c\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00120=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0011\u0010A\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b@\u0010\u001eR\u0011\u0010B\u001a\u00020/8F¢\u0006\u0006\u001a\u0004\bB\u00103¨\u0006D"},
    d2 = {"Lio/github/expo/modules/v2/events/Event;", "T", "", "Lio/github/expo/modules/v2/ExpoObject;", "owner", "Lkotlin/Function0;", "", "onStartObserving", "onStopObserving", "<init>", "(Lio/github/expo/modules/v2/ExpoObject;Lpj2;Lpj2;)V", "", "unbound", "()Ljava/lang/Void;", "payload", "emit", "(Ljava/lang/Object;)V", "invoke", "Lio/github/expo/modules/v2/async/AsyncContext;", "context", "attach$react_release", "(Lio/github/expo/modules/v2/async/AsyncContext;)V", "attach", "detach$react_release", "detach", "detachAll$react_release", "()V", "detachAll", "", "toString", "()Ljava/lang/String;", "Lio/github/expo/modules/v2/ExpoObject;", "getOwner$react_release", "()Lio/github/expo/modules/v2/ExpoObject;", "Lpj2;", "jsName", "Ljava/lang/String;", "getJsName$react_release", "setJsName$react_release", "(Ljava/lang/String;)V", "Lio/github/expo/modules/v2/types/TypeDescriptor;", "descriptor", "Lio/github/expo/modules/v2/types/TypeDescriptor;", "getDescriptor$react_release", "()Lio/github/expo/modules/v2/types/TypeDescriptor;", "setDescriptor$react_release", "(Lio/github/expo/modules/v2/types/TypeDescriptor;)V", "", "useBuffer", "Z", "getUseBuffer$react_release", "()Z", "setUseBuffer$react_release", "(Z)V", "", "index", "I", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "observers", "Ljava/util/LinkedHashSet;", "", "observerSnapshot", "[Lio/github/expo/modules/v2/async/AsyncContext;", "getName", "name", "isObserved", "Companion", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public final class Event<T> {
    private static final Companion Companion = new Companion(null);
    private static final AsyncContext[] NO_OBSERVERS = new AsyncContext[0];
    private TypeDescriptor descriptor;
    public int index;
    private String jsName;
    private volatile AsyncContext[] observerSnapshot;
    private final LinkedHashSet<AsyncContext> observers;
    private final pj2 onStartObserving;
    private final pj2 onStopObserving;
    private final ExpoObject owner;
    private boolean useBuffer;

    public Event(ExpoObject expoObject, pj2 pj2Var, pj2 pj2Var2) {
        expoObject.getClass();
        this.owner = expoObject;
        this.onStartObserving = pj2Var;
        this.onStopObserving = pj2Var2;
        this.index = -1;
        this.observers = new LinkedHashSet<>();
        this.observerSnapshot = NO_OBSERVERS;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void emit$lambda$1(AsyncContext asyncContext, Event event, String str, TypeDescriptor typeDescriptor, Object obj) {
        EventSupport.INSTANCE.deliver$react_release(asyncContext, event, str, typeDescriptor, event.useBuffer, obj);
    }

    private final Void unbound() {
        throw new IllegalStateException(dr0.j("This event of ", this.owner.getClass().getName(), " is not bound to a JavaScript name - declare it as an @Event property, or bind it with EventSupport.bind(event, name, type, useBuffer)"));
    }

    public final void attach$react_release(AsyncContext context) {
        boolean z;
        pj2 pj2Var;
        context.getClass();
        synchronized (EventSupport.INSTANCE.getLock$react_release()) {
            try {
                boolean zAdd = this.observers.add(context);
                z = false;
                if (zAdd) {
                    this.observerSnapshot = this.observers.size() == 1 ? new AsyncContext[]{context} : (AsyncContext[]) this.observers.toArray(new AsyncContext[0]);
                }
                if (zAdd && this.observers.size() == 1) {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z || (pj2Var = this.onStartObserving) == null) {
            return;
        }
        pj2Var.invoke();
    }

    public final void detach$react_release(AsyncContext context) {
        boolean z;
        pj2 pj2Var;
        context.getClass();
        synchronized (EventSupport.INSTANCE.getLock$react_release()) {
            try {
                boolean zRemove = this.observers.remove(context);
                z = false;
                if (zRemove) {
                    this.observerSnapshot = this.observers.isEmpty() ? NO_OBSERVERS : (AsyncContext[]) this.observers.toArray(new AsyncContext[0]);
                }
                if (zRemove && this.observers.isEmpty()) {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z || (pj2Var = this.onStopObserving) == null) {
            return;
        }
        pj2Var.invoke();
    }

    public final void detachAll$react_release() {
        boolean z;
        pj2 pj2Var;
        synchronized (EventSupport.INSTANCE.getLock$react_release()) {
            if (this.observers.isEmpty()) {
                z = false;
            } else {
                this.observers.clear();
                this.observerSnapshot = NO_OBSERVERS;
                z = true;
            }
        }
        if (!z || (pj2Var = this.onStopObserving) == null) {
            return;
        }
        pj2Var.invoke();
    }

    public final void emit(T payload) {
        String name = getName();
        TypeDescriptor typeDescriptor = this.descriptor;
        if (typeDescriptor == null) {
            p70.s("Required value was null.");
            return;
        }
        AsyncContext[] asyncContextArr = this.observerSnapshot;
        if (asyncContextArr.length == 0) {
            return;
        }
        for (AsyncContext asyncContext : asyncContextArr) {
            asyncContext.getScheduler().postOrExecuteIfOnJsThread(new mp0(asyncContext, this, name, typeDescriptor, payload, 2));
        }
    }

    /* JADX INFO: renamed from: getDescriptor$react_release, reason: from getter */
    public final TypeDescriptor getDescriptor() {
        return this.descriptor;
    }

    /* JADX INFO: renamed from: getJsName$react_release, reason: from getter */
    public final String getJsName() {
        return this.jsName;
    }

    public final String getName() {
        String str = this.jsName;
        if (str != null) {
            return str;
        }
        unbound();
        throw new pn3();
    }

    /* JADX INFO: renamed from: getOwner$react_release, reason: from getter */
    public final ExpoObject getOwner() {
        return this.owner;
    }

    /* JADX INFO: renamed from: getUseBuffer$react_release, reason: from getter */
    public final boolean getUseBuffer() {
        return this.useBuffer;
    }

    public final void invoke(T payload) {
        emit(payload);
    }

    public final boolean isObserved() {
        boolean z;
        synchronized (EventSupport.INSTANCE.getLock$react_release()) {
            z = !this.observers.isEmpty();
        }
        return z;
    }

    public final void setDescriptor$react_release(TypeDescriptor typeDescriptor) {
        this.descriptor = typeDescriptor;
    }

    public final void setJsName$react_release(String str) {
        this.jsName = str;
    }

    public final void setUseBuffer$react_release(boolean z) {
        this.useBuffer = z;
    }

    public String toString() {
        String str = this.jsName;
        if (str == null) {
            str = "<unbound>";
        }
        return dr0.k("Event(", str, " of ", this.owner.getClass().getSimpleName(), ")");
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lio/github/expo/modules/v2/events/Event$Companion;", "", "<init>", "()V", "NO_OBSERVERS", "", "Lio/github/expo/modules/v2/async/AsyncContext;", "getNO_OBSERVERS", "()[Lio/github/expo/modules/v2/async/AsyncContext;", "[Lio/github/expo/modules/v2/async/AsyncContext;", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AsyncContext[] getNO_OBSERVERS() {
            return Event.NO_OBSERVERS;
        }

        private Companion() {
        }
    }
}
