package defpackage;

import expo.modules.appmetrics.storage.JsLogRecord;
import expo.modules.appmetrics.storage.JsMetric;
import expo.modules.appmetrics.storage.SessionMetricInput;
import expo.modules.appmetrics.storage.SessionSharedObject;
import expo.modules.filesystem.DownloadTaskOptions;
import expo.modules.filesystem.FileSystemDirectory;
import expo.modules.filesystem.FileSystemDownloadTask;
import expo.modules.filesystem.FileSystemFile;
import expo.modules.filesystem.FileSystemFileHandle;
import expo.modules.filesystem.FileSystemPath;
import expo.modules.filesystem.FileSystemUploadTask;
import expo.modules.filesystem.RelocationOptions;
import expo.modules.filesystem.UploadTaskOptions;
import expo.modules.updates.reloadscreen.ReloadScreenOptions;
import java.net.URI;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ui extends i47 implements dk2 {
    public final /* synthetic */ int x;
    public int y;
    public /* synthetic */ Object[] z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ui(int i) {
        super(3, null);
        this.x = i;
    }

    public final Object g(Object obj, Object obj2, Object obj3) {
        int i = 3;
        Object[] objArr = (Object[]) obj2;
        rt0 rt0Var = (rt0) obj3;
        switch (this.x) {
            case 0:
                ui uiVar = new ui(i, rt0Var, 0);
                uiVar.z = objArr;
                return uiVar.invokeSuspend(Unit.INSTANCE);
            case 1:
                ui uiVar2 = new ui(i, rt0Var, 1);
                uiVar2.z = objArr;
                return uiVar2.invokeSuspend(Unit.INSTANCE);
            case 2:
                ui uiVar3 = new ui(i, rt0Var, 2);
                uiVar3.z = objArr;
                return uiVar3.invokeSuspend(Unit.INSTANCE);
            case 3:
                ui uiVar4 = new ui(i, rt0Var, i);
                uiVar4.z = objArr;
                return uiVar4.invokeSuspend(Unit.INSTANCE);
            case 4:
                ui uiVar5 = new ui(i, rt0Var, 4);
                uiVar5.z = objArr;
                return uiVar5.invokeSuspend(Unit.INSTANCE);
            case 5:
                ui uiVar6 = new ui(i, rt0Var, 5);
                uiVar6.z = objArr;
                return uiVar6.invokeSuspend(Unit.INSTANCE);
            case 6:
                ui uiVar7 = new ui(i, rt0Var, 6);
                uiVar7.z = objArr;
                return uiVar7.invokeSuspend(Unit.INSTANCE);
            case 7:
                ui uiVar8 = new ui(i, rt0Var, 7);
                uiVar8.z = objArr;
                return uiVar8.invokeSuspend(Unit.INSTANCE);
            case 8:
                ui uiVar9 = new ui(i, rt0Var, 8);
                uiVar9.z = objArr;
                return uiVar9.invokeSuspend(Unit.INSTANCE);
            case 9:
                ui uiVar10 = new ui(i, rt0Var, 9);
                uiVar10.z = objArr;
                return uiVar10.invokeSuspend(Unit.INSTANCE);
            case 10:
                ui uiVar11 = new ui(i, rt0Var, 10);
                uiVar11.z = objArr;
                return uiVar11.invokeSuspend(Unit.INSTANCE);
            case 11:
                ui uiVar12 = new ui(i, rt0Var, 11);
                uiVar12.z = objArr;
                return uiVar12.invokeSuspend(Unit.INSTANCE);
            case 12:
                ui uiVar13 = new ui(i, rt0Var, 12);
                uiVar13.z = objArr;
                return uiVar13.invokeSuspend(Unit.INSTANCE);
            case 13:
                ui uiVar14 = new ui(i, rt0Var, 13);
                uiVar14.z = objArr;
                return uiVar14.invokeSuspend(Unit.INSTANCE);
            case 14:
                ui uiVar15 = new ui(i, rt0Var, 14);
                uiVar15.z = objArr;
                return uiVar15.invokeSuspend(Unit.INSTANCE);
            case 15:
                ui uiVar16 = new ui(i, rt0Var, 15);
                uiVar16.z = objArr;
                return uiVar16.invokeSuspend(Unit.INSTANCE);
            case 16:
                ui uiVar17 = new ui(i, rt0Var, 16);
                uiVar17.z = objArr;
                return uiVar17.invokeSuspend(Unit.INSTANCE);
            case 17:
                ui uiVar18 = new ui(i, rt0Var, 17);
                uiVar18.z = objArr;
                return uiVar18.invokeSuspend(Unit.INSTANCE);
            default:
                ui uiVar19 = new ui(i, rt0Var, 18);
                uiVar19.z = objArr;
                return uiVar19.invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Object invokeSuspend(Object obj) throws hl7, el1, o83 {
        Object objY;
        Object objY2;
        Object[] objArr;
        Object[] objArr2;
        Object[] objArr3;
        Object[] objArr4;
        xv0 xv0Var;
        Map headers;
        Map headers2;
        switch (this.x) {
            case 0:
                Object[] objArr5 = this.z;
                ov0 ov0Var = ov0.x;
                int i = this.y;
                if (i == 0) {
                    tn2.C(obj);
                    SessionSharedObject sessionSharedObject = (SessionSharedObject) objArr5[0];
                    List listS = hl0.S(((SessionMetricInput) objArr5[1]).toMetric(sessionSharedObject.D));
                    this.z = null;
                    this.y = 1;
                    if (sessionSharedObject.E0(listS, this) == ov0Var) {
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
                Object[] objArr6 = this.z;
                ov0 ov0Var2 = ov0.x;
                int i2 = this.y;
                if (i2 != 0) {
                    if (i2 == 1) {
                        tn2.C(obj);
                        return obj;
                    }
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tn2.C(obj);
                SessionSharedObject sessionSharedObject2 = (SessionSharedObject) objArr6[0];
                this.z = null;
                this.y = 1;
                Object objH0 = sessionSharedObject2.H0(this);
                return objH0 == ov0Var2 ? ov0Var2 : objH0;
            case 2:
                Object[] objArr7 = this.z;
                ov0 ov0Var3 = ov0.x;
                int i3 = this.y;
                if (i3 != 0) {
                    if (i3 == 1) {
                        tn2.C(obj);
                        return obj;
                    }
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tn2.C(obj);
                SessionSharedObject sessionSharedObject3 = (SessionSharedObject) objArr7[0];
                this.z = null;
                this.y = 1;
                Object objG0 = sessionSharedObject3.G0(this);
                return objG0 == ov0Var3 ? ov0Var3 : objG0;
            case 3:
                Object[] objArr8 = this.z;
                ov0 ov0Var4 = ov0.x;
                int i4 = this.y;
                if (i4 == 0) {
                    tn2.C(obj);
                    SessionSharedObject sessionSharedObject4 = (SessionSharedObject) objArr8[0];
                    this.z = null;
                    this.y = 1;
                    objY = g07.y(this, sessionSharedObject4.z.b.y().a, new tw0(sessionSharedObject4.D, 5), true, false);
                    if (objY == ov0Var4) {
                        return ov0Var4;
                    }
                } else {
                    if (i4 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                    objY = obj;
                }
                Iterable<zd4> iterable = (Iterable) objY;
                ArrayList arrayList = new ArrayList(il0.j0(iterable, 10));
                for (zd4 zd4Var : iterable) {
                    JsMetric.Companion.getClass();
                    zd4Var.getClass();
                    arrayList.add(new JsMetric(zd4Var.b, zd4Var.d, zd4Var.e, zd4Var.f, zd4Var.c, zd4Var.g, zd4Var.h, ve2.c(zd4Var.i)));
                }
                return arrayList;
            case 4:
                Object[] objArr9 = this.z;
                ov0 ov0Var5 = ov0.x;
                int i5 = this.y;
                if (i5 == 0) {
                    tn2.C(obj);
                    SessionSharedObject sessionSharedObject5 = (SessionSharedObject) objArr9[0];
                    this.z = null;
                    this.y = 1;
                    objY2 = g07.y(this, sessionSharedObject5.z.b.x().a, new tw0(sessionSharedObject5.D, 3), true, false);
                    if (objY2 == ov0Var5) {
                        return ov0Var5;
                    }
                } else {
                    if (i5 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                    objY2 = obj;
                }
                Iterable<ex3> iterable2 = (Iterable) objY2;
                ArrayList arrayList2 = new ArrayList(il0.j0(iterable2, 10));
                for (ex3 ex3Var : iterable2) {
                    JsLogRecord.Companion.getClass();
                    ex3Var.getClass();
                    arrayList2.add(new JsLogRecord(ex3Var.c, ex3Var.d, ex3Var.e, ex3Var.f, ve2.c(ex3Var.g)));
                }
                return arrayList2;
            case 5:
                Object[] objArr10 = this.z;
                ov0 ov0Var6 = ov0.x;
                int i6 = this.y;
                if (i6 != 0) {
                    if (i6 == 1) {
                        tn2.C(obj);
                        return obj;
                    }
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tn2.C(obj);
                FileSystemFile fileSystemFile = (FileSystemFile) objArr10[0];
                ra1 ra1Var = xj1.a;
                m91 m91Var = m91.x;
                p62 p62Var = new p62(fileSystemFile, null, 0);
                this.z = null;
                this.y = 1;
                Object objF = qj8.F(m91Var, p62Var, this);
                return objF == ov0Var6 ? ov0Var6 : objF;
            case 6:
                Object[] objArr11 = this.z;
                ov0 ov0Var7 = ov0.x;
                int i7 = this.y;
                if (i7 != 0) {
                    if (i7 == 1) {
                        tn2.C(obj);
                        return obj;
                    }
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tn2.C(obj);
                Object obj2 = objArr11[0];
                String str = (String) objArr11[1];
                ra1 ra1Var2 = xj1.a;
                m91 m91Var2 = m91.x;
                li liVar = new li((FileSystemFile) obj2, str, null, 11);
                this.z = null;
                this.y = 1;
                Object objF2 = qj8.F(m91Var2, liVar, this);
                return objF2 == ov0Var7 ? ov0Var7 : objF2;
            case 7:
                Object[] objArr12 = this.z;
                ov0 ov0Var8 = ov0.x;
                int i8 = this.y;
                if (i8 == 0) {
                    tn2.C(obj);
                    Object obj3 = objArr12[0];
                    Object obj4 = objArr12[1];
                    RelocationOptions relocationOptions = (RelocationOptions) objArr12[2];
                    FileSystemPath fileSystemPath = (FileSystemPath) obj4;
                    FileSystemFile fileSystemFile2 = (FileSystemFile) obj3;
                    if (relocationOptions == null) {
                        objArr = null;
                        relocationOptions = new RelocationOptions(false, 1, null);
                    } else {
                        objArr = null;
                    }
                    this.z = objArr;
                    this.y = 1;
                    if (fileSystemFile2.F0(fileSystemPath, relocationOptions, this) == ov0Var8) {
                        return ov0Var8;
                    }
                } else {
                    if (i8 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                return Unit.INSTANCE;
            case 8:
                Object[] objArr13 = this.z;
                ov0 ov0Var9 = ov0.x;
                int i9 = this.y;
                if (i9 == 0) {
                    tn2.C(obj);
                    Object obj5 = objArr13[0];
                    Object obj6 = objArr13[1];
                    RelocationOptions relocationOptions2 = (RelocationOptions) objArr13[2];
                    FileSystemPath fileSystemPath2 = (FileSystemPath) obj6;
                    FileSystemFile fileSystemFile3 = (FileSystemFile) obj5;
                    if (relocationOptions2 == null) {
                        objArr2 = null;
                        relocationOptions2 = new RelocationOptions(false, 1, null);
                    } else {
                        objArr2 = null;
                    }
                    this.z = objArr2;
                    this.y = 1;
                    if (fileSystemFile3.K0(fileSystemPath2, relocationOptions2, this) == ov0Var9) {
                        return ov0Var9;
                    }
                } else {
                    if (i9 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                return Unit.INSTANCE;
            case 9:
                Object[] objArr14 = this.z;
                ov0 ov0Var10 = ov0.x;
                int i10 = this.y;
                if (i10 != 0) {
                    if (i10 == 1) {
                        tn2.C(obj);
                        return obj;
                    }
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tn2.C(obj);
                FileSystemFile fileSystemFile4 = (FileSystemFile) objArr14[0];
                ra1 ra1Var3 = xj1.a;
                m91 m91Var3 = m91.x;
                p62 p62Var2 = new p62(fileSystemFile4, null, 1);
                this.z = null;
                this.y = 1;
                Object objF3 = qj8.F(m91Var3, p62Var2, this);
                return objF3 == ov0Var10 ? ov0Var10 : objF3;
            case 10:
                Object[] objArr15 = this.z;
                ov0 ov0Var11 = ov0.x;
                int i11 = this.y;
                if (i11 != 0) {
                    if (i11 == 1) {
                        tn2.C(obj);
                        return obj;
                    }
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tn2.C(obj);
                FileSystemFile fileSystemFile5 = (FileSystemFile) objArr15[0];
                ra1 ra1Var4 = xj1.a;
                m91 m91Var4 = m91.x;
                p62 p62Var3 = new p62(fileSystemFile5, null, 2);
                this.z = null;
                this.y = 1;
                Object objF4 = qj8.F(m91Var4, p62Var3, this);
                return objF4 == ov0Var11 ? ov0Var11 : objF4;
            case 11:
                Object[] objArr16 = this.z;
                ov0 ov0Var12 = ov0.x;
                int i12 = this.y;
                if (i12 != 0) {
                    if (i12 == 1) {
                        tn2.C(obj);
                        return obj;
                    }
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tn2.C(obj);
                Object obj7 = objArr16[0];
                long jLongValue = ((Number) objArr16[1]).longValue();
                ra1 ra1Var5 = xj1.a;
                m91 m91Var5 = m91.x;
                tu0 tu0Var = new tu0((FileSystemFileHandle) obj7, jLongValue, null, 1);
                this.z = null;
                this.y = 1;
                Object objF5 = qj8.F(m91Var5, tu0Var, this);
                return objF5 == ov0Var12 ? ov0Var12 : objF5;
            case 12:
                Object[] objArr17 = this.z;
                ov0 ov0Var13 = ov0.x;
                int i13 = this.y;
                if (i13 == 0) {
                    tn2.C(obj);
                    Object obj8 = objArr17[0];
                    byte[] bArr = (byte[]) objArr17[1];
                    ra1 ra1Var6 = xj1.a;
                    m91 m91Var6 = m91.x;
                    li liVar2 = new li((FileSystemFileHandle) obj8, bArr, null, 12);
                    this.z = null;
                    this.y = 1;
                    if (qj8.F(m91Var6, liVar2, this) == ov0Var13) {
                        return ov0Var13;
                    }
                } else {
                    if (i13 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                return Unit.INSTANCE;
            case 13:
                Object[] objArr18 = this.z;
                ov0 ov0Var14 = ov0.x;
                int i14 = this.y;
                if (i14 == 0) {
                    tn2.C(obj);
                    Object obj9 = objArr18[0];
                    Object obj10 = objArr18[1];
                    RelocationOptions relocationOptions3 = (RelocationOptions) objArr18[2];
                    FileSystemPath fileSystemPath3 = (FileSystemPath) obj10;
                    FileSystemDirectory fileSystemDirectory = (FileSystemDirectory) obj9;
                    if (relocationOptions3 == null) {
                        objArr3 = null;
                        relocationOptions3 = new RelocationOptions(false, 1, null);
                    } else {
                        objArr3 = null;
                    }
                    this.z = objArr3;
                    this.y = 1;
                    if (fileSystemDirectory.F0(fileSystemPath3, relocationOptions3, this) == ov0Var14) {
                        return ov0Var14;
                    }
                } else {
                    if (i14 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                return Unit.INSTANCE;
            case 14:
                Object[] objArr19 = this.z;
                ov0 ov0Var15 = ov0.x;
                int i15 = this.y;
                if (i15 == 0) {
                    tn2.C(obj);
                    Object obj11 = objArr19[0];
                    Object obj12 = objArr19[1];
                    RelocationOptions relocationOptions4 = (RelocationOptions) objArr19[2];
                    FileSystemPath fileSystemPath4 = (FileSystemPath) obj12;
                    FileSystemDirectory fileSystemDirectory2 = (FileSystemDirectory) obj11;
                    if (relocationOptions4 == null) {
                        objArr4 = null;
                        relocationOptions4 = new RelocationOptions(false, 1, null);
                    } else {
                        objArr4 = null;
                    }
                    this.z = objArr4;
                    this.y = 1;
                    if (fileSystemDirectory2.K0(fileSystemPath4, relocationOptions4, this) == ov0Var15) {
                        return ov0Var15;
                    }
                } else {
                    if (i15 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                return Unit.INSTANCE;
            case 15:
                Object[] objArr20 = this.z;
                ov0 ov0Var16 = ov0.x;
                int i16 = this.y;
                if (i16 == 0) {
                    tn2.C(obj);
                    Object obj13 = objArr20[0];
                    Object obj14 = objArr20[1];
                    Object obj15 = objArr20[2];
                    UploadTaskOptions uploadTaskOptions = (UploadTaskOptions) objArr20[3];
                    FileSystemFile fileSystemFile6 = (FileSystemFile) obj15;
                    String str2 = (String) obj14;
                    FileSystemUploadTask fileSystemUploadTask = (FileSystemUploadTask) obj13;
                    this.z = null;
                    this.y = 1;
                    fileSystemUploadTask.getClass();
                    fileSystemFile6.M0(s42.x);
                    fileSystemUploadTask.A = false;
                    ol7 ol7VarH0 = fileSystemFile6.H0();
                    if (!ol7VarH0.exists()) {
                        throw new hl7("File does not exist");
                    }
                    int i17 = m72.a[uploadTaskOptions.getUploadType().ordinal()];
                    if (i17 == 1) {
                        String strE = dr0.e();
                        x80 x80Var = x80.A;
                        x80 x80VarJ = pr2.j(strE);
                        t94 t94Var = zh4.e;
                        ArrayList arrayList3 = new ArrayList();
                        t94 t94Var2 = zh4.f;
                        t94Var2.getClass();
                        if (t94Var2.b.equals("multipart")) {
                            Map parameters = uploadTaskOptions.getParameters();
                            if (parameters != null) {
                                for (Map.Entry entry : parameters.entrySet()) {
                                    String str3 = (String) entry.getKey();
                                    String str4 = (String) entry.getValue();
                                    str3.getClass();
                                    str4.getClass();
                                    k26.Companion.getClass();
                                    arrayList3.add(g07.g(str3, null, j26.b(str4, null)));
                                }
                            }
                            String fileName = ol7VarH0.getFileName();
                            if (fileName == null) {
                                fileName = "upload";
                            }
                            String mimeType = uploadTaskOptions.getMimeType();
                            if (mimeType == null && (mimeType = ol7VarH0.getType()) == null && (mimeType = URLConnection.guessContentTypeFromName(fileName)) == null) {
                                mimeType = "application/octet-stream";
                            }
                            String fieldName = uploadTaskOptions.getFieldName();
                            if (fieldName == null) {
                                fieldName = fileName;
                            }
                            arrayList3.add(g07.g(fieldName, fileName, new xv0(ol7VarH0, mimeType)));
                            if (arrayList3.isEmpty()) {
                                a66.m("Multipart body must have at least one part.");
                            } else {
                                xv0Var = new xv0(new zh4(x80VarJ, t94Var2, rq7.w(arrayList3)), new l72(fileSystemUploadTask, 0));
                            }
                        } else {
                            jf4.o(t94Var2, "multipart != ");
                        }
                        return null;
                    }
                    if (i17 == 2) {
                        xv0Var = new xv0(new xv0(ol7VarH0, (String) null), new l72(fileSystemUploadTask, 1));
                    } else {
                        c82.b();
                    }
                    nc1 nc1Var = new nc1(5);
                    nc1Var.r(str2);
                    Map headers3 = uploadTaskOptions.getHeaders();
                    if (headers3 != null) {
                        for (Map.Entry entry2 : headers3.entrySet()) {
                            nc1Var.a((String) entry2.getKey(), (String) entry2.getValue());
                        }
                    }
                    nc1Var.m(uploadTaskOptions.getHttpMethod(), xv0Var);
                    sa6 sa6VarC = nc1Var.c();
                    xc0 xc0Var = new xc0(1, ej2.u(this));
                    xc0Var.u();
                    AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                    yv4 yv4Var = FileSystemUploadTask.D;
                    yv4Var.getClass();
                    qv5 qv5Var = new qv5(yv4Var, sa6VarC, false);
                    fileSystemUploadTask.z = qv5Var;
                    qv5Var.d(new t58(17, fileSystemUploadTask, atomicBoolean, xc0Var, false));
                    xc0Var.w(new c1(17, fileSystemUploadTask));
                    Object objS = xc0Var.s();
                    return objS == ov0Var16 ? ov0Var16 : objS;
                }
                if (i16 == 1) {
                    tn2.C(obj);
                    return obj;
                }
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 16:
                Object[] objArr21 = this.z;
                ov0 ov0Var17 = ov0.x;
                int i18 = this.y;
                if (i18 != 0) {
                    if (i18 == 1) {
                        tn2.C(obj);
                        return obj;
                    }
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tn2.C(obj);
                Object obj16 = objArr21[0];
                Object obj17 = objArr21[1];
                Object obj18 = objArr21[2];
                Object obj19 = objArr21[3];
                DownloadTaskOptions downloadTaskOptions = (DownloadTaskOptions) objArr21[4];
                String str5 = (String) obj19;
                FileSystemPath fileSystemPath5 = (FileSystemPath) obj18;
                URI uri = (URI) obj17;
                FileSystemDownloadTask fileSystemDownloadTask = (FileSystemDownloadTask) obj16;
                fileSystemPath5.M0(s42.y);
                this.z = null;
                this.y = 1;
                fileSystemDownloadTask.A = false;
                fileSystemDownloadTask.B = false;
                try {
                    long j = Long.parseLong(str5);
                    fileSystemDownloadTask.D = j;
                    ol7 ol7VarY = sn2.y(fileSystemPath5, uri);
                    fileSystemDownloadTask.C = ol7VarY;
                    nc1 nc1Var2 = new nc1(5);
                    String string = uri.toString();
                    string.getClass();
                    nc1Var2.r(string);
                    nc1Var2.a("Range", "bytes=" + j + "-");
                    if (downloadTaskOptions != null && (headers = downloadTaskOptions.getHeaders()) != null) {
                        for (Map.Entry entry3 : headers.entrySet()) {
                            nc1Var2.a((String) entry3.getKey(), (String) entry3.getValue());
                        }
                    }
                    sa6 sa6VarC2 = nc1Var2.c();
                    ra1 ra1Var7 = xj1.a;
                    Object objF6 = qj8.F(m91.x, new y52(sa6VarC2, fileSystemDownloadTask, ol7VarY, true, j, null), this);
                    return objF6 == ov0Var17 ? ov0Var17 : objF6;
                } catch (NumberFormatException unused) {
                    throw new o83("Invalid resume data provided", null);
                }
            case 17:
                Object[] objArr22 = this.z;
                ov0 ov0Var18 = ov0.x;
                int i19 = this.y;
                if (i19 != 0) {
                    if (i19 == 1) {
                        tn2.C(obj);
                        return obj;
                    }
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tn2.C(obj);
                Object obj20 = objArr22[0];
                Object obj21 = objArr22[1];
                Object obj22 = objArr22[2];
                DownloadTaskOptions downloadTaskOptions2 = (DownloadTaskOptions) objArr22[3];
                FileSystemPath fileSystemPath6 = (FileSystemPath) obj22;
                URI uri2 = (URI) obj21;
                FileSystemDownloadTask fileSystemDownloadTask2 = (FileSystemDownloadTask) obj20;
                fileSystemPath6.M0(s42.y);
                this.z = null;
                this.y = 1;
                if (fileSystemDownloadTask2.B) {
                    throw new el1();
                }
                fileSystemDownloadTask2.A = false;
                fileSystemDownloadTask2.D = 0L;
                ol7 ol7VarY2 = sn2.y(fileSystemPath6, uri2);
                fileSystemDownloadTask2.C = ol7VarY2;
                nc1 nc1Var3 = new nc1(5);
                String string2 = uri2.toString();
                string2.getClass();
                nc1Var3.r(string2);
                if (downloadTaskOptions2 != null && (headers2 = downloadTaskOptions2.getHeaders()) != null) {
                    for (Map.Entry entry4 : headers2.entrySet()) {
                        nc1Var3.a((String) entry4.getKey(), (String) entry4.getValue());
                    }
                }
                sa6 sa6VarC3 = nc1Var3.c();
                ra1 ra1Var8 = xj1.a;
                Object objF7 = qj8.F(m91.x, new y52(sa6VarC3, fileSystemDownloadTask2, ol7VarY2, false, 0L, null), this);
                return objF7 == ov0Var18 ? ov0Var18 : objF7;
            default:
                Object[] objArr23 = this.z;
                ov0 ov0Var19 = ov0.x;
                int i20 = this.y;
                if (i20 == 0) {
                    tn2.C(obj);
                    ReloadScreenOptions reloadScreenOptions = (ReloadScreenOptions) objArr23[0];
                    w06 w06VarR = eo7.k().r();
                    if (w06VarR != null) {
                        w06VarR.a = vv.q(reloadScreenOptions);
                    }
                    fy2 fy2VarK = eo7.k();
                    this.z = null;
                    this.y = 1;
                    if (fy2VarK.l(this) == ov0Var19) {
                        return ov0Var19;
                    }
                } else {
                    if (i20 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ui(int i, rt0 rt0Var, int i2) {
        super(i, rt0Var);
        this.x = i2;
    }
}
