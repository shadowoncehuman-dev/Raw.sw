package defpackage;

import android.content.ClipData;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s13 implements Iterator, ni3 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ int x = 0;
    public int y;
    public final int z;

    public s13(ClipData clipData) {
        this.A = clipData;
        this.z = clipData.getItemCount();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.x) {
            case 0:
                return this.y < this.z;
            default:
                return this.y <= this.z;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.x;
        Object obj = this.A;
        switch (i) {
            case 0:
                int i2 = this.y;
                this.y = i2 + 1;
                ClipData.Item itemAt = ((ClipData) obj).getItemAt(i2);
                itemAt.getClass();
                return itemAt;
            default:
                ReadableMapBuffer readableMapBuffer = (ReadableMapBuffer) obj;
                int i3 = this.y;
                this.y = i3 + 1;
                f14[] f14VarArr = ReadableMapBuffer.A;
                return new fv5(readableMapBuffer, readableMapBuffer.c(i3));
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.x) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public s13(ReadableMapBuffer readableMapBuffer) {
        this.A = readableMapBuffer;
        this.z = readableMapBuffer.z - 1;
    }
}
