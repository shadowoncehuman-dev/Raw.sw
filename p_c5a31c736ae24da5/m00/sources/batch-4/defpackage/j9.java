package defpackage;

import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j9 extends Handler {
    public final /* synthetic */ int a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j9(Looper looper, r57 r57Var) {
        super(looper);
        this.a = 6;
        this.b = r57Var;
    }

    private final void a(Message message) {
        y64 y64Var;
        w64 w64Var;
        j9 j9Var;
        w64 w64Var2;
        if (message.what == 1) {
            synchronized (((w64) this.b).a) {
                y64Var = (y64) ((w64) this.b).d.get();
                w64Var = (w64) this.b;
                j9Var = w64Var.e;
            }
            if (y64Var != null) {
                synchronized (y64Var.d) {
                    w64Var2 = y64Var.l;
                }
                if (w64Var != w64Var2 || j9Var == null) {
                    return;
                }
                y64Var.c((y74) message.obj);
                ((w64) this.b).a(y64Var, j9Var);
                y64Var.c(null);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:163:0x0230 */
    /* JADX WARN: Code duplicated, block: B:172:0x023c */
    /* JADX WARN: Code duplicated, block: B:193:0x0233 */
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        cn cnVar;
        ArrayDeque arrayDeque;
        s9 s9Var;
        Throwable e;
        Set set;
        cn cnVar2 = null;
        switch (this.a) {
            case 0:
                int i = message.what;
                if (i == -3 || i == -2 || i == -1) {
                    ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) ((WeakReference) this.b).get(), message.what);
                    return;
                } else {
                    if (i != 1) {
                        return;
                    }
                    ((DialogInterface) message.obj).dismiss();
                    return;
                }
            case 1:
                dn dnVar = (dn) this.b;
                int i2 = message.what;
                if (i2 != 1) {
                    if (i2 == 2) {
                        cnVar = (cn) message.obj;
                        int i3 = cnVar.a;
                        MediaCodec.CryptoInfo cryptoInfo = cnVar.c;
                        long j = cnVar.d;
                        int i4 = cnVar.e;
                        try {
                            synchronized (dn.E) {
                                dnVar.x.queueSecureInputBuffer(i3, 0, cryptoInfo, j, i4);
                                break;
                            }
                        } catch (RuntimeException e2) {
                            AtomicReference atomicReference = dnVar.A;
                            while (!atomicReference.compareAndSet(null, e2) && atomicReference.get() == null) {
                            }
                        }
                    } else if (i2 == 3) {
                        dnVar.B.c();
                    } else if (i2 != 4) {
                        AtomicReference atomicReference2 = dnVar.A;
                        IllegalStateException illegalStateException = new IllegalStateException(String.valueOf(i2));
                        while (!atomicReference2.compareAndSet(null, illegalStateException) && atomicReference2.get() == null) {
                        }
                    } else {
                        try {
                            dnVar.x.setParameters((Bundle) message.obj);
                            break;
                        } catch (RuntimeException e3) {
                            AtomicReference atomicReference3 = dnVar.A;
                            while (!atomicReference3.compareAndSet(null, e3) && atomicReference3.get() == null) {
                            }
                        }
                    }
                    if (cnVar2 != null) {
                        arrayDeque = dn.D;
                        synchronized (arrayDeque) {
                            arrayDeque.add(cnVar2);
                            break;
                        }
                        return;
                    }
                    return;
                }
                cnVar = (cn) message.obj;
                try {
                    dnVar.x.queueInputBuffer(cnVar.a, 0, cnVar.b, cnVar.d, cnVar.e);
                    break;
                } catch (RuntimeException e4) {
                    AtomicReference atomicReference4 = dnVar.A;
                    while (!atomicReference4.compareAndSet(null, e4) && atomicReference4.get() == null) {
                    }
                }
                cnVar2 = cnVar;
                if (cnVar2 != null) {
                    arrayDeque = dn.D;
                    synchronized (arrayDeque) {
                        arrayDeque.add(cnVar2);
                        return;
                    }
                }
                return;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                Pair pair = (Pair) message.obj;
                Object obj = pair.first;
                Object obj2 = pair.second;
                int i5 = message.what;
                if (i5 == 1) {
                    h81 h81Var = (h81) this.b;
                    d74 d74Var = h81Var.c;
                    if (obj == h81Var.z) {
                        if (h81Var.p == 2 || h81Var.i()) {
                            h81Var.z = null;
                            if (obj2 instanceof Exception) {
                                d74Var.X((Exception) obj2, false);
                                return;
                            }
                            try {
                                h81Var.b.w(((h54) obj2).a);
                                d74Var.z = null;
                                HashSet hashSet = (HashSet) d74Var.y;
                                e33 e33VarK = e33.k(hashSet);
                                hashSet.clear();
                                c33 c33VarM = e33VarK.m(0);
                                while (c33VarM.hasNext()) {
                                    h81 h81Var2 = (h81) c33VarM.next();
                                    if (h81Var2.l()) {
                                        h81Var2.h(true);
                                    }
                                }
                                return;
                            } catch (Exception e5) {
                                d74Var.X(e5, true);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                if (i5 != 2) {
                    return;
                }
                h81 h81Var3 = (h81) this.b;
                if (obj == h81Var3.x && h81Var3.i()) {
                    h81Var3.x = null;
                    synchronized (h81Var3.o) {
                        k66 k66Var = h81Var3.y;
                        k66Var.getClass();
                        s9Var = new s9(28);
                        ((b33) k66Var.x).g();
                        h81Var3.y = null;
                        break;
                    }
                    if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                        h81Var3.k((Throwable) obj2, false);
                        return;
                    }
                    try {
                        byte[] bArr = ((h54) obj2).a;
                        byte[] bArrU = h81Var3.b.u(h81Var3.v, bArr);
                        if (h81Var3.w != null && bArrU != null && bArrU.length != 0) {
                            h81Var3.w = bArrU;
                        }
                        h81Var3.p = 4;
                        pu0 pu0Var = h81Var3.h;
                        synchronized (pu0Var.x) {
                            set = pu0Var.z;
                            break;
                        }
                        Iterator it = set.iterator();
                        while (it.hasNext()) {
                            ((wm1) it.next()).a(s9Var);
                        }
                        return;
                    } catch (Exception e6) {
                        e = e6;
                        h81Var3.k(e, true);
                        return;
                    } catch (NoSuchMethodError e7) {
                        e = e7;
                        h81Var3.k(e, true);
                        return;
                    }
                }
                return;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                byte[] bArr2 = (byte[]) message.obj;
                if (bArr2 == null) {
                    return;
                }
                for (h81 h81Var4 : ((k81) this.b).m) {
                    h81Var4.n();
                    if (Arrays.equals(h81Var4.v, bArr2)) {
                        if (message.what == 2 && h81Var4.p == 4) {
                            String str = sq7.a;
                            h81Var4.h(false);
                            return;
                        }
                        return;
                    }
                }
                return;
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                ph2 ph2Var = (ph2) this.b;
                HashSet hashSet2 = ph2Var.B;
                int i6 = message.what;
                if (i6 == 1) {
                    Iterator it2 = new ArrayList(hashSet2).iterator();
                    while (it2.hasNext()) {
                        ((d34) it2.next()).a(ph2Var);
                    }
                    return;
                } else {
                    if (i6 != 2) {
                        return;
                    }
                    Iterator it3 = new ArrayList(hashSet2).iterator();
                    while (it3.hasNext()) {
                        ColorStateList colorStateList = ((d34) it3.next()).b.L;
                        if (colorStateList != null) {
                            ph2Var.setTintList(colorStateList);
                        }
                    }
                    return;
                }
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                a(message);
                return;
            default:
                r64 r64Var = (r64) message.obj;
                r57 r57Var = (r57) this.b;
                if (r57Var.J(r64Var)) {
                    q64 q64Var = r64Var.d;
                    q64Var.getClass();
                    q64Var.e();
                    r57Var.Q(r64Var);
                    return;
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j9(Object obj, Looper looper, int i) {
        super(looper);
        this.a = i;
        this.b = obj;
    }

    public /* synthetic */ j9() {
        this.a = 0;
    }
}
