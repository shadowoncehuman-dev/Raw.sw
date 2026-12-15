package io.github.expo.modules.v2.modules;

import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.modules.v2.SharedObject;
import io.github.expo.modules.v2.sharedobjects.SharedObjectRegistry;
import io.github.expo.modules.v2.types.AnyType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 .2\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0012\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00180\u0017\"\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00152\b\b\u0002\u0010\u001b\u001a\u00020\u001c¢\u0006\u0002\u0010\u001dJ>\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00182\b\b\u0002\u0010 \u001a\u00020\u001c2\b\b\u0002\u0010!\u001a\u00020\u00152\b\b\u0002\u0010\"\u001a\u00020\u00182\b\b\u0002\u0010#\u001a\u00020\u001cJ?\u0010$\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u000e\u0010$\u001a\n\u0012\u0006\b\u0001\u0012\u00020&0%2\u0012\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00180\u0017\"\u00020\u00182\u0006\u0010'\u001a\u00020\u0015¢\u0006\u0002\u0010(J\u0016\u0010)\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u0018J\u0010\u0010*\u001a\u00020\u00132\u0006\u0010+\u001a\u00020\u0015H\u0002J\u0010\u0010,\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u0015H\u0002J\f\u0010-\u001a\u00020\u0015*\u00020\u0015H\u0002R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\b¨\u0006/"},
    d2 = {"Lio/github/expo/modules/v2/modules/ModuleBuilder;", "", "<init>", "()V", "functions", "", "Lio/github/expo/modules/v2/modules/ModuleFunctionDefinition;", "getFunctions$react_release", "()Ljava/util/List;", "properties", "Lio/github/expo/modules/v2/modules/ModulePropertyDefinition;", "getProperties$react_release", "sharedClasses", "Lio/github/expo/modules/v2/modules/ModuleSharedClassDefinition;", "getSharedClasses$react_release", "events", "Lio/github/expo/modules/v2/modules/ModuleEventDefinition;", "getEvents$react_release", "function", "", "jsName", "", "argTypes", "", "Lio/github/expo/modules/v2/types/AnyType;", "returns", "methodName", "isAsync", "", "(Ljava/lang/String;[Lio/github/expo/modules/v2/types/AnyType;Lio/github/expo/modules/v2/types/AnyType;Ljava/lang/String;Z)V", "property", "type", "mutable", "propertyName", "setterType", "constant", "sharedClass", "Ljava/lang/Class;", "Lio/github/expo/modules/v2/SharedObject;", "trampolineName", "(Ljava/lang/String;Ljava/lang/Class;[Lio/github/expo/modules/v2/types/AnyType;Ljava/lang/String;)V", "event", "requireAvailableExportName", "name", "hasIsPrefix", "accessorSuffix", "Companion", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public final class ModuleBuilder {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<String> RESERVED_EXPORT_NAMES = zk.z0(new String[]{"addListener", "removeListener", "removeAllListeners", "listenerCount", "emit"});
    private final List<ModuleFunctionDefinition> functions = new ArrayList();
    private final List<ModulePropertyDefinition> properties = new ArrayList();
    private final List<ModuleSharedClassDefinition> sharedClasses = new ArrayList();
    private final List<ModuleEventDefinition> events = new ArrayList();

    private final String accessorSuffix(String str) {
        String strValueOf;
        if (str.length() <= 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        char cCharAt = str.charAt(0);
        if (Character.isLowerCase(cCharAt)) {
            String strValueOf2 = String.valueOf(cCharAt);
            strValueOf2.getClass();
            Locale locale = Locale.ROOT;
            strValueOf = strValueOf2.toUpperCase(locale);
            strValueOf.getClass();
            if (strValueOf.length() <= 1) {
                strValueOf = String.valueOf(Character.toTitleCase(cCharAt));
            } else if (cCharAt != 329) {
                char cCharAt2 = strValueOf.charAt(0);
                String lowerCase = strValueOf.substring(1).toLowerCase(locale);
                lowerCase.getClass();
                strValueOf = cCharAt2 + lowerCase;
            }
        } else {
            strValueOf = String.valueOf(cCharAt);
        }
        sb.append((Object) strValueOf);
        sb.append(str.substring(1));
        return sb.toString();
    }

    public static /* synthetic */ void function$default(ModuleBuilder moduleBuilder, String str, AnyType[] anyTypeArr, AnyType anyType, String str2, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            str2 = str;
        }
        if ((i & 16) != 0) {
            z = false;
        }
        moduleBuilder.function(str, anyTypeArr, anyType, str2, z);
    }

    private final boolean hasIsPrefix(String propertyName) {
        return propertyName.length() > 2 && u17.h0(propertyName, "is", false) && !Character.isLowerCase(propertyName.charAt(2));
    }

    public static /* synthetic */ void property$default(ModuleBuilder moduleBuilder, String str, AnyType anyType, boolean z, String str2, AnyType anyType2, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            str2 = str;
        }
        if ((i & 16) != 0) {
            anyType2 = anyType;
        }
        if ((i & 32) != 0) {
            z2 = false;
        }
        moduleBuilder.property(str, anyType, z, str2, anyType2, z2);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003b */
    /* JADX WARN: Code duplicated, block: B:23:0x0045 */
    /* JADX WARN: Code duplicated, block: B:28:0x005a */
    /* JADX WARN: Code duplicated, block: B:31:0x0061 */
    /* JADX WARN: Code duplicated, block: B:34:0x006b */
    /* JADX WARN: Code duplicated, block: B:39:0x0080 */
    /* JADX WARN: Code duplicated, block: B:45:0x0091 */
    /* JADX WARN: Code duplicated, block: B:56:0x00a2 */
    /* JADX WARN: Code duplicated, block: B:57:? */
    /* JADX WARN: Code duplicated, block: B:59:0x00a2 */
    /* JADX WARN: Code duplicated, block: B:60:? */
    private final void requireAvailableExportName(String name) {
        List<ModulePropertyDefinition> list;
        Iterator<T> it;
        List<ModuleSharedClassDefinition> list2;
        Iterator<T> it2;
        List<ModuleEventDefinition> list3;
        Iterator<T> it3;
        Set<String> set = RESERVED_EXPORT_NAMES;
        if (set.contains(name)) {
            p70.q(pa3.l("Export '", name, "' is reserved: every module and shared object carries the event emitter members ", gl0.H0(set, null, null, null, null, 63)));
            return;
        }
        List<ModuleFunctionDefinition> list4 = this.functions;
        if (list4 != null && list4.isEmpty()) {
            list = this.properties;
            if (list == null) {
                it = list.iterator();
                while (it.hasNext()) {
                    if (!t73.d(((ModulePropertyDefinition) it.next()).getJsName(), name)) {
                    }
                }
                list2 = this.sharedClasses;
                if (list2 == null) {
                    it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (!t73.d(((ModuleSharedClassDefinition) it2.next()).getJsName(), name)) {
                        }
                    }
                    list3 = this.events;
                    if (list3 == null) {
                    }
                    it3 = list3.iterator();
                    while (!it3.hasNext()) {
                    }
                    return;
                }
                it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (!t73.d(((ModuleSharedClassDefinition) it2.next()).getJsName(), name)) {
                    }
                }
                list3 = this.events;
                if (list3 == null) {
                }
                it3 = list3.iterator();
                while (!it3.hasNext()) {
                }
                return;
            }
            it = list.iterator();
            while (it.hasNext()) {
                if (!t73.d(((ModulePropertyDefinition) it.next()).getJsName(), name)) {
                }
            }
            list2 = this.sharedClasses;
            if (list2 == null) {
                it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (!t73.d(((ModuleSharedClassDefinition) it2.next()).getJsName(), name)) {
                    }
                }
                list3 = this.events;
                if (list3 == null) {
                }
                it3 = list3.iterator();
                while (!it3.hasNext()) {
                }
                return;
            }
            it2 = list2.iterator();
            while (it2.hasNext()) {
                if (!t73.d(((ModuleSharedClassDefinition) it2.next()).getJsName(), name)) {
                }
            }
            list3 = this.events;
            if (list3 == null) {
            }
            it3 = list3.iterator();
            while (!it3.hasNext()) {
            }
            return;
        }
        Iterator<T> it4 = list4.iterator();
        while (it4.hasNext()) {
            if (!t73.d(((ModuleFunctionDefinition) it4.next()).getJsName(), name)) {
            }
        }
        list = this.properties;
        if (list == null && list.isEmpty()) {
            list2 = this.sharedClasses;
            if (list2 == null) {
                it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (!t73.d(((ModuleSharedClassDefinition) it2.next()).getJsName(), name)) {
                    }
                }
                list3 = this.events;
                if (list3 == null) {
                }
                it3 = list3.iterator();
                while (!it3.hasNext()) {
                }
                return;
            }
            it2 = list2.iterator();
            while (it2.hasNext()) {
                if (!t73.d(((ModuleSharedClassDefinition) it2.next()).getJsName(), name)) {
                }
            }
            list3 = this.events;
            if (list3 == null) {
            }
            it3 = list3.iterator();
            while (!it3.hasNext()) {
            }
            return;
        }
        it = list.iterator();
        while (it.hasNext()) {
            if (!t73.d(((ModulePropertyDefinition) it.next()).getJsName(), name)) {
            }
        }
        list2 = this.sharedClasses;
        if (list2 == null && list2.isEmpty()) {
            list3 = this.events;
            if (list3 == null) {
            }
            it3 = list3.iterator();
            while (!it3.hasNext()) {
            }
            return;
        }
        it2 = list2.iterator();
        while (it2.hasNext()) {
            if (!t73.d(((ModuleSharedClassDefinition) it2.next()).getJsName(), name)) {
            }
        }
        list3 = this.events;
        if (list3 == null && list3.isEmpty()) {
            return;
        }
        it3 = list3.iterator();
        do {
            if (!it3.hasNext()) {
                return;
            }
        } while (!t73.d(((ModuleEventDefinition) it3.next()).getJsName(), name));
        p70.q(dr0.j("Export '", name, "' is already declared in this module or shared-object class"));
    }

    public final void event(String jsName, AnyType type) {
        jsName.getClass();
        type.getClass();
        requireAvailableExportName(jsName);
        this.events.add(new ModuleEventDefinition(jsName, type.m190getCodespj4Pta4()));
    }

    public final void function(String jsName, AnyType[] argTypes, AnyType returns, String methodName, boolean isAsync) {
        jsName.getClass();
        argTypes.getClass();
        returns.getClass();
        methodName.getClass();
        if (argTypes.length > 8) {
            jf4.c(argTypes.length, jsName, "' declares ", " arguments; at most 8 are supported", "Function '");
            return;
        }
        requireAvailableExportName(jsName);
        List<ModuleFunctionDefinition> list = this.functions;
        int length = argTypes.length;
        int[][] iArr = new int[length][];
        for (int i = 0; i < length; i++) {
            iArr[i] = argTypes[i].m190getCodespj4Pta4();
        }
        list.add(new ModuleFunctionDefinition(jsName, methodName, iArr, returns.m190getCodespj4Pta4(), isAsync));
    }

    public final List<ModuleEventDefinition> getEvents$react_release() {
        return this.events;
    }

    public final List<ModuleFunctionDefinition> getFunctions$react_release() {
        return this.functions;
    }

    public final List<ModulePropertyDefinition> getProperties$react_release() {
        return this.properties;
    }

    public final List<ModuleSharedClassDefinition> getSharedClasses$react_release() {
        return this.sharedClasses;
    }

    public final void property(String jsName, AnyType type, boolean mutable, String propertyName, AnyType setterType, boolean constant) {
        String strConcat;
        jsName.getClass();
        type.getClass();
        propertyName.getClass();
        setterType.getClass();
        requireAvailableExportName(jsName);
        String strI = hasIsPrefix(propertyName) ? propertyName : dr0.i("get", accessorSuffix(propertyName));
        if (mutable) {
            strConcat = hasIsPrefix(propertyName) ? "set".concat(propertyName.substring(2)) : dr0.i("set", accessorSuffix(propertyName));
        } else {
            strConcat = null;
        }
        this.properties.add(new ModulePropertyDefinition(jsName, strI, strConcat, type.m190getCodespj4Pta4(), strConcat != null ? setterType.m190getCodespj4Pta4() : null, constant));
    }

    public final void sharedClass(String jsName, Class<? extends SharedObject> sharedClass, AnyType[] argTypes, String trampolineName) {
        jsName.getClass();
        sharedClass.getClass();
        argTypes.getClass();
        trampolineName.getClass();
        if (argTypes.length > 8) {
            jf4.c(argTypes.length, jsName, "' declares ", " arguments; at most 8 are supported", "Constructor of '");
            return;
        }
        requireAvailableExportName(jsName);
        List<ModuleSharedClassDefinition> list = this.sharedClasses;
        int iM188classIdFortOptiM$react_release = SharedObjectRegistry.INSTANCE.m188classIdFortOptiM$react_release(sharedClass);
        int length = argTypes.length;
        int[][] iArr = new int[length][];
        for (int i = 0; i < length; i++) {
            iArr[i] = argTypes[i].m190getCodespj4Pta4();
        }
        list.add(new ModuleSharedClassDefinition(jsName, iM188classIdFortOptiM$react_release, iArr, trampolineName));
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lio/github/expo/modules/v2/modules/ModuleBuilder$Companion;", "", "<init>", "()V", "RESERVED_EXPORT_NAMES", "", "", "getRESERVED_EXPORT_NAMES", "()Ljava/util/Set;", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Set<String> getRESERVED_EXPORT_NAMES() {
            return ModuleBuilder.RESERVED_EXPORT_NAMES;
        }

        private Companion() {
        }
    }
}
