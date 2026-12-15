package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s84 implements q64 {
    public final gw2 x;
    public final int y;

    public s84(gw2 gw2Var, int i) {
        this.x = gw2Var;
        this.y = i;
    }

    public final void a(int i, jk6 jk6Var) {
        Bundle bundle = Bundle.EMPTY;
        Bundle bundleA = jk6Var.a();
        fw2 fw2Var = (fw2) this.x;
        fw2Var.getClass();
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            parcelObtain.writeInt(i);
            g07.b(parcelObtain, bundleA);
            g07.b(parcelObtain, bundle);
            fw2Var.g.transact(3005, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    public final void b(int i) {
        fw2 fw2Var = (fw2) this.x;
        fw2Var.getClass();
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            parcelObtain.writeInt(i);
            fw2Var.g.transact(3011, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    public final void c(int i, int i2, int i3) {
        fw2 fw2Var = (fw2) this.x;
        fw2Var.getClass();
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(i2);
            parcelObtain.writeInt(i3);
            fw2Var.g.transact(3018, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    public final void d(int i, rq3 rq3Var) {
        Bundle bundle = new Bundle();
        bundle.putInt(rq3.d, rq3Var.a);
        bundle.putLong(rq3.e, rq3Var.b);
        bundle.putBundle(rq3.g, rq3Var.c.a());
        bundle.putInt(rq3.f, 4);
        fw2 fw2Var = (fw2) this.x;
        fw2Var.getClass();
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            parcelObtain.writeInt(i);
            g07.b(parcelObtain, bundle);
            fw2Var.g.transact(3003, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    public final void e() {
        bj2.h(this.x);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != s84.class) {
            return false;
        }
        return Objects.equals(((fw2) this.x).asBinder(), ((fw2) ((s84) obj).x).asBinder());
    }

    public final void f(int i, m55 m55Var) {
        Bundle bundleB = m55Var.b();
        fw2 fw2Var = (fw2) this.x;
        fw2Var.getClass();
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            parcelObtain.writeInt(i);
            g07.b(parcelObtain, bundleB);
            fw2Var.g.transact(3009, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    public final void h(int i, vk6 vk6Var) {
        Bundle bundle = new Bundle();
        bundle.putInt(vk6.e, vk6Var.a);
        bundle.putBundle(vk6.f, vk6Var.b);
        bundle.putLong(vk6.g, vk6Var.c);
        nk6 nk6Var = vk6Var.d;
        if (nk6Var != null) {
            bundle.putBundle(vk6.h, nk6Var.a());
        }
        fw2 fw2Var = (fw2) this.x;
        fw2Var.getClass();
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            parcelObtain.writeInt(i);
            g07.b(parcelObtain, bundle);
            fw2Var.g.transact(3002, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    public final int hashCode() {
        return Objects.hash(((fw2) this.x).asBinder());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v6 */
    public final void i(int i, i75 i75Var, m55 m55Var, boolean z, boolean z2) {
        int i2 = this.y;
        t78.s(i2 != 0);
        ?? r3 = (z || !m55Var.a(17)) ? 1 : 0;
        boolean z3 = z2 || !m55Var.a(30);
        gw2 gw2Var = this.x;
        if (i2 < 2) {
            Bundle bundleF = i75Var.e(m55Var, z, true).f(i2);
            fw2 fw2Var = (fw2) gw2Var;
            fw2Var.getClass();
            Parcel parcelObtain = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                parcelObtain.writeInt(i);
                g07.b(parcelObtain, bundleF);
                parcelObtain.writeInt(r3);
                fw2Var.g.transact(3007, parcelObtain, null, 1);
                return;
            } finally {
                parcelObtain.recycle();
            }
        }
        Bundle bundleF2 = i75Var.e(m55Var, z, z2).f(i2);
        Bundle bundle = new Bundle();
        bundle.putBoolean(h75.a, r3);
        bundle.putBoolean(h75.b, z3);
        fw2 fw2Var2 = (fw2) gw2Var;
        fw2Var2.getClass();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain2.writeInterfaceToken("androidx.media3.session.IMediaController");
            parcelObtain2.writeInt(i);
            g07.b(parcelObtain2, bundleF2);
            g07.b(parcelObtain2, bundle);
            fw2Var2.g.transact(3013, parcelObtain2, null, 1);
        } finally {
            parcelObtain2.recycle();
        }
    }

    public final void j(int i, uk6 uk6Var, boolean z, boolean z2, int i2) {
        Bundle bundleB = uk6Var.a(z, z2).b(i2);
        fw2 fw2Var = (fw2) this.x;
        fw2Var.getClass();
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            parcelObtain.writeInt(i);
            g07.b(parcelObtain, bundleB);
            fw2Var.g.transact(3008, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }
}
