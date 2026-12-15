package expo.modules.kotlin.jni;

import com.facebook.jni.HybridData;
import defpackage.gl0;
import defpackage.p76;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;
import expo.modules.kotlin.sharedobjects.SharedObject;
import expo.modules.kotlin.sharedobjects.SharedRef;
import expo.modules.notifications.service.NotificationsService;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\u001f\b\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u0010\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0086 ¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0086 ¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aH\u0086 ¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u001aH\u0086 ¢\u0006\u0004\b\u001d\u0010\u001cJ\u0018\u0010 \u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001eH\u0086 ¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\rH\u0086 ¢\u0006\u0004\b\"\u0010#J \u0010'\u001a\u00020\r2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u001aH\u0086 ¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\rH\u0086 ¢\u0006\u0004\b)\u0010#J\u001d\u0010,\u001a\b\u0012\u0002\b\u0003\u0018\u00010+2\u0006\u0010*\u001a\u00020$H\u0007¢\u0006\u0004\b,\u0010-J\u001d\u00100\u001a\u0004\u0018\u00010/2\n\u0010.\u001a\u0006\u0012\u0002\b\u00030+H\u0007¢\u0006\u0004\b0\u00101J\u0019\u00104\u001a\u0004\u0018\u0001032\u0006\u00102\u001a\u00020\u0013H\u0007¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u0002062\u0006\u00102\u001a\u00020\u0013H\u0007¢\u0006\u0004\b7\u00108J\u0015\u0010:\u001a\b\u0012\u0004\u0012\u00020\u001309H\u0007¢\u0006\u0004\b:\u0010;J\u001f\u0010>\u001a\u00020\r2\u0006\u0010=\u001a\u00020<2\u0006\u0010&\u001a\u00020\u001aH\u0007¢\u0006\u0004\b>\u0010?J\u0019\u0010@\u001a\u0004\u0018\u00010\u001a2\u0006\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\r2\u0006\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\bB\u0010CJ#\u0010D\u001a\u00020\r2\n\u0010=\u001a\u0006\u0012\u0002\b\u00030+2\u0006\u0010&\u001a\u00020\u001aH\u0007¢\u0006\u0004\bD\u0010EJ\u001d\u0010F\u001a\u0004\u0018\u00010\u001a2\n\u0010=\u001a\u0006\u0012\u0002\b\u00030+H\u0007¢\u0006\u0004\bF\u0010GR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010HR\u0018\u0010I\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006K"},
    d2 = {"Lexpo/modules/kotlin/jni/JSIContext;", "Lexpo/modules/kotlin/jni/Destructible;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Lcom/facebook/jni/HybridData;", "mHybridData", "Ljava/lang/ref/WeakReference;", "Lp76;", "runtimeHolder", "<init>", "(Lcom/facebook/jni/HybridData;Ljava/lang/ref/WeakReference;)V", "Lexpo/modules/kotlin/jni/JSHeapAccessExecutor;", "executor", "", "setJSHeapAccessExecutor$expo_modules_core_release", "(Lexpo/modules/kotlin/jni/JSHeapAccessExecutor;)V", "setJSHeapAccessExecutor", "getJSHeapAccessExecutor", "()Lexpo/modules/kotlin/jni/JSHeapAccessExecutor;", "", "script", "Lexpo/modules/kotlin/jni/JavaScriptValue;", "evaluateScript", "(Ljava/lang/String;)Lexpo/modules/kotlin/jni/JavaScriptValue;", "evaluateVoidScript", "(Ljava/lang/String;)V", "Lexpo/modules/kotlin/jni/JavaScriptObject;", "global", "()Lexpo/modules/kotlin/jni/JavaScriptObject;", "createObject", "Ljava/lang/Runnable;", "runnable", "scheduleOnJSThread", "(Ljava/lang/Runnable;)V", "drainJSEventLoop", "()V", "", "id", "js", "setNativeStateForSharedObject", "(ILexpo/modules/kotlin/jni/JavaScriptObject;)V", "installModuleClasses", "objectId", "Ljava/lang/Class;", "getNativeSharedObjectClass", "(I)Ljava/lang/Class;", "nativeClass", "Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;", "buildClassDecorator", "(Ljava/lang/Class;)Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;", "name", "Lexpo/modules/kotlin/jni/JavaScriptModuleObject;", "getJavaScriptModuleObject", "(Ljava/lang/String;)Lexpo/modules/kotlin/jni/JavaScriptModuleObject;", "", "hasModule", "(Ljava/lang/String;)Z", "", "getJavaScriptModulesName", "()[Ljava/lang/String;", "", "native", "registerSharedObject", "(Ljava/lang/Object;Lexpo/modules/kotlin/jni/JavaScriptObject;)V", "getSharedObject", "(I)Lexpo/modules/kotlin/jni/JavaScriptObject;", "deleteSharedObject", "(I)V", "registerClass", "(Ljava/lang/Class;Lexpo/modules/kotlin/jni/JavaScriptObject;)V", "getJavascriptClass", "(Ljava/lang/Class;)Lexpo/modules/kotlin/jni/JavaScriptObject;",
    "Lcom/facebook/jni/HybridData;", "jsHeapAccessExecutor", "Lexpo/modules/kotlin/jni/JSHeapAccessExecutor;", "expo-modules-core_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class JSIContext implements Destructible, AutoCloseable {
    private JSHeapAccessExecutor jsHeapAccessExecutor;
    private final HybridData mHybridData;
    public final WeakReference x;

    public JSIContext(HybridData hybridData, WeakReference<p76> weakReference) {
        hybridData.getClass();
        weakReference.getClass();
        this.mHybridData = hybridData;
        this.x = weakReference;
    }

    public final JSDecoratorsBridgingObject buildClassDecorator(Class<?> nativeClass) {
        mh mhVarA;
        Object next;
        lh7 lh7Var;
        nativeClass.getClass();
        p76 p76Var = (p76) this.x.get();
        if (p76Var != null && (mhVarA = p76Var.a()) != null) {
            on1 on1Var = new on1(new b82(gl0.u0(mhVarA.i), new w53(4), mj6.x));
            do {
                if (!on1Var.hasNext()) {
                    next = null;
                    break;
                }
                next = on1Var.next();
                lh7Var = ((nh0) next).b.d;
            } while (!t73.d(lh7Var != null ? lh7Var.a.a() : null, nativeClass));
            nh0 nh0Var = (nh0) next;
            if (nh0Var != null) {
                JSDecoratorsBridgingObject jSDecoratorsBridgingObject = new JSDecoratorsBridgingObject(p76Var.c());
                jSDecoratorsBridgingObject.a(nh0Var, mhVarA, p76Var);
                return jSDecoratorsBridgingObject;
            }
        }
        return null;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        JSHeapAccessExecutor jSHeapAccessExecutor = this.jsHeapAccessExecutor;
        if (jSHeapAccessExecutor != null) {
            jSHeapAccessExecutor.invalidate();
        }
        this.jsHeapAccessExecutor = null;
        this.mHybridData.resetNative();
    }

    public final native JavaScriptObject createObject();

    public final void deleteSharedObject(int id) {
        qi2 qi2VarE;
        Pair pair;
        p76 p76Var = (p76) this.x.get();
        if (p76Var == null || (qi2VarE = p76Var.e()) == null) {
            return;
        }
        synchronized (qi2VarE) {
            pair = (Pair) ((LinkedHashMap) qi2VarE.A).remove(new rn6(id));
        }
        if (pair != null) {
            SharedObject sharedObject = (SharedObject) pair.x;
            sharedObject.x = 0;
            sharedObject.x0();
        }
    }

    public final native void drainJSEventLoop();

    @Override // expo.modules.kotlin.jni.Destructible
    public final HybridData e() {
        return this.mHybridData;
    }

    public final native JavaScriptValue evaluateScript(String script);

    public final native void evaluateVoidScript(String script);

    public final void finalize() {
        close();
    }

    /* JADX INFO: renamed from: getJSHeapAccessExecutor, reason: from getter */
    public final JSHeapAccessExecutor getJsHeapAccessExecutor() {
        return this.jsHeapAccessExecutor;
    }

    public final JavaScriptModuleObject getJavaScriptModuleObject(String name) {
        mh mhVarA;
        tf4 tf4Var;
        qf4 qf4VarB;
        name.getClass();
        p76 p76Var = (p76) this.x.get();
        if (p76Var == null || (mhVarA = p76Var.a()) == null || (tf4Var = mhVarA.i) == null || (qf4VarB = tf4Var.b(name)) == null) {
            return null;
        }
        return (JavaScriptModuleObject) qf4VarB.e.getValue();
    }

    public final String[] getJavaScriptModulesName() {
        mh mhVarA;
        tf4 tf4Var;
        LinkedHashMap linkedHashMap;
        Set setKeySet;
        String[] strArr;
        p76 p76Var = (p76) this.x.get();
        return (p76Var == null || (mhVarA = p76Var.a()) == null || (tf4Var = mhVarA.i) == null || (linkedHashMap = tf4Var.y) == null || (setKeySet = linkedHashMap.keySet()) == null || (strArr = (String[]) setKeySet.toArray(new String[0])) == null) ? new String[0] : strArr;
    }

    public final JavaScriptObject getJavascriptClass(Class<?> cls) {
        bi0 bi0VarB;
        cls.getClass();
        p76 p76Var = (p76) this.x.get();
        if (p76Var == null || (bi0VarB = p76Var.b()) == null) {
            return null;
        }
        return (JavaScriptObject) bi0VarB.a.get(cls);
    }

    public final Class<?> getNativeSharedObjectClass(int objectId) {
        mh mhVarA;
        SharedObject sharedObjectZ;
        p76 p76Var = (p76) this.x.get();
        if (p76Var == null || (mhVarA = p76Var.a()) == null || (sharedObjectZ = mhVarA.b.f.Z(objectId)) == null) {
            return null;
        }
        return sharedObjectZ.getClass();
    }

    public final JavaScriptObject getSharedObject(int id) {
        SharedObject sharedObjectZ;
        JavaScriptWeakObject javaScriptWeakObject;
        p76 p76Var = (p76) this.x.get();
        JavaScriptObject javaScriptObjectLock = null;
        if (p76Var == null || (sharedObjectZ = p76Var.e().Z(id)) == null) {
            return null;
        }
        qi2 qi2VarE = p76Var.e();
        qi2VarE.getClass();
        synchronized (qi2VarE) {
            Pair pair = (Pair) ((LinkedHashMap) qi2VarE.A).get(new rn6(sharedObjectZ.x));
            if (pair != null && (javaScriptWeakObject = (JavaScriptWeakObject) pair.y) != null) {
                javaScriptObjectLock = javaScriptWeakObject.lock();
            }
        }
        return javaScriptObjectLock;
    }

    public final native JavaScriptObject global();

    public final boolean hasModule(String name) {
        mh mhVarA;
        tf4 tf4Var;
        name.getClass();
        p76 p76Var = (p76) this.x.get();
        if (p76Var == null || (mhVarA = p76Var.a()) == null || (tf4Var = mhVarA.i) == null) {
            return false;
        }
        return tf4Var.y.containsKey(name);
    }

    public final native void installModuleClasses();

    public final void registerClass(Class<?> cls, JavaScriptObject js) {
        bi0 bi0VarB;
        cls.getClass();
        js.getClass();
        p76 p76Var = (p76) this.x.get();
        if (p76Var == null || (bi0VarB = p76Var.b()) == null) {
            return;
        }
        js.a(new kh(bi0VarB, 2, cls));
        bi0VarB.a.put(cls, js);
    }

    public final void registerSharedObject(Object obj, JavaScriptObject js) throws qv1 {
        qi2 qi2VarE;
        int i;
        obj.getClass();
        js.getClass();
        p76 p76Var = (p76) this.x.get();
        if (p76Var == null || (qi2VarE = p76Var.e()) == null) {
            return;
        }
        SharedObject sharedObject = (SharedObject) obj;
        synchronized (qi2VarE) {
            i = qi2VarE.y;
            qi2VarE.y = i + 1;
        }
        sharedObject.x = i;
        JavaScriptObject.b(i, js);
        p76 p76Var2 = (p76) ((WeakReference) qi2VarE.z).get();
        if (p76Var2 == null) {
            throw new qv1();
        }
        p76Var2.d().setNativeStateForSharedObject(i, js);
        int iQ0 = sharedObject.q0();
        if (iQ0 > 0) {
            js.setExternalMemoryPressure(iQ0);
        }
        if (sharedObject instanceof SharedRef) {
            JavaScriptObject.c(((SharedRef) sharedObject).D0(), js);
        }
        JavaScriptWeakObject javaScriptWeakObjectCreateWeak = js.createWeak();
        synchronized (qi2VarE) {
            ((LinkedHashMap) qi2VarE.A).put(new rn6(i), new Pair(sharedObject, javaScriptWeakObjectCreateWeak));
        }
        if (sharedObject.y.get() == null) {
            sharedObject.y = new WeakReference(p76Var2);
        }
    }

    public final native void scheduleOnJSThread(Runnable runnable);

    public final void setJSHeapAccessExecutor$expo_modules_core_release(JSHeapAccessExecutor executor) {
        this.jsHeapAccessExecutor = executor;
    }

    public final native void setNativeStateForSharedObject(int id, JavaScriptObject js);
}
