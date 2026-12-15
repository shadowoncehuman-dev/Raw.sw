package defpackage;

import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.imageutils.JfifUtil;
import com.facebook.imageutils.TiffUtil;
import com.facebook.react.bridge.ReactMarker;
import expo.modules.audio.AudioStream;
import expo.modules.splashscreen.SplashScreenOptions;
import java.lang.ref.WeakReference;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class aq extends i47 implements Function2 {
    public final /* synthetic */ int x;
    public /* synthetic */ Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aq(rt0 rt0Var, uk4 uk4Var) {
        super(2, rt0Var);
        this.x = 5;
        this.y = uk4Var;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        switch (this.x) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return new aq(0, rt0Var, (pj2) this.y);
            case 1:
                return new aq(1, rt0Var, (AudioStream) this.y);
            case 2:
                aq aqVar = new aq(2, rt0Var);
                aqVar.y = obj;
                return aqVar;
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                return new aq(3, rt0Var, (m46) this.y);
            case 4:
                return new aq(4, rt0Var, (q60) this.y);
            case 5:
                return new aq(rt0Var, (uk4) this.y);
            case 6:
                return new aq(6, rt0Var, (q06) this.y);
            case 7:
                return new aq(7, rt0Var, (w06) this.y);
            case 8:
                return new aq(8, rt0Var, (z06) this.y);
            case 9:
                return new aq(9, rt0Var, (SplashScreenOptions) this.y);
            default:
                return new aq(10, rt0Var, (c7) this.y);
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        switch (this.x) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return ((aq) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((aq) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 2:
                return ((aq) create((mz6) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                return ((aq) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 4:
                return ((aq) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 5:
                return ((aq) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 6:
                return ((aq) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 7:
                return ((aq) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 8:
                return ((aq) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 9:
                return ((aq) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((aq) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Object invokeSuspend(Object obj) throws uv1 {
        z06 z06Var;
        switch (this.x) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                tn2.C(obj);
                return ((pj2) this.y).invoke();
            case 1:
                tn2.C(obj);
                AudioStream audioStream = (AudioStream) this.y;
                audioStream.m0("audioStreamStatus", y14.R(new Pair("isStreaming", Boolean.valueOf(audioStream.G))));
                return Unit.INSTANCE;
            case 2:
                tn2.C(obj);
                return Boolean.valueOf(!(((mz6) this.y) instanceof b92));
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                tn2.C(obj);
                ((m46) this.y).close();
                return Unit.INSTANCE;
            case 4:
                tn2.C(obj);
                q60 q60Var = (q60) this.y;
                if (q60Var.F()) {
                    return null;
                }
                v50 v50VarF = q60Var.f();
                return v50VarF.Z(v50VarF.y);
            case 5:
                tn2.C(obj);
                return uk4.access$columnNames((uk4) this.y);
            case 6:
                q06 q06Var = (q06) this.y;
                tn2.C(obj);
                try {
                    q58.I0(q06Var.C, q06Var.E, q06Var.F, ((lo3) q06Var.I.invoke()).c(), q06Var.H);
                    break;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    ax5 ax5Var = q06Var.D;
                    ax5Var.getClass();
                    ax5Var.b("Could not run Reaper.", e2, ho7.F, null);
                }
                return Unit.INSTANCE;
            case 7:
                tn2.C(obj);
                w06 w06Var = (w06) this.y;
                if (w06Var.c) {
                    WeakReference weakReference = w06Var.b;
                    if (weakReference != null && (z06Var = (z06) weakReference.get()) != null) {
                        u06 u06Var = w06Var.a;
                        if (u06Var == null || !u06Var.e) {
                            ViewParent parent = z06Var.getParent();
                            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                            if (viewGroup != null) {
                                viewGroup.removeView(z06Var);
                            }
                            w06Var.b = null;
                            ReactMarker.removeListener(w06Var.e);
                        } else {
                            z06Var.animate().alpha(0.0f).setDuration(300L).withEndAction(new wp5(w06Var, 5, z06Var)).start();
                        }
                    }
                    w06Var.c = false;
                }
                return Unit.INSTANCE;
            case 8:
                tn2.C(obj);
                z06.a((z06) this.y);
                return Unit.INSTANCE;
            case 9:
                tn2.C(obj);
                boolean z = wu6.a;
                SplashScreenOptions splashScreenOptions = (SplashScreenOptions) this.y;
                splashScreenOptions.getClass();
                wu6.c = splashScreenOptions.getDuration();
                return Unit.INSTANCE;
            default:
                tn2.C(obj);
                ((c7) this.y).run();
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ aq(int i, rt0 rt0Var, Object obj) {
        super(2, rt0Var);
        this.x = i;
        this.y = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ aq(int i, rt0 rt0Var) {
        super(i, rt0Var);
        this.x = 2;
    }
}
