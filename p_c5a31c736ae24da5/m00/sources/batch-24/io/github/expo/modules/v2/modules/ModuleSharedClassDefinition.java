package io.github.expo.modules.v2.modules;

import io.github.expo.kolibri.binary.BinaryTag;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0015\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\u0014"}, d2 = {"Lio/github/expo/modules/v2/modules/ModuleSharedClassDefinition;", "", "jsName", "", "classId", "", "argTypes", "", "", "trampolineName", "<init>", "(Ljava/lang/String;I[[ILjava/lang/String;)V", "getJsName", "()Ljava/lang/String;", "getClassId", "()I", "getArgTypes", "()[[I", "[[I", "getTrampolineName", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public final class ModuleSharedClassDefinition {
    private final int[][] argTypes;
    private final int classId;
    private final String jsName;
    private final String trampolineName;

    public ModuleSharedClassDefinition(String str, int i, int[][] iArr, String str2) {
        str.getClass();
        iArr.getClass();
        str2.getClass();
        this.jsName = str;
        this.classId = i;
        this.argTypes = iArr;
        this.trampolineName = str2;
    }

    public final int[][] getArgTypes() {
        return this.argTypes;
    }

    public final int getClassId() {
        return this.classId;
    }

    public final String getJsName() {
        return this.jsName;
    }

    public final String getTrampolineName() {
        return this.trampolineName;
    }
}
