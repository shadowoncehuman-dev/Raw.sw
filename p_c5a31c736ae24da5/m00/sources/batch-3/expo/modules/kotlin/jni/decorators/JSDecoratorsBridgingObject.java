package expo.modules.kotlin.jni.decorators;

import android.os.Trace;
import com.facebook.jni.HybridData;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.NativeMap;
import defpackage.fm;
import defpackage.hd;
import defpackage.p76;
import defpackage.tw;
import expo.modules.kotlin.jni.Destructible;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.JNIAsyncFunctionBody;
import expo.modules.kotlin.jni.JNIDeallocator;
import expo.modules.kotlin.jni.JNIFunctionBody;
import expo.modules.kotlin.jni.JNINoArgsFunctionBody;
import expo.modules.notifications.notifications.presentation.builders.ExpoNotificationBuilder;
import expo.modules.notifications.service.NotificationsService;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0082 ¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0086 ¢\u0006\u0004\b\b\u0010\tJF\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0086 ¢\u0006\u0004\b\u0016\u0010\u0017J>\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0015\u001a\u00020\u0018H\u0086 ¢\u0006\u0004\b\u0019\u0010\u001aJX\u0010!\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001e\u001a\u00020\f2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\u0010 \u001a\u0004\u0018\u00010\u0014H\u0086 ¢\u0006\u0004\b!\u0010\"J\"\u0010$\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010#H\u0086 ¢\u0006\u0004\b$\u0010%J \u0010'\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u0000H\u0086 ¢\u0006\u0004\b'\u0010(J\\\u0010.\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010)\u001a\u00020\u00002\u0006\u0010*\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\f\u0010,\u001a\b\u0012\u0002\b\u0003\u0018\u00010+2\u0006\u0010-\u001a\u00020\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0086 ¢\u0006\u0004\b.\u0010/R\u0014\u00100\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00062"},
    d2 = {"Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;", "Lexpo/modules/kotlin/jni/Destructible;", "Lcom/facebook/jni/HybridData;", "initHybrid", "()Lcom/facebook/jni/HybridData;", "Lcom/facebook/react/bridge/NativeMap;", "constants", "", "registerConstants", "(Lcom/facebook/react/bridge/NativeMap;)V", "", "name", "", "takesOwner", "enumerable", "", "Lexpo/modules/kotlin/jni/ExpectedType;", "desiredTypes", "", "cppReturnType", "Lexpo/modules/kotlin/jni/JNIFunctionBody;", ExpoNotificationBuilder.EXTRAS_BODY_KEY, "registerSyncFunction", "(Ljava/lang/String;ZZ[Lexpo/modules/kotlin/jni/ExpectedType;ILexpo/modules/kotlin/jni/JNIFunctionBody;)V", "Lexpo/modules/kotlin/jni/JNIAsyncFunctionBody;", "registerAsyncFunction", "(Ljava/lang/String;ZZ[Lexpo/modules/kotlin/jni/ExpectedType;Lexpo/modules/kotlin/jni/JNIAsyncFunctionBody;)V", "getterTakesOwner", "getterExpectedType", "getter", "setterTakesOwner", "setterExpectedType", "setter", "registerProperty", "(Ljava/lang/String;Z[Lexpo/modules/kotlin/jni/ExpectedType;Lexpo/modules/kotlin/jni/JNIFunctionBody;Z[Lexpo/modules/kotlin/jni/ExpectedType;Lexpo/modules/kotlin/jni/JNIFunctionBody;)V", "Lexpo/modules/kotlin/jni/JNINoArgsFunctionBody;", "registerConstant", "(Ljava/lang/String;Lexpo/modules/kotlin/jni/JNINoArgsFunctionBody;)V", "jsDecoratorsBridgingObject", "registerObject", "(Ljava/lang/String;Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;)V", "prototypeDecorator", "constructorDecorator", "Ljava/lang/Class;", "ownerClass", "isSharedRef", "registerClass", "(Ljava/lang/String;Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;ZLjava/lang/Class;Z[Lexpo/modules/kotlin/jni/ExpectedType;Lexpo/modules/kotlin/jni/JNIFunctionBody;)V", "mHybridData", "Lcom/facebook/jni/HybridData;", "expo-modules-core_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class JSDecoratorsBridgingObject implements Destructible {
    private final HybridData mHybridData;

    public JSDecoratorsBridgingObject(JNIDeallocator jNIDeallocator) {
        jNIDeallocator.getClass();
        this.mHybridData = initHybrid();
        jNIDeallocator.addReference(this);
    }

    private final native HybridData initHybrid();

    public final void a(nh0 nh0Var, mh mhVar, p76 p76Var) {
        nh0Var.getClass();
        su4 su4Var = nh0Var.e;
        mhVar.getClass();
        String str = nh0Var.a;
        Trace.beginSection(xq7.V("[ExpoModulesCore] ".concat("Attaching class " + str)));
        try {
            JSDecoratorsBridgingObject jSDecoratorsBridgingObject = new JSDecoratorsBridgingObject(p76Var.c());
            JSDecoratorsBridgingObject jSDecoratorsBridgingObject2 = new JSDecoratorsBridgingObject(p76Var.c());
            jSDecoratorsBridgingObject.b(su4Var);
            jSDecoratorsBridgingObject.c(su4Var, str, mhVar);
            jSDecoratorsBridgingObject.d(su4Var, mhVar);
            jSDecoratorsBridgingObject2.f(nh0Var, str, mhVar);
            u47 u47Var = nh0Var.b;
            lh7 lh7Var = u47Var.d;
            registerClass(nh0Var.a, jSDecoratorsBridgingObject, jSDecoratorsBridgingObject2, u47Var.d(), lh7Var != null ? lh7Var.a.a() : null, nh0Var.f, (ExpectedType[]) u47Var.c().toArray(new ExpectedType[0]), new fm(14, u47Var, mhVar, str));
        } finally {
            Trace.endSection();
        }
    }

    public final void b(su4 su4Var) {
        Map map = (Map) su4Var.a.invoke();
        LinkedHashMap linkedHashMap = su4Var.f;
        if (linkedHashMap.isEmpty() && map.isEmpty()) {
            return;
        }
        Trace.beginSection(xq7.V("[ExpoModulesCore] Exporting constants"));
        try {
            if (!map.isEmpty()) {
                registerConstants(Arguments.makeNativeMap(map));
            }
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                nq0 nq0Var = (nq0) ((Map.Entry) it.next()).getValue();
                nq0Var.getClass();
                registerConstant(nq0Var.a, new js(5, nq0Var));
            }
        } finally {
            Trace.endSection();
        }
    }

    public final void c(su4 su4Var, String str, mh mhVar) {
        str.getClass();
        mhVar.getClass();
        yo0 yo0VarA = su4Var.a();
        if (yo0VarA.hasNext()) {
            Trace.beginSection(xq7.V("[ExpoModulesCore] Attaching functions"));
            while (yo0VarA.hasNext()) {
                try {
                    ((hd) yo0VarA.next()).a(mhVar, this, str);
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            }
            Trace.endSection();
        }
    }

    public final void d(su4 su4Var, mh mhVar) {
        mhVar.getClass();
        LinkedHashMap linkedHashMap = su4Var.e;
        if (linkedHashMap.isEmpty()) {
            return;
        }
        Trace.beginSection(xq7.V("[ExpoModulesCore] Attaching properties"));
        try {
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                ((od5) ((Map.Entry) it.next()).getValue()).a(mhVar, this);
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // expo.modules.kotlin.jni.Destructible
    public final HybridData e() {
        return this.mHybridData;
    }

    public final void f(nh0 nh0Var, String str, mh mhVar) {
        nh0Var.getClass();
        str.getClass();
        mhVar.getClass();
        Iterator it = nh0Var.c.values().iterator();
        Iterator it2 = nh0Var.d.values().iterator();
        it.getClass();
        it2.getClass();
        if (!it.hasNext() && !it2.hasNext()) {
            return;
        }
        Trace.beginSection(xq7.V("[ExpoModulesCore] Attaching static functions"));
        while (true) {
            try {
                if (!it.hasNext() && !it2.hasNext()) {
                    Trace.endSection();
                    return;
                }
                ((hd) (it.hasNext() ? it.next() : it2.next())).a(mhVar, this, str);
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
    }

    public final void finalize() {
        this.mHybridData.resetNative();
    }

    public final void g(xw7 xw7Var, String str, String str2, mh mhVar, p76 p76Var) {
        xw7Var.getClass();
        String str3 = xw7Var.d;
        str2.getClass();
        mhVar.getClass();
        List list = xw7Var.h;
        if (list.isEmpty()) {
            return;
        }
        Trace.beginSection(xq7.V("[ExpoModulesCore] ".concat("Attaching view prototype for " + str3)));
        try {
            JSDecoratorsBridgingObject jSDecoratorsBridgingObject = new JSDecoratorsBridgingObject(p76Var.c());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((tw) it.next()).a(mhVar, jSDecoratorsBridgingObject, str3);
            }
            if (!str2.equals("DEFAULT_MODULE_VIEW")) {
                str = str + "_" + str3;
            }
            registerObject(str, jSDecoratorsBridgingObject);
        } finally {
            Trace.endSection();
        }
    }

    public final native void registerAsyncFunction(String name, boolean takesOwner, boolean enumerable, ExpectedType[] desiredTypes, JNIAsyncFunctionBody body);

    public final native void registerClass(String name, JSDecoratorsBridgingObject prototypeDecorator, JSDecoratorsBridgingObject constructorDecorator, boolean takesOwner, Class<?> ownerClass, boolean isSharedRef, ExpectedType[] desiredTypes, JNIFunctionBody body);

    public final native void registerConstant(String name, JNINoArgsFunctionBody getter);

    public final native void registerConstants(NativeMap constants);

    public final native void registerObject(String name, JSDecoratorsBridgingObject jsDecoratorsBridgingObject);

    public final native void registerProperty(String name, boolean getterTakesOwner, ExpectedType[] getterExpectedType, JNIFunctionBody getter, boolean setterTakesOwner, ExpectedType[] setterExpectedType, JNIFunctionBody setter);

    public final native void registerSyncFunction(String name, boolean takesOwner, boolean enumerable, ExpectedType[] desiredTypes, int cppReturnType, JNIFunctionBody body);
}
