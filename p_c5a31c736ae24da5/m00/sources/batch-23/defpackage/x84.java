package defpackage;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.Surface;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x84 extends Binder implements IInterface {
    public final WeakReference g;
    public final r57 h;
    public final Set i;
    public f06 j;
    public int k;
    public w84 l;

    public x84(l74 l74Var) {
        attachInterface(this, "androidx.media3.session.IMediaSession");
        this.g = new WeakReference(l74Var);
        this.h = new r57(l74Var);
        this.i = Collections.synchronizedSet(new HashSet());
        this.j = f06.F;
    }

    public static et3 I(l74 l74Var, r64 r64Var, int i, v84 v84Var, bs0 bs0Var) {
        if (l74Var.j()) {
            return u23.y;
        }
        et3 et3Var = (et3) v84Var.m(l74Var, r64Var, i);
        nl6 nl6Var = new nl6();
        et3Var.h(new np0(l74Var, nl6Var, bs0Var, et3Var, 5), zh1.x);
        return nl6Var;
    }

    public static void O(l74 l74Var, r64 r64Var, int i, vk6 vk6Var) {
        try {
            q64 q64Var = r64Var.d;
            q64Var.getClass();
            q64Var.h(i, vk6Var);
            l74Var.c.a(true, true);
        } catch (RemoteException e) {
            q40.J("MediaSessionStub", "Failed to send result to controller " + r64Var, e);
        }
    }

    public static k84 P(bs0 bs0Var) {
        return new k84(0, new k84(1, bs0Var));
    }

    public final int J(r64 r64Var, p75 p75Var, int i) {
        if (p75Var.m0(17)) {
            r57 r57Var = this.h;
            if (!r57Var.K(r64Var, 17) && r57Var.K(r64Var, 16)) {
                return p75Var.l0() + i;
            }
        }
        return i;
    }

    public final void K(gw2 gw2Var, int i, Bundle bundle, Bundle bundle2, boolean z) {
        jk6 jk6Var;
        Bundle bundleN = sq7.n(bundle2);
        if (gw2Var == null || bundle == null || bundleN == null) {
            return;
        }
        try {
            int i2 = bundle.getInt(jk6.f, 0);
            if (i2 != 0) {
                jk6Var = new jk6(i2);
            } else {
                String string = bundle.getString(jk6.g);
                string.getClass();
                Bundle bundleN2 = sq7.n(bundle.getBundle(jk6.h));
                if (bundleN2 == null) {
                    bundleN2 = Bundle.EMPTY;
                }
                jk6Var = new jk6(string, bundleN2);
            }
            if (!lm0.j(jk6Var.b)) {
                e(gw2Var, i, jk6Var, 0, new n84(new g84(z, jk6Var, bundleN), 1));
                return;
            }
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                l74 l74Var = (l74) this.g.get();
                if (l74Var != null && !l74Var.j()) {
                    r64 r64VarU = this.h.u(((fw2) gw2Var).g);
                    if (r64VarU == null) {
                        return;
                    }
                    sq7.S(l74Var.l, new o84(this, r64VarU, jk6Var, l74Var, i, gw2Var));
                }
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        } catch (RuntimeException e) {
            q40.J("MediaSessionStub", "Ignoring malformed Bundle for SessionCommand", e);
        }
    }

    public final void L(r64 r64Var, int i) {
        N(r64Var, i, 1, P(new m60(this, 12, r64Var)));
    }

    public final void M(gw2 gw2Var, int i, int i2, v84 v84Var) {
        r64 r64VarU = this.h.u(((fw2) gw2Var).g);
        if (r64VarU != null) {
            N(r64VarU, i, i2, v84Var);
        }
    }

    public final void N(r64 r64Var, int i, int i2, v84 v84Var) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            l74 l74Var = (l74) this.g.get();
            if (l74Var != null && !l74Var.j()) {
                sq7.S(l74Var.l, new m84(this, r64Var, i2, l74Var, i, v84Var));
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    public final void Q(gw2 gw2Var, int i, Bundle bundle, boolean z) {
        if (gw2Var == null || bundle == null) {
            return;
        }
        try {
            y54 y54VarA = y54.a(bundle);
            r64 r64VarU = this.h.u(((fw2) gw2Var).g);
            if (r64VarU != null) {
                N(r64VarU, i, 31, new n84(new m60(new c84(y54VarA, z, 0), 14, new g84(22)), 1));
            }
        } catch (RuntimeException e) {
            q40.J("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
        }
    }

    public final void R(gw2 gw2Var, int i, IBinder iBinder, boolean z) {
        if (gw2Var == null || iBinder == null) {
            return;
        }
        try {
            e33 e33VarA = n70.a(iBinder);
            b33 b33VarJ = e33.j();
            for (int i2 = 0; i2 < e33VarA.size(); i2++) {
                Bundle bundle = (Bundle) e33VarA.get(i2);
                bundle.getClass();
                b33VarJ.c(y54.a(bundle));
            }
            M(gw2Var, i, 20, new n84(new m60(new c84(b33VarJ.g(), z, 2), 14, new g84(22)), 1));
        } catch (RuntimeException e) {
            q40.J("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
        }
    }

    public final void S(gw2 gw2Var, int i, IBinder iBinder, int i2, long j) {
        if (gw2Var == null || iBinder == null) {
            return;
        }
        if (i2 == -1 || i2 >= 0) {
            try {
                e33 e33VarA = n70.a(iBinder);
                b33 b33VarJ = e33.j();
                for (int i3 = 0; i3 < e33VarA.size(); i3++) {
                    Bundle bundle = (Bundle) e33VarA.get(i3);
                    bundle.getClass();
                    b33VarJ.c(y54.a(bundle));
                }
                M(gw2Var, i, 20, new n84(new m60(new w61(j, b33VarJ.g(), i2), 14, new g84(22)), 1));
            } catch (RuntimeException e) {
                q40.J("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            }
        }
    }

    public final void T(gw2 gw2Var, int i, float f) {
        if (gw2Var == null || f < 0.0f || f > 1.0f) {
            return;
        }
        M(gw2Var, i, 24, P(new lx1(f, 2)));
    }

    public final void a(gw2 gw2Var, Bundle bundle) {
        WeakReference weakReference = this.g;
        l74 l74Var = (l74) weakReference.get();
        if (gw2Var == null || bundle == null || l74Var == null) {
            bj2.h(gw2Var);
            return;
        }
        try {
            Context context = l74Var.f;
            wp0 wp0VarA = wp0.a(bundle);
            int callingUid = Binder.getCallingUid();
            int callingPid = Binder.getCallingPid();
            String str = wp0VarA.c;
            String[] packagesForUid = context.getPackageManager().getPackagesForUid(callingUid);
            if (packagesForUid != null && packagesForUid.length != 0) {
                int length = packagesForUid.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        q40.I("MediaSessionStub", "Ignoring connection from invalid package name " + str + " (uid=" + callingUid + ")");
                        bj2.h(gw2Var);
                        return;
                    }
                    if (packagesForUid[i].equals(str)) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            if (callingPid == 0) {
                callingPid = wp0VarA.d;
            }
            try {
                y74 y74Var = new y74(str, callingPid, callingUid);
                boolean zO = jm4.m(context).o(y74Var);
                int i2 = wp0VarA.a;
                int i3 = wp0VarA.b;
                r64 r64Var = new r64(y74Var, i2, i3, zO, new s84(gw2Var, i3), wp0VarA.e);
                l74 l74Var2 = (l74) weakReference.get();
                if (l74Var2 == null || l74Var2.j()) {
                    bj2.h(gw2Var);
                } else {
                    this.i.add(r64Var);
                    sq7.S(l74Var2.l, new np0(this, r64Var, l74Var2, gw2Var, 4));
                }
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        } catch (RuntimeException e) {
            q40.J("MediaSessionStub", "Ignoring malformed Bundle for ConnectionRequest", e);
        }
    }

    public final void e(gw2 gw2Var, int i, jk6 jk6Var, int i2, v84 v84Var) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            l74 l74Var = (l74) this.g.get();
            if (l74Var != null && !l74Var.j()) {
                r64 r64VarU = this.h.u(((fw2) gw2Var).g);
                if (r64VarU == null) {
                    return;
                }
                sq7.S(l74Var.l, new l84(this, r64VarU, jk6Var, l74Var, i, i2, v84Var));
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    public final i75 f(i75 i75Var) {
        e33 e33Var = i75Var.F.a;
        b33 b33VarJ = e33.j();
        v23 v23Var = new v23(4);
        for (int i = 0; i < e33Var.size(); i++) {
            yd7 yd7Var = (yd7) e33Var.get(i);
            md7 md7Var = yd7Var.b;
            String string = (String) this.j.get(md7Var);
            if (string == null) {
                StringBuilder sb = new StringBuilder();
                int i2 = this.k;
                this.k = i2 + 1;
                String str = sq7.a;
                sb.append(Integer.toString(i2, 36));
                sb.append("-");
                sb.append(md7Var.b);
                string = sb.toString();
            }
            v23Var.g0(md7Var, string);
            b33VarJ.c(new yd7(new md7(string, yd7Var.b.d), yd7Var.c, yd7Var.d, yd7Var.e));
        }
        this.j = v23Var.f0();
        i75 i75VarA = i75Var.a(new zd7(b33VarJ.g()));
        vd7 vd7Var = i75VarA.G;
        if (vd7Var.H.isEmpty()) {
            return i75VarA;
        }
        ud7 ud7VarC = vd7Var.a().c();
        em7 em7VarH = vd7Var.H.e().h();
        while (em7VarH.hasNext()) {
            rd7 rd7Var = (rd7) em7VarH.next();
            md7 md7Var2 = rd7Var.a;
            String str2 = (String) this.j.get(md7Var2);
            if (str2 != null) {
                ud7VarC.a(new rd7(new md7(str2, md7Var2.d), rd7Var.b));
            } else {
                ud7VarC.a(rd7Var);
            }
        }
        return i75VarA.d(ud7VarC.b());
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        pp0 pp0Var;
        r64 r64VarU;
        r64 r64VarU2;
        r64 r64VarU3;
        r64 r64VarU4;
        r64 r64VarU5;
        r64 r64VarU6;
        r64 r64VarU7;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("androidx.media3.session.IMediaSession");
        }
        if (i == 1598968902) {
            parcel2.writeString("androidx.media3.session.IMediaSession");
            return true;
        }
        a64 a64VarA = null;
        switch (i) {
            case 3002:
                T(d54.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readFloat());
                return true;
            case 3003:
                gw2 gw2VarA = d54.a(parcel.readStrongBinder());
                int i3 = parcel.readInt();
                int i4 = parcel.readInt();
                if (gw2VarA != null && i4 >= 0) {
                    M(gw2VarA, i3, 25, P(new t61(i4, 7)));
                }
                return true;
            case 3004:
                gw2 gw2VarA2 = d54.a(parcel.readStrongBinder());
                int i5 = parcel.readInt();
                if (gw2VarA2 != null) {
                    M(gw2VarA2, i5, 26, P(new g84(2)));
                    return true;
                }
                return true;
            case 3005:
                gw2 gw2VarA3 = d54.a(parcel.readStrongBinder());
                int i6 = parcel.readInt();
                if (gw2VarA3 != null) {
                    M(gw2VarA3, i6, 26, P(new g84(10)));
                    return true;
                }
                return true;
            case 3006:
                gw2 gw2VarA4 = d54.a(parcel.readStrongBinder());
                int i7 = parcel.readInt();
                boolean z = parcel.readInt() != 0;
                if (gw2VarA4 != null) {
                    M(gw2VarA4, i7, 26, P(new px1(3, z)));
                    return true;
                }
                return true;
            case 3007:
                Q(d54.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) yh7.a(parcel, Bundle.CREATOR), true);
                return true;
            case 3008:
                gw2 gw2VarA5 = d54.a(parcel.readStrongBinder());
                int i8 = parcel.readInt();
                Bundle bundle = (Bundle) yh7.a(parcel, Bundle.CREATOR);
                long j = parcel.readLong();
                if (gw2VarA5 != null && bundle != null) {
                    try {
                        M(gw2VarA5, i8, 31, new n84(new m60(new j84(y54.a(bundle), j), 14, new g84(22)), 1));
                    } catch (RuntimeException e) {
                        q40.J("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
                    }
                }
                return true;
            case 3009:
                Q(d54.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) yh7.a(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            case 3010:
                R(d54.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), true);
                return true;
            case 3011:
                R(d54.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt() != 0);
                return true;
            case 3012:
                S(d54.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt(), parcel.readLong());
                return true;
            case 3013:
                gw2 gw2VarA6 = d54.a(parcel.readStrongBinder());
                int i9 = parcel.readInt();
                boolean z2 = parcel.readInt() != 0;
                if (gw2VarA6 != null) {
                    M(gw2VarA6, i9, 1, P(new px1(2, z2)));
                    return true;
                }
                return true;
            case 3014:
                gw2 gw2VarA7 = d54.a(parcel.readStrongBinder());
                int i10 = parcel.readInt();
                Bundle bundle2 = (Bundle) yh7.a(parcel, Bundle.CREATOR);
                if (gw2VarA7 != null && bundle2 != null) {
                    try {
                        vk6 vk6VarA = vk6.a(bundle2);
                        long jClearCallingIdentity = Binder.clearCallingIdentity();
                        try {
                            r57 r57Var = this.h;
                            IBinder iBinder = ((fw2) gw2VarA7).g;
                            synchronized (r57Var.y) {
                                try {
                                    r64 r64VarU8 = r57Var.u(iBinder);
                                    pp0Var = r64VarU8 != null ? (pp0) ((ok) r57Var.A).get(r64VarU8) : null;
                                } catch (Throwable th) {
                                    throw th;
                                }
                                break;
                            }
                            f40 f40Var = pp0Var != null ? pp0Var.b : null;
                            if (f40Var != null) {
                                f40Var.e(i10, vk6VarA);
                            }
                            Binder.restoreCallingIdentity(jClearCallingIdentity);
                        } catch (Throwable th2) {
                            Binder.restoreCallingIdentity(jClearCallingIdentity);
                            throw th2;
                        }
                    } catch (RuntimeException e2) {
                        q40.J("MediaSessionStub", "Ignoring malformed Bundle for SessionResult", e2);
                    }
                }
                return true;
            case 3015:
                gw2 gw2VarA8 = d54.a(parcel.readStrongBinder());
                parcel.readInt();
                a(gw2VarA8, (Bundle) yh7.a(parcel, Bundle.CREATOR));
                return true;
            case 3016:
                gw2 gw2VarA9 = d54.a(parcel.readStrongBinder());
                int i11 = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                K(gw2VarA9, i11, (Bundle) yh7.a(parcel, creator), (Bundle) yh7.a(parcel, creator), false);
                return true;
            case 3017:
                gw2 gw2VarA10 = d54.a(parcel.readStrongBinder());
                int i12 = parcel.readInt();
                int i13 = parcel.readInt();
                if (gw2VarA10 != null && (i13 == 2 || i13 == 0 || i13 == 1)) {
                    M(gw2VarA10, i12, 15, P(new t61(i13, 6)));
                    return true;
                }
                return true;
            case 3018:
                gw2 gw2VarA11 = d54.a(parcel.readStrongBinder());
                int i14 = parcel.readInt();
                boolean z3 = parcel.readInt() != 0;
                if (gw2VarA11 != null) {
                    M(gw2VarA11, i14, 14, P(new px1(4, z3)));
                    return true;
                }
                return true;
            case 3019:
                gw2 gw2VarA12 = d54.a(parcel.readStrongBinder());
                int i15 = parcel.readInt();
                int i16 = parcel.readInt();
                if (gw2VarA12 != null && i16 >= 0) {
                    M(gw2VarA12, i15, 20, new k84(0, new d84(this, i16, 4)));
                    return true;
                }
                return true;
            case 3020:
                gw2 gw2VarA13 = d54.a(parcel.readStrongBinder());
                int i17 = parcel.readInt();
                int i18 = parcel.readInt();
                int i19 = parcel.readInt();
                if (gw2VarA13 != null && i18 >= 0 && i19 >= i18) {
                    M(gw2VarA13, i17, 20, new k84(0, new b84(this, i18, i19)));
                    return true;
                }
                return true;
            case 3021:
                gw2 gw2VarA14 = d54.a(parcel.readStrongBinder());
                int i20 = parcel.readInt();
                if (gw2VarA14 != null) {
                    M(gw2VarA14, i20, 20, P(new g84(20)));
                    return true;
                }
                return true;
            case 3022:
                gw2 gw2VarA15 = d54.a(parcel.readStrongBinder());
                int i21 = parcel.readInt();
                int i22 = parcel.readInt();
                int i23 = parcel.readInt();
                if (gw2VarA15 != null && i22 >= 0 && i23 >= 0) {
                    M(gw2VarA15, i21, 20, P(new mx1(i22, i23, 3)));
                    return true;
                }
                return true;
            case 3023:
                gw2 gw2VarA16 = d54.a(parcel.readStrongBinder());
                int i24 = parcel.readInt();
                int i25 = parcel.readInt();
                int i26 = parcel.readInt();
                int i27 = parcel.readInt();
                if (gw2VarA16 != null && i25 >= 0 && i26 >= i25 && i27 >= 0) {
                    M(gw2VarA16, i24, 20, P(new h84(i25, i26, i27)));
                    return true;
                }
                return true;
            case 3024:
                gw2 gw2VarA17 = d54.a(parcel.readStrongBinder());
                int i28 = parcel.readInt();
                if (gw2VarA17 != null && (r64VarU = this.h.u(((fw2) gw2VarA17).g)) != null) {
                    L(r64VarU, i28);
                    return true;
                }
                return true;
            case 3025:
                gw2 gw2VarA18 = d54.a(parcel.readStrongBinder());
                int i29 = parcel.readInt();
                if (gw2VarA18 != null && (r64VarU2 = this.h.u(((fw2) gw2VarA18).g)) != null) {
                    N(r64VarU2, i29, 1, P(new du3(29)));
                    return true;
                }
                return true;
            case 3026:
                gw2 gw2VarA19 = d54.a(parcel.readStrongBinder());
                int i30 = parcel.readInt();
                if (gw2VarA19 != null) {
                    M(gw2VarA19, i30, 2, P(new g84(18)));
                    return true;
                }
                return true;
            case 3027:
                gw2 gw2VarA20 = d54.a(parcel.readStrongBinder());
                int i31 = parcel.readInt();
                Bundle bundle3 = (Bundle) yh7.a(parcel, Bundle.CREATOR);
                if (gw2VarA20 != null && bundle3 != null) {
                    try {
                        M(gw2VarA20, i31, 13, P(new js(29, new b55(bundle3.getFloat(b55.e, 1.0f), bundle3.getFloat(b55.f, 1.0f)))));
                    } catch (RuntimeException e3) {
                        q40.J("MediaSessionStub", "Ignoring malformed Bundle for PlaybackParameters", e3);
                    }
                }
                return true;
            case 3028:
                gw2 gw2VarA21 = d54.a(parcel.readStrongBinder());
                int i32 = parcel.readInt();
                float f = parcel.readFloat();
                if (gw2VarA21 != null && f > 0.0f) {
                    M(gw2VarA21, i32, 13, P(new lx1(f, 1)));
                    return true;
                }
                return true;
            case 3029:
                gw2 gw2VarA22 = d54.a(parcel.readStrongBinder());
                int i33 = parcel.readInt();
                Bundle bundle4 = (Bundle) yh7.a(parcel, Bundle.CREATOR);
                if (gw2VarA22 != null && bundle4 != null) {
                    try {
                        M(gw2VarA22, i33, 20, new n84(new m60(new f84(2, y54.a(bundle4)), 15, new g84(12)), 1));
                    } catch (RuntimeException e4) {
                        q40.J("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                    }
                }
                return true;
            case 3030:
                gw2 gw2VarA23 = d54.a(parcel.readStrongBinder());
                int i34 = parcel.readInt();
                int i35 = parcel.readInt();
                Bundle bundle5 = (Bundle) yh7.a(parcel, Bundle.CREATOR);
                if (gw2VarA23 != null && bundle5 != null && i35 >= 0) {
                    try {
                        M(gw2VarA23, i34, 20, new n84(new m60(new f84(0, y54.a(bundle5)), 15, new d84(this, i35, 1)), 1));
                    } catch (RuntimeException e5) {
                        q40.J("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                    }
                }
                return true;
            case 3031:
                gw2 gw2VarA24 = d54.a(parcel.readStrongBinder());
                int i36 = parcel.readInt();
                IBinder strongBinder = parcel.readStrongBinder();
                if (gw2VarA24 != null && strongBinder != null) {
                    try {
                        e33 e33VarA = n70.a(strongBinder);
                        b33 b33VarJ = e33.j();
                        for (int i37 = 0; i37 < e33VarA.size(); i37++) {
                            Bundle bundle6 = (Bundle) e33VarA.get(i37);
                            bundle6.getClass();
                            b33VarJ.c(y54.a(bundle6));
                        }
                        M(gw2VarA24, i36, 20, new n84(new m60(new s61(3, b33VarJ.g()), 15, new g84(11)), 1));
                    } catch (RuntimeException e6) {
                        q40.J("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                    }
                }
                return true;
            case 3032:
                gw2 gw2VarA25 = d54.a(parcel.readStrongBinder());
                int i38 = parcel.readInt();
                int i39 = parcel.readInt();
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (gw2VarA25 != null && strongBinder2 != null && i39 >= 0) {
                    try {
                        e33 e33VarA2 = n70.a(strongBinder2);
                        b33 b33VarJ2 = e33.j();
                        for (int i40 = 0; i40 < e33VarA2.size(); i40++) {
                            Bundle bundle7 = (Bundle) e33VarA2.get(i40);
                            bundle7.getClass();
                            b33VarJ2.c(y54.a(bundle7));
                        }
                        M(gw2VarA25, i38, 20, new n84(new m60(new s61(2, b33VarJ2.g()), 15, new d84(this, i39, 3)), 1));
                    } catch (RuntimeException e7) {
                        q40.J("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e7);
                    }
                }
                return true;
            case 3033:
                gw2 gw2VarA26 = d54.a(parcel.readStrongBinder());
                int i41 = parcel.readInt();
                Bundle bundle8 = (Bundle) yh7.a(parcel, Bundle.CREATOR);
                if (gw2VarA26 != null && bundle8 != null) {
                    try {
                        M(gw2VarA26, i41, 19, P(new kx1(d64.b(bundle8))));
                    } catch (RuntimeException e8) {
                        q40.J("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e8);
                    }
                }
                return true;
            case 3034:
                gw2 gw2VarA27 = d54.a(parcel.readStrongBinder());
                int i42 = parcel.readInt();
                if (gw2VarA27 != null && (r64VarU3 = this.h.u(((fw2) gw2VarA27).g)) != null) {
                    N(r64VarU3, i42, 3, P(new g84(14)));
                    return true;
                }
                return true;
            case 3035:
                gw2 gw2VarA28 = d54.a(parcel.readStrongBinder());
                parcel.readInt();
                if (gw2VarA28 != null) {
                    long jClearCallingIdentity2 = Binder.clearCallingIdentity();
                    try {
                        l74 l74Var = (l74) this.g.get();
                        if (l74Var != null && !l74Var.j()) {
                            sq7.S(l74Var.l, new j03(this, 14, gw2VarA28));
                            return true;
                        }
                        return true;
                    } finally {
                        Binder.restoreCallingIdentity(jClearCallingIdentity2);
                    }
                }
                return true;
            case 3036:
                gw2 gw2VarA29 = d54.a(parcel.readStrongBinder());
                int i43 = parcel.readInt();
                if (gw2VarA29 != null) {
                    M(gw2VarA29, i43, 4, P(new g84(16)));
                    return true;
                }
                return true;
            case 3037:
                gw2 gw2VarA30 = d54.a(parcel.readStrongBinder());
                int i44 = parcel.readInt();
                int i45 = parcel.readInt();
                if (gw2VarA30 != null && i45 >= 0) {
                    M(gw2VarA30, i44, 10, new k84(0, new d84(this, i45, 0)));
                    return true;
                }
                return true;
            case 3038:
                gw2 gw2VarA31 = d54.a(parcel.readStrongBinder());
                int i46 = parcel.readInt();
                long j2 = parcel.readLong();
                if (gw2VarA31 != null) {
                    M(gw2VarA31, i46, 5, P(new es(j2)));
                    return true;
                }
                return true;
            case 3039:
                gw2 gw2VarA32 = d54.a(parcel.readStrongBinder());
                int i47 = parcel.readInt();
                int i48 = parcel.readInt();
                long j3 = parcel.readLong();
                if (gw2VarA32 != null && i48 >= 0) {
                    M(gw2VarA32, i47, 10, new k84(0, new w61(j3, this, i48)));
                    return true;
                }
                return true;
            case 3040:
                gw2 gw2VarA33 = d54.a(parcel.readStrongBinder());
                int i49 = parcel.readInt();
                if (gw2VarA33 != null && (r64VarU4 = this.h.u(((fw2) gw2VarA33).g)) != null) {
                    N(r64VarU4, i49, 11, P(new g84(3)));
                    return true;
                }
                return true;
            case 3041:
                gw2 gw2VarA34 = d54.a(parcel.readStrongBinder());
                int i50 = parcel.readInt();
                if (gw2VarA34 != null && (r64VarU5 = this.h.u(((fw2) gw2VarA34).g)) != null) {
                    N(r64VarU5, i50, 12, P(new g84(7)));
                    return true;
                }
                return true;
            case 3042:
                gw2 gw2VarA35 = d54.a(parcel.readStrongBinder());
                int i51 = parcel.readInt();
                if (gw2VarA35 != null) {
                    M(gw2VarA35, i51, 6, P(new g84(5)));
                    return true;
                }
                return true;
            case 3043:
                gw2 gw2VarA36 = d54.a(parcel.readStrongBinder());
                int i52 = parcel.readInt();
                if (gw2VarA36 != null) {
                    M(gw2VarA36, i52, 8, P(new g84(0)));
                    return true;
                }
                return true;
            case 3044:
                gw2 gw2VarA37 = d54.a(parcel.readStrongBinder());
                int i53 = parcel.readInt();
                Surface surface = (Surface) yh7.a(parcel, Surface.CREATOR);
                if (gw2VarA37 != null) {
                    M(gw2VarA37, i53, 27, P(new m60(this, 13, surface)));
                    return true;
                }
                return true;
            case 3045:
                gw2 gw2VarA38 = d54.a(parcel.readStrongBinder());
                if (gw2VarA38 != null) {
                    long jClearCallingIdentity3 = Binder.clearCallingIdentity();
                    try {
                        l74 l74Var2 = (l74) this.g.get();
                        if (l74Var2 != null && !l74Var2.j()) {
                            r64 r64VarU9 = this.h.u(((fw2) gw2VarA38).g);
                            if (r64VarU9 != null) {
                                sq7.S(l74Var2.l, new j03(this, 15, r64VarU9));
                                break;
                            }
                            return true;
                        }
                        return true;
                    } finally {
                        Binder.restoreCallingIdentity(jClearCallingIdentity3);
                    }
                }
                return true;
            case 3046:
                gw2 gw2VarA39 = d54.a(parcel.readStrongBinder());
                int i54 = parcel.readInt();
                if (gw2VarA39 != null && (r64VarU6 = this.h.u(((fw2) gw2VarA39).g)) != null) {
                    N(r64VarU6, i54, 7, P(new g84(4)));
                    return true;
                }
                return true;
            case 3047:
                gw2 gw2VarA40 = d54.a(parcel.readStrongBinder());
                int i55 = parcel.readInt();
                if (gw2VarA40 != null && (r64VarU7 = this.h.u(((fw2) gw2VarA40).g)) != null) {
                    N(r64VarU7, i55, 9, P(new g84(8)));
                    return true;
                }
                return true;
            case 3048:
                gw2 gw2VarA41 = d54.a(parcel.readStrongBinder());
                int i56 = parcel.readInt();
                Bundle bundle9 = (Bundle) yh7.a(parcel, Bundle.CREATOR);
                if (gw2VarA41 != null && bundle9 != null) {
                    try {
                        M(gw2VarA41, i56, 29, P(new m60(this, 11, vd7.b(bundle9))));
                    } catch (RuntimeException e9) {
                        q40.J("MediaSessionStub", "Ignoring malformed Bundle for TrackSelectionParameters", e9);
                    }
                }
                return true;
            case 3049:
                gw2 gw2VarA42 = d54.a(parcel.readStrongBinder());
                int i57 = parcel.readInt();
                String string = parcel.readString();
                Bundle bundle10 = (Bundle) yh7.a(parcel, Bundle.CREATOR);
                if (gw2VarA42 != null && string != null && bundle10 != null) {
                    if (TextUtils.isEmpty(string)) {
                        q40.I("MediaSessionStub", "setRatingWithMediaId(): Ignoring empty mediaId");
                    } else {
                        try {
                            e(gw2VarA42, i57, null, 40010, new n84(new g84(string, sl5.a(bundle10), 9), 1));
                        } catch (RuntimeException e10) {
                            q40.J("MediaSessionStub", "Ignoring malformed Bundle for Rating", e10);
                        }
                    }
                }
                return true;
            case 3050:
                gw2 gw2VarA43 = d54.a(parcel.readStrongBinder());
                int i58 = parcel.readInt();
                Bundle bundle11 = (Bundle) yh7.a(parcel, Bundle.CREATOR);
                if (gw2VarA43 != null && bundle11 != null) {
                    try {
                        e(gw2VarA43, i58, null, 40010, new n84(new g84(23, sl5.a(bundle11)), 1));
                    } catch (RuntimeException e11) {
                        q40.J("MediaSessionStub", "Ignoring malformed Bundle for Rating", e11);
                    }
                }
                return true;
            case 3051:
                gw2 gw2VarA44 = d54.a(parcel.readStrongBinder());
                int i59 = parcel.readInt();
                int i60 = parcel.readInt();
                int i61 = parcel.readInt();
                if (gw2VarA44 != null && i60 >= 0) {
                    M(gw2VarA44, i59, 33, P(new mx1(i60, i61, 2)));
                    return true;
                }
                return true;
            case 3052:
                gw2 gw2VarA45 = d54.a(parcel.readStrongBinder());
                int i62 = parcel.readInt();
                int i63 = parcel.readInt();
                if (gw2VarA45 != null) {
                    M(gw2VarA45, i62, 34, P(new t61(i63, 5)));
                    return true;
                }
                return true;
            case 3053:
                gw2 gw2VarA46 = d54.a(parcel.readStrongBinder());
                int i64 = parcel.readInt();
                int i65 = parcel.readInt();
                if (gw2VarA46 != null) {
                    M(gw2VarA46, i64, 34, P(new t61(i65, 4)));
                    return true;
                }
                return true;
            case 3054:
                gw2 gw2VarA47 = d54.a(parcel.readStrongBinder());
                int i66 = parcel.readInt();
                boolean z4 = parcel.readInt() != 0;
                int i67 = parcel.readInt();
                if (gw2VarA47 != null) {
                    M(gw2VarA47, i66, 34, P(new i84(i67, z4)));
                    return true;
                }
                return true;
            case 3055:
                gw2 gw2VarA48 = d54.a(parcel.readStrongBinder());
                int i68 = parcel.readInt();
                int i69 = parcel.readInt();
                Bundle bundle12 = (Bundle) yh7.a(parcel, Bundle.CREATOR);
                if (gw2VarA48 != null && bundle12 != null && i69 >= 0) {
                    try {
                        M(gw2VarA48, i68, 20, new n84(new m60(new f84(1, y54.a(bundle12)), 15, new d84(this, i69, 2)), 1));
                    } catch (RuntimeException e12) {
                        q40.J("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e12);
                    }
                }
                return true;
            case 3056:
                gw2 gw2VarA49 = d54.a(parcel.readStrongBinder());
                int i70 = parcel.readInt();
                int i71 = parcel.readInt();
                int i72 = parcel.readInt();
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (gw2VarA49 != null && strongBinder3 != null && i71 >= 0 && i72 >= i71) {
                    try {
                        e33 e33VarA3 = n70.a(strongBinder3);
                        b33 b33VarJ3 = e33.j();
                        for (int i73 = 0; i73 < e33VarA3.size(); i73++) {
                            Bundle bundle13 = (Bundle) e33VarA3.get(i73);
                            bundle13.getClass();
                            b33VarJ3.c(y54.a(bundle13));
                        }
                        M(gw2VarA49, i70, 20, new n84(new m60(new js(28, b33VarJ3.g()), 15, new b84(this, i71, i72)), 1));
                    } catch (RuntimeException e13) {
                        q40.J("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e13);
                    }
                }
                return true;
            case 3057:
                gw2 gw2VarA50 = d54.a(parcel.readStrongBinder());
                int i74 = parcel.readInt();
                Bundle bundle14 = (Bundle) yh7.a(parcel, Bundle.CREATOR);
                boolean z5 = parcel.readInt() != 0;
                if (gw2VarA50 != null && bundle14 != null) {
                    try {
                        M(gw2VarA50, i74, 35, P(new c84(yn.a(bundle14), z5, 1)));
                    } catch (RuntimeException e14) {
                        q40.J("MediaSessionStub", "Ignoring malformed Bundle for AudioAttributes", e14);
                    }
                }
                return true;
            case 3058:
                gw2 gw2VarA51 = d54.a(parcel.readStrongBinder());
                int i75 = parcel.readInt();
                if (gw2VarA51 != null) {
                    M(gw2VarA51, i75, 24, P(new du3(28)));
                    return true;
                }
                return true;
            case 3059:
                gw2 gw2VarA52 = d54.a(parcel.readStrongBinder());
                int i76 = parcel.readInt();
                if (gw2VarA52 != null) {
                    M(gw2VarA52, i76, 24, P(new g84(15)));
                    return true;
                }
                return true;
            case 3060:
                gw2 gw2VarA53 = d54.a(parcel.readStrongBinder());
                int i77 = parcel.readInt();
                Parcelable.Creator creator2 = Bundle.CREATOR;
                K(gw2VarA53, i77, (Bundle) yh7.a(parcel, creator2), (Bundle) yh7.a(parcel, creator2), parcel.readInt() != 0);
                return true;
            case 3061:
                gw2 gw2VarA54 = d54.a(parcel.readStrongBinder());
                int i78 = parcel.readInt();
                Surface surface2 = (Surface) yh7.a(parcel, Surface.CREATOR);
                int i79 = parcel.readInt();
                int i80 = parcel.readInt();
                if (gw2VarA54 != null) {
                    M(gw2VarA54, i78, 27, P(new e84(this, surface2, i79, i80)));
                    return true;
                }
                return true;
            case 3062:
                gw2 gw2VarA55 = d54.a(parcel.readStrongBinder());
                int i81 = parcel.readInt();
                int i82 = parcel.readInt();
                int i83 = parcel.readInt();
                if (gw2VarA55 != null) {
                    M(gw2VarA55, i81, 27, P(new b84(this, i82, i83)));
                    return true;
                }
                return true;
            default:
                switch (i) {
                    case 4001:
                        gw2 gw2VarA56 = d54.a(parcel.readStrongBinder());
                        int i84 = parcel.readInt();
                        Bundle bundle15 = (Bundle) yh7.a(parcel, Bundle.CREATOR);
                        if (gw2VarA56 != null) {
                            if (bundle15 != null) {
                                try {
                                    a64VarA = a64.a(bundle15);
                                } catch (RuntimeException e15) {
                                    q40.J("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e15);
                                }
                            }
                            e(gw2VarA56, i84, null, 50000, new n84(new g84(17, a64VarA), 0));
                            break;
                        }
                        return true;
                    case 4002:
                        gw2 gw2VarA57 = d54.a(parcel.readStrongBinder());
                        int i85 = parcel.readInt();
                        String string2 = parcel.readString();
                        if (gw2VarA57 != null) {
                            if (TextUtils.isEmpty(string2)) {
                                q40.I("MediaSessionStub", "getItem(): Ignoring empty mediaId");
                                return true;
                            }
                            e(gw2VarA57, i85, null, 50004, new n84(new g84(6, string2), 0));
                            return true;
                        }
                        return true;
                    case 4003:
                        gw2 gw2VarA58 = d54.a(parcel.readStrongBinder());
                        int i86 = parcel.readInt();
                        String string3 = parcel.readString();
                        int i87 = parcel.readInt();
                        int i88 = parcel.readInt();
                        Bundle bundle16 = (Bundle) yh7.a(parcel, Bundle.CREATOR);
                        if (gw2VarA58 != null) {
                            if (TextUtils.isEmpty(string3)) {
                                q40.I("MediaSessionStub", "getChildren(): Ignoring empty parentId");
                            } else if (i87 < 0) {
                                q40.I("MediaSessionStub", "getChildren(): Ignoring negative page");
                            } else if (i88 < 1) {
                                q40.I("MediaSessionStub", "getChildren(): Ignoring pageSize less than 1");
                            } else {
                                if (bundle16 != null) {
                                    try {
                                        a64VarA = a64.a(bundle16);
                                    } catch (RuntimeException e16) {
                                        q40.J("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e16);
                                    }
                                }
                                e(gw2VarA58, i86, null, 50003, new n84(new du3(string3, i87, i88, a64VarA), 0));
                            }
                            break;
                        }
                        return true;
                    case 4004:
                        gw2 gw2VarA59 = d54.a(parcel.readStrongBinder());
                        int i89 = parcel.readInt();
                        String string4 = parcel.readString();
                        Bundle bundle17 = (Bundle) yh7.a(parcel, Bundle.CREATOR);
                        if (gw2VarA59 != null) {
                            if (TextUtils.isEmpty(string4)) {
                                q40.I("MediaSessionStub", "search(): Ignoring empty query");
                            } else {
                                if (bundle17 != null) {
                                    try {
                                        a64VarA = a64.a(bundle17);
                                    } catch (RuntimeException e17) {
                                        q40.J("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e17);
                                    }
                                }
                                e(gw2VarA59, i89, null, 50005, new n84(new g84(string4, a64VarA, 21), 0));
                            }
                            break;
                        }
                        return true;
                    case 4005:
                        gw2 gw2VarA60 = d54.a(parcel.readStrongBinder());
                        int i90 = parcel.readInt();
                        String string5 = parcel.readString();
                        int i91 = parcel.readInt();
                        int i92 = parcel.readInt();
                        Bundle bundle18 = (Bundle) yh7.a(parcel, Bundle.CREATOR);
                        if (gw2VarA60 != null) {
                            if (TextUtils.isEmpty(string5)) {
                                q40.I("MediaSessionStub", "getSearchResult(): Ignoring empty query");
                            } else if (i91 < 0) {
                                q40.I("MediaSessionStub", "getSearchResult(): Ignoring negative page");
                            } else if (i92 < 1) {
                                q40.I("MediaSessionStub", "getSearchResult(): Ignoring pageSize less than 1");
                            } else {
                                if (bundle18 != null) {
                                    try {
                                        a64VarA = a64.a(bundle18);
                                    } catch (RuntimeException e18) {
                                        q40.J("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e18);
                                    }
                                }
                                e(gw2VarA60, i90, null, 50006, new n84(new g84(string5, i91, i92, a64VarA), 0));
                            }
                            break;
                        }
                        return true;
                    case 4006:
                        gw2 gw2VarA61 = d54.a(parcel.readStrongBinder());
                        int i93 = parcel.readInt();
                        String string6 = parcel.readString();
                        Bundle bundle19 = (Bundle) yh7.a(parcel, Bundle.CREATOR);
                        if (gw2VarA61 != null) {
                            if (TextUtils.isEmpty(string6)) {
                                q40.I("MediaSessionStub", "subscribe(): Ignoring empty parentId");
                            } else {
                                if (bundle19 != null) {
                                    try {
                                        a64VarA = a64.a(bundle19);
                                    } catch (RuntimeException e19) {
                                        q40.J("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e19);
                                    }
                                }
                                e(gw2VarA61, i93, null, 50001, new n84(new g84(string6, a64VarA, 19), 0));
                            }
                            break;
                        }
                        return true;
                    case 4007:
                        gw2 gw2VarA62 = d54.a(parcel.readStrongBinder());
                        int i94 = parcel.readInt();
                        String string7 = parcel.readString();
                        if (gw2VarA62 != null) {
                            if (TextUtils.isEmpty(string7)) {
                                q40.I("MediaSessionStub", "unsubscribe(): Ignoring empty parentId");
                                return true;
                            }
                            e(gw2VarA62, i94, null, 50002, new n84(new du3(string7), 0));
                            return true;
                        }
                        return true;
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                }
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
