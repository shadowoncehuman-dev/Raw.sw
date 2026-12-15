package io.github.expo.modules.v2;

import defpackage.pj2;
import io.github.expo.kolibri.binary.BinaryTag;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b'\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ?\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\u0004\b\u0000\u0010\n2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000bH\u0004¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R2\u0010\u0016\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e\u0018\u00010\u0014j\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e\u0018\u0001`\u00158\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00188\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0005\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001c¨\u0006 "}, d2 = {"Lio/github/expo/modules/v2/ExpoObject;", "", "<init>", "()V", "Lio/github/expo/modules/v2/ExpoContext;", "context", "", "bindContext$react_release", "(Lio/github/expo/modules/v2/ExpoContext;)V", "bindContext", "T", "Lkotlin/Function0;", "onStartObserving", "onStopObserving", "Lio/github/expo/modules/v2/events/Event;", "event", "(Lpj2;Lpj2;)Lio/github/expo/modules/v2/events/Event;", "", "objectId", "J", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "events", "Ljava/util/ArrayList;", "Ljava/lang/ref/WeakReference;", "contextRef", "Ljava/lang/ref/WeakReference;",
    "getContextOrNull", "()Lio/github/expo/modules/v2/ExpoContext;", "contextOrNull", "getContext", "Companion", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public abstract class ExpoObject {
    private static final Companion Companion = new Companion(null);
    private static final AtomicLong nextObjectId = new AtomicLong(1L);
    public volatile WeakReference<ExpoContext> contextRef;
    public ArrayList<io.github.expo.modules.v2.events.Event<?>> events;
    public final long objectId = nextObjectId.getAndIncrement();

    public static /* synthetic */ io.github.expo.modules.v2.events.Event event$default(ExpoObject expoObject, pj2 pj2Var, pj2 pj2Var2, int i, Object obj) {
        if (obj != null) {
            c82.r("Super calls with default arguments not supported in this target, function: event");
            return null;
        }
        if ((i & 1) != 0) {
            pj2Var = null;
        }
        if ((i & 2) != 0) {
            pj2Var2 = null;
        }
        return expoObject.event(pj2Var, pj2Var2);
    }

    public final synchronized void bindContext$react_release(ExpoContext context) {
        context.getClass();
        ExpoContext contextOrNull = getContextOrNull();
        if (contextOrNull == context) {
            return;
        }
        if (contextOrNull != null) {
            throw new IllegalStateException(getClass().getName().concat(" already belongs to another ExpoContext. One instance can serve several runtimes only when they share one context").toString());
        }
        this.contextRef = new WeakReference<>(context);
    }

    public final <T> io.github.expo.modules.v2.events.Event<T> event(pj2 onStartObserving, pj2 onStopObserving) {
        return new io.github.expo.modules.v2.events.Event<>(this, onStartObserving, onStopObserving);
    }

    public final ExpoContext getContext() {
        WeakReference<ExpoContext> weakReference = this.contextRef;
        if (weakReference == null) {
            throw new IllegalStateException(getClass().getName().concat(" is not bound to an ExpoContext yet. A module is bound when it is registered. A shared object made off the JS thread must be constructed with SharedObject(context), or handed to JavaScript first").toString());
        }
        ExpoContext expoContext = weakReference.get();
        if (expoContext != null) {
            if (expoContext.getIsClosed()) {
                expoContext = null;
            }
            if (expoContext != null) {
                return expoContext;
            }
        }
        x61.e(getClass().getName(), " is closed", "The ExpoContext of ");
        return null;
    }

    public final ExpoContext getContextOrNull() {
        ExpoContext expoContext;
        WeakReference<ExpoContext> weakReference = this.contextRef;
        if (weakReference == null || (expoContext = weakReference.get()) == null || expoContext.getIsClosed()) {
            return null;
        }
        return expoContext;
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lio/github/expo/modules/v2/ExpoObject$Companion;", "", "<init>", "()V", "nextObjectId", "Ljava/util/concurrent/atomic/AtomicLong;", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
