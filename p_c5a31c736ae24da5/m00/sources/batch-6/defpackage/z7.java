package defpackage;

import android.graphics.Bitmap;
import android.os.OperationCanceledException;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.work.CoroutineWorker;
import expo.modules.appmetrics.storage.SessionSharedObject;
import expo.modules.audio.BaseAudioPlayer;
import expo.modules.audio.InterruptionMode;
import expo.modules.filesystem.FileSystemWatcher;
import expo.modules.filesystem.WatchEventPayload;
import expo.modules.filesystem.WatchEventType;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.sharedobjects.SharedRef;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z7 extends i47 implements Function2 {
    public final /* synthetic */ int x;
    public int y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z7(int i, bq bqVar, rt0 rt0Var) {
        super(2, rt0Var);
        this.x = 1;
        this.z = bqVar;
        this.y = i;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        int i = this.x;
        Object obj2 = this.z;
        switch (i) {
            case 0:
                return new z7(0, rt0Var, (b8) obj2);
            case 1:
                return new z7(this.y, (bq) obj2, rt0Var);
            case 2:
                return new z7(2, rt0Var, (fr) obj2);
            case 3:
                return new z7(3, rt0Var, (CoroutineWorker) obj2);
            case 4:
                return new z7(4, rt0Var, (hi1) obj2);
            case 5:
                return new z7(5, rt0Var, (nr1) obj2);
            case 6:
                return new z7(6, rt0Var, (FileSystemWatcher) obj2);
            case 7:
                return new z7(7, rt0Var, (bc2) obj2);
            case 8:
                return new z7(8, rt0Var, (Function1) obj2);
            case 9:
                return new z7(9, rt0Var, (t83) obj2);
            case 10:
                return new z7(10, rt0Var, (ga3) obj2);
            case 11:
                return new z7(11, rt0Var, (t58) obj2);
            case 12:
                return new z7(12, rt0Var, (z34) obj2);
            case 13:
                return new z7(13, rt0Var, (zm0) obj2);
            default:
                return new z7(14, rt0Var, (SessionSharedObject) obj2);
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        nv0 nv0Var = (nv0) obj;
        rt0 rt0Var = (rt0) obj2;
        switch (this.x) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            case 12:
                break;
            case 13:
                break;
        }
        return ((z7) create(nv0Var, rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:224:0x03a6 */
    public final Object invokeSuspend(Object obj) throws y12 {
        nt0 nt0Var;
        Object objF;
        LinkedHashMap linkedHashMap;
        List listB1;
        p72 p72Var;
        boolean z;
        Object objInvoke;
        Object objK;
        CodedException unexpectedException;
        CodedException codedException;
        Object objInvoke2;
        gj gjVar;
        Map map;
        gj gjVar2;
        gj gjVar3;
        switch (this.x) {
            case 0:
                ov0 ov0Var = ov0.x;
                int i = this.y;
                if (i == 0) {
                    tn2.C(obj);
                    b8 b8Var = (b8) this.z;
                    this.y = 1;
                    xc0 xc0Var = new xc0(1, ej2.u(this));
                    xc0Var.u();
                    y7 y7Var = new y7(xc0Var, b8Var, b8Var);
                    b8Var.z.f(y7Var);
                    xc0Var.w(new l4(b8Var, 2, y7Var));
                    if (xc0Var.s() == ov0Var) {
                        return ov0Var;
                    }
                } else {
                    if (i != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                return Unit.INSTANCE;
            case 1:
                tn2.C(obj);
                bq bqVar = (bq) this.z;
                if (!bqVar.n) {
                    return Unit.INSTANCE;
                }
                int i2 = this.y;
                if (i2 != -3) {
                    if (i2 == -2) {
                        bqVar.h = false;
                        on1 on1Var = new on1(bqVar.g());
                        while (on1Var.hasNext()) {
                            BaseAudioPlayer baseAudioPlayer = (BaseAudioPlayer) ((r45) on1Var.next());
                            if (baseAudioPlayer.G0()) {
                                baseAudioPlayer.E = true;
                                baseAudioPlayer.L0();
                            }
                        }
                    } else if (i2 == -1) {
                        bqVar.l();
                        on1 on1Var2 = new on1(bqVar.g());
                        while (on1Var2.hasNext()) {
                            r45 r45Var = (r45) on1Var2.next();
                            ((BaseAudioPlayer) r45Var).E = false;
                            ((BaseAudioPlayer) r45Var).L0();
                        }
                    } else if (i2 == 1) {
                        bqVar.h = true;
                        if (bqVar.p) {
                            List<r45> listW = ij6.W(new a92(bqVar.g(), true, new ul(3, bqVar)));
                            bqVar.p = false;
                            bqVar.l();
                            on1 on1Var3 = new on1(bqVar.g());
                            while (on1Var3.hasNext()) {
                                r45 r45Var2 = (r45) on1Var3.next();
                                r45.p(r45Var2, new Float(((BaseAudioPlayer) r45Var2).G));
                            }
                            if (listW.isEmpty() && bqVar.q.isEmpty()) {
                                return Unit.INSTANCE;
                            }
                            if (!bqVar.g || !bqVar.p()) {
                                for (r45 r45Var3 : listW) {
                                    ((BaseAudioPlayer) r45Var3).E = false;
                                    ((BaseAudioPlayer) r45Var3).L0();
                                }
                                return Unit.INSTANCE;
                            }
                            int iOrdinal = bqVar.n().ordinal();
                            if (iOrdinal == 0) {
                                bq.d(bqVar, listW);
                            } else if (iOrdinal == 1) {
                                for (r45 r45Var4 : listW) {
                                    ((BaseAudioPlayer) r45Var4).E = true;
                                    ((BaseAudioPlayer) r45Var4).L0();
                                }
                            } else if (iOrdinal != 2) {
                                if (iOrdinal != 3) {
                                    c82.b();
                                    return null;
                                }
                                bq.d(bqVar, listW);
                            } else {
                                for (r45 r45Var5 : listW) {
                                    ((BaseAudioPlayer) r45Var5).E = false;
                                    ((BaseAudioPlayer) r45Var5).L0();
                                }
                            }
                            return Unit.INSTANCE;
                        }
                        if (!bqVar.g || !bqVar.p()) {
                            return Unit.INSTANCE;
                        }
                        on1 on1Var4 = new on1(bqVar.g());
                        while (on1Var4.hasNext()) {
                            r45 r45Var6 = (r45) on1Var4.next();
                            r45.p(r45Var6, new Float(((BaseAudioPlayer) r45Var6).G));
                            BaseAudioPlayer baseAudioPlayer2 = (BaseAudioPlayer) r45Var6;
                            if (baseAudioPlayer2.E) {
                                baseAudioPlayer2.E = false;
                                ((wx1) ((ExoPlayer) ((SharedRef) baseAudioPlayer2).z)).S(true);
                            }
                        }
                    }
                } else if (bqVar.i == InterruptionMode.DUCK_OTHERS) {
                    on1 on1Var5 = new on1(bqVar.g());
                    while (on1Var5.hasNext()) {
                        r45 r45Var7 = (r45) on1Var5.next();
                        Float f = new Float(((BaseAudioPlayer) r45Var7).G * 0.5f);
                        BaseAudioPlayer baseAudioPlayer3 = (BaseAudioPlayer) r45Var7;
                        mh mhVarU0 = baseAudioPlayer3.u0();
                        if (mhVarU0 != null && (nt0Var = mhVarU0.h) != null) {
                            qj8.q(nt0Var, null, null, new cz1(f, baseAudioPlayer3, false, null), 3);
                        }
                    }
                } else {
                    bqVar.h = false;
                    on1 on1Var6 = new on1(bqVar.g());
                    while (on1Var6.hasNext()) {
                        BaseAudioPlayer baseAudioPlayer4 = (BaseAudioPlayer) ((r45) on1Var6.next());
                        if (baseAudioPlayer4.G0()) {
                            baseAudioPlayer4.E = true;
                            baseAudioPlayer4.L0();
                        }
                    }
                }
                return Unit.INSTANCE;
            case 2:
                fr frVar = (fr) this.z;
                ov0 ov0Var2 = ov0.x;
                int i3 = this.y;
                if (i3 == 0) {
                    tn2.C(obj);
                    this.y = 1;
                    if (ek8.m(5000L, this) == ov0Var2) {
                        return ov0Var2;
                    }
                } else {
                    if (i3 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                rt0 rt0VarJ = frVar.j();
                if (rt0VarJ == null) {
                    return Unit.INSTANCE;
                }
                ((dc6) rt0VarJ).resumeWith(new z46(new gr("The recording service connection has failed to connect with the recording service within 5000ms", 0)));
                frVar.g();
                return Unit.INSTANCE;
            case 3:
                CoroutineWorker coroutineWorker = (CoroutineWorker) this.z;
                ol6 ol6Var = coroutineWorker.C;
                ov0 ov0Var3 = ov0.x;
                int i4 = this.y;
                try {
                    if (i4 == 0) {
                        tn2.C(obj);
                        this.y = 1;
                        objF = coroutineWorker.f(this);
                        if (objF == ov0Var3) {
                            return ov0Var3;
                        }
                    } else {
                        if (i4 != 1) {
                            a66.m("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        tn2.C(obj);
                        objF = obj;
                    }
                    ol6Var.i((it3) objF);
                    break;
                } catch (Throwable th) {
                    ol6Var.j(th);
                }
                return Unit.INSTANCE;
            case 4:
                ov0 ov0Var4 = ov0.x;
                int i5 = this.y;
                if (i5 == 0) {
                    tn2.C(obj);
                    zm0 zm0Var = ((hi1) this.z).l;
                    this.y = 1;
                    if (zm0Var.m(this) == ov0Var4) {
                        return ov0Var4;
                    }
                } else {
                    if (i5 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                return Unit.INSTANCE;
            case 5:
                ov0 ov0Var5 = ov0.x;
                int i6 = this.y;
                if (i6 == 0) {
                    tn2.C(obj);
                    zm0 zm0Var2 = ((nr1) this.z).j;
                    this.y = 1;
                    if (zm0Var2.m(this) == ov0Var5) {
                        return ov0Var5;
                    }
                } else {
                    if (i6 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                return Unit.INSTANCE;
            case 6:
                ov0 ov0Var6 = ov0.x;
                int i7 = this.y;
                if (i7 == 0) {
                    tn2.C(obj);
                    long jD = yn1.d(((FileSystemWatcher) this.z).C);
                    this.y = 1;
                    if (ek8.m(jD, this) == ov0Var6) {
                        return ov0Var6;
                    }
                } else {
                    if (i7 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                FileSystemWatcher fileSystemWatcher = (FileSystemWatcher) this.z;
                synchronized (fileSystemWatcher.E) {
                    try {
                        LinkedHashMap linkedHashMap2 = fileSystemWatcher.H;
                        linkedHashMap = new LinkedHashMap(y14.Q(linkedHashMap2.size()));
                        for (Object obj2 : linkedHashMap2.entrySet()) {
                            linkedHashMap.put(((Map.Entry) obj2).getKey(), gl0.b1((Iterable) ((Map.Entry) obj2).getValue()));
                        }
                        listB1 = gl0.b1(fileSystemWatcher.I);
                        fileSystemWatcher.H.clear();
                        fileSystemWatcher.I.clear();
                        fileSystemWatcher.G = null;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                ArrayList<n72> arrayList = new ArrayList(linkedHashMap.size());
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    String str = (String) entry.getKey();
                    List list = (List) entry.getValue();
                    Iterator it = list.iterator();
                    int i8 = 0;
                    while (it.hasNext()) {
                        i8 |= ((o72) it.next()).a.a;
                    }
                    z = !list.isEmpty();
                    Iterator it2 = list.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                        }
                        if (((o72) it2.next()).b) {
                        }
                        break;
                        break;
                    }
                    break;
                    arrayList.add(new n72(str, i8, z));
                }
                ArrayList arrayList2 = new ArrayList();
                for (n72 n72Var : arrayList) {
                    String str2 = n72Var.a;
                    if (str2 == null) {
                        p72Var = null;
                    } else {
                        if (!u53.h(n72Var.b, 128)) {
                            str2 = null;
                        }
                        if (str2 != null) {
                            p72Var = new p72(str2, n72Var.c);
                        } else {
                            p72Var = null;
                        }
                    }
                    if (p72Var != null) {
                        arrayList2.add(p72Var);
                    }
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                int iMin = Math.min(listB1.size(), arrayList2.size());
                for (int i9 = 0; i9 < iMin; i9++) {
                    p72 p72Var2 = (p72) listB1.get(i9);
                    p72 p72Var3 = (p72) arrayList2.get(i9);
                    String str3 = p72Var2.a;
                    int iF0 = FileSystemWatcher.F0(str3, arrayList);
                    String str4 = p72Var3.a;
                    fileSystemWatcher.m0("change", new WatchEventPayload(WatchEventType.RENAMED, fileSystemWatcher.E0(str3), p72Var2.b, iF0 | FileSystemWatcher.F0(str4, arrayList), fileSystemWatcher.E0(str4), Boolean.valueOf(p72Var3.b)));
                    linkedHashSet.add(str3);
                    linkedHashSet2.add(str4);
                }
                for (n72 n72Var2 : arrayList) {
                    n72Var2.getClass();
                    String str5 = n72Var2.a;
                    if (str5 == null || (!linkedHashSet.contains(str5) && !linkedHashSet2.contains(str5))) {
                        int i10 = n72Var2.b;
                        ArrayList arrayList3 = new ArrayList();
                        if (u53.h(i10, 256)) {
                            arrayList3.add(WatchEventType.CREATED);
                        }
                        if (u53.h(i10, 2)) {
                            arrayList3.add(WatchEventType.MODIFIED);
                        }
                        if (u53.h(i10, 512)) {
                            arrayList3.add(WatchEventType.DELETED);
                        }
                        if (u53.h(i10, 64) || u53.h(i10, 128)) {
                            arrayList3.add(WatchEventType.RENAMED);
                        }
                        boolean zIsEmpty = arrayList3.isEmpty();
                        List listS = arrayList3;
                        if (zIsEmpty) {
                            listS = hl0.S(WatchEventType.MODIFIED);
                        }
                        Iterator it3 = listS.iterator();
                        while (it3.hasNext()) {
                            fileSystemWatcher.m0("change", new WatchEventPayload((WatchEventType) it3.next(), fileSystemWatcher.E0(str5), n72Var2.c, n72Var2.b, null, null));
                        }
                    }
                }
                return Unit.INSTANCE;
            case 7:
                ov0 ov0Var7 = ov0.x;
                int i11 = this.y;
                if (i11 == 0) {
                    tn2.C(obj);
                    bc2 bc2Var = (bc2) this.z;
                    this.y = 1;
                    Object objB = bc2Var.b(lp4.x, this);
                    if (objB != ov0Var7) {
                        objB = Unit.INSTANCE;
                    }
                    if (objB == ov0Var7) {
                        return ov0Var7;
                    }
                } else {
                    if (i11 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                return Unit.INSTANCE;
            case 8:
                ov0 ov0Var8 = ov0.x;
                int i12 = this.y;
                if (i12 == 0) {
                    tn2.C(obj);
                    Function1 function1 = (Function1) this.z;
                    this.y = 1;
                    objInvoke = function1.invoke(this);
                    if (objInvoke == ov0Var8) {
                        return ov0Var8;
                    }
                } else {
                    if (i12 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                    objInvoke = obj;
                }
                f13 f13Var = (f13) objInvoke;
                if (f13Var instanceof e13) {
                    return (e13) f13Var;
                }
                if (f13Var instanceof c13) {
                    throw new OperationCanceledException();
                }
                if (f13Var instanceof d13) {
                    throw new y12("Failed to parse PhotoPicker result", null);
                }
                c82.b();
                return null;
            case 9:
                ov0 ov0Var9 = ov0.x;
                int i13 = this.y;
                if (i13 == 0) {
                    tn2.C(obj);
                    t83 t83Var = (t83) this.z;
                    this.y = 1;
                    if (t83Var.a(this) == ov0Var9) {
                        return ov0Var9;
                    }
                } else {
                    if (i13 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                return Unit.INSTANCE;
            case 10:
                ov0 ov0Var10 = ov0.x;
                int i14 = this.y;
                if (i14 == 0) {
                    tn2.C(obj);
                    sb2 data = ((ga3) this.z).c.getData();
                    this.y = 1;
                    objK = yh7.k(data, this);
                    if (objK == ov0Var10) {
                        return ov0Var10;
                    }
                } else {
                    if (i14 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                    objK = obj;
                }
                ii4 ii4Var = (ii4) objK;
                return ii4Var != null ? ii4Var.a() : er1.x;
            case 11:
                Object z04Var = ov0.x;
                int i15 = this.y;
                try {
                    if (i15 == 0) {
                        tn2.C(obj);
                        Function1 function2 = (Function1) ((t58) this.z).z;
                        this.y = 1;
                        objInvoke2 = function2.invoke(this);
                        if (objInvoke2 != z04Var) {
                        }
                        return z04Var;
                    }
                    if (i15 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                    objInvoke2 = obj;
                    z04Var = new z04((Bitmap) objInvoke2, null);
                    break;
                } catch (Throwable th3) {
                    if (th3 instanceof CodedException) {
                        codedException = (CodedException) th3;
                    } else {
                        if (th3 instanceof ok0) {
                            ok0 ok0Var = (ok0) th3;
                            unexpectedException = new CodedException("ERR_UNSPECIFIED_ANDROID_EXCEPTION", ok0Var.getMessage(), ok0Var.getCause());
                        } else {
                            unexpectedException = new UnexpectedException(th3);
                        }
                        codedException = unexpectedException;
                    }
                    z04Var = new z04(null, codedException);
                }
                return z04Var;
            case 12:
                ov0 ov0Var11 = ov0.x;
                int i16 = this.y;
                if (i16 != 0) {
                    if (i16 == 1) {
                        tn2.C(obj);
                        return obj;
                    }
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tn2.C(obj);
                b44 b44Var = ((z34) this.z).a;
                this.y = 1;
                Object objC = b44Var.c(this);
                return objC == ov0Var11 ? ov0Var11 : objC;
            case 13:
                ov0 ov0Var12 = ov0.x;
                int i17 = this.y;
                if (i17 != 0) {
                    if (i17 == 1) {
                        tn2.C(obj);
                        return obj;
                    }
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tn2.C(obj);
                zm0 zm0Var3 = (zm0) this.z;
                this.y = 1;
                Object objM = zm0Var3.m(this);
                return objM == ov0Var12 ? ov0Var12 : objM;
            default:
                Object obj3 = ov0.x;
                int i18 = this.y;
                if (i18 == 0) {
                    tn2.C(obj);
                    SessionSharedObject sessionSharedObject = (SessionSharedObject) this.z;
                    sk6 sk6Var = sessionSharedObject.z;
                    String str6 = sessionSharedObject.D;
                    String str7 = sessionSharedObject.E;
                    fi fiVar = sessionSharedObject.C;
                    this.y = 1;
                    sk6Var.getClass();
                    String string = sk6Var.a.getSharedPreferences("dev.expo.app-metrics", 0).getString("environment", null);
                    ik6 ik6Var = new ik6(str6, str7, null, true, string == null ? null : string, fiVar != null ? fiVar.a : null, fiVar != null ? fiVar.b : null, fiVar != null ? fiVar.c : null, fiVar != null ? fiVar.d : null, (fiVar == null || (gjVar3 = fiVar.e) == null) ? null : gjVar3.a, (fiVar == null || (gjVar2 = fiVar.e) == null) ? null : gjVar2.b, (fiVar == null || (gjVar = fiVar.e) == null || (map = gjVar.c) == null) ? null : sc3.d.d(vl8.a(g17.a), map), fiVar != null ? fiVar.f : null, fiVar != null ? fiVar.h : null, fiVar != null ? fiVar.i : null, fiVar != null ? fiVar.j : null, fiVar != null ? fiVar.k : null, fiVar != null ? fiVar.l : null, fiVar != null ? fiVar.m : null, fiVar != null ? fiVar.n : null, fiVar != null ? fiVar.g : null);
                    mk6 mk6VarZ = sk6Var.b.z();
                    Object objY = g07.y(this, mk6VarZ.a, new sw0(mk6VarZ, 9, ik6Var), false, true);
                    if (objY != obj3) {
                        objY = Unit.INSTANCE;
                    }
                    if (objY != obj3) {
                        objY = Unit.INSTANCE;
                    }
                    if (objY == obj3) {
                        return obj3;
                    }
                } else {
                    if (i18 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z7(int i, rt0 rt0Var, Object obj) {
        super(2, rt0Var);
        this.x = i;
        this.z = obj;
    }
}
