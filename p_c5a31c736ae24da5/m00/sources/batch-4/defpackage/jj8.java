package defpackage;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jj8 extends wc8 implements bg8 {
    public final fp8 g;
    public Boolean h;
    public String i;

    public jj8(fp8 fp8Var) {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
        lq7.l(fp8Var);
        this.g = fp8Var;
        this.i = null;
    }

    public final List A(String str, String str2, uq8 uq8Var) {
        f(uq8Var);
        String str3 = uq8Var.x;
        lq7.l(str3);
        fp8 fp8Var = this.g;
        try {
            return (List) fp8Var.z().n1(new vi8(this, str3, str, str2, 2)).get();
        } catch (InterruptedException | ExecutionException e) {
            fp8Var.q().D.c(e, "Failed to get conditional user properties");
            return Collections.EMPTY_LIST;
        }
    }

    public final void B(uq8 uq8Var) {
        String str = uq8Var.x;
        lq7.i(str);
        I(str, false);
        J(new ri8(this, uq8Var, 3));
    }

    public final List D(String str, String str2, boolean z, uq8 uq8Var) {
        Object e;
        f(uq8Var);
        String str3 = uq8Var.x;
        lq7.l(str3);
        fp8 fp8Var = this.g;
        try {
            List<mp8> list = (List) fp8Var.z().n1(new vi8(this, str3, str, str2, 0)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (mp8 mp8Var : list) {
                if (z || !qp8.E1(mp8Var.c)) {
                    arrayList.add(new kp8(mp8Var));
                }
            }
            return arrayList;
        } catch (InterruptedException e2) {
            e = e2;
            fp8Var.q().D.d(yg8.o1(str3), e, "Failed to query user properties. appId");
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e3) {
            e = e3;
            fp8Var.q().D.d(yg8.o1(str3), e, "Failed to query user properties. appId");
            return Collections.EMPTY_LIST;
        }
    }

    public final void F(Bundle bundle, uq8 uq8Var) {
        f(uq8Var);
        String str = uq8Var.x;
        lq7.l(str);
        J(new rd0(this, bundle, str, uq8Var, 6, false));
    }

    public final void H(uq8 uq8Var) {
        f(uq8Var);
        J(new ri8(this, uq8Var, 1));
    }

    public final void I(String str, boolean z) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        fp8 fp8Var = this.g;
        if (zIsEmpty) {
            fp8Var.q().D.b("Measurement Service called without app package");
            throw new SecurityException("Measurement Service called without app package");
        }
        try {
            if (z) {
                if (this.h == null) {
                    boolean z2 = true;
                    if (!"com.google.android.gms".equals(this.i) && !ak4.r(fp8Var.I.x, Binder.getCallingUid()) && !ep2.b(fp8Var.I.x).d(Binder.getCallingUid())) {
                        z2 = false;
                    }
                    this.h = Boolean.valueOf(z2);
                }
                if (this.h.booleanValue()) {
                    return;
                }
            }
            if (this.i == null) {
                Context context = fp8Var.I.x;
                int callingUid = Binder.getCallingUid();
                int i = bp2.e;
                if (ak4.G(callingUid, context, str)) {
                    this.i = str;
                }
            }
            if (str.equals(this.i)) {
                return;
            }
            throw new SecurityException("Unknown calling package name '" + str + "'.");
        } catch (SecurityException e) {
            fp8Var.q().D.c(yg8.o1(str), "Measurement Service called with invalid calling package. appId");
            throw e;
        }
    }

    public final void J(Runnable runnable) {
        fp8 fp8Var = this.g;
        if (fp8Var.z().m1()) {
            runnable.run();
        } else {
            fp8Var.z().p1(runnable);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean a(int i, Parcel parcel, Parcel parcel2) {
        Object e;
        boolean z;
        List list;
        fp8 fp8Var = this.g;
        ArrayList arrayList = null;
        eg8 cg8Var = null;
        hg8 fg8Var = null;
        switch (i) {
            case 1:
                uc8 uc8Var = (uc8) yc8.a(parcel, uc8.CREATOR);
                uq8 uq8Var = (uq8) yc8.a(parcel, uq8.CREATOR);
                yc8.d(parcel);
                n(uc8Var, uq8Var);
                parcel2.writeNoException();
                return true;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                kp8 kp8Var = (kp8) yc8.a(parcel, kp8.CREATOR);
                uq8 uq8Var2 = (uq8) yc8.a(parcel, uq8.CREATOR);
                yc8.d(parcel);
                i(kp8Var, uq8Var2);
                parcel2.writeNoException();
                return true;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
            case 22:
            case 23:
            case 28:
            default:
                return false;
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                uq8 uq8Var3 = (uq8) yc8.a(parcel, uq8.CREATOR);
                yc8.d(parcel);
                o(uq8Var3);
                parcel2.writeNoException();
                return true;
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                uc8 uc8Var2 = (uc8) yc8.a(parcel, uc8.CREATOR);
                String string = parcel.readString();
                parcel.readString();
                yc8.d(parcel);
                lq7.l(uc8Var2);
                lq7.i(string);
                I(string, true);
                J(new cr0(15, this, uc8Var2, string, false));
                parcel2.writeNoException();
                return true;
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                uq8 uq8Var4 = (uq8) yc8.a(parcel, uq8.CREATOR);
                yc8.d(parcel);
                c(uq8Var4);
                parcel2.writeNoException();
                return true;
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                uq8 uq8Var5 = (uq8) yc8.a(parcel, uq8.CREATOR);
                Object[] objArr = parcel.readInt() != 0;
                yc8.d(parcel);
                f(uq8Var5);
                String str = uq8Var5.x;
                lq7.l(str);
                try {
                    List<mp8> list2 = (List) fp8Var.z().n1(new pi8(this, str, 0)).get();
                    ArrayList arrayList2 = new ArrayList(list2.size());
                    for (mp8 mp8Var : list2) {
                        if (objArr != false || !qp8.E1(mp8Var.c)) {
                            arrayList2.add(new kp8(mp8Var));
                        }
                        break;
                    }
                    arrayList = arrayList2;
                } catch (InterruptedException e2) {
                    e = e2;
                    fp8Var.q().D.d(yg8.o1(str), e, "Failed to get user properties. appId");
                } catch (ExecutionException e3) {
                    e = e3;
                    fp8Var.q().D.d(yg8.o1(str), e, "Failed to get user properties. appId");
                }
                parcel2.writeNoException();
                parcel2.writeTypedList(arrayList);
                return true;
            case 9:
                uc8 uc8Var3 = (uc8) yc8.a(parcel, uc8.CREATOR);
                String string2 = parcel.readString();
                yc8.d(parcel);
                byte[] bArrM = m(string2, uc8Var3);
                parcel2.writeNoException();
                parcel2.writeByteArray(bArrM);
                return true;
            case 10:
                long j = parcel.readLong();
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                yc8.d(parcel);
                k(j, string3, string4, string5);
                parcel2.writeNoException();
                return true;
            case 11:
                uq8 uq8Var6 = (uq8) yc8.a(parcel, uq8.CREATOR);
                yc8.d(parcel);
                String strV = v(uq8Var6);
                parcel2.writeNoException();
                parcel2.writeString(strV);
                return true;
            case 12:
                hb8 hb8Var = (hb8) yc8.a(parcel, hb8.CREATOR);
                uq8 uq8Var7 = (uq8) yc8.a(parcel, uq8.CREATOR);
                yc8.d(parcel);
                q(hb8Var, uq8Var7);
                parcel2.writeNoException();
                return true;
            case 13:
                hb8 hb8Var2 = (hb8) yc8.a(parcel, hb8.CREATOR);
                yc8.d(parcel);
                lq7.l(hb8Var2);
                lq7.l(hb8Var2.z);
                lq7.i(hb8Var2.x);
                I(hb8Var2.x, true);
                J(new e98(this, 8, new hb8(hb8Var2)));
                parcel2.writeNoException();
                return true;
            case 14:
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                ClassLoader classLoader = yc8.a;
                z = parcel.readInt() != 0;
                uq8 uq8Var8 = (uq8) yc8.a(parcel, uq8.CREATOR);
                yc8.d(parcel);
                List listD = D(string6, string7, z, uq8Var8);
                parcel2.writeNoException();
                parcel2.writeTypedList(listD);
                return true;
            case 15:
                String string8 = parcel.readString();
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                ClassLoader classLoader2 = yc8.a;
                z = parcel.readInt() != 0;
                yc8.d(parcel);
                List listR = r(string8, string9, z, string10);
                parcel2.writeNoException();
                parcel2.writeTypedList(listR);
                return true;
            case 16:
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                uq8 uq8Var9 = (uq8) yc8.a(parcel, uq8.CREATOR);
                yc8.d(parcel);
                List listA = A(string11, string12, uq8Var9);
                parcel2.writeNoException();
                parcel2.writeTypedList(listA);
                return true;
            case 17:
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                String string15 = parcel.readString();
                yc8.d(parcel);
                List listP = p(string13, string14, string15);
                parcel2.writeNoException();
                parcel2.writeTypedList(listP);
                return true;
            case 18:
                uq8 uq8Var10 = (uq8) yc8.a(parcel, uq8.CREATOR);
                yc8.d(parcel);
                B(uq8Var10);
                parcel2.writeNoException();
                return true;
            case 19:
                Bundle bundle = (Bundle) yc8.a(parcel, Bundle.CREATOR);
                uq8 uq8Var11 = (uq8) yc8.a(parcel, uq8.CREATOR);
                yc8.d(parcel);
                F(bundle, uq8Var11);
                parcel2.writeNoException();
                return true;
            case 20:
                uq8 uq8Var12 = (uq8) yc8.a(parcel, uq8.CREATOR);
                yc8.d(parcel);
                u(uq8Var12);
                parcel2.writeNoException();
                return true;
            case 21:
                uq8 uq8Var13 = (uq8) yc8.a(parcel, uq8.CREATOR);
                yc8.d(parcel);
                ub8 ub8VarX = x(uq8Var13);
                parcel2.writeNoException();
                if (ub8VarX == null) {
                    parcel2.writeInt(0);
                    return true;
                }
                parcel2.writeInt(1);
                ub8VarX.writeToParcel(parcel2, 1);
                return true;
            case 24:
                uq8 uq8Var14 = (uq8) yc8.a(parcel, uq8.CREATOR);
                Bundle bundle2 = (Bundle) yc8.a(parcel, Bundle.CREATOR);
                yc8.d(parcel);
                f(uq8Var14);
                String str2 = uq8Var14.x;
                lq7.l(str2);
                if (!fp8Var.b0().q1(null, xf8.Y0)) {
                    try {
                        list = (List) fp8Var.z().n1(new cj8(this, uq8Var14, bundle2, 1)).get();
                    } catch (InterruptedException | ExecutionException e4) {
                        fp8Var.q().D.d(yg8.o1(str2), e4, "Failed to get trigger URIs. appId");
                        list = Collections.EMPTY_LIST;
                    }
                    break;
                } else {
                    try {
                        list = (List) fp8Var.z().o1(new cj8(this, uq8Var14, bundle2, 0)).get(10000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException | ExecutionException | TimeoutException e5) {
                        fp8Var.q().D.d(yg8.o1(str2), e5, "Failed to get trigger URIs. appId");
                        list = Collections.EMPTY_LIST;
                    }
                    break;
                }
                parcel2.writeNoException();
                parcel2.writeTypedList(list);
                return true;
            case 25:
                uq8 uq8Var15 = (uq8) yc8.a(parcel, uq8.CREATOR);
                yc8.d(parcel);
                s(uq8Var15);
                parcel2.writeNoException();
                return true;
            case 26:
                uq8 uq8Var16 = (uq8) yc8.a(parcel, uq8.CREATOR);
                yc8.d(parcel);
                h(uq8Var16);
                parcel2.writeNoException();
                return true;
            case 27:
                uq8 uq8Var17 = (uq8) yc8.a(parcel, uq8.CREATOR);
                yc8.d(parcel);
                H(uq8Var17);
                parcel2.writeNoException();
                return true;
            case 29:
                uq8 uq8Var18 = (uq8) yc8.a(parcel, uq8.CREATOR);
                jo8 jo8Var = (jo8) yc8.a(parcel, jo8.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
                    fg8Var = iInterfaceQueryLocalInterface instanceof hg8 ? (hg8) iInterfaceQueryLocalInterface : new fg8(strongBinder, "com.google.android.gms.measurement.internal.IUploadBatchesCallback", 3);
                }
                yc8.d(parcel);
                t(uq8Var18, jo8Var, fg8Var);
                parcel2.writeNoException();
                return true;
            case 30:
                uq8 uq8Var19 = (uq8) yc8.a(parcel, uq8.CREATOR);
                bb8 bb8Var = (bb8) yc8.a(parcel, bb8.CREATOR);
                yc8.d(parcel);
                l(uq8Var19, bb8Var);
                parcel2.writeNoException();
                return true;
            case 31:
                uq8 uq8Var20 = (uq8) yc8.a(parcel, uq8.CREATOR);
                Bundle bundle3 = (Bundle) yc8.a(parcel, Bundle.CREATOR);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.measurement.internal.ITriggerUrisCallback");
                    cg8Var = iInterfaceQueryLocalInterface2 instanceof eg8 ? (eg8) iInterfaceQueryLocalInterface2 : new cg8(strongBinder2, "com.google.android.gms.measurement.internal.ITriggerUrisCallback", 3);
                }
                yc8.d(parcel);
                y(uq8Var20, bundle3, cg8Var);
                parcel2.writeNoException();
                return true;
        }
    }

    public final void c(uq8 uq8Var) {
        f(uq8Var);
        J(new ri8(this, uq8Var, 2));
    }

    public final void e(Runnable runnable) {
        fp8 fp8Var = this.g;
        if (fp8Var.z().m1()) {
            runnable.run();
        } else {
            fp8Var.z().r1(runnable);
        }
    }

    public final void f(uq8 uq8Var) {
        lq7.l(uq8Var);
        String str = uq8Var.x;
        lq7.i(str);
        I(str, false);
        this.g.j0().k1(uq8Var.y);
    }

    public final void h(uq8 uq8Var) {
        lq7.i(uq8Var.x);
        lq7.l(uq8Var.P);
        e(new ri8(this, uq8Var, 5));
    }

    public final void i(kp8 kp8Var, uq8 uq8Var) {
        lq7.l(kp8Var);
        f(uq8Var);
        J(new cr0(16, this, kp8Var, uq8Var, false));
    }

    public final void k(long j, String str, String str2, String str3) {
        J(new uc7(this, str2, str3, str, j, 1));
    }

    public final void l(uq8 uq8Var, bb8 bb8Var) {
        f(uq8Var);
        J(new cr0(this, uq8Var, bb8Var, 17));
    }

    public final byte[] m(String str, uc8 uc8Var) {
        Object e;
        lq7.i(str);
        lq7.l(uc8Var);
        I(str, true);
        fp8 fp8Var = this.g;
        a20 a20Var = fp8Var.q().K;
        ni8 ni8Var = fp8Var.I;
        qg8 qg8Var = ni8Var.G;
        String str2 = uc8Var.x;
        a20Var.c(qg8Var.a(str2), "Log and bundle. event");
        fp8Var.h0().getClass();
        long jNanoTime = System.nanoTime() / 1000000;
        try {
            byte[] bArr = (byte[]) fp8Var.z().o1(new xi1(this, uc8Var, str)).get();
            if (bArr == null) {
                fp8Var.q().D.c(yg8.o1(str), "Log and bundle returned null. appId");
                bArr = new byte[0];
            }
            fp8Var.h0().getClass();
            fp8Var.q().K.e(ni8Var.G.a(str2), Integer.valueOf(bArr.length), Long.valueOf((System.nanoTime() / 1000000) - jNanoTime), "Log and bundle processed. event, size, time_ms");
            return bArr;
        } catch (InterruptedException e2) {
            e = e2;
            fp8Var.q().D.e(yg8.o1(str), ni8Var.G.a(str2), e, "Failed to log and bundle. appId, event, error");
            return null;
        } catch (ExecutionException e3) {
            e = e3;
            fp8Var.q().D.e(yg8.o1(str), ni8Var.G.a(str2), e, "Failed to log and bundle. appId, event, error");
            return null;
        }
    }

    public final void n(uc8 uc8Var, uq8 uq8Var) {
        lq7.l(uc8Var);
        f(uq8Var);
        J(new cr0(14, this, uc8Var, uq8Var, false));
    }

    public final void o(uq8 uq8Var) {
        f(uq8Var);
        J(new ri8(this, uq8Var, 0));
    }

    public final List p(String str, String str2, String str3) {
        I(str, true);
        fp8 fp8Var = this.g;
        try {
            return (List) fp8Var.z().n1(new vi8(this, str, str2, str3, 3)).get();
        } catch (InterruptedException | ExecutionException e) {
            fp8Var.q().D.c(e, "Failed to get conditional user properties as");
            return Collections.EMPTY_LIST;
        }
    }

    public final void q(hb8 hb8Var, uq8 uq8Var) {
        lq7.l(hb8Var);
        lq7.l(hb8Var.z);
        f(uq8Var);
        hb8 hb8Var2 = new hb8(hb8Var);
        hb8Var2.x = uq8Var.x;
        J(new cr0(13, this, hb8Var2, uq8Var, false));
    }

    public final List r(String str, String str2, boolean z, String str3) {
        Object e;
        I(str, true);
        fp8 fp8Var = this.g;
        try {
            List<mp8> list = (List) fp8Var.z().n1(new vi8(this, str, str2, str3, 1)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (mp8 mp8Var : list) {
                if (z || !qp8.E1(mp8Var.c)) {
                    arrayList.add(new kp8(mp8Var));
                }
            }
            return arrayList;
        } catch (InterruptedException e2) {
            e = e2;
            fp8Var.q().D.d(yg8.o1(str), e, "Failed to get user properties as. appId");
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e3) {
            e = e3;
            fp8Var.q().D.d(yg8.o1(str), e, "Failed to get user properties as. appId");
            return Collections.EMPTY_LIST;
        }
    }

    public final void s(uq8 uq8Var) {
        lq7.i(uq8Var.x);
        lq7.l(uq8Var.P);
        e(new ri8(this, uq8Var, 6));
    }

    public final void t(uq8 uq8Var, jo8 jo8Var, hg8 hg8Var) {
        f(uq8Var);
        String str = uq8Var.x;
        lq7.l(str);
        this.g.z().p1(new rd0(this, str, jo8Var, hg8Var, 4, false));
    }

    public final void u(uq8 uq8Var) {
        lq7.i(uq8Var.x);
        lq7.l(uq8Var.P);
        e(new ri8(this, uq8Var, 4));
    }

    public final String v(uq8 uq8Var) {
        f(uq8Var);
        fp8 fp8Var = this.g;
        try {
            return (String) fp8Var.z().n1(new pi8(fp8Var, uq8Var)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            fp8Var.q().D.d(yg8.o1(uq8Var.x), e, "Failed to get app instance id. appId");
            return null;
        }
    }

    public final ub8 x(uq8 uq8Var) {
        f(uq8Var);
        String str = uq8Var.x;
        lq7.i(str);
        fp8 fp8Var = this.g;
        try {
            return (ub8) fp8Var.z().o1(new pi8(this, uq8Var, 1)).get(10000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            fp8Var.q().D.d(yg8.o1(str), e, "Failed to get consent. appId");
            return new ub8(null);
        }
    }

    public final void y(uq8 uq8Var, Bundle bundle, eg8 eg8Var) {
        f(uq8Var);
        String str = uq8Var.x;
        lq7.l(str);
        this.g.z().p1(new eq4(this, uq8Var, bundle, eg8Var, str));
    }
}
