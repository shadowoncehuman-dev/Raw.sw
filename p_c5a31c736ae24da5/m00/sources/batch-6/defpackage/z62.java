package defpackage;

import android.net.Uri;
import expo.modules.filesystem.CreateOptions;
import expo.modules.filesystem.DirectoryInfo;
import expo.modules.filesystem.FileMode;
import expo.modules.filesystem.FileSystemDirectory;
import expo.modules.filesystem.FileSystemDownloadTask;
import expo.modules.filesystem.FileSystemFile;
import expo.modules.filesystem.FileSystemFileHandle;
import expo.modules.filesystem.FileSystemPath;
import expo.modules.filesystem.FileSystemUploadTask;
import expo.modules.filesystem.RelocationOptions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z62 implements Function1 {
    public final /* synthetic */ int x;

    public /* synthetic */ z62(int i) {
        this.x = i;
    }

    public final Object invoke(Object obj) throws bl7 {
        Long lValueOf = null;
        switch (this.x) {
            case 0:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                return ((FileSystemFile) objArr[0]).H0().getCreationTime();
            case 1:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                String string = ((FileSystemFile) objArr2[0]).H0().b().toString();
                string.getClass();
                return u17.a0(string, "/", false) ? m17.m0(1, string) : string;
            case 2:
                Object[] objArr3 = (Object[]) obj;
                objArr3.getClass();
                return ((FileSystemFile) objArr3[0]).O0();
            case 3:
                Object[] objArr4 = (Object[]) obj;
                objArr4.getClass();
                try {
                    return ((FileSystemFile) objArr4[0]).T0("MD5");
                } catch (Exception unused) {
                    return null;
                }
            case 4:
                Object[] objArr5 = (Object[]) obj;
                objArr5.getClass();
                FileSystemFile fileSystemFile = (FileSystemFile) objArr5[0];
                long jLongValue = 0;
                try {
                    lValueOf = fileSystemFile.H0().exists() ? Long.valueOf(fileSystemFile.H0().length()) : null;
                    if (lValueOf != null) {
                        jLongValue = lValueOf.longValue();
                    }
                    break;
                } catch (Exception unused2) {
                }
                return Long.valueOf(jLongValue);
            case 5:
                Object[] objArr6 = (Object[]) obj;
                objArr6.getClass();
                return ((FileSystemFile) objArr6[0]).H0().getType();
            case 6:
                Object[] objArr7 = (Object[]) obj;
                objArr7.getClass();
                return ((FileSystemFile) objArr7[0]).V0((FileMode) objArr7[1]);
            case 7:
                Object[] objArr8 = (Object[]) obj;
                objArr8.getClass();
                return ((FileSystemFileHandle) objArr8[0]).E0(((Number) objArr8[1]).longValue());
            case 8:
                Object[] objArr9 = (Object[]) obj;
                objArr9.getClass();
                ((FileSystemFileHandle) objArr9[0]).write((byte[]) objArr9[1]);
                return Unit.INSTANCE;
            case 9:
                Object[] objArr10 = (Object[]) obj;
                objArr10.getClass();
                ((FileSystemFileHandle) objArr10[0]).close();
                return Unit.INSTANCE;
            case 10:
                Object[] objArr11 = (Object[]) obj;
                objArr11.getClass();
                FileSystemFileHandle fileSystemFileHandle = (FileSystemFileHandle) objArr11[0];
                synchronized (fileSystemFileHandle.E) {
                    try {
                        lValueOf = Long.valueOf(fileSystemFileHandle.D.position());
                        break;
                    } catch (Exception unused3) {
                    }
                }
                return lValueOf;
            case 11:
                Object[] objArr12 = (Object[]) obj;
                objArr12.getClass();
                FileSystemFileHandle fileSystemFileHandle2 = (FileSystemFileHandle) objArr12[0];
                synchronized (fileSystemFileHandle2.E) {
                    try {
                        lValueOf = Long.valueOf(fileSystemFileHandle2.D.size());
                        break;
                    } catch (Exception unused4) {
                    }
                }
                return lValueOf;
            case 12:
                Object[] objArr13 = (Object[]) obj;
                objArr13.getClass();
                Object obj2 = objArr13[0];
                Object obj3 = objArr13[1];
                if (obj3 == null) {
                    of7.p("null cannot be cast to non-null type kotlin.Long");
                    return null;
                }
                long jLongValue2 = ((Long) obj3).longValue();
                FileSystemFileHandle fileSystemFileHandle3 = (FileSystemFileHandle) obj2;
                synchronized (fileSystemFileHandle3.E) {
                    fileSystemFileHandle3.D.position(jLongValue2);
                }
                return Unit.INSTANCE;
            case 13:
                Object[] objArr14 = (Object[]) obj;
                objArr14.getClass();
                return new FileSystemDirectory((Uri) objArr14[0]);
            case 14:
                Object[] objArr15 = (Object[]) obj;
                objArr15.getClass();
                Object obj4 = objArr15[0];
                String str = (String) objArr15[1];
                FileSystemDirectory fileSystemDirectory = (FileSystemDirectory) obj4;
                fileSystemDirectory.getClass();
                str.getClass();
                fileSystemDirectory.N0();
                fileSystemDirectory.M0(s42.y);
                fileSystemDirectory.P0(str);
                ol7 ol7VarC = fileSystemDirectory.H0().c(str);
                if (ol7VarC != null) {
                    return new FileSystemDirectory(ol7VarC.b());
                }
                throw new bl7("directory could not be created");
            case 15:
                Object[] objArr16 = (Object[]) obj;
                objArr16.getClass();
                Object obj5 = objArr16[0];
                Object obj6 = objArr16[1];
                String str2 = (String) objArr16[2];
                String str3 = (String) obj6;
                FileSystemDirectory fileSystemDirectory2 = (FileSystemDirectory) obj5;
                fileSystemDirectory2.getClass();
                str3.getClass();
                fileSystemDirectory2.N0();
                fileSystemDirectory2.M0(s42.y);
                fileSystemDirectory2.P0(str3);
                ol7 ol7VarH0 = fileSystemDirectory2.H0();
                if (str2 == null) {
                    str2 = "text/plain";
                }
                ol7 ol7VarI = ol7VarH0.i(str2, str3);
                if (ol7VarI != null) {
                    return new FileSystemFile(ol7VarI.b());
                }
                throw new bl7("file could not be created");
            case 16:
                Object[] objArr17 = (Object[]) obj;
                objArr17.getClass();
                ((FileSystemDirectory) objArr17[0]).getClass();
                return Unit.INSTANCE;
            case 17:
                Object[] objArr18 = (Object[]) obj;
                objArr18.getClass();
                qj8.z(new r62((FileSystemDirectory) objArr18[0], (FileSystemPath) objArr18[1], (RelocationOptions) objArr18[2], null, 0));
                return Unit.INSTANCE;
            case 18:
                Object[] objArr19 = (Object[]) obj;
                objArr19.getClass();
                qj8.z(new r62((FileSystemDirectory) objArr19[0], (FileSystemPath) objArr19[1], (RelocationOptions) objArr19[2], null, 1));
                return Unit.INSTANCE;
            case 19:
                Object[] objArr20 = (Object[]) obj;
                objArr20.getClass();
                ((FileSystemDirectory) objArr20[0]).L0((String) objArr20[1]);
                return Unit.INSTANCE;
            case 20:
                Object[] objArr21 = (Object[]) obj;
                objArr21.getClass();
                FileSystemDirectory fileSystemDirectory3 = (FileSystemDirectory) objArr21[0];
                fileSystemDirectory3.N0();
                fileSystemDirectory3.M0(s42.x);
                List<ol7> listE = fileSystemDirectory3.H0().e();
                ArrayList arrayList = new ArrayList(il0.j0(listE, 10));
                for (ol7 ol7Var : listE) {
                    String string2 = ol7Var.b().toString();
                    string2.getClass();
                    boolean zIsDirectory = ol7Var.isDirectory();
                    Pair pair = new Pair("isDirectory", Boolean.valueOf(zIsDirectory));
                    if (zIsDirectory && !u17.a0(string2, "/", false)) {
                        string2 = string2.concat("/");
                    }
                    arrayList.add(x14.U(new Pair[]{pair, new Pair("uri", string2)}));
                }
                return arrayList;
            case 21:
                Object[] objArr22 = (Object[]) obj;
                objArr22.getClass();
                FileSystemDirectory fileSystemDirectory4 = (FileSystemDirectory) objArr22[0];
                fileSystemDirectory4.N0();
                fileSystemDirectory4.M0(s42.x);
                if (!fileSystemDirectory4.H0().exists()) {
                    return new DirectoryInfo(false, q23.L(fileSystemDirectory4.H0().b().toString()), null, null, null, null, null, 124, null);
                }
                String strL = q23.L(fileSystemDirectory4.H0().b().toString());
                List listE2 = fileSystemDirectory4.H0().e();
                ArrayList arrayList2 = new ArrayList();
                Iterator it = listE2.iterator();
                while (it.hasNext()) {
                    String fileName = ((ol7) it.next()).getFileName();
                    if (fileName != null) {
                        arrayList2.add(fileName);
                    }
                }
                fileSystemDirectory4.N0();
                return new DirectoryInfo(true, strL, arrayList2, null, Long.valueOf(fileSystemDirectory4.O0()), fileSystemDirectory4.H0().l(), fileSystemDirectory4.H0().getCreationTime(), 8, null);
            case 22:
                Object[] objArr23 = (Object[]) obj;
                objArr23.getClass();
                ((FileSystemDirectory) objArr23[0]).G0();
                return Unit.INSTANCE;
            case 23:
                Object[] objArr24 = (Object[]) obj;
                objArr24.getClass();
                Object obj7 = objArr24[0];
                CreateOptions createOptions = (CreateOptions) objArr24[1];
                FileSystemDirectory fileSystemDirectory5 = (FileSystemDirectory) obj7;
                if (createOptions == null) {
                    createOptions = new CreateOptions(false, false, false, 7, null);
                }
                fileSystemDirectory5.getClass();
                if (q23.y(((FileSystemPath) fileSystemDirectory5).z)) {
                    throw new bl7("Directory.create function does not work with SAF content:// uris, use `Directory.createDirectory` instead");
                }
                fileSystemDirectory5.N0();
                fileSystemDirectory5.M0(s42.y);
                if (!fileSystemDirectory5.H0().exists() || !createOptions.getIdempotent()) {
                    if (!createOptions.getOverwrite() && fileSystemDirectory5.H0().exists()) {
                        throw new bl7("it already exists");
                    }
                    if (createOptions.getOverwrite() && fileSystemDirectory5.H0().exists()) {
                        fileSystemDirectory5.H0().delete();
                    }
                    if (!(createOptions.getIntermediates() ? fileSystemDirectory5.I0().mkdirs() : fileSystemDirectory5.I0().mkdir())) {
                        throw new bl7("directory already exists or could not be created");
                    }
                }
                return Unit.INSTANCE;
            case 24:
                Object[] objArr25 = (Object[]) obj;
                objArr25.getClass();
                FileSystemDirectory fileSystemDirectory6 = (FileSystemDirectory) objArr25[0];
                fileSystemDirectory6.getClass();
                return Boolean.valueOf(fileSystemDirectory6.D0(s42.x) ? fileSystemDirectory6.H0().isDirectory() : false);
            case 25:
                Object[] objArr26 = (Object[]) obj;
                objArr26.getClass();
                String string3 = ((FileSystemDirectory) objArr26[0]).H0().b().toString();
                string3.getClass();
                return u17.a0(string3, "/", false) ? string3 : string3.concat("/");
            case 26:
                Object[] objArr27 = (Object[]) obj;
                objArr27.getClass();
                return Long.valueOf(((FileSystemDirectory) objArr27[0]).O0());
            case 27:
                ((Object[]) obj).getClass();
                return new FileSystemUploadTask();
            case 28:
                Object[] objArr28 = (Object[]) obj;
                objArr28.getClass();
                FileSystemUploadTask fileSystemUploadTask = (FileSystemUploadTask) objArr28[0];
                fileSystemUploadTask.A = true;
                qv5 qv5Var = fileSystemUploadTask.z;
                if (qv5Var != null) {
                    qv5Var.cancel();
                }
                return Unit.INSTANCE;
            default:
                ((Object[]) obj).getClass();
                return new FileSystemDownloadTask();
        }
    }
}
