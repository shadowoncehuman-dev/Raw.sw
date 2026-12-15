package io.github.expo.modules.v2.binary;

import io.github.expo.kolibri.binary.BinaryBuffer;
import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.modules.v2.modules.ModuleEventDefinition;
import io.github.expo.modules.v2.modules.ModuleFunctionDefinition;
import io.github.expo.modules.v2.modules.ModulePropertyDefinition;
import io.github.expo.modules.v2.modules.ModuleSharedClassDefinition;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JQ\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\t2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\t¢\u0006\u0004\b\u0011\u0010\u0012JK\u0010\u0013\u001a\u00020\u0005*\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0012J!\u0010\u0015\u001a\u00020\u0016*\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u0019\u001a\u00020\u0016*\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\tH\u0002¢\u0006\u0004\b\u001a\u0010\u0018J!\u0010\u001b\u001a\u00020\u0016*\u00020\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\tH\u0002¢\u0006\u0004\b\u001c\u0010\u0018J!\u0010\u001d\u001a\u00020\u0016*\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\tH\u0002¢\u0006\u0004\b\u001e\u0010\u0018¨\u0006\u001f"}, d2 = {"Lio/github/expo/modules/v2/binary/ModuleDescriptorEncoder;", "", "<init>", "()V", "encode", "", "buf", "Lio/github/expo/kolibri/binary/BinaryBuffer;", "functions", "", "Lio/github/expo/modules/v2/modules/ModuleFunctionDefinition;", "properties", "Lio/github/expo/modules/v2/modules/ModulePropertyDefinition;", "sharedClasses", "Lio/github/expo/modules/v2/modules/ModuleSharedClassDefinition;", "events", "Lio/github/expo/modules/v2/modules/ModuleEventDefinition;",
    "encode-18NA9x0", "(Ljava/nio/ByteBuffer;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)I", "writeDescriptor", "writeDescriptor-18NA9x0", "writeFunctions", "", "writeFunctions-uOnPpUM", "(Ljava/nio/ByteBuffer;Ljava/util/List;)V", "writeSharedClasses", "writeSharedClasses-uOnPpUM", "writeEvents", "writeEvents-uOnPpUM", "writeProperties", "writeProperties-uOnPpUM", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public final class ModuleDescriptorEncoder {
    public static final ModuleDescriptorEncoder INSTANCE = new ModuleDescriptorEncoder();

    private ModuleDescriptorEncoder() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: encode-18NA9x0$default, reason: not valid java name */
    public static /* synthetic */ int m111encode18NA9x0$default(ModuleDescriptorEncoder moduleDescriptorEncoder, ByteBuffer byteBuffer, List list, List list2, List list3, List list4, int i, Object obj) {
        int i2 = i & 8;
        dr1 dr1Var = dr1.x;
        if (i2 != 0) {
            list3 = dr1Var;
        }
        if ((i & 16) != 0) {
            list4 = dr1Var;
        }
        return moduleDescriptorEncoder.m117encode18NA9x0(byteBuffer, list, list2, list3, list4);
    }

    /* JADX INFO: renamed from: writeDescriptor-18NA9x0, reason: not valid java name */
    private final int m112writeDescriptor18NA9x0(ByteBuffer byteBuffer, List<ModuleFunctionDefinition> list, List<ModulePropertyDefinition> list2, List<ModuleSharedClassDefinition> list3, List<ModuleEventDefinition> list4) {
        int iM35getPositionimpl = BinaryBuffer.m35getPositionimpl(byteBuffer);
        BinaryBuffer.m53putIntWPjWIpM(byteBuffer, 0);
        m114writeFunctionsuOnPpUM(byteBuffer, list);
        m115writePropertiesuOnPpUM(byteBuffer, list2);
        m116writeSharedClassesuOnPpUM(byteBuffer, list3);
        m113writeEventsuOnPpUM(byteBuffer, list4);
        int iM35getPositionimpl2 = BinaryBuffer.m35getPositionimpl(byteBuffer);
        BinaryBuffer.m75setPositionimpl(byteBuffer, iM35getPositionimpl);
        BinaryBuffer.m53putIntWPjWIpM(byteBuffer, iM35getPositionimpl2);
        return iM35getPositionimpl2;
    }

    /* JADX INFO: renamed from: writeEvents-uOnPpUM, reason: not valid java name */
    private final void m113writeEventsuOnPpUM(ByteBuffer byteBuffer, List<ModuleEventDefinition> list) {
        BinaryBuffer.m53putIntWPjWIpM(byteBuffer, list.size());
        for (ModuleEventDefinition moduleEventDefinition : list) {
            BinaryBuffer.m61putStringWPjWIpM(byteBuffer, moduleEventDefinition.getJsName());
            BinaryBuffer.m54putIntArrayWPjWIpM(byteBuffer, moduleEventDefinition.getPayloadType());
        }
    }

    /* JADX INFO: renamed from: writeFunctions-uOnPpUM, reason: not valid java name */
    private final void m114writeFunctionsuOnPpUM(ByteBuffer byteBuffer, List<ModuleFunctionDefinition> list) {
        BinaryBuffer.m53putIntWPjWIpM(byteBuffer, list.size());
        for (ModuleFunctionDefinition moduleFunctionDefinition : list) {
            BinaryBuffer.m61putStringWPjWIpM(byteBuffer, moduleFunctionDefinition.getJsName());
            BinaryBuffer.m61putStringWPjWIpM(byteBuffer, moduleFunctionDefinition.getMethodName());
            BinaryBuffer.m53putIntWPjWIpM(byteBuffer, moduleFunctionDefinition.getFlags());
            BinaryBuffer.m53putIntWPjWIpM(byteBuffer, moduleFunctionDefinition.getArgTypes().length);
            for (int[] iArr : moduleFunctionDefinition.getArgTypes()) {
                BinaryBuffer.m54putIntArrayWPjWIpM(byteBuffer, iArr);
            }
            BinaryBuffer.m54putIntArrayWPjWIpM(byteBuffer, moduleFunctionDefinition.getReturnType());
        }
    }

    /* JADX INFO: renamed from: writeProperties-uOnPpUM, reason: not valid java name */
    private final void m115writePropertiesuOnPpUM(ByteBuffer byteBuffer, List<ModulePropertyDefinition> list) {
        BinaryBuffer.m53putIntWPjWIpM(byteBuffer, list.size());
        for (ModulePropertyDefinition modulePropertyDefinition : list) {
            BinaryBuffer.m61putStringWPjWIpM(byteBuffer, modulePropertyDefinition.getJsName());
            BinaryBuffer.m61putStringWPjWIpM(byteBuffer, modulePropertyDefinition.getGetterName());
            BinaryBuffer.m53putIntWPjWIpM(byteBuffer, modulePropertyDefinition.getFlags());
            BinaryBuffer.m54putIntArrayWPjWIpM(byteBuffer, modulePropertyDefinition.getGetterType());
            BinaryBuffer.m42putBooleanWPjWIpM(byteBuffer, modulePropertyDefinition.getSetterName() != null);
            String setterName = modulePropertyDefinition.getSetterName();
            if (setterName != null) {
                BinaryBuffer.m61putStringWPjWIpM(byteBuffer, setterName);
                int[] setterType = modulePropertyDefinition.getSetterType();
                if (setterType == null) {
                    p70.s("Required value was null.");
                    return;
                }
                BinaryBuffer.m54putIntArrayWPjWIpM(byteBuffer, setterType);
            }
        }
    }

    /* JADX INFO: renamed from: writeSharedClasses-uOnPpUM, reason: not valid java name */
    private final void m116writeSharedClassesuOnPpUM(ByteBuffer byteBuffer, List<ModuleSharedClassDefinition> list) {
        BinaryBuffer.m53putIntWPjWIpM(byteBuffer, list.size());
        for (ModuleSharedClassDefinition moduleSharedClassDefinition : list) {
            BinaryBuffer.m61putStringWPjWIpM(byteBuffer, moduleSharedClassDefinition.getJsName());
            BinaryBuffer.m53putIntWPjWIpM(byteBuffer, moduleSharedClassDefinition.getClassId());
            BinaryBuffer.m61putStringWPjWIpM(byteBuffer, moduleSharedClassDefinition.getTrampolineName());
            BinaryBuffer.m53putIntWPjWIpM(byteBuffer, moduleSharedClassDefinition.getArgTypes().length);
            for (int[] iArr : moduleSharedClassDefinition.getArgTypes()) {
                BinaryBuffer.m54putIntArrayWPjWIpM(byteBuffer, iArr);
            }
        }
    }

    /* JADX INFO: renamed from: encode-18NA9x0, reason: not valid java name */
    public final int m117encode18NA9x0(ByteBuffer buf, List<ModuleFunctionDefinition> functions, List<ModulePropertyDefinition> properties, List<ModuleSharedClassDefinition> sharedClasses, List<ModuleEventDefinition> events) {
        buf.getClass();
        functions.getClass();
        properties.getClass();
        sharedClasses.getClass();
        events.getClass();
        return m112writeDescriptor18NA9x0(buf, functions, properties, sharedClasses, events);
    }
}
