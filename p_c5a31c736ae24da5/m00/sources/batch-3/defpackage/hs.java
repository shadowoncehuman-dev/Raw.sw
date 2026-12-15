package defpackage;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import io.sentry.a2;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hs {
    public static final Object r = new Object();
    public static ScheduledExecutorService s;
    public static int t;
    public final AudioTrack a;
    public final lq b;
    public final jm4 c;
    public fk6 d;
    public final ls e;
    public final boolean f;
    public final int g;
    public final n21 h;
    public final pt3 i;
    public boolean j;
    public long k;
    public long l;
    public long m;
    public ByteBuffer n;
    public int o;
    public int p;
    public int q;

    public hs(AudioTrack audioTrack, lq lqVar, jm4 jm4Var, j57 j57Var) {
        this.a = audioTrack;
        this.b = lqVar;
        this.c = jm4Var;
        pt3 pt3Var = new pt3(Thread.currentThread());
        this.i = pt3Var;
        pt3Var.i = false;
        boolean zJ = sq7.J(lqVar.a);
        this.f = zJ;
        if (zJ) {
            this.g = sq7.t(lqVar.a) * Integer.bitCount(lqVar.c);
        } else {
            this.g = -1;
        }
        this.e = new ls(new no2(this), j57Var, audioTrack, lqVar.a, this.g, lqVar.f);
        n21 n21Var = null;
        if (jm4Var != null) {
            fk6 fk6Var = new fk6();
            fk6Var.x = audioTrack;
            fk6Var.y = jm4Var;
            Handler handlerP = sq7.p(null);
            fk6Var.z = handlerP;
            ds dsVar = new ds(fk6Var);
            fk6Var.A = dsVar;
            audioTrack.addOnRoutingChangedListener(dsVar, handlerP);
            this.d = fk6Var;
        }
        if (c()) {
            n21 n21Var2 = new n21();
            n21Var2.z = this;
            Handler handlerP2 = sq7.p(null);
            n21Var2.x = handlerP2;
            gs gsVar = new gs(n21Var2);
            n21Var2.y = gsVar;
            this.a.registerStreamEventCallback(new fs(handlerP2, 0), gsVar);
            n21Var = n21Var2;
        }
        this.h = n21Var;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x02fc */
    /* JADX WARN: Code duplicated, block: B:109:0x02fe */
    /* JADX WARN: Code duplicated, block: B:111:0x0301 */
    /* JADX WARN: Code duplicated, block: B:112:0x031d */
    /* JADX WARN: Code duplicated, block: B:115:0x032a */
    /* JADX WARN: Code duplicated, block: B:116:0x032c */
    /* JADX WARN: Code duplicated, block: B:121:0x0334 */
    /* JADX WARN: Code duplicated, block: B:124:0x0342 */
    /* JADX WARN: Code duplicated, block: B:126:0x035b */
    /* JADX WARN: Code duplicated, block: B:130:0x0377 */
    /* JADX WARN: Code duplicated, block: B:132:0x037a */
    /* JADX WARN: Code duplicated, block: B:92:0x02a1 */
    /* JADX WARN: Code duplicated, block: B:93:0x02a6 */
    public final long a() {
        long j;
        long j2;
        boolean z;
        long jNanoTime;
        boolean z2;
        ls lsVar;
        long jB;
        int playState;
        long j3;
        long j4;
        long jZ;
        long j5;
        int i;
        boolean z3;
        AudioTimestamp audioTimestamp;
        float f;
        yr yrVar;
        int i2;
        long j6;
        Method method;
        long j7;
        Method method2;
        ls lsVar2 = this.e;
        j57 j57Var = lsVar2.b;
        zr zrVar = lsVar2.h;
        AudioTrack audioTrack = lsVar2.d;
        if (audioTrack.getPlayState() == 3) {
            long[] jArr = lsVar2.c;
            j57Var.getClass();
            long jNanoTime2 = System.nanoTime() / 1000;
            if (jNanoTime2 - lsVar2.l >= 30000) {
                j = 1000;
                long jU = sq7.U(lsVar2.e, lsVar2.a());
                if (jU != 0) {
                    jArr[lsVar2.s] = sq7.C(jU, lsVar2.i) - jNanoTime2;
                    lsVar2.s = (lsVar2.s + 1) % 10;
                    int i3 = lsVar2.t;
                    if (i3 < 10) {
                        lsVar2.t = i3 + 1;
                    }
                    lsVar2.l = jNanoTime2;
                    lsVar2.k = 0L;
                    int i4 = 0;
                    while (true) {
                        int i5 = lsVar2.t;
                        if (i4 >= i5) {
                            break;
                        }
                        int i6 = i4;
                        lsVar2.k = (jArr[i6] / ((long) i5)) + lsVar2.k;
                        i4 = i6 + 1;
                    }
                }
            } else {
                j = 1000;
            }
            long j8 = lsVar2.n;
            if (lsVar2.g && (method = lsVar2.m) != null && jNanoTime2 - lsVar2.o >= 500000) {
                try {
                    Integer num = (Integer) method.invoke(audioTrack, null);
                    String str = sq7.a;
                    j7 = jNanoTime2;
                    try {
                        long jIntValue = (((long) num.intValue()) * j) - lsVar2.f;
                        lsVar2.n = jIntValue;
                        long jMax = Math.max(jIntValue, 0L);
                        lsVar2.n = jMax;
                        if (jMax > 10000000) {
                            q40.I("AudioTrackAudioOutput", "Ignoring impossibly large audio latency: " + jMax);
                            lsVar2.n = 0L;
                        }
                    } catch (Exception unused) {
                        method2 = null;
                        lsVar2.m = method2;
                    }
                } catch (Exception unused2) {
                    j7 = jNanoTime2;
                    method2 = null;
                }
                jNanoTime2 = j7;
                lsVar2.o = jNanoTime2;
            }
            boolean z4 = j8 != lsVar2.n;
            float f2 = lsVar2.i;
            long jB2 = lsVar2.b(jNanoTime2);
            yr yrVar2 = zrVar.a;
            yr yrVar3 = zrVar.a;
            j2 = 0;
            int i7 = zrVar.b;
            if (z4 || jNanoTime2 - zrVar.g >= zrVar.f) {
                zrVar.g = jNanoTime2;
                AudioTrack audioTrack2 = yrVar2.a;
                AudioTimestamp audioTimestamp2 = yrVar2.b;
                boolean timestamp = audioTrack2.getTimestamp(audioTimestamp2);
                if (timestamp) {
                    long j9 = audioTimestamp2.framePosition;
                    long j10 = yrVar2.d;
                    if (j10 > j9) {
                        if (yrVar2.f) {
                            yrVar2.g += j10;
                            yrVar2.f = false;
                        } else {
                            yrVar2.c++;
                        }
                    }
                    yrVar2.d = j9;
                    yrVar2.e = j9 + yrVar2.g + (yrVar2.c << 32);
                }
                if (timestamp) {
                    no2 no2Var = zrVar.c;
                    long j11 = audioTimestamp2.nanoTime / j;
                    audioTrack = audioTrack;
                    yrVar = yrVar3;
                    long jZ2 = sq7.z(jNanoTime2 - (yrVar3.b.nanoTime / j), f2) + sq7.U(i7, yrVar3.e);
                    if (Math.abs(j11 - jNanoTime2) > 5000000) {
                        long j12 = yrVar2.e;
                        no2Var.getClass();
                        q40.I("AudioTrackAudioOutput", "Spurious audio timestamp (system clock mismatch): " + j12 + ", " + j11 + ", " + jNanoTime2 + ", " + jB2 + ", " + ((hs) no2Var.x).b());
                        i2 = 4;
                        zrVar.a(4);
                        z3 = timestamp;
                        audioTimestamp = audioTimestamp2;
                        f = f2;
                    } else if (Math.abs(jZ2 - jB2) > 5000000) {
                        z3 = timestamp;
                        long j13 = yrVar2.e;
                        no2Var.getClass();
                        audioTimestamp = audioTimestamp2;
                        f = f2;
                        q40.I("AudioTrackAudioOutput", "Spurious audio timestamp (frame position mismatch): " + j13 + ", " + j11 + ", " + jNanoTime2 + ", " + jB2 + ", " + ((hs) no2Var.x).b());
                        i2 = 4;
                        zrVar.a(4);
                    } else {
                        z3 = timestamp;
                        audioTimestamp = audioTimestamp2;
                        f = f2;
                        i2 = 4;
                        if (zrVar.d == 4) {
                            zrVar.a(0);
                        }
                    }
                } else {
                    z3 = timestamp;
                    audioTimestamp = audioTimestamp2;
                    f = f2;
                    audioTrack = audioTrack;
                    yrVar = yrVar3;
                    i2 = 4;
                }
                int i8 = zrVar.d;
                if (i8 == 0) {
                    long j14 = jNanoTime2;
                    AudioTimestamp audioTimestamp3 = audioTimestamp;
                    z = false;
                    if (z3) {
                        long j15 = audioTimestamp3.nanoTime;
                        if (j15 / j >= zrVar.e) {
                            zrVar.h = yrVar2.e;
                            zrVar.i = j15 / j;
                            zrVar.a(1);
                        }
                    } else if (j14 - zrVar.e > 500000) {
                        zrVar.a(3);
                    }
                } else if (i8 == 1) {
                    yr yrVar4 = yrVar;
                    if (z3) {
                        long j16 = yrVar2.e;
                        long j17 = zrVar.h;
                        if (j16 <= j17) {
                            j6 = jNanoTime2;
                            if (j6 - zrVar.e > 2000000) {
                                zrVar.a(3);
                            } else {
                                zrVar.h = yrVar2.e;
                                zrVar.i = audioTimestamp.nanoTime / j;
                            }
                        } else {
                            float f3 = f;
                            j6 = jNanoTime2;
                            if (Math.abs((sq7.z(j6 - (yrVar4.b.nanoTime / j), f3) + sq7.U(i7, yrVar4.e)) - (sq7.z(jNanoTime2 - zrVar.i, f3) + sq7.U(i7, j17))) < j) {
                                zrVar.a(2);
                            } else if (j6 - zrVar.e > 2000000) {
                                zrVar.a(3);
                            } else {
                                zrVar.h = yrVar2.e;
                                zrVar.i = audioTimestamp.nanoTime / j;
                            }
                        }
                    } else {
                        z = false;
                        zrVar.a(0);
                    }
                } else if (i8 != 2) {
                    if (i8 != 3) {
                        if (i8 != i2) {
                            a2.f();
                            return 0L;
                        }
                    } else if (z3) {
                        z = false;
                        zrVar.a(0);
                    }
                } else if (!z3) {
                    zrVar.a(0);
                }
                j57Var.getClass();
                jNanoTime = System.nanoTime() / j;
                if (zrVar.d == 2) {
                    z2 = true;
                } else {
                    z2 = z;
                }
                if (z2) {
                    lsVar = lsVar2;
                    float f4 = lsVar.i;
                    yr yrVar5 = zrVar.a;
                    jB = sq7.z(jNanoTime - (yrVar5.b.nanoTime / j), f4) + sq7.U(zrVar.b, yrVar5.e);
                } else {
                    lsVar = lsVar2;
                    jB = lsVar.b(jNanoTime);
                }
                playState = audioTrack.getPlayState();
                if (playState == 3) {
                    if (z2 || ((i = zrVar.d) != 0 && i != 1)) {
                        lsVar.d(jB);
                    }
                    j3 = lsVar.z;
                    if (j3 != -9223372036854775807L) {
                        j4 = jB - lsVar.y;
                        jZ = sq7.z(jNanoTime - j3, lsVar.i);
                        j5 = lsVar.y + jZ;
                        long jAbs = Math.abs(j5 - jB);
                        if (j4 != j2 && jAbs < 1000000) {
                            long j18 = (jZ * 10) / 100;
                            jB = sq7.k(jB, j5 - j18, j5 + j18);
                        }
                    }
                    lsVar.z = jNanoTime;
                    lsVar.y = jB;
                } else if (playState == 1) {
                    lsVar.d(jB);
                }
                return jB;
            }
            lsVar2 = lsVar2;
            j57Var = j57Var;
            audioTrack = audioTrack;
            z = false;
            j57Var.getClass();
            jNanoTime = System.nanoTime() / j;
            if (zrVar.d == 2) {
                z2 = true;
            } else {
                z2 = z;
            }
            if (z2) {
                lsVar = lsVar2;
                float f5 = lsVar.i;
                yr yrVar6 = zrVar.a;
                jB = sq7.z(jNanoTime - (yrVar6.b.nanoTime / j), f5) + sq7.U(zrVar.b, yrVar6.e);
            } else {
                lsVar = lsVar2;
                jB = lsVar.b(jNanoTime);
            }
            playState = audioTrack.getPlayState();
            if (playState == 3) {
                if (z2) {
                    lsVar.d(jB);
                } else {
                    lsVar.d(jB);
                }
                j3 = lsVar.z;
                if (j3 != -9223372036854775807L) {
                    j4 = jB - lsVar.y;
                    jZ = sq7.z(jNanoTime - j3, lsVar.i);
                    j5 = lsVar.y + jZ;
                    long jAbs2 = Math.abs(j5 - jB);
                    if (j4 != j2) {
                        long j19 = (jZ * 10) / 100;
                        jB = sq7.k(jB, j5 - j19, j5 + j19);
                    }
                }
                lsVar.z = jNanoTime;
                lsVar.y = jB;
            } else if (playState == 1) {
                lsVar.d(jB);
            }
            return jB;
        }
        j = 1000;
        j2 = 0;
        z = false;
        j57Var.getClass();
        jNanoTime = System.nanoTime() / j;
        if (zrVar.d == 2) {
            z2 = true;
        } else {
            z2 = z;
        }
        if (z2) {
            lsVar = lsVar2;
            float f6 = lsVar.i;
            yr yrVar7 = zrVar.a;
            jB = sq7.z(jNanoTime - (yrVar7.b.nanoTime / j), f6) + sq7.U(zrVar.b, yrVar7.e);
        } else {
            lsVar = lsVar2;
            jB = lsVar.b(jNanoTime);
        }
        playState = audioTrack.getPlayState();
        if (playState == 3) {
            if (z2) {
                lsVar.d(jB);
            } else {
                lsVar.d(jB);
            }
            j3 = lsVar.z;
            if (j3 != -9223372036854775807L) {
                j4 = jB - lsVar.y;
                jZ = sq7.z(jNanoTime - j3, lsVar.i);
                j5 = lsVar.y + jZ;
                long jAbs3 = Math.abs(j5 - jB);
                if (j4 != j2) {
                    long j110 = (jZ * 10) / 100;
                    jB = sq7.k(jB, j5 - j110, j5 + j110);
                }
            }
            lsVar.z = jNanoTime;
            lsVar.y = jB;
        } else if (playState == 1) {
            lsVar.d(jB);
        }
        return jB;
    }

    public final long b() {
        if (!this.f) {
            return this.l;
        }
        long j = this.k;
        long j2 = this.g;
        String str = sq7.a;
        return ((j + j2) - 1) / j2;
    }

    public final boolean c() {
        return Build.VERSION.SDK_INT >= 29 && this.a.isOffloadedPlayback();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a9 */
    /* JADX WARN: Code duplicated, block: B:38:0x00af */
    /* JADX WARN: Code duplicated, block: B:39:0x00b2 */
    public final boolean d(int i, long j, ByteBuffer byteBuffer) throws eq {
        int iWrite;
        boolean z;
        jm4 jm4Var;
        ks ksVar;
        xf7 xf7Var;
        lq lqVar = this.b;
        boolean z2 = this.f;
        if (!z2 && this.p == 0) {
            this.p = f71.i(byteBuffer, lqVar.a);
        }
        b();
        AudioTrack audioTrack = this.a;
        int underrunCount = audioTrack.getUnderrunCount();
        boolean z3 = underrunCount > this.q;
        this.q = underrunCount;
        if (z3) {
            this.i.f(-1, new p70(17));
        }
        int iRemaining = byteBuffer.remaining();
        if (lqVar.d) {
            if (j == Long.MIN_VALUE) {
                j = this.m;
            } else {
                this.m = j;
            }
            int iRemaining2 = byteBuffer.remaining();
            if (Build.VERSION.SDK_INT >= 26) {
                iWrite = audioTrack.write(byteBuffer, iRemaining2, 1, 1000 * j);
            } else {
                if (this.n == null) {
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
                    this.n = byteBufferAllocate;
                    byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
                    this.n.putInt(1431633921);
                }
                if (this.o == 0) {
                    this.n.putInt(4, iRemaining2);
                    this.n.putLong(8, j * 1000);
                    this.n.position(0);
                    this.o = iRemaining2;
                }
                int iRemaining3 = this.n.remaining();
                if (iRemaining3 <= 0) {
                    iWrite = audioTrack.write(byteBuffer, iRemaining2, 1);
                    if (iWrite < 0) {
                        this.o = 0;
                    } else {
                        this.o -= iWrite;
                    }
                } else {
                    int iWrite2 = audioTrack.write(this.n, iRemaining3, 1);
                    if (iWrite2 < 0) {
                        this.o = 0;
                        iWrite = iWrite2;
                    } else if (iWrite2 < iRemaining3) {
                        iWrite = 0;
                    } else {
                        iWrite = audioTrack.write(byteBuffer, iRemaining2, 1);
                        if (iWrite < 0) {
                            this.o = 0;
                        } else {
                            this.o -= iWrite;
                        }
                    }
                }
            }
        } else {
            iWrite = audioTrack.write(byteBuffer, byteBuffer.remaining(), 1);
        }
        if (iWrite >= 0) {
            z = iWrite == iRemaining;
            if (z2) {
                this.k += (long) iWrite;
                return z;
            }
            if (z) {
                this.l = (((long) this.p) * ((long) i)) + this.l;
            }
            return z;
        }
        z = iWrite == -6 || iWrite == -32;
        if (z && (jm4Var = this.c) != null && (xf7Var = (ksVar = (ks) jm4Var.y).h) != null) {
            co coVar = co.c;
            ksVar.g = coVar;
            xf7Var.e(coVar);
        }
        throw new eq(iWrite, z);
    }
}
