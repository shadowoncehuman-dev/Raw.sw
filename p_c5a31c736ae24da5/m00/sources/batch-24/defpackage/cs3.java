package defpackage;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class cs3 implements Iterator, ni3 {
    public String x;
    public boolean y;
    public final /* synthetic */ cl z;

    public cs3(cl clVar) {
        this.z = clVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() throws IOException {
        if (this.x == null && !this.y) {
            String line = ((BufferedReader) this.z.b).readLine();
            this.x = line;
            if (line == null) {
                this.y = true;
            }
        }
        return this.x != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            of7.c();
            return null;
        }
        String str = this.x;
        this.x = null;
        str.getClass();
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
