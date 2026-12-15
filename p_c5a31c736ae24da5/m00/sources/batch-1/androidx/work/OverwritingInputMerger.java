package androidx.work;

import com.facebook.imageutils.JfifUtil;
import defpackage.a21;
import defpackage.h53;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/work/OverwritingInputMerger;", "Lh53;", "<init>", "()V", "work-runtime_release"}, k = 1, mv = {1, 8, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
public final class OverwritingInputMerger extends h53 {
    @Override // defpackage.h53
    public final a21 a(ArrayList arrayList) throws Throwable {
        j18 j18Var = new j18(11);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Map mapUnmodifiableMap = Collections.unmodifiableMap(((a21) it.next()).a);
            mapUnmodifiableMap.getClass();
            linkedHashMap.putAll(mapUnmodifiableMap);
        }
        j18Var.B(linkedHashMap);
        a21 a21Var = new a21((HashMap) j18Var.y);
        a21.b(a21Var);
        return a21Var;
    }
}
