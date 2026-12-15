package defpackage;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.util.Base64;
import expo.modules.imagemanipulator.ManipulateOptions;
import expo.modules.securestore.SecureStoreOptions;
import expo.modules.video.records.VideoThumbnailOptions;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t62 extends i47 implements Function2 {
    public final /* synthetic */ Object A;
    public /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ int x;
    public int y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t62(String str, ManipulateOptions manipulateOptions, Bitmap bitmap, int i, yx5 yx5Var, rt0 rt0Var) {
        super(2, rt0Var);
        this.x = 1;
        this.A = str;
        this.B = manipulateOptions;
        this.C = bitmap;
        this.y = i;
        this.z = yx5Var;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x007a */
    /* JADX WARN: Code duplicated, block: B:22:0x0086 */
    /* JADX WARN: Code duplicated, block: B:24:0x008e */
    /* JADX WARN: Code duplicated, block: B:26:0x0094 */
    /* JADX WARN: Code duplicated, block: B:29:0x00c1 */
    /* JADX WARN: Code duplicated, block: B:36:0x00fc */
    /* JADX WARN: Code duplicated, block: B:39:0x0109 */
    /* JADX WARN: Code duplicated, block: B:44:0x0114 */
    /* JADX WARN: Code duplicated, block: B:58:0x00dd */
    /* JADX WARN: Code duplicated, block: B:59:0x00d1 */
    /* JADX WARN: Code duplicated, block: B:60:0x00fb */
    /* JADX WARN: Code duplicated, block: B:7:0x0015 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00fc -> B:13:0x003d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: oOooOO00oo0 in pass: RegionMakerVisitor
        ooo0oOOo0o0Oo.oOooOO00oo0: Regions stack size limit reached
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o0o0oOO0O00O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:52)
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:9)
        */
    public static final java.lang.Object e(xi6 r16, nv0 r17, kotlin.jvm.functions.Function2 r18, ol7 r19, ol7 r20, tt0 r21) {
        /*
            Method dump skipped, instruction units count: 338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t62.e(xi6, nv0, kotlin.jvm.functions.Function2, ol7, ol7, tt0):java.lang.Object");
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        int i = this.x;
        Object obj2 = this.C;
        Object obj3 = this.A;
        switch (i) {
            case 0:
                t62 t62Var = new t62((yx5) obj3, (d72) obj2, rt0Var);
                t62Var.B = obj;
                return t62Var;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                return new t62((String) obj3, (ManipulateOptions) this.B, (Bitmap) obj2, this.y, (yx5) this.z, rt0Var);
            case 2:
                return new t62((ru3) obj3, (yx5) this.z, (mn7) this.B, (mn7) obj2, rt0Var);
            case 3:
                t62 t62Var2 = new t62((e66) this.z, (xc0) obj3, (c01) obj2, rt0Var, 3);
                t62Var2.B = obj;
                return t62Var2;
            case 4:
                return new t62((wh6) this.z, (String) obj3, (String) this.B, (SecureStoreOptions) obj2, rt0Var);
            case 5:
                t62 t62Var3 = new t62((ol7) this.z, (ol7) obj3, (Function2) obj2, rt0Var, 5);
                t62Var3.B = obj;
                return t62Var3;
            default:
                t62 t62Var4 = new t62((List) this.z, (su7) obj3, (VideoThumbnailOptions) obj2, rt0Var, 6);
                t62Var4.B = obj;
                return t62Var4;
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        switch (this.x) {
            case 0:
                return ((t62) create((nh) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                return ((t62) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 2:
                return ((t62) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 3:
                return ((t62) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 4:
                return ((t62) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 5:
                return ((t62) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((t62) create((MediaMetadataRetriever) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Object invokeSuspend(Object obj) throws IOException {
        Object obj2;
        yx5 yx5Var;
        ru3 ru3Var;
        Object objE;
        Object obj3;
        rt0 rt0Var;
        int i = this.x;
        ov0 ov0Var = ov0.x;
        Object obj4 = this.C;
        Object obj5 = this.A;
        switch (i) {
            case 0:
                nh nhVar = (nh) this.B;
                int i2 = this.y;
                if (i2 == 0) {
                    tn2.C(obj);
                    yx5 yx5Var2 = (yx5) obj5;
                    r21 r21Var = new r21((d72) obj4);
                    this.B = null;
                    this.z = yx5Var2;
                    this.y = 1;
                    Object objA = nhVar.a(r21Var, new p70(15), this);
                    if (objA == ov0Var) {
                        return ov0Var;
                    }
                    obj2 = objA;
                    yx5Var = yx5Var2;
                } else {
                    if (i2 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yx5Var = (yx5) this.z;
                    tn2.C(obj);
                    obj2 = obj;
                }
                yx5Var.x = obj2;
                return Unit.INSTANCE;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                tn2.C(obj);
                FileOutputStream fileOutputStream = new FileOutputStream((String) obj5);
                ManipulateOptions manipulateOptions = (ManipulateOptions) this.B;
                Bitmap bitmap = (Bitmap) obj4;
                int i3 = this.y;
                yx5 yx5Var3 = (yx5) this.z;
                try {
                    Bitmap.CompressFormat compressFormat = manipulateOptions.getFormat().getCompressFormat();
                    bitmap.compress(compressFormat, i3, fileOutputStream);
                    if (manipulateOptions.getBase64()) {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            bitmap.compress(compressFormat, i3, byteArrayOutputStream);
                            yx5Var3.x = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                            byteArrayOutputStream.close();
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                qj8.f(byteArrayOutputStream, th);
                                throw th2;
                            }
                        }
                    }
                    fileOutputStream.close();
                    return Unit.INSTANCE;
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        qj8.f(fileOutputStream, th3);
                        throw th4;
                    }
                }
            case 2:
                ru3 ru3Var2 = (ru3) obj5;
                int i4 = this.y;
                if (i4 == 0) {
                    tn2.C(obj);
                    ql qlVar = (ql) ((yx5) this.z).x;
                    File file = ru3Var2.e;
                    bo7 bo7Var = ru3Var2.b;
                    rn7 rn7VarD = ((mn7) this.B).d();
                    mn7 mn7Var = (mn7) obj4;
                    rn7 rn7VarD2 = mn7Var != null ? mn7Var.d() : null;
                    this.y = 1;
                    ru3Var = ru3Var2;
                    objE = ru3Var.e(qlVar, file, bo7Var, rn7VarD, rn7VarD2, this);
                    if (objE != ov0Var) {
                    }
                    return ov0Var;
                }
                if (i4 != 1) {
                    if (i4 == 2) {
                        tn2.C(obj);
                        return obj;
                    }
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tn2.C(obj);
                objE = obj;
                ru3Var = ru3Var2;
                a42 a42Var = (a42) objE;
                ql qlVar2 = a42Var.a;
                fu3 fu3Var = a42Var.b ? fu3.x : fu3.y;
                this.y = 2;
                Enum enumC = ru3Var.c(qlVar2, fu3Var, this);
                if (enumC != ov0Var) {
                    return enumC;
                }
                return ov0Var;
            case 3:
                int i5 = this.y;
                if (i5 == 0) {
                    tn2.C(obj);
                    dv0 dv0Var = ((nv0) this.B).a().get(uo4.A);
                    dv0Var.getClass();
                    hv0 hv0Var = (hv0) dv0Var;
                    e66 e66Var = (e66) this.z;
                    fv0 fv0VarPlus = hv0Var.plus(new ae7(hv0Var));
                    fv0 fv0VarPlus2 = fv0VarPlus.plus(new da7(fv0VarPlus, e66Var.i));
                    xc0 xc0Var = (xc0) obj5;
                    this.B = xc0Var;
                    this.y = 1;
                    Object objF = qj8.F(fv0VarPlus2, (c01) obj4, this);
                    if (objF == ov0Var) {
                        return ov0Var;
                    }
                    obj3 = objF;
                    rt0Var = xc0Var;
                } else {
                    if (i5 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    rt0Var = (rt0) this.B;
                    tn2.C(obj);
                    obj3 = obj;
                }
                rt0Var.resumeWith(obj3);
                return Unit.INSTANCE;
            case 4:
                int i6 = this.y;
                if (i6 == 0) {
                    tn2.C(obj);
                    this.y = 1;
                    if (((wh6) this.z).l((String) obj5, (String) this.B, (SecureStoreOptions) obj4, false, this) == ov0Var) {
                        return ov0Var;
                    }
                } else {
                    if (i6 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                return Unit.INSTANCE;
            case 5:
                ol7 ol7Var = (ol7) obj5;
                nv0 nv0Var = (nv0) this.B;
                int i7 = this.y;
                if (i7 != 0) {
                    if (i7 == 1) {
                        tn2.C(obj);
                        return Unit.INSTANCE;
                    }
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tn2.C(obj);
                if (!((ol7) this.z).isDirectory()) {
                    p70.s("Source must be directory");
                } else {
                    if (ol7Var.isDirectory()) {
                        int i8 = yi6.a;
                        ol7 ol7Var2 = (ol7) this.z;
                        this.B = null;
                        this.y = 1;
                        if (e(new xi6(4), nv0Var, (Function2) obj4, ol7Var2, ol7Var, this) == ov0Var) {
                            return ov0Var;
                        }
                        return Unit.INSTANCE;
                    }
                    p70.s("Dest must be directory");
                }
                return null;
            default:
                MediaMetadataRetriever mediaMetadataRetriever = (MediaMetadataRetriever) this.B;
                int i9 = this.y;
                if (i9 != 0) {
                    if (i9 == 1) {
                        tn2.C(obj);
                        return obj;
                    }
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tn2.C(obj);
                List list = (List) this.z;
                su7 su7Var = (su7) obj5;
                VideoThumbnailOptions videoThumbnailOptions = (VideoThumbnailOptions) obj4;
                ArrayList arrayList = new ArrayList(il0.j0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(qj8.b(su7Var.getAppContext().f, new lu7(mediaMetadataRetriever, ((yn1) it.next()).x, videoThumbnailOptions, null)));
                }
                this.B = null;
                this.y = 1;
                Object objF2 = zj4.f(arrayList, this);
                return objF2 == ov0Var ? ov0Var : objF2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t62(yx5 yx5Var, d72 d72Var, rt0 rt0Var) {
        super(2, rt0Var);
        this.x = 0;
        this.A = yx5Var;
        this.C = d72Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t62(wh6 wh6Var, String str, String str2, SecureStoreOptions secureStoreOptions, rt0 rt0Var) {
        super(2, rt0Var);
        this.x = 4;
        this.z = wh6Var;
        this.A = str;
        this.B = str2;
        this.C = secureStoreOptions;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t62(Object obj, Object obj2, Object obj3, rt0 rt0Var, int i) {
        super(2, rt0Var);
        this.x = i;
        this.z = obj;
        this.A = obj2;
        this.C = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t62(ru3 ru3Var, yx5 yx5Var, mn7 mn7Var, mn7 mn7Var2, rt0 rt0Var) {
        super(2, rt0Var);
        this.x = 2;
        this.A = ru3Var;
        this.z = yx5Var;
        this.B = mn7Var;
        this.C = mn7Var2;
    }
}
