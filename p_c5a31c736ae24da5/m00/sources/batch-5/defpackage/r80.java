package defpackage;

import java.util.Iterator;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r80 implements Iterator {
    public final /* synthetic */ Iterable A;
    public final /* synthetic */ int x = 2;
    public int y = 0;
    public final int z;

    public r80(el8 el8Var) {
        this.A = el8Var;
        this.z = el8Var.c();
    }

    public byte a() {
        try {
            byte[] bArr = ((tt3) this.A).y;
            int i = this.y;
            this.y = i + 1;
            return bArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            a66.k(e.getMessage());
            return (byte) 0;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.x) {
            case 0:
                return this.y < this.z;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                return this.y < this.z;
            default:
                return this.y < this.z;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.x;
        Iterable iterable = this.A;
        int i2 = this.z;
        switch (i) {
            case 0:
                int i3 = this.y;
                if (i3 < i2) {
                    this.y = i3 + 1;
                    return Byte.valueOf(((u80) iterable).g(i3));
                }
                of7.c();
                return null;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                return Byte.valueOf(a());
            default:
                int i4 = this.y;
                if (i4 < i2) {
                    this.y = i4 + 1;
                    return Byte.valueOf(((el8) iterable).b(i4));
                }
                of7.c();
                return null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.x) {
            case 0:
                throw new UnsupportedOperationException();
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public r80(u80 u80Var) {
        this.A = u80Var;
        this.z = u80Var.size();
    }

    public r80(tt3 tt3Var) {
        this.A = tt3Var;
        this.z = tt3Var.y.length;
    }
}
