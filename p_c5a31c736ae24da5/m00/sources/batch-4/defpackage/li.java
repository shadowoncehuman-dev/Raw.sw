package defpackage;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.bumptech.glide.a;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.devsupport.inspector.FrameTimingsObserver;
import com.facebook.react.runtime.ReactHostImpl;
import expo.modules.fetch.NativeResponse;
import expo.modules.filesystem.FileSystemFile;
import expo.modules.filesystem.FileSystemFileHandle;
import expo.modules.filesystem.legacy.DownloadOptionsLegacy;
import expo.modules.haptics.HapticsModule;
import expo.modules.image.ExpoImageViewWrapper;
import expo.modules.image.Image;
import expo.modules.image.records.ImageErrorEvent;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.sharedobjects.SharedRef;
import expo.modules.updates.db.UpdatesDatabase;
import expo.modules.updates.reloadscreen.ReloadScreenImageSource;
import expo.modules.video.enums.AudioMixingMode;
import expo.modules.video.player.VideoPlayer;
import expo.modules.video.records.AudioTrack;
import expo.modules.video.records.SubtitleTrack;
import io.github.expo.modules.v2.react.ReactContextExtensionsKt;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class li extends i47 implements Function2 {
    public final /* synthetic */ int x;
    public /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ li(Object obj, Object obj2, rt0 rt0Var, int i) {
        super(2, rt0Var);
        this.x = i;
        this.y = obj;
        this.z = obj2;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        int i = this.x;
        Object obj2 = this.z;
        switch (i) {
            case 0:
                return new li((wi) this.y, (sn4) obj2, rt0Var, 0);
            case 1:
                return new li((no) this.y, (AudioMixingMode) obj2, rt0Var, 1);
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                return new li((bq) this.y, (String) obj2, rt0Var, 2);
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                return new li((String) this.y, (t21) obj2, rt0Var, 3);
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                li liVar = new li(rt0Var, (i1) obj2);
                liVar.y = obj;
                return liVar;
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                li liVar2 = new li(5, rt0Var, (mz6) obj2);
                liVar2.y = obj;
                return liVar2;
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                return new li((nr1) this.y, (xc0) obj2, rt0Var, 6);
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                return new li((ReactApplicationContext) this.y, (String) obj2, rt0Var, 7);
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                return new li((Context) this.y, (ho2) obj2, rt0Var, 8);
            case 9:
                return new li((Function1) this.y, (Image) obj2, rt0Var, 9);
            case 10:
                return new li((d62) this.y, (n62) obj2, rt0Var, 10);
            case 11:
                return new li((FileSystemFile) this.y, (String) obj2, rt0Var, 11);
            case 12:
                return new li((FileSystemFileHandle) this.y, (byte[]) obj2, rt0Var, 12);
            case 13:
                return new li((VideoPlayer) this.y, (z92) obj2, rt0Var, 13);
            case 14:
                return new li((FrameTimingsObserver) this.y, (li2) obj2, rt0Var, 14);
            case 15:
                return new li((ExpoImageViewWrapper) this.y, (String) obj2, rt0Var, 15);
            case 16:
                return new li((HapticsModule) this.y, (tq2) obj2, rt0Var, 16);
            case 17:
                return new li((HapticsModule) this.y, (mt7) obj2, rt0Var, 17);
            case 18:
                li liVar3 = new li(18, rt0Var, (pj2) obj2);
                liVar3.y = obj;
                return liVar3;
            case 19:
                li liVar4 = new li(19, rt0Var, (xq3) obj2);
                liVar4.y = obj;
                return liVar4;
            case 20:
                li liVar5 = new li(20, rt0Var, (b44) obj2);
                liVar5.y = obj;
                return liVar5;
            case 21:
                return new li((NativeResponse) this.y, (u46) obj2, rt0Var, 21);
            case 22:
                return new li((po4) this.y, (Exception) obj2, rt0Var, 22);
            case 23:
                return new li((so5) this.y, (kw5) obj2, rt0Var, 23);
            case 24:
                return new li((q06) this.y, (so5) obj2, rt0Var, 24);
            case 25:
                li liVar6 = new li(25, rt0Var, (Function2) obj2);
                liVar6.y = obj;
                return liVar6;
            case 26:
                li liVar7 = new li(26, rt0Var, (Set) obj2);
                liVar7.y = obj;
                return liVar7;
            case 27:
                return new li((VideoPlayer) this.y, (SubtitleTrack) obj2, rt0Var, 27);
            default:
                return new li((VideoPlayer) this.y, (AudioTrack) obj2, rt0Var, 28);
        }
    }

    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.x) {
            case 0:
                return ((li) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((li) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                return ((li) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                return ((li) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                return ((li) create((g15) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                return ((li) create((mz6) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((li) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((li) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                return ((li) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 9:
                return ((li) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 10:
                ((li) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
                return null;
            case 11:
                return ((li) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 12:
                return ((li) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 13:
                return ((li) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 14:
                return ((li) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 15:
                return ((li) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 16:
                return ((li) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 17:
                return ((li) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 18:
                return ((li) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 19:
                return ((li) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 20:
                ((li) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
                throw null;
            case 21:
                return ((li) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 22:
                return ((li) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 23:
                return ((li) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 24:
                return ((li) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 25:
                return ((li) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 26:
                return ((li) create((ii4) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 27:
                return ((li) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((li) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:138:0x030e */
    public final Object invokeSuspend(Object obj) throws Throwable {
        CodedException unexpectedException;
        CodedException codedException;
        Bundle bundle;
        View viewFindViewById;
        int i;
        ImageView.ScaleType scaleType;
        Uri url;
        wx1 wx1Var;
        ue2 ue2Var;
        Pair pair;
        wx1 wx1Var2;
        ue2 ue2Var2;
        Pair pair2;
        boolean z = true;
        z = true;
        boolean z2 = true;
        Object obj2 = null;
        switch (this.x) {
            case 0:
                tn2.C(obj);
                jn4 jn4Var = ((wi) this.y).f;
                if (jn4Var != null) {
                    jn4Var.d = (sn4) this.z;
                }
                return Unit.INSTANCE;
            case 1:
                tn2.C(obj);
                no noVar = (no) this.y;
                ArrayList<WeakReference> arrayList = noVar.z;
                AudioMixingMode audioMixingMode = (AudioMixingMode) this.z;
                for (WeakReference weakReference : arrayList) {
                    if (audioMixingMode == AudioMixingMode.DO_NOT_MIX) {
                        no.b(noVar, weakReference);
                    } else {
                        VideoPlayer videoPlayer = (VideoPlayer) weakReference.get();
                        if (videoPlayer != null) {
                            qj8.q(noVar.x.h, null, null, new lo(videoPlayer, null, 0), 3);
                        }
                    }
                }
                return Unit.INSTANCE;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                tn2.C(obj);
                bq bqVar = (bq) this.y;
                String str = (String) this.z;
                bqVar.c.remove(str);
                bqVar.q.remove(str);
                bqVar.m();
                return Unit.INSTANCE;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                tn2.C(obj);
                Map map = Collections.EMPTY_MAP;
                String str2 = (String) this.y;
                Uri uri = Uri.parse(str2);
                t78.o(uri, "The uri must be set.");
                f31 f31Var = new f31(uri, 0L, 1, null, map, 0L, -1L, null, 0);
                ConcurrentHashMap concurrentHashMap = rq.a;
                w21 w21VarM = ((t21) this.z).m();
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        w21VarM.e(f31Var);
                        byte[] bArr = new byte[8192];
                        Iterator it = ((rq0) ij6.S(new kh(w21VarM, z ? 1 : 0, bArr))).iterator();
                        while (it.hasNext()) {
                            byteArrayOutputStream.write(bArr, 0, ((Number) it.next()).intValue());
                        }
                        rq.a.put(str2, byteArrayOutputStream.toByteArray());
                        byteArrayOutputStream.close();
                        w21VarM.close();
                        return Unit.INSTANCE;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            qj8.f(byteArrayOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    w21VarM.close();
                    throw th3;
                }
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                tn2.C(obj);
                g15 g15Var = (g15) this.y;
                g15Var.getClass();
                return ((i1) this.z).invoke(g15Var.d());
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                tn2.C(obj);
                mz6 mz6Var = (mz6) this.y;
                return Boolean.valueOf((mz6Var instanceof b21) && mz6Var.a <= ((mz6) this.z).a);
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                xc0 xc0Var = (xc0) this.z;
                tn2.C(obj);
                try {
                    int i2 = hj7.g;
                    nr1 nr1Var = (nr1) this.y;
                    UpdatesDatabase updatesDatabase = nr1Var.i;
                    bo7 bo7Var = nr1Var.b;
                    updatesDatabase.getClass();
                    JSONObject jSONObjectR = hj7.r(m93.EXTRA_PARAMS, updatesDatabase, bo7Var);
                    k14 k14VarD = jSONObjectR != null ? hj7.d(jSONObjectR) : null;
                    if (k14VarD == null) {
                        bundle = new Bundle();
                    } else {
                        bundle = new Bundle();
                        for (Map.Entry entry : (l14) k14VarD.entrySet()) {
                            bundle.putString((String) entry.getKey(), (String) entry.getValue());
                        }
                    }
                    xc0Var.resumeWith(bundle);
                    break;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    if (e2 instanceof CodedException) {
                        codedException = (CodedException) e2;
                    } else {
                        if (e2 instanceof ok0) {
                            ok0 ok0Var = (ok0) e2;
                            unexpectedException = new CodedException("ERR_UNSPECIFIED_ANDROID_EXCEPTION", ok0Var.getMessage(), ok0Var.getCause());
                        } else {
                            unexpectedException = new UnexpectedException(e2);
                        }
                        codedException = unexpectedException;
                    }
                    xc0Var.resumeWith(new z46(codedException));
                }
                return Unit.INSTANCE;
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                String str3 = (String) this.z;
                tn2.C(obj);
                try {
                    Drawable drawable = (Drawable) ((n26) a.c((ReactApplicationContext) this.y).d(Drawable.class).z(new go2(str3)).h()).A(Integer.MIN_VALUE, Integer.MIN_VALUE).get();
                    drawable.getClass();
                    return new Image(drawable);
                } catch (Exception e3) {
                    Log.d("ExpoImage", "readFromCacheAsync failed for key \"" + str3 + "\"", e3);
                    return null;
                }
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                tn2.C(obj);
                return ((n26) ((n26) a.c((Context) this.y).h().z((ho2) this.z).d(qi1.c)).n(jr1.b)).A(Integer.MIN_VALUE, Integer.MIN_VALUE).get();
            case 9:
                tn2.C(obj);
                return ((Function1) this.y).invoke(t73.L((Drawable) ((SharedRef) ((Image) this.z)).z, 0, 0, 7));
            case 10:
                tn2.C(obj);
                d62 d62Var = (d62) this.y;
                DownloadOptionsLegacy downloadOptionsLegacy = d62Var.a;
                qv5 qv5Var = d62Var.b;
                File file = d62Var.c;
                boolean z3 = d62Var.d;
                cd5 cd5Var = d62Var.e;
                try {
                    m46 m46VarE = qv5Var.e();
                    o46 o46Var = m46VarE.D;
                    o46Var.getClass();
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(o46Var.e());
                    FileOutputStream fileOutputStream = new FileOutputStream(file, z3);
                    byte[] bArr2 = new byte[1024];
                    while (true) {
                        int i3 = bufferedInputStream.read(bArr2);
                        if (i3 == -1) {
                            Bundle bundle2 = new Bundle();
                            n62 n62Var = (n62) this.z;
                            bundle2.putString("uri", Uri.fromFile(file).toString());
                            bundle2.putInt("status", m46VarE.A);
                            bundle2.putBundle("headers", n62.g(n62Var, m46VarE.C));
                            boolean md5 = downloadOptionsLegacy.getMd5();
                            Boolean boolValueOf = Boolean.valueOf(md5);
                            if (!md5) {
                                boolValueOf = null;
                            }
                            if (boolValueOf != null) {
                                bundle2.putString("md5", n62.f(n62Var, file));
                            }
                            m46VarE.close();
                            cd5Var.resolve(bundle2);
                            break;
                        } else {
                            fileOutputStream.write(bArr2, 0, i3);
                        }
                        return null;
                    }
                } catch (Exception e4) {
                    if (qv5Var.M) {
                        cd5Var.resolve(null);
                        return null;
                    }
                    String message = e4.getMessage();
                    if (message != null) {
                        t78.b(Log.e(o62.a, message));
                    }
                    cd5Var.reject(o62.a, e4.getMessage(), e4);
                }
                break;
            case 11:
                tn2.C(obj);
                return ((FileSystemFile) this.y).T0((String) this.z);
            case 12:
                tn2.C(obj);
                ((FileSystemFileHandle) this.y).write((byte[]) this.z);
                return Unit.INSTANCE;
            case 13:
                tn2.C(obj);
                ((VideoPlayer) this.y).F.n.a((z92) this.z);
                return Unit.INSTANCE;
            case 14:
                li2 li2Var = (li2) this.z;
                FrameTimingsObserver frameTimingsObserver = (FrameTimingsObserver) this.y;
                tn2.C(obj);
                try {
                    FrameTimingsObserver.access$emitFrameEvent(frameTimingsObserver, li2Var.b, li2Var.c, li2Var.d, li2Var.e, FrameTimingsObserver.access$encodeScreenshot(frameTimingsObserver, li2Var.a), li2Var.f);
                    li2Var.a.recycle();
                    FrameTimingsObserver.access$getEncodingInProgress$p(frameTimingsObserver).set(false);
                    li2 li2Var2 = (li2) FrameTimingsObserver.access$getLastFrameBuffer$p(frameTimingsObserver).getAndSet(null);
                    if (li2Var2 != null) {
                        try {
                            FrameTimingsObserver.access$emitFrameEvent(frameTimingsObserver, li2Var2.b, li2Var2.c, li2Var2.d, li2Var2.e, FrameTimingsObserver.access$encodeScreenshot(frameTimingsObserver, li2Var2.a), li2Var2.f);
                        } finally {
                            li2Var2.a.recycle();
                        }
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th4) {
                    li2Var.a.recycle();
                    throw th4;
                }
            case 15:
                tn2.C(obj);
                ((wq6) ((ExpoImageViewWrapper) this.y).getOnError$expo_image_release()).d(new ImageErrorEvent((String) this.z));
                return Unit.INSTANCE;
            case 16:
                tn2.C(obj);
                Activity currentActivity = ReactContextExtensionsKt.getCurrentActivity((HapticsModule) this.y);
                if (currentActivity != null && (viewFindViewById = currentActivity.findViewById(R.id.content)) != null) {
                    viewFindViewById.performHapticFeedback(tq2.a((tq2) this.z));
                }
                return Unit.INSTANCE;
            case 17:
                mt7 mt7Var = (mt7) this.z;
                tn2.C(obj);
                int i4 = Build.VERSION.SDK_INT;
                HapticsModule hapticsModule = (HapticsModule) this.y;
                if (i4 >= 26) {
                    b02.w(HapticsModule.access$getVibrator(hapticsModule), b02.f(mt7Var.a, mt7Var.b));
                } else {
                    HapticsModule.access$getVibrator(hapticsModule).vibrate(mt7Var.c, -1);
                }
                return Unit.INSTANCE;
            case 18:
                tn2.C(obj);
                fv0 fv0VarA = ((nv0) this.y).a();
                pj2 pj2Var = (pj2) this.z;
                try {
                    ia7 ia7Var = new ia7();
                    wb3 wb3Var = (wb3) fv0VarA.get(so4.G);
                    if (wb3Var == null) {
                        throw new IllegalStateException(("Current context doesn't contain Job in it: " + fv0VarA).toString());
                    }
                    ia7Var.F = qx4.G(wb3Var, true, ia7Var);
                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = ia7.G;
                    try {
                        do {
                            i = atomicIntegerFieldUpdater.get(ia7Var);
                            if (i != 0) {
                                if (i != 2 && i != 3) {
                                    ia7.u(i);
                                    throw null;
                                }
                            }
                            try {
                                return pj2Var.invoke();
                            } finally {
                                ia7Var.t();
                            }
                        } while (!atomicIntegerFieldUpdater.compareAndSet(ia7Var, i, 0));
                        return pj2Var.invoke();
                    } finally {
                        ia7Var.t();
                    }
                } catch (InterruptedException e5) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e5);
                }
            case 19:
                tn2.C(obj);
                nv0 nv0Var = (nv0) this.y;
                xq3 xq3Var = (xq3) this.z;
                ir3 ir3Var = xq3Var.x;
                if (ir3Var.d.compareTo(vq3.y) >= 0) {
                    ir3Var.a(xq3Var);
                } else {
                    qx4.d(nv0Var.a(), null);
                }
                return Unit.INSTANCE;
            case 20:
                tn2.C(obj);
                throw null;
            case 21:
                tn2.C(obj);
                ml0.p0(((NativeResponse) this.y).C, new i1(16, (u46) this.z));
                return Unit.INSTANCE;
            case 22:
                tn2.C(obj);
                po4 po4Var = (po4) this.y;
                try {
                    k82.H(new File(po4Var.a.getFilesDir(), "expo-error.log"), ((Exception) this.z).toString(), qf0.a);
                    break;
                } catch (Exception e6) {
                    ax5 ax5Var = po4Var.b;
                    ho7 ho7Var = ho7.y;
                    ax5Var.getClass();
                    ax5Var.b("Failed to write fatal error to log", e6, ho7Var, null);
                }
                return Unit.INSTANCE;
            case 23:
                tn2.C(obj);
                so5 so5Var = (so5) this.y;
                WeakReference weakReference2 = ((kw5) this.z).B;
                Activity activity = weakReference2 != null ? (Activity) weakReference2.get() : null;
                ReactHostImpl reactHostImpl = (ReactHostImpl) so5Var;
                if (((LifecycleState) reactHostImpl.o.z) != LifecycleState.z && activity != null) {
                    reactHostImpl.h(activity);
                }
                o77 o77Var = o77.g;
                ra4.p(new k60(reactHostImpl, 7, "Restart from RecreateReactContextProcedure"), reactHostImpl.d);
                return Unit.INSTANCE;
            case 24:
                tn2.C(obj);
                q06 q06Var = (q06) this.y;
                WeakReference weakReference3 = q06Var.B;
                w06 w06Var = q06Var.L;
                Activity activity2 = null;
                if (w06Var != null) {
                    Activity activity3 = weakReference3 != null ? (Activity) weakReference3.get() : null;
                    if (!w06Var.c) {
                        ReactMarker.addListener(w06Var.e);
                        if (activity3 == null) {
                            activity3 = null;
                        }
                        if (activity3 != null) {
                            u06 u06VarQ = w06Var.a;
                            if (u06VarQ == null) {
                                u06VarQ = vv.q(null);
                            }
                            z06 z06Var = new z06(activity3);
                            boolean z4 = u06VarQ.d;
                            z06Var.y = u06VarQ;
                            z06Var.removeAllViews();
                            ReloadScreenImageSource reloadScreenImageSource = u06VarQ.b;
                            if (reloadScreenImageSource == null || !z4) {
                                z06Var.setBackgroundColor(u06VarQ.a);
                            } else {
                                z06Var.setBackgroundColor(0);
                            }
                            if (reloadScreenImageSource != null) {
                                ImageView imageView = new ImageView(z06Var.getContext());
                                int i5 = y06.a[u06VarQ.c.ordinal()];
                                if (i5 == 1) {
                                    scaleType = ImageView.ScaleType.FIT_CENTER;
                                } else if (i5 == 2) {
                                    scaleType = ImageView.ScaleType.CENTER_CROP;
                                } else if (i5 == 3) {
                                    scaleType = ImageView.ScaleType.CENTER;
                                } else {
                                    if (i5 != 4) {
                                        c82.b();
                                        return null;
                                    }
                                    scaleType = ImageView.ScaleType.FIT_XY;
                                }
                                imageView.setScaleType(scaleType);
                                if (z4 || reloadScreenImageSource.getWidth() == null || reloadScreenImageSource.getHeight() == null || reloadScreenImageSource.getWidth().doubleValue() <= 0.0d || reloadScreenImageSource.getHeight().doubleValue() <= 0.0d) {
                                    imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                                } else {
                                    Double scale = reloadScreenImageSource.getScale();
                                    double dDoubleValue = scale != null ? scale.doubleValue() : 1.0d;
                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(z06Var.b((float) (reloadScreenImageSource.getWidth().doubleValue() * dDoubleValue)), z06Var.b((float) (reloadScreenImageSource.getHeight().doubleValue() * dDoubleValue)));
                                    layoutParams.gravity = 17;
                                    imageView.setLayoutParams(layoutParams);
                                }
                                z06Var.x = imageView;
                                z06Var.addView(imageView);
                                ImageView imageView2 = z06Var.x;
                                if (imageView2 == null || (url = reloadScreenImageSource.getUrl()) == null) {
                                    activity2 = null;
                                } else {
                                    activity2 = null;
                                    qj8.q(z06Var.z, null, null, new xl(url, z06Var, imageView2, null, 14), 3);
                                }
                            } else {
                                activity2 = null;
                            }
                            pu6 pu6Var = u06VarQ.f;
                            if (pu6Var.a) {
                                ProgressBar progressBar = new ProgressBar(z06Var.getContext());
                                progressBar.setIndeterminate(true);
                                int iB = z06Var.b(pu6Var.c.getSize());
                                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iB, iB);
                                layoutParams2.gravity = 17;
                                progressBar.setLayoutParams(layoutParams2);
                                Drawable indeterminateDrawable = progressBar.getIndeterminateDrawable();
                                if (indeterminateDrawable != null) {
                                    indeterminateDrawable.setTint(pu6Var.b);
                                }
                                z06Var.addView(progressBar);
                            }
                            ViewGroup viewGroup = (ViewGroup) activity3.findViewById(R.id.content);
                            if (viewGroup != null) {
                                viewGroup.addView(z06Var, new ViewGroup.LayoutParams(-1, -1));
                            }
                            w06Var.b = new WeakReference(z06Var);
                            w06Var.c = true;
                        }
                    }
                }
                so5 so5Var2 = (so5) this.z;
                if (weakReference3 != null) {
                    activity2 = (Activity) weakReference3.get();
                }
                so5Var2.getClass();
                ReactHostImpl reactHostImpl2 = (ReactHostImpl) so5Var2;
                if (((LifecycleState) reactHostImpl2.o.z) != LifecycleState.z && activity2 != null) {
                    reactHostImpl2.h(activity2);
                }
                o77 o77Var2 = o77.g;
                ra4.p(new k60(reactHostImpl2, 7, "Restart from RelaunchProcedure"), reactHostImpl2.d);
                return Unit.INSTANCE;
            case 25:
                tn2.C(obj);
                fv0 fv0VarA2 = ((nv0) this.y).a();
                uo4 uo4Var = uo4.A;
                dv0 dv0Var = fv0VarA2.get(uo4Var);
                dv0Var.getClass();
                hv0 hv0Var = (hv0) dv0Var;
                zm0 zm0VarA = ua1.a();
                qv0 qv0Var = qv0.A;
                xl xlVar = new xl(zm0VarA, (Function2) this.z, null, 15);
                fv0 fv0VarK = t73.k(ar1.x, hv0Var, true);
                ra1 ra1Var = xj1.a;
                if (fv0VarK != ra1Var && fv0VarK.get(uo4Var) == null) {
                    fv0VarK = fv0VarK.plus(ra1Var);
                }
                k1 ny6Var = new ny6(fv0VarK, true);
                ny6Var.h0(qv0Var, ny6Var, xlVar);
                while (!zm0VarA.L()) {
                    try {
                        return qj8.y(hv0Var, new z7(13, null, zm0VarA));
                    } catch (InterruptedException unused) {
                    }
                }
                return zm0VarA.y();
            case 26:
                tn2.C(obj);
                Set setKeySet = ((ii4) this.y).a().keySet();
                ArrayList arrayList2 = new ArrayList(il0.j0(setKeySet, 10));
                Iterator it2 = setKeySet.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((da5) it2.next()).a);
                }
                Set set = (Set) this.z;
                if (set != wn6.a) {
                    if (set == null || !set.isEmpty()) {
                        Iterator it3 = set.iterator();
                        while (it3.hasNext()) {
                            if (!arrayList2.contains((String) it3.next())) {
                            }
                        }
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                }
                return Boolean.valueOf(z2);
            case 27:
                tn2.C(obj);
                zu7 zu7Var = ((VideoPlayer) this.y).D;
                SubtitleTrack subtitleTrack = (SubtitleTrack) this.z;
                LinkedHashMap linkedHashMap = zu7Var.z;
                VideoPlayer videoPlayer2 = (VideoPlayer) zu7Var.y.get();
                if (videoPlayer2 != null && (wx1Var = videoPlayer2.F) != null) {
                    vd7 vd7VarG0 = wx1Var.G0();
                    vd7VarG0.getClass();
                    if (zu7Var.B != null) {
                        vb1 vb1Var = new vb1((wb1) vd7VarG0);
                        vb1Var.d(3);
                        vd7VarG0 = vb1Var.b();
                    }
                    if (subtitleTrack == null) {
                        wx1Var.J(vd7VarG0);
                        zu7Var.z(false);
                        zu7Var.B = null;
                    } else {
                        for (Object obj3 : linkedHashMap.keySet()) {
                            if (t73.d(((ue2) obj3).a, subtitleTrack.getId())) {
                                obj2 = obj3;
                                ue2Var = (ue2) obj2;
                                if (ue2Var != null && (pair = (Pair) linkedHashMap.get(ue2Var)) != null) {
                                    rd7 rd7Var = new rd7((md7) pair.x, ((Number) pair.y).intValue());
                                    wx1Var.J(vd7VarG0.a().a(rd7Var).b());
                                    zu7Var.z(true);
                                    zu7Var.B = rd7Var;
                                }
                            }
                        }
                        ue2Var = (ue2) obj2;
                        if (ue2Var != null) {
                            rd7 rd7Var2 = new rd7((md7) pair.x, ((Number) pair.y).intValue());
                            wx1Var.J(vd7VarG0.a().a(rd7Var2).b());
                            zu7Var.z(true);
                            zu7Var.B = rd7Var2;
                        }
                    }
                }
                return Unit.INSTANCE;
            default:
                tn2.C(obj);
                zu7 zu7Var2 = ((VideoPlayer) this.y).E;
                AudioTrack audioTrack = (AudioTrack) this.z;
                LinkedHashMap linkedHashMap2 = zu7Var2.z;
                VideoPlayer videoPlayer3 = (VideoPlayer) zu7Var2.y.get();
                if (videoPlayer3 != null && (wx1Var2 = videoPlayer3.F) != null) {
                    vd7 vd7VarG1 = wx1Var2.G0();
                    vd7VarG1.getClass();
                    if (zu7Var2.B != null) {
                        vb1 vb1Var2 = new vb1((wb1) vd7VarG1);
                        vb1Var2.d(1);
                        vd7VarG1 = vb1Var2.b();
                    }
                    if (audioTrack == null) {
                        wx1Var2.J(vd7VarG1);
                        zu7Var2.y(false);
                        zu7Var2.B = null;
                    } else {
                        for (Object obj4 : linkedHashMap2.keySet()) {
                            if (t73.d(((ue2) obj4).a, audioTrack.getId())) {
                                obj2 = obj4;
                                ue2Var2 = (ue2) obj2;
                                if (ue2Var2 != null && (pair2 = (Pair) linkedHashMap2.get(ue2Var2)) != null) {
                                    rd7 rd7Var3 = new rd7((md7) pair2.x, ((Number) pair2.y).intValue());
                                    wx1Var2.J(vd7VarG1.a().a(rd7Var3).b());
                                    zu7Var2.y(true);
                                    zu7Var2.B = rd7Var3;
                                }
                            }
                        }
                        ue2Var2 = (ue2) obj2;
                        if (ue2Var2 != null) {
                            rd7 rd7Var4 = new rd7((md7) pair2.x, ((Number) pair2.y).intValue());
                            wx1Var2.J(vd7VarG1.a().a(rd7Var4).b());
                            zu7Var2.y(true);
                            zu7Var2.B = rd7Var4;
                        }
                    }
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public li(rt0 rt0Var, i1 i1Var) {
        super(2, rt0Var);
        this.x = 4;
        this.z = i1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ li(int i, rt0 rt0Var, Object obj) {
        super(2, rt0Var);
        this.x = i;
        this.z = obj;
    }
}
