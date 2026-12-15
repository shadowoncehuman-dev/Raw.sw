package defpackage;

import android.graphics.Bitmap;
import com.swmansion.gesturehandler.react.RNGestureHandlerModule;
import com.swmansion.reanimated.keyboard.WindowsInsetsManager;
import com.swmansion.reanimated.pseudoSelectors.PseudoSelectorManager;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class x50 implements Runnable {
    public final /* synthetic */ Object A;
    public final /* synthetic */ int x;
    public final /* synthetic */ int y;
    public final /* synthetic */ int z;

    public /* synthetic */ x50(int i, int i2, PseudoSelectorManager pseudoSelectorManager) {
        this.x = 1;
        this.y = i;
        this.z = i2;
        this.A = pseudoSelectorManager;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        int iIntValue;
        switch (this.x) {
            case 0:
                z50 z50Var = (z50) this.A;
                int i = this.y;
                int i2 = this.z;
                while (true) {
                    int i3 = z50Var.m;
                    if (i3 < 0) {
                        i3 = 0;
                    }
                    fa2 fa2Var = z50Var.l;
                    int i4 = z50Var.f;
                    fa2Var.getClass();
                    l63 l63VarY = j93.Y(0, i4);
                    ArrayList arrayList = new ArrayList(il0.j0(l63VarY, 10));
                    Iterator it = l63VarY.iterator();
                    while (true) {
                        k63 k63Var = (k63) it;
                        if (k63Var.z) {
                            arrayList.add(Integer.valueOf(fa2Var.n(k63Var.nextInt() + i3)));
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj : arrayList) {
                                if (z50Var.o.contains(Integer.valueOf(((Number) obj).intValue()))) {
                                    arrayList2.add(obj);
                                }
                            }
                            Set setF1 = gl0.f1(arrayList2);
                            Set setKeySet = z50Var.i.keySet();
                            setKeySet.getClass();
                            ArrayDeque arrayDeque = new ArrayDeque(ml6.E(setKeySet, setF1));
                            Iterator it2 = arrayList2.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    if (arrayList2.isEmpty()) {
                                        iIntValue = (int) (z50Var.f * 0.5f);
                                    } else {
                                        int size = arrayList2.size();
                                        iIntValue = ((Number) arrayList2.get(j93.h((int) (size * 0.5f), 0, size - 1))).intValue();
                                    }
                                    z50Var.j = iIntValue;
                                    z50Var.k = false;
                                    return;
                                }
                                int iIntValue2 = ((Number) it2.next()).intValue();
                                if (z50Var.i.get(Integer.valueOf(iIntValue2)) == null) {
                                    int i5 = z50Var.m;
                                    if (i5 == -1 || setF1.contains(Integer.valueOf(i5))) {
                                        Integer num = (Integer) arrayDeque.pollFirst();
                                        int iIntValue3 = num != null ? num.intValue() : -1;
                                        y50 y50Var = (y50) z50Var.i.get(Integer.valueOf(iIntValue3));
                                        s71 s71VarP = y50Var != null ? y50Var.a.p() : null;
                                        if (s71VarP == null) {
                                            s71 s71VarA = z50Var.a.a(i, i2, Bitmap.Config.ARGB_8888);
                                            y50Var = new y50(s71VarA);
                                            s71VarP = s71VarA.e();
                                        }
                                        y50Var.b = true;
                                        try {
                                            z50Var.g(iIntValue2, s71VarP);
                                            s71VarP.close();
                                            z50Var.i.remove(Integer.valueOf(iIntValue3));
                                            y50Var.b = false;
                                            z50Var.i.put(Integer.valueOf(iIntValue2), y50Var);
                                        } catch (Throwable th) {
                                            try {
                                                throw th;
                                            } catch (Throwable th2) {
                                                qj8.f(s71VarP, th);
                                                throw th2;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                break;
            case 1:
                PseudoSelectorManager.e(this.y, this.z, (PseudoSelectorManager) this.A);
                return;
            case 2:
                RNGestureHandlerModule.a((RNGestureHandlerModule) this.A, this.y, this.z);
                return;
            default:
                WindowsInsetsManager.c((WindowsInsetsManager) this.A, this.y, this.z);
                return;
        }
    }

    public /* synthetic */ x50(Object obj, int i, int i2, int i3) {
        this.x = i3;
        this.A = obj;
        this.y = i;
        this.z = i2;
    }
}
