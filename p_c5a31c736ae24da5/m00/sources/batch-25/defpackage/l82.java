package defpackage;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.swmansion.reanimated.NativeProxy;
import expo.modules.video.player.VideoPlayer;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class l82 implements Function2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;

    public /* synthetic */ l82(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    /* JADX WARN: Code duplicated, block: B:135:0x008e */
    /* JADX WARN: Code duplicated, block: B:136:0x00dc */
    /* JADX WARN: Code duplicated, block: B:141:0x0116 */
    /* JADX WARN: Code duplicated, block: B:142:0x008e */
    /* JADX WARN: Code duplicated, block: B:28:0x008e */
    /* JADX WARN: Code duplicated, block: B:49:0x00e6 */
    /* JADX WARN: Code duplicated, block: B:50:0x00e8 */
    /* JADX WARN: Code duplicated, block: B:66:0x0120 */
    /* JADX WARN: Code duplicated, block: B:67:0x0122 */
    /* JADX WARN: Code duplicated, block: B:82:0x019f */
    /* JADX WARN: Code duplicated, block: B:92:0x01b4 */
    /* JADX WARN: Code duplicated, block: B:95:0x01bb */
    /* JADX WARN: Instruction removed from duplicated block: B:95:0x01bb, please report this as an issue */
    public final Object invoke(Object obj, Object obj2) throws l87 {
        mh mhVarU0;
        nt0 nt0Var;
        Object next;
        String str;
        Pair pair;
        String str2;
        Object next2;
        String str3;
        String str4;
        Constructor constructor;
        View viewH;
        Constructor constructor2;
        int i = this.x;
        wb3 wb3Var = null;
        Object obj3 = this.y;
        switch (i) {
            case 0:
                File file = (File) obj;
                IOException iOException = (IOException) obj2;
                file.getClass();
                iOException.getClass();
                if (((Function2) obj3).invoke(file, iOException) != ax4.x) {
                    return Unit.INSTANCE;
                }
                throw new l87(file, null, null);
            case 1:
                le2 le2Var = (le2) obj3;
                Integer num = (Integer) obj;
                num.getClass();
                Integer num2 = (Integer) obj2;
                num2.getClass();
                wl6.e(le2Var.y, le2Var.getResources().getDisplayMetrics().density, num, num2, null, null, 24);
                me2 eventEmitter$react_native_screens_release = le2Var.getEventEmitter$react_native_screens_release();
                ((EventDispatcher) ((kx) eventEmitter$react_native_screens_release).c).e(new r20(t73.r((ReactContext) ((kx) eventEmitter$react_native_screens_release).b), ((kx) eventEmitter$react_native_screens_release).a, 7));
                return Unit.INSTANCE;
            case 2:
                s73 s73Var = (s73) obj3;
                Handler handler = s73Var.b;
                if (((Long) obj).longValue() <= 0) {
                    handler.removeCallbacksAndMessages(null);
                    s73Var.d = false;
                } else {
                    if (s73Var.d) {
                        handler.removeCallbacksAndMessages(null);
                    } else {
                        VideoPlayer videoPlayer = (VideoPlayer) s73Var.a.get();
                        if (videoPlayer != null && (mhVarU0 = videoPlayer.u0()) != null && (nt0Var = mhVarU0.h) != null) {
                            qj8.q(nt0Var, null, null, new lo(videoPlayer, null, 14), 3);
                        }
                    }
                    s73Var.d = true;
                    s73Var.b();
                }
                return Unit.INSTANCE;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                return NativeProxy.b((NativeProxy) obj3, ((Integer) obj).intValue(), (JavaOnlyMap) obj2);
            case 4:
                int iIntValue = ((Integer) obj).intValue();
                dv0 dv0Var = (dv0) obj2;
                ev0 key = dv0Var.getKey();
                dv0 dv0Var2 = ((ac6) obj3).y.get(key);
                if (key == so4.G) {
                    wb3 wb3Var2 = (wb3) dv0Var2;
                    wb3 parent = (wb3) dv0Var;
                    while (parent != null) {
                        if (parent != wb3Var2 && (parent instanceof yd6)) {
                            cg0 cg0VarE = ((yd6) parent).E();
                            parent = cg0VarE != null ? cg0VarE.getParent() : null;
                        } else {
                            wb3Var = parent;
                            if (wb3Var == wb3Var2) {
                                throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + wb3Var + ", expected child of " + wb3Var2 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                            }
                            if (wb3Var2 != null) {
                                iIntValue++;
                            }
                        }
                    }
                    if (wb3Var == wb3Var2) {
                        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + wb3Var + ", expected child of " + wb3Var2 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                    }
                    if (wb3Var2 != null) {
                        iIntValue++;
                    }
                } else if (dv0Var != dv0Var2) {
                    iIntValue = Integer.MIN_VALUE;
                } else {
                    iIntValue++;
                }
                return Integer.valueOf(iIntValue);
            case 5:
                Integer num3 = (Integer) obj;
                num3.intValue();
                ((View) obj2).getClass();
                yx6 yx6Var = ((ww6) obj3).U;
                wl6.e(yx6Var.E, yx6Var.getResources().getDisplayMetrics().density, null, null, null, num3, 14);
                return Unit.INSTANCE;
            case 6:
                CharSequence charSequence = (CharSequence) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                charSequence.getClass();
                int iR0 = m17.r0(charSequence, (char[]) obj3, iIntValue2, false);
                if (iR0 < 0) {
                    return null;
                }
                return new Pair(Integer.valueOf(iR0), 1);
            case 7:
                List list = (List) obj3;
                CharSequence charSequence2 = (CharSequence) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                charSequence2.getClass();
                if (list.size() == 1) {
                    String str5 = (String) gl0.Q0(list);
                    int iQ0 = m17.q0(charSequence2, str5, iIntValue3, false, 4);
                    if (iQ0 < 0) {
                        pair = null;
                    } else {
                        pair = new Pair(Integer.valueOf(iQ0), str5);
                    }
                } else {
                    if (iIntValue3 < 0) {
                        iIntValue3 = 0;
                    }
                    l63 l63Var = new l63(iIntValue3, charSequence2.length(), 1);
                    boolean z = charSequence2 instanceof String;
                    int i2 = l63Var.z;
                    int i3 = l63Var.y;
                    if (z) {
                        if ((i2 <= 0 || iIntValue3 > i3) && (i2 >= 0 || i3 > iIntValue3)) {
                            pair = null;
                        } else {
                            while (true) {
                                Iterator it = list.iterator();
                                do {
                                    if (it.hasNext()) {
                                        next2 = it.next();
                                        str4 = (String) next2;
                                    } else {
                                        next2 = null;
                                    }
                                    str3 = (String) next2;
                                    if (str3 != null) {
                                        pair = new Pair(Integer.valueOf(iIntValue3), str3);
                                    } else if (iIntValue3 != i3) {
                                        iIntValue3 += i2;
                                    } else {
                                        pair = null;
                                    }
                                } while (!str4.regionMatches(0, (String) charSequence2, iIntValue3, str4.length()));
                                str3 = (String) next2;
                                if (str3 != null) {
                                    pair = new Pair(Integer.valueOf(iIntValue3), str3);
                                } else if (iIntValue3 != i3) {
                                    iIntValue3 += i2;
                                } else {
                                    pair = null;
                                }
                            }
                        }
                    } else if ((i2 <= 0 || iIntValue3 > i3) && (i2 >= 0 || i3 > iIntValue3)) {
                        pair = null;
                    } else {
                        int i4 = iIntValue3;
                        while (true) {
                            Iterator it2 = list.iterator();
                            do {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    str2 = (String) next;
                                } else {
                                    next = null;
                                }
                                str = (String) next;
                                if (str != null) {
                                    pair = new Pair(Integer.valueOf(i4), str);
                                } else if (i4 != i3) {
                                    i4 += i2;
                                } else {
                                    pair = null;
                                }
                            } while (!m17.y0(str2, 0, charSequence2, i4, str2.length(), false));
                            str = (String) next;
                            if (str != null) {
                                pair = new Pair(Integer.valueOf(i4), str);
                            } else if (i4 != i3) {
                                i4 += i2;
                            } else {
                                pair = null;
                            }
                        }
                    }
                }
                if (pair != null) {
                    return new Pair(pair.x, Integer.valueOf(((String) pair.y).length()));
                }
                return null;
            default:
                aq1 aq1Var = (aq1) obj3;
                nh3 nh3Var = (nh3) aq1Var.a;
                Context context = (Context) obj;
                mh mhVar = (mh) obj2;
                context.getClass();
                mhVar.getClass();
                try {
                    constructor = yh7.q(nh3Var).getConstructor(Context.class, mh.class);
                    break;
                } catch (NoSuchMethodException unused) {
                    constructor = null;
                }
                if (constructor == null) {
                    try {
                        constructor2 = yh7.q(nh3Var).getConstructor(Context.class);
                    } catch (NoSuchMethodException unused2) {
                        constructor2 = null;
                    }
                    if (constructor2 == null) {
                        p70.r(nh3Var, "Didn't find a correct constructor for ");
                        return null;
                    }
                    try {
                        Object objNewInstance = constructor2.newInstance(context);
                        objNewInstance.getClass();
                        viewH = (View) objNewInstance;
                    } catch (Throwable th) {
                        viewH = aq1Var.h(context, mhVar, th);
                    }
                    break;
                    break;
                } else {
                    try {
                        Object objNewInstance2 = constructor.newInstance(context, mhVar);
                        objNewInstance2.getClass();
                        viewH = (View) objNewInstance2;
                    } catch (Throwable th2) {
                        viewH = aq1Var.h(context, mhVar, th2);
                    }
                    break;
                }
                return viewH;
        }
    }
}
