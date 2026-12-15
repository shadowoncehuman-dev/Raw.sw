package defpackage;

import android.view.View;
import android.view.ViewGroup;
import io.github.expo.kolibri.binary.BinaryTag;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class a3 implements Iterator, ni3 {
    public final /* synthetic */ int x;
    public int y;
    public final Object z;

    public a3(pj6 pj6Var) {
        this.x = 2;
        this.z = pj6Var;
        this.y = pj6Var.d();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.x;
        Object obj = this.z;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                return this.y < ((d3) obj).a();
            case 1:
                return this.y < ((Object[]) obj).length;
            case BinaryTag.INT /* 2 */:
                return this.y > 0;
            case BinaryTag.LONG /* 3 */:
                return this.y < ((hm2) obj).getLength();
            case BinaryTag.FLOAT /* 4 */:
                return this.y < ((int[]) obj).length;
            case BinaryTag.DOUBLE /* 5 */:
                return this.y < ((long[]) obj).length;
            case BinaryTag.LIST /* 6 */:
                return this.y < ((short[]) obj).length;
            default:
                return this.y < ((ViewGroup) obj).getChildCount();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.x;
        Object obj = this.z;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                if (!hasNext()) {
                    of7.c();
                    return null;
                }
                int i2 = this.y;
                this.y = i2 + 1;
                return ((d3) obj).get(i2);
            case 1:
                try {
                    int i3 = this.y;
                    this.y = i3 + 1;
                    return ((Object[]) obj)[i3];
                } catch (ArrayIndexOutOfBoundsException e) {
                    this.y--;
                    a66.k(e.getMessage());
                    return null;
                }
            case BinaryTag.INT /* 2 */:
                pj6 pj6Var = (pj6) obj;
                int iD = pj6Var.d();
                int i4 = this.y;
                this.y = i4 - 1;
                return pj6Var.g(iD - i4);
            case BinaryTag.LONG /* 3 */:
                int i5 = this.y;
                this.y = i5 + 1;
                return ((hm2) obj).get(i5);
            case BinaryTag.FLOAT /* 4 */:
                int i6 = this.y;
                int[] iArr = (int[]) obj;
                if (i6 < iArr.length) {
                    this.y = i6 + 1;
                    return new vj7(iArr[i6]);
                }
                a66.k(String.valueOf(i6));
                return null;
            case BinaryTag.DOUBLE /* 5 */:
                int i7 = this.y;
                long[] jArr = (long[]) obj;
                if (i7 < jArr.length) {
                    this.y = i7 + 1;
                    return new ak7(jArr[i7]);
                }
                a66.k(String.valueOf(i7));
                return null;
            case BinaryTag.LIST /* 6 */:
                int i8 = this.y;
                short[] sArr = (short[]) obj;
                if (i8 < sArr.length) {
                    this.y = i8 + 1;
                    return new gk7(sArr[i8]);
                }
                a66.k(String.valueOf(i8));
                return null;
            default:
                int i9 = this.y;
                this.y = i9 + 1;
                View childAt = ((ViewGroup) obj).getChildAt(i9);
                if (childAt != null) {
                    return childAt;
                }
                a66.a();
                return null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case BinaryTag.INT /* 2 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case BinaryTag.LONG /* 3 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case BinaryTag.FLOAT /* 4 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case BinaryTag.DOUBLE /* 5 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case BinaryTag.LIST /* 6 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                ViewGroup viewGroup = (ViewGroup) this.z;
                int i = this.y - 1;
                this.y = i;
                viewGroup.removeViewAt(i);
                return;
        }
    }

    public a3(hm2 hm2Var) {
        this.x = 3;
        hm2Var.getClass();
        this.z = hm2Var;
    }

    public a3(Object[] objArr) {
        this.x = 1;
        objArr.getClass();
        this.z = objArr;
    }

    public /* synthetic */ a3(int i, Object obj) {
        this.x = i;
        this.z = obj;
    }
}
