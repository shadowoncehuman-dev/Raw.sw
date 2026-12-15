package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.util.Log;
import com.facebook.soloader.e;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.SyncFailedException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class km7 extends fi1 {
    public final Context d;

    public km7(Context context, String str, boolean z) {
        super(new File(pa3.n(new StringBuilder(), context.getApplicationInfo().dataDir, "/", str)), z ? 1 : 0);
        this.d = context;
    }

    public static void i(File file, byte b, boolean z) throws IOException {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                randomAccessFile.seek(0L);
                randomAccessFile.write(b);
                randomAccessFile.setLength(randomAccessFile.getFilePointer());
                if (z) {
                    randomAccessFile.getFD().sync();
                }
                randomAccessFile.close();
            } catch (Throwable th) {
                try {
                    randomAccessFile.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (SyncFailedException e) {
            Log.w("fb-UnpackingSoSource", "state file sync failed", e);
        }
    }

    public void d(int i) {
        Throwable th;
        File file = this.a;
        if (!file.mkdirs() && !file.isDirectory()) {
            c82.l(dr0.h(file, "cannot mkdir: "));
            return;
        }
        if (!file.canWrite() && !file.setWritable(true)) {
            of7.l(file.getCanonicalPath(), " write permission", "error adding ");
            return;
        }
        o42 o42Var = null;
        try {
            try {
                o42 o42VarD = e57.d(file, new File(file, "dso_lock"));
                try {
                    hm5.k0("fb-UnpackingSoSource", "locked dso store " + file);
                    if (!file.canWrite() && !file.setWritable(true)) {
                        throw new IOException("error adding " + file.getCanonicalPath() + " write permission");
                    }
                    if (!h(o42VarD, i)) {
                        String str = "dso store is up-to-date: " + file;
                        if (hm5.a0(4, "fb-UnpackingSoSource")) {
                            Log.i("fb-UnpackingSoSource", str);
                        }
                        o42Var = o42VarD;
                    }
                    if (o42Var != null) {
                        hm5.k0("fb-UnpackingSoSource", "releasing dso store lock for " + file);
                        o42Var.close();
                    } else {
                        hm5.k0("fb-UnpackingSoSource", "not releasing dso store lock for " + file + " (syncer thread started)");
                    }
                    if (!file.canWrite() || file.setWritable(false)) {
                        return;
                    }
                    of7.l(file.getCanonicalPath(), " write permission", "error removing ");
                } catch (Throwable th2) {
                    th = th2;
                    o42Var = o42VarD;
                    if (o42Var != null) {
                        hm5.k0("fb-UnpackingSoSource", "releasing dso store lock for " + file);
                        o42Var.close();
                    } else {
                        hm5.k0("fb-UnpackingSoSource", "not releasing dso store lock for " + file + " (syncer thread started)");
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            if (!file.canWrite() || file.setWritable(false)) {
                throw th4;
            }
            of7.l(file.getCanonicalPath(), " write permission", "error removing ");
        }
    }

    public byte[] e() {
        Parcel parcelObtain = Parcel.obtain();
        e eVarG = g();
        try {
            jm7[] jm7VarArrI = eVarG.i();
            parcelObtain.writeInt(jm7VarArrI.length);
            for (jm7 jm7Var : jm7VarArrI) {
                parcelObtain.writeString(jm7Var.x);
                parcelObtain.writeString(jm7Var.y);
            }
            eVarG.close();
            byte[] bArrMarshall = parcelObtain.marshall();
            parcelObtain.recycle();
            return bArrMarshall;
        } catch (Throwable th) {
            try {
                eVarG.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public jm7[] f() {
        e eVarG = g();
        try {
            jm7[] jm7VarArrI = eVarG.i();
            eVarG.close();
            return jm7VarArrI;
        } catch (Throwable th) {
            try {
                eVarG.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public abstract e g();

    /* JADX WARN: Code duplicated, block: B:42:0x00b3 */
    /* JADX WARN: Code duplicated, block: B:49:0x00c1 */
    public final boolean h(o42 o42Var, int i) throws IOException {
        byte b;
        boolean z;
        File file = this.a;
        File file2 = new File(file, "dso_state");
        byte[] bArrE = e();
        if ((i & 2) != 0) {
            b = 0;
        } else {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(new File(file, "dso_deps"), "rw");
                try {
                    if (randomAccessFile.length() == 0) {
                        randomAccessFile.close();
                        z = true;
                    } else {
                        int length = (int) randomAccessFile.length();
                        byte[] bArr = new byte[length];
                        if (randomAccessFile.read(bArr) != length) {
                            hm5.k0("fb-UnpackingSoSource", "short read of so store deps file: marking unclean");
                            randomAccessFile.close();
                            z = true;
                        } else {
                            z = !Arrays.equals(bArr, bArrE);
                            randomAccessFile.close();
                        }
                    }
                    if (z) {
                        b = 0;
                    } else {
                        RandomAccessFile randomAccessFile2 = new RandomAccessFile(file2, "rw");
                        try {
                            if (randomAccessFile2.length() == 1) {
                                try {
                                    b = randomAccessFile2.readByte();
                                    if (b == 1) {
                                        hm5.k0("fb-UnpackingSoSource", "dso store " + file + " regeneration not needed: state file clean");
                                    } else {
                                        b = 0;
                                    }
                                } catch (IOException e) {
                                    hm5.k0("fb-UnpackingSoSource", "dso store " + file + " regeneration interrupted: " + e.getMessage());
                                }
                            } else {
                                b = 0;
                            }
                            randomAccessFile2.close();
                        } catch (Throwable th) {
                            try {
                                randomAccessFile2.close();
                                throw th;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        randomAccessFile.close();
                        throw th3;
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                        throw th3;
                    }
                }
            } catch (IOException e2) {
                Log.w("fb-UnpackingSoSource", "failed to compare whether deps changed", e2);
            }
        }
        if (b == 1) {
            return false;
        }
        boolean z2 = (i & 4) == 0;
        hm5.k0("fb-UnpackingSoSource", "so store dirty: regenerating");
        i(file2, (byte) 0, z2);
        File[] fileArrListFiles = file.listFiles(new im7());
        if (fileArrListFiles == null) {
            c82.l(dr0.h(file, "unable to list directory "));
            return false;
        }
        for (File file3 : fileArrListFiles) {
            hm5.k0("fb-UnpackingSoSource", "Deleting " + file3);
            e57.b(file3);
        }
        e eVarG = g();
        try {
            eVarG.p(file);
            eVarG.close();
            RandomAccessFile randomAccessFile3 = new RandomAccessFile(new File(file, "dso_deps"), "rw");
            try {
                randomAccessFile3.write(bArrE);
                randomAccessFile3.setLength(randomAccessFile3.getFilePointer());
                randomAccessFile3.close();
                wq5 wq5Var = new wq5(this, z2, file2, o42Var);
                if ((i & 1) != 0) {
                    new Thread(wq5Var, "SoSync:" + file.getName()).start();
                } else {
                    wq5Var.run();
                }
                return true;
            } catch (Throwable th5) {
                try {
                    randomAccessFile3.close();
                    throw th5;
                } catch (Throwable th6) {
                    th5.addSuppressed(th6);
                    throw th5;
                }
            }
        } catch (Throwable th7) {
            try {
                eVarG.close();
                throw th7;
            } catch (Throwable th8) {
                th7.addSuppressed(th8);
                throw th7;
            }
        }
    }
}
