package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
import expo.modules.filesystem.FileSystemDownloadTask;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x52 implements jb0 {
    public Object A;
    public Object B;
    public final Object C;
    public long x;
    public boolean y;
    public final Object z;

    public x52() {
        this.x = -1L;
        this.C = new jc7(this);
        this.z = new ArrayList();
    }

    public void a() {
        if (this.y) {
            Iterator it = ((ArrayList) this.z).iterator();
            while (it.hasNext()) {
                ((cy7) it.next()).b();
            }
            this.y = false;
        }
    }

    public void b() {
        View view;
        if (this.y) {
            return;
        }
        for (cy7 cy7Var : (ArrayList) this.z) {
            long j = this.x;
            if (j >= 0) {
                cy7Var.c(j);
            }
            Interpolator interpolator = (Interpolator) this.A;
            if (interpolator != null && (view = (View) cy7Var.a.get()) != null) {
                view.animate().setInterpolator(interpolator);
            }
            if (((dy7) this.B) != null) {
                cy7Var.d((jc7) this.C);
            }
            View view2 = (View) cy7Var.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.y = true;
    }

    public void onFailure(ya0 ya0Var, IOException iOException) {
        if (((FileSystemDownloadTask) this.z).A) {
            AtomicBoolean atomicBoolean = (AtomicBoolean) this.A;
            xc0 xc0Var = (xc0) this.B;
            if (atomicBoolean.compareAndSet(false, true)) {
                xc0Var.resumeWith(null);
                return;
            }
            return;
        }
        boolean z = ((FileSystemDownloadTask) this.z).B;
        AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.A;
        xc0 xc0Var2 = (xc0) this.B;
        if (z) {
            y52.e(atomicBoolean2, xc0Var2, new el1());
            return;
        }
        String message = iOException.getMessage();
        if (message == null) {
            message = "Download failed";
        }
        y52.e(atomicBoolean2, xc0Var2, new el7(message));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v3 */
    public void onResponse(ya0 ya0Var, m46 m46Var) {
        Throwable th;
        BufferedInputStream bufferedInputStream;
        Throwable th2;
        Throwable th3;
        Throwable th4;
        Throwable th5;
        String str = "Download failed";
        FileSystemDownloadTask fileSystemDownloadTask = (FileSystemDownloadTask) this.z;
        ol7 ol7Var = (ol7) this.C;
        boolean z = this.y;
        long j = this.x;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.A;
        xc0 xc0Var = (xc0) this.B;
        ?? r13 = 0;
        try {
            try {
                if (!m46Var.i()) {
                    throw new el7("HTTP " + m46Var.A);
                }
                o46 o46Var = m46Var.D;
                if (o46Var == null) {
                    throw new el7("Empty response body");
                }
                boolean z2 = m46Var.A == 206;
                if (!z || !z2) {
                    j = 0;
                }
                long jQ = o46Var.q();
                int i = m46Var.A;
                if (i == 206 && jQ >= 0) {
                    jQ += j;
                } else if (i == 206) {
                    jQ = -1;
                }
                long j2 = jQ;
                FileSystemDownloadTask.E0(fileSystemDownloadTask, ol7Var, z && z2, j);
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(o46Var.e());
                try {
                    OutputStream outputStreamD = ol7Var.d(z && z2);
                    try {
                        try {
                            byte[] bArr = new byte[8192];
                            fileSystemDownloadTask.D = j;
                            while (true) {
                                int i2 = bufferedInputStream2.read(bArr);
                                if (i2 == -1) {
                                    BufferedInputStream bufferedInputStream3 = bufferedInputStream2;
                                    qj8.f(outputStreamD, null);
                                    bufferedInputStream3.close();
                                    fileSystemDownloadTask.E = 0L;
                                    fileSystemDownloadTask.D = ol7Var.length();
                                    FileSystemDownloadTask.D0(fileSystemDownloadTask, fileSystemDownloadTask.D, fileSystemDownloadTask.D);
                                    String string = ol7Var.b().toString();
                                    if (!atomicBoolean.compareAndSet(false, true)) {
                                        break;
                                    }
                                    xc0Var.resumeWith(string);
                                    break;
                                }
                                try {
                                    if (fileSystemDownloadTask.B) {
                                        bufferedInputStream = bufferedInputStream2;
                                        throw new IOException("Download cancelled");
                                    }
                                    if (fileSystemDownloadTask.A) {
                                        try {
                                            if (atomicBoolean.compareAndSet(r13, true)) {
                                                th5 = null;
                                                xc0Var.resumeWith(null);
                                            } else {
                                                th5 = null;
                                            }
                                            try {
                                                qj8.f(outputStreamD, th5);
                                                bufferedInputStream2.close();
                                                break;
                                            } catch (Throwable th6) {
                                                th2 = th6;
                                                bufferedInputStream = bufferedInputStream2;
                                                try {
                                                    throw th2;
                                                } catch (Throwable th7) {
                                                    qj8.f(bufferedInputStream, th2);
                                                    throw th7;
                                                }
                                            }
                                        } catch (Throwable th8) {
                                            th4 = th8;
                                            bufferedInputStream = bufferedInputStream2;
                                            try {
                                                throw th4;
                                            } catch (Throwable th9) {
                                                qj8.f(outputStreamD, th4);
                                                throw th9;
                                            }
                                        }
                                    }
                                    outputStreamD.write(bArr, r13, i2);
                                    bufferedInputStream = bufferedInputStream2;
                                    j += (long) i2;
                                    fileSystemDownloadTask.D = j;
                                    FileSystemDownloadTask.D0(fileSystemDownloadTask, j, j2);
                                    bufferedInputStream2 = bufferedInputStream;
                                    r13 = 0;
                                    th4 = th3;
                                    try {
                                        throw th4;
                                    } catch (Throwable th10) {
                                        qj8.f(outputStreamD, th4);
                                        throw th10;
                                    }
                                } catch (Throwable th11) {
                                    th3 = th11;
                                    th4 = th3;
                                }
                            }
                            m46Var.close();
                        } catch (Throwable th12) {
                            th = th12;
                            th2 = th;
                            try {
                                throw th2;
                            } catch (Throwable th13) {
                                qj8.f(bufferedInputStream, th2);
                                throw th13;
                            }
                        }
                    } catch (Throwable th14) {
                        th3 = th14;
                        bufferedInputStream = bufferedInputStream2;
                    }
                } catch (Throwable th15) {
                    th = th15;
                    bufferedInputStream = bufferedInputStream2;
                }
            } catch (Throwable th16) {
                try {
                    throw th16;
                } catch (Throwable th17) {
                    qj8.f(m46Var, th16);
                    throw th17;
                }
            }
        } catch (IOException e) {
            if (fileSystemDownloadTask.A) {
                if (atomicBoolean.compareAndSet(false, true)) {
                    xc0Var.resumeWith(null);
                }
            } else if (fileSystemDownloadTask.B) {
                y52.e(atomicBoolean, xc0Var, new el1());
            } else {
                String message = e.getMessage();
                if (message != null) {
                    str = message;
                }
                y52.e(atomicBoolean, xc0Var, new el7(str));
            }
        } catch (Exception e2) {
            String message2 = e2.getMessage();
            if (message2 != null) {
                str = message2;
            }
            y52.e(atomicBoolean, xc0Var, new el7(str));
        }
    }

    public x52(FileSystemDownloadTask fileSystemDownloadTask, AtomicBoolean atomicBoolean, xc0 xc0Var, ol7 ol7Var, boolean z, long j) {
        this.z = fileSystemDownloadTask;
        this.A = atomicBoolean;
        this.B = xc0Var;
        this.C = ol7Var;
        this.y = z;
        this.x = j;
    }
}
