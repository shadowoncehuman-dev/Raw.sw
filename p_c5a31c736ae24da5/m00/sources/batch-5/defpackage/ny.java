package defpackage;

import com.facebook.react.bridge.ModuleHolder;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ny implements Iterator, ni3 {
    public final /* synthetic */ ReactApplicationContext A;
    public Map.Entry x;
    public final /* synthetic */ Iterator y;
    public final /* synthetic */ oy z;

    public ny(Iterator it, oy oyVar, ReactApplicationContext reactApplicationContext) {
        this.y = it;
        this.z = oyVar;
        this.A = reactApplicationContext;
    }

    public final void a() {
        Map.Entry entry;
        do {
            Iterator it = this.y;
            if (!it.hasNext()) {
                this.x = null;
                return;
            }
            entry = (Map.Entry) it.next();
        } while (((ReactModuleInfo) entry.getValue()).e);
        this.x = entry;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.x == null) {
            a();
        }
        return this.x != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.x == null) {
            a();
        }
        Map.Entry entry = this.x;
        if (entry == null) {
            a66.k("ModuleHolder not found");
            return null;
        }
        a();
        return new ModuleHolder((ReactModuleInfo) entry.getValue(), new t58(this.z, (String) entry.getKey(), this.A));
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
