package expo.modules.haptics;

import android.os.Build;
import android.os.Vibrator;
import io.github.expo.modules.v2.Module;
import io.github.expo.modules.v2.args.Trampoline;
import io.github.expo.modules.v2.args.TrampolineArguments;
import io.github.expo.modules.v2.async.PromiseHandle;
import io.github.expo.modules.v2.modules.ModuleBuilder;
import io.github.expo.modules.v2.react.ReactContextExtensionsKt;
import io.github.expo.modules.v2.types.AnyType;
import io.github.expo.modules.v2.types.TypeDescriptor;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0087@¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0087@¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006H\u0087@¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000fH\u0087@¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lexpo/modules/haptics/HapticsModule;", "Lio/github/expo/modules/v2/Module;", "<init>", "()V", "Lnq4;", "type", "", "notificationAsync", "(Lnq4;Lrt0;)Ljava/lang/Object;", "Lu33;", "style", "impactAsync", "(Lu33;Lrt0;)Ljava/lang/Object;", "selectionAsync", "(Lrt0;)Ljava/lang/Object;", "Ltq2;", "performHapticsAsync", "(Ltq2;Lrt0;)Ljava/lang/Object;", "expo-haptics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HapticsModule extends Module {
    public static final TypeDescriptor.Simple a = new TypeDescriptor.Simple(nq4.class, false);
    public static final TypeDescriptor.Simple b = new TypeDescriptor.Simple(Unit.class, false);
    public static final TypeDescriptor.Simple c = new TypeDescriptor.Simple(u33.class, false);
    public static final TypeDescriptor.Simple d = new TypeDescriptor.Simple(tq2.class, false);

    public static final Vibrator access$getVibrator(HapticsModule hapticsModule) {
        hapticsModule.getClass();
        if (Build.VERSION.SDK_INT < 31) {
            Object systemService = ReactContextExtensionsKt.getAndroidContext(hapticsModule).getSystemService("vibrator");
            systemService.getClass();
            return (Vibrator) systemService;
        }
        Object systemService2 = ReactContextExtensionsKt.getAndroidContext(hapticsModule).getSystemService("vibrator_manager");
        systemService2.getClass();
        Vibrator vibratorM = n82.m(n82.n(systemService2));
        vibratorM.getClass();
        return vibratorM;
    }

    public final Object a(mt7 mt7Var, rt0 rt0Var) {
        ra1 ra1Var = xj1.a;
        Object objF = qj8.F(m91.x, new li(this, mt7Var, null, 17), rt0Var);
        return objF == ov0.x ? objF : Unit.INSTANCE;
    }

    public final String define$ExpoModulesV2(ModuleBuilder moduleBuilder) {
        moduleBuilder.getClass();
        moduleBuilder.function("notificationAsync", new AnyType[]{new AnyType(new TypeDescriptor.Simple(nq4.class, false), true)}, new AnyType(new TypeDescriptor.Simple(Unit.class, false), false), "notificationAsync__trampoline$ExpoModulesV2", true);
        moduleBuilder.function("impactAsync", new AnyType[]{new AnyType(new TypeDescriptor.Simple(u33.class, false), true)}, new AnyType(new TypeDescriptor.Simple(Unit.class, false), false), "impactAsync__trampoline$ExpoModulesV2", true);
        moduleBuilder.function("selectionAsync", new AnyType[0], new AnyType(new TypeDescriptor.Simple(Unit.class, false), false), "selectionAsync__trampoline$ExpoModulesV2", true);
        moduleBuilder.function("performHapticsAsync", new AnyType[]{new AnyType(new TypeDescriptor.Simple(tq2.class, false), true)}, new AnyType(new TypeDescriptor.Simple(Unit.class, false), false), "performHapticsAsync__trampoline$ExpoModulesV2", true);
        return "ExpoHaptics";
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0045 */
    public final Object impactAsync(u33 u33Var, rt0<? super Unit> rt0Var) {
        mt7 mt7Var;
        int iOrdinal = u33Var.ordinal();
        if (iOrdinal == 0) {
            mt7Var = new mt7(new long[]{0, 50}, new int[]{0, 30}, new long[]{0, 20});
        } else if (iOrdinal == 1) {
            mt7Var = new mt7(new long[]{0, 43}, new int[]{0, 50}, new long[]{0, 43});
        } else if (iOrdinal == 2) {
            mt7Var = new mt7(new long[]{0, 60}, new int[]{0, 70}, new long[]{0, 61});
        } else if (iOrdinal != 3) {
            if (iOrdinal != 4) {
                c82.b();
                return null;
            }
            mt7Var = new mt7(new long[]{0, 43}, new int[]{0, 50}, new long[]{0, 43});
        } else {
            mt7Var = new mt7(new long[]{0, 50}, new int[]{0, 30}, new long[]{0, 20});
        }
        Object objA = a(mt7Var, rt0Var);
        return objA == ov0.x ? objA : Unit.INSTANCE;
    }

    public final void impactAsync__trampoline$ExpoModulesV2(int i, PromiseHandle promiseHandle) {
        promiseHandle.getClass();
        TrampolineArguments trampolineArgumentsArguments = Trampoline.arguments(i);
        yx5 yx5Var = new yx5();
        try {
            yx5Var.x = trampolineArgumentsArguments.next(c);
            trampolineArgumentsArguments.finish();
            promiseHandle.launch(b, false, new vq2(this, yx5Var, null, 0));
        } catch (Throwable th) {
            trampolineArgumentsArguments.finish();
            throw th;
        }
    }

    public final Object notificationAsync(nq4 nq4Var, rt0<? super Unit> rt0Var) {
        mt7 mt7Var;
        int iOrdinal = nq4Var.ordinal();
        if (iOrdinal == 0) {
            mt7Var = new mt7(new long[]{0, 40, 100, 40}, new int[]{0, 50, 0, 60}, new long[]{0, 40, 100, 40});
        } else if (iOrdinal == 1) {
            mt7Var = new mt7(new long[]{0, 40, 120, 60}, new int[]{0, 40, 0, 60}, new long[]{0, 40, 120, 60});
        } else {
            if (iOrdinal != 2) {
                c82.b();
                return null;
            }
            mt7Var = new mt7(new long[]{0, 60, 100, 40, 80, 50}, new int[]{0, 50, 0, 40, 0, 50}, new long[]{0, 60, 100, 40, 80, 50});
        }
        Object objA = a(mt7Var, rt0Var);
        return objA == ov0.x ? objA : Unit.INSTANCE;
    }

    public final void notificationAsync__trampoline$ExpoModulesV2(int i, PromiseHandle promiseHandle) {
        promiseHandle.getClass();
        TrampolineArguments trampolineArgumentsArguments = Trampoline.arguments(i);
        yx5 yx5Var = new yx5();
        try {
            yx5Var.x = trampolineArgumentsArguments.next(a);
            trampolineArgumentsArguments.finish();
            promiseHandle.launch(b, false, new vq2(this, yx5Var, null, 1));
        } catch (Throwable th) {
            trampolineArgumentsArguments.finish();
            throw th;
        }
    }

    public final Object performHapticsAsync(tq2 tq2Var, rt0<? super Unit> rt0Var) {
        ra1 ra1Var = xj1.a;
        Object objF = qj8.F(n04.a, new li(this, tq2Var, null, 16), rt0Var);
        return objF == ov0.x ? objF : Unit.INSTANCE;
    }

    public final void performHapticsAsync__trampoline$ExpoModulesV2(int i, PromiseHandle promiseHandle) {
        promiseHandle.getClass();
        TrampolineArguments trampolineArgumentsArguments = Trampoline.arguments(i);
        yx5 yx5Var = new yx5();
        try {
            yx5Var.x = trampolineArgumentsArguments.next(d);
            trampolineArgumentsArguments.finish();
            promiseHandle.launch(b, false, new vq2(this, yx5Var, null, 2));
        } catch (Throwable th) {
            trampolineArgumentsArguments.finish();
            throw th;
        }
    }

    public final Object selectionAsync(rt0<? super Unit> rt0Var) {
        Object objA = a(wq2.a, rt0Var);
        return objA == ov0.x ? objA : Unit.INSTANCE;
    }

    public final void selectionAsync__trampoline$ExpoModulesV2(PromiseHandle promiseHandle) {
        promiseHandle.getClass();
        promiseHandle.launch(b, false, new m21(2, null, this));
    }
}
