package expo.modules.crypto;

import android.util.Base64;
import defpackage.dr0;
import io.github.expo.modules.v2.Module;
import io.github.expo.modules.v2.TypedArray;
import io.github.expo.modules.v2.args.Bridge;
import io.github.expo.modules.v2.args.Trampoline;
import io.github.expo.modules.v2.args.TrampolineArguments;
import io.github.expo.modules.v2.async.PromiseHandle;
import io.github.expo.modules.v2.jsi.JavaScriptObject;
import io.github.expo.modules.v2.modules.ModuleBuilder;
import io.github.expo.modules.v2.types.AnyType;
import io.github.expo.modules.v2.types.CommonDescriptors;
import io.github.expo.modules.v2.types.TypeDescriptor;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0087@¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lexpo/modules/crypto/CryptoModule;", "Lio/github/expo/modules/v2/Module;", "<init>", "()V", "Lqh1;", "algorithm", "", "data", "Lexpo/modules/crypto/a;", "options", "digestString", "(Lqh1;Ljava/lang/String;Lexpo/modules/crypto/a;)Ljava/lang/String;", "digestStringAsync", "(Lqh1;Ljava/lang/String;Lexpo/modules/crypto/a;Lrt0;)Ljava/lang/Object;", "Lio/github/expo/modules/v2/TypedArray;", "typedArray", "", "getRandomValues", "(Lio/github/expo/modules/v2/TypedArray;)V", "output", "digest", "(Lqh1;Lio/github/expo/modules/v2/TypedArray;Lio/github/expo/modules/v2/TypedArray;)V", "randomUUID", "()Ljava/lang/String;", "expo-crypto_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CryptoModule extends Module {
    public static final TypeDescriptor.Simple b = new TypeDescriptor.Simple(qh1.class, false);
    public static final TypeDescriptor.Simple c = new TypeDescriptor.Simple(a.class, false);
    public static final TypeDescriptor.Simple d = new TypeDescriptor.Simple(TypedArray.class, false);
    public final z47 a = new z47(new u7(9));

    public final String define$ExpoModulesV2(ModuleBuilder moduleBuilder) {
        moduleBuilder.getClass();
        AnyType anyType = new AnyType(new TypeDescriptor.Simple(qh1.class, false), true);
        TypeDescriptor.Simple simple = CommonDescriptors.STRING;
        ModuleBuilder.function$default(moduleBuilder, "digestString", new AnyType[]{anyType, new AnyType(simple, true), new AnyType(new TypeDescriptor.Simple(a.class, false), true)}, new AnyType(simple, false), "digestString__trampoline$ExpoModulesV2", false, 16, null);
        moduleBuilder.function("digestStringAsync", new AnyType[]{new AnyType(new TypeDescriptor.Simple(qh1.class, false), true), new AnyType(simple, true), new AnyType(new TypeDescriptor.Simple(a.class, false), true)}, new AnyType(simple, false), "digestStringAsync__trampoline$ExpoModulesV2", true);
        ModuleBuilder.function$default(moduleBuilder, "getRandomValues", new AnyType[]{new AnyType(new TypeDescriptor.Simple(TypedArray.class, false), false)}, new AnyType(new TypeDescriptor.Simple(Unit.class, false), false), "getRandomValues__trampoline$ExpoModulesV2", false, 16, null);
        ModuleBuilder.function$default(moduleBuilder, "digest", new AnyType[]{new AnyType(new TypeDescriptor.Simple(qh1.class, false), true), new AnyType(new TypeDescriptor.Simple(TypedArray.class, false), false), new AnyType(new TypeDescriptor.Simple(TypedArray.class, false), false)}, new AnyType(new TypeDescriptor.Simple(Unit.class, false), false), "digest__trampoline$ExpoModulesV2", false, 16, null);
        ModuleBuilder.function$default(moduleBuilder, "randomUUID", new AnyType[0], new AnyType(simple, false), "randomUUID", false, 16, null);
        return "ExpoCrypto";
    }

    public final void digest(qh1 algorithm, TypedArray output, TypedArray data) throws NoSuchAlgorithmException {
        algorithm.getClass();
        output.getClass();
        data.getClass();
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm.a());
        messageDigest.update(data.toDirectBuffer());
        byte[] bArrDigest = messageDigest.digest();
        output.write(bArrDigest, 0, Math.min(bArrDigest.length, output.getByteLength()));
    }

    public final String digestString(qh1 algorithm, String data, a options) throws NoSuchAlgorithmException {
        algorithm.getClass();
        data.getClass();
        options.getClass();
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm.a());
        byte[] bytes = data.getBytes(qf0.a);
        bytes.getClass();
        messageDigest.update(bytes);
        byte[] bArrDigest = messageDigest.digest();
        int iOrdinal = options.a.ordinal();
        if (iOrdinal == 0) {
            bArrDigest.getClass();
            return zk.j0(bArrDigest, "", new ul(14), 30);
        }
        if (iOrdinal != 1) {
            c82.b();
            return null;
        }
        String strEncodeToString = Base64.encodeToString(bArrDigest, 2);
        strEncodeToString.getClass();
        return strEncodeToString;
    }

    public final Object digestStringAsync(qh1 qh1Var, String str, a aVar, rt0<? super String> rt0Var) {
        return qj8.F(xj1.a, new ar(this, qh1Var, str, aVar, null), rt0Var);
    }

    public final void digestStringAsync__trampoline$ExpoModulesV2(int i, PromiseHandle promiseHandle) {
        promiseHandle.getClass();
        TrampolineArguments trampolineArgumentsArguments = Trampoline.arguments(i);
        yx5 yx5Var = new yx5();
        yx5 yx5Var2 = new yx5();
        yx5 yx5Var3 = new yx5();
        try {
            yx5Var.x = trampolineArgumentsArguments.next(b);
            yx5Var2.x = trampolineArgumentsArguments.nextString();
            yx5Var3.x = trampolineArgumentsArguments.next(c);
            trampolineArgumentsArguments.finish();
            promiseHandle.launch(CommonDescriptors.STRING, false, new fy0(this, yx5Var, yx5Var2, yx5Var3, null, 0));
        } catch (Throwable th) {
            trampolineArgumentsArguments.finish();
            throw th;
        }
    }

    public final String digestString__trampoline$ExpoModulesV2(int i) {
        TrampolineArguments trampolineArgumentsArguments = Trampoline.arguments(i);
        try {
            return digestString((qh1) trampolineArgumentsArguments.next(b), trampolineArgumentsArguments.nextString(), (a) trampolineArgumentsArguments.next(c));
        } finally {
            trampolineArgumentsArguments.finish();
        }
    }

    public final void digest__trampoline$ExpoModulesV2(JavaScriptObject javaScriptObject, JavaScriptObject javaScriptObject2, int i) throws NoSuchAlgorithmException {
        TrampolineArguments trampolineArgumentsArguments = Trampoline.arguments(i);
        try {
            qh1 qh1Var = (qh1) trampolineArgumentsArguments.next(b);
            trampolineArgumentsArguments.finish();
            TypeDescriptor.Simple simple = d;
            Object objFromJni = Bridge.fromJni(javaScriptObject, simple);
            objFromJni.getClass();
            Object objFromJni2 = Bridge.fromJni(javaScriptObject2, simple);
            objFromJni2.getClass();
            digest(qh1Var, (TypedArray) objFromJni, (TypedArray) objFromJni2);
        } catch (Throwable th) {
            trampolineArgumentsArguments.finish();
            throw th;
        }
    }

    public final void getRandomValues(TypedArray typedArray) {
        typedArray.getClass();
        byte[] bArr = new byte[typedArray.getByteLength()];
        ((SecureRandom) this.a.getValue()).nextBytes(bArr);
        typedArray.write(bArr, 0, typedArray.getByteLength());
    }

    public final void getRandomValues__trampoline$ExpoModulesV2(JavaScriptObject javaScriptObject) {
        Object objFromJni = Bridge.fromJni(javaScriptObject, d);
        objFromJni.getClass();
        getRandomValues((TypedArray) objFromJni);
    }

    public final String randomUUID() {
        return dr0.e();
    }
}
