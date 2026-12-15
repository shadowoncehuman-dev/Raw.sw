package defpackage;

import android.graphics.Bitmap;
import android.util.SparseArray;
import com.facebook.imageutils.BitmapUtil;
import java.util.HashSet;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d04 implements w10 {
    public int A;
    public final ba5 x = new ba5(6);
    public final int y;
    public final n85 z;

    public d04(int i, wo4 wo4Var) {
        this.y = i;
        this.z = wo4Var;
    }

    public final synchronized void a() {
        Bitmap bitmap;
        while (this.A > 0 && (bitmap = (Bitmap) this.x.V0()) != null) {
            this.x.getClass();
            this.A -= BitmapUtil.getSizeInBytes(bitmap);
            this.z.getClass();
        }
    }

    public final void c(Object obj) {
        boolean zAdd;
        Bitmap bitmap = (Bitmap) obj;
        this.x.getClass();
        bitmap.getClass();
        int sizeInBytes = BitmapUtil.getSizeInBytes(bitmap);
        if (sizeInBytes <= this.y) {
            this.z.getClass();
            ba5 ba5Var = this.x;
            ba5Var.getClass();
            bitmap.getClass();
            if (ba5.M0(bitmap)) {
                synchronized (ba5Var) {
                    zAdd = ((HashSet) ba5Var.x).add(bitmap);
                }
                if (zAdd) {
                    n21 n21Var = (n21) ba5Var.y;
                    int sizeInBytes2 = BitmapUtil.getSizeInBytes(bitmap);
                    synchronized (n21Var) {
                        try {
                            q50 q50Var = (q50) ((SparseArray) n21Var.x).get(sizeInBytes2);
                            if (q50Var == null) {
                                LinkedList linkedList = new LinkedList();
                                q50Var = new q50();
                                q50Var.a = null;
                                q50Var.b = sizeInBytes2;
                                q50Var.c = linkedList;
                                q50Var.d = null;
                                ((SparseArray) n21Var.x).put(sizeInBytes2, q50Var);
                            }
                            q50Var.c.addLast(bitmap);
                            if (((q50) n21Var.y) != q50Var) {
                                n21Var.B(q50Var);
                                q50 q50Var2 = (q50) n21Var.y;
                                if (q50Var2 == null) {
                                    n21Var.y = q50Var;
                                    n21Var.z = q50Var;
                                } else {
                                    q50Var.d = q50Var2;
                                    q50Var2.a = q50Var;
                                    n21Var.y = q50Var;
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
            synchronized (this) {
                this.A += sizeInBytes;
            }
        }
    }

    public final Object get(int i) {
        synchronized (this) {
            try {
                if (this.A > 0) {
                    a();
                }
                Bitmap bitmapC0 = this.x.C0(i);
                if (bitmapC0 == null) {
                    this.z.getClass();
                    return Bitmap.createBitmap(1, i, Bitmap.Config.ALPHA_8);
                }
                this.x.getClass();
                this.A -= BitmapUtil.getSizeInBytes(bitmapC0);
                this.z.getClass();
                return bitmapC0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
