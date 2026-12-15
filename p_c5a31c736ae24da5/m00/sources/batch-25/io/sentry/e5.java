package io.sentry;

import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class e5 implements Callable {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ m1 b;
    public final /* synthetic */ s3 c;
    public final /* synthetic */ File d;
    public final /* synthetic */ Object e;

    public /* synthetic */ e5(m1 m1Var, s3 s3Var, AtomicReference atomicReference, File file) {
        this.b = m1Var;
        this.c = s3Var;
        this.e = atomicReference;
        this.d = file;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws io.sentry.exception.c {
        int i = this.a;
        File file = this.d;
        Object obj = this.e;
        s3 s3Var = this.c;
        m1 m1Var = this.b;
        switch (i) {
            case 0:
                d1 d1Var = (d1) obj;
                if (file != null) {
                    if (!file.exists()) {
                        throw new io.sentry.exception.c(dr0.j("Dropping profile chunk, because the file '", file.getName(), "' doesn't exists"));
                    }
                    if (!"java".equals(s3Var.C)) {
                        String strH = io.sentry.config.a.h(io.sentry.util.c.q(52428800L, file.getPath()));
                        if (strH.isEmpty()) {
                            throw new io.sentry.exception.c("Profiling trace file is empty");
                        }
                        s3Var.J = strH;
                    } else {
                        if (x2.a == d1Var) {
                            throw new io.sentry.exception.c("No ProfileConverter available, dropping chunk.");
                        }
                        try {
                            file.getAbsolutePath();
                            ((x2) d1Var).getClass();
                            s3Var.K = new io.sentry.protocol.profiling.a();
                        } catch (Exception e) {
                            throw new io.sentry.exception.c("Profile conversion failed", e);
                        }
                    }
                }
                try {
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, f5.d), 512);
                            try {
                                m1Var.a(s3Var, bufferedWriter);
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                bufferedWriter.close();
                                byteArrayOutputStream.close();
                                if (file != null) {
                                    file.delete();
                                }
                                return byteArray;
                            } catch (Throwable th) {
                                try {
                                    bufferedWriter.close();
                                    break;
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            try {
                                byteArrayOutputStream.close();
                                break;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                            throw th3;
                        }
                    } catch (IOException e2) {
                        throw new io.sentry.exception.c("Failed to serialize profile chunk\n" + e2.getMessage());
                    }
                } catch (Throwable th5) {
                    if (file != null) {
                        file.delete();
                    }
                    throw th5;
                }
                break;
            default:
                AtomicReference atomicReference = (AtomicReference) obj;
                try {
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream2, f5.d));
                        try {
                            m1Var.a(s3Var, bufferedWriter2);
                            bufferedWriter2.flush();
                            byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                            atomicReference.set(Integer.valueOf(byteArray2.length));
                            bufferedWriter2.close();
                            try {
                                byteArrayOutputStream2.close();
                                try {
                                    byte[] bArrQ = io.sentry.util.c.q(52428800L, file.getPath());
                                    file.delete();
                                    byte[] bArr = new byte[byteArray2.length + bArrQ.length];
                                    System.arraycopy(byteArray2, 0, bArr, 0, byteArray2.length);
                                    System.arraycopy(bArrQ, 0, bArr, byteArray2.length, bArrQ.length);
                                    return bArr;
                                } catch (IOException e3) {
                                    throw new io.sentry.exception.c("Failed to read perfetto trace file\n" + e3.getMessage());
                                }
                            } catch (Throwable th6) {
                                file.delete();
                                throw th6;
                            }
                        } catch (Throwable th7) {
                            try {
                                bufferedWriter2.close();
                                break;
                            } catch (Throwable th8) {
                                th7.addSuppressed(th8);
                            }
                            throw th7;
                        }
                    } catch (Throwable th9) {
                        try {
                            byteArrayOutputStream2.close();
                            break;
                        } catch (Throwable th10) {
                            th9.addSuppressed(th10);
                        }
                        throw th9;
                    }
                } catch (IOException e4) {
                    throw new io.sentry.exception.c(dr0.i("Failed to serialize perfetto profile chunk\n", e4.getMessage()));
                }
        }
    }

    public /* synthetic */ e5(File file, s3 s3Var, d1 d1Var, m1 m1Var) {
        this.d = file;
        this.c = s3Var;
        this.e = d1Var;
        this.b = m1Var;
    }
}
