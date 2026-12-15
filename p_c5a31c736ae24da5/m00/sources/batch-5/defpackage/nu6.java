package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import java.nio.Buffer;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nu6 implements GLSurfaceView.Renderer, ny4 {
    public final float[] A;
    public final float[] B;
    public final float[] C;
    public float D;
    public float E;
    public final /* synthetic */ ou6 H;
    public final od6 x;
    public final float[] y = new float[16];
    public final float[] z = new float[16];
    public final float[] F = new float[16];
    public final float[] G = new float[16];

    public nu6(ou6 ou6Var, od6 od6Var) {
        this.H = ou6Var;
        float[] fArr = new float[16];
        this.A = fArr;
        float[] fArr2 = new float[16];
        this.B = fArr2;
        float[] fArr3 = new float[16];
        this.C = fArr3;
        this.x = od6Var;
        Matrix.setIdentityM(fArr, 0);
        Matrix.setIdentityM(fArr2, 0);
        Matrix.setIdentityM(fArr3, 0);
        this.E = 3.1415927f;
    }

    public final synchronized void a(float f, float[] fArr) {
        float[] fArr2 = this.A;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        float f2 = -f;
        this.E = f2;
        Matrix.setRotateM(this.B, 0, -this.D, (float) Math.cos(f2), (float) Math.sin(this.E), 0.0f);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onDrawFrame(GL10 gl10) {
        float[] fArr;
        Object objJ;
        synchronized (this) {
            Matrix.multiplyMM(this.G, 0, this.A, 0, this.C, 0);
            Matrix.multiplyMM(this.F, 0, this.B, 0, this.G, 0);
        }
        Matrix.multiplyMM(this.z, 0, this.y, 0, this.F, 0);
        od6 od6Var = this.x;
        float[] fArr2 = this.z;
        GLES20.glClear(16384);
        try {
            ve2.g();
        } catch (qn2 e) {
            q40.m("SceneRenderer", "Failed to draw a frame", e);
        }
        if (od6Var.x.compareAndSet(true, false)) {
            SurfaceTexture surfaceTexture = od6Var.G;
            surfaceTexture.getClass();
            surfaceTexture.updateTexImage();
            try {
                ve2.g();
            } catch (qn2 e2) {
                q40.m("SceneRenderer", "Failed to draw a frame", e2);
            }
            if (od6Var.y.compareAndSet(true, false)) {
                Matrix.setIdentityM(od6Var.D, 0);
            }
            long timestamp = od6Var.G.getTimestamp();
            z40 z40Var = od6Var.B;
            synchronized (z40Var) {
                objJ = z40Var.J(timestamp, false);
            }
            Long l = (Long) objJ;
            if (l != null) {
                cj2 cj2Var = od6Var.A;
                float[] fArr3 = od6Var.D;
                float[] fArr4 = (float[]) ((z40) cj2Var.B).L(l.longValue());
                if (fArr4 != null) {
                    float[] fArr5 = (float[]) cj2Var.A;
                    float f = fArr4[0];
                    float f2 = -fArr4[1];
                    float f3 = -fArr4[2];
                    float length = Matrix.length(f, f2, f3);
                    if (length != 0.0f) {
                        Matrix.setRotateM(fArr5, 0, (float) Math.toDegrees(length), f / length, f2 / length, f3 / length);
                    } else {
                        Matrix.setIdentityM(fArr5, 0);
                    }
                    if (!cj2Var.y) {
                        cj2.c((float[]) cj2Var.z, (float[]) cj2Var.A);
                        cj2Var.y = true;
                    }
                    Matrix.multiplyMM(fArr3, 0, (float[]) cj2Var.z, 0, (float[]) cj2Var.A, 0);
                }
            }
            xc5 xc5Var = (xc5) od6Var.C.L(timestamp);
            if (xc5Var != null) {
                yc5 yc5Var = od6Var.z;
                yc5Var.getClass();
                if (yc5.c(xc5Var)) {
                    yc5Var.a = xc5Var.c;
                    z40 z40Var2 = xc5Var.a.a[0];
                    z40 z40Var3 = new z40();
                    float[] fArr6 = (float[]) z40Var2.c;
                    z40Var3.a = fArr6.length / 3;
                    z40Var3.c = ve2.i(fArr6);
                    z40Var3.d = ve2.i((float[]) z40Var2.d);
                    int i = z40Var2.b;
                    if (i == 1) {
                        z40Var3.b = 5;
                    } else if (i != 2) {
                        z40Var3.b = 4;
                    } else {
                        z40Var3.b = 6;
                    }
                    yc5Var.g = z40Var3;
                    if (!xc5Var.d) {
                        z40 z40Var4 = xc5Var.b.a[0];
                        float[] fArr7 = (float[]) z40Var4.c;
                        int length2 = fArr7.length;
                        ve2.i(fArr7);
                        ve2.i((float[]) z40Var4.d);
                    }
                }
            }
        }
        Matrix.multiplyMM(od6Var.E, 0, fArr2, 0, od6Var.D, 0);
        yc5 yc5Var2 = od6Var.z;
        int i2 = od6Var.F;
        float[] fArr8 = od6Var.E;
        z40 z40Var5 = (z40) yc5Var2.g;
        if (z40Var5 == null) {
            return;
        }
        int i3 = yc5Var2.a;
        if (i3 == 1) {
            fArr = yc5.j;
        } else {
            fArr = i3 == 2 ? yc5.k : yc5.i;
        }
        GLES20.glUniformMatrix3fv(yc5Var2.c, 1, false, fArr, 0);
        GLES20.glUniformMatrix4fv(yc5Var2.b, 1, false, fArr8, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i2);
        GLES20.glUniform1i(yc5Var2.f, 0);
        try {
            ve2.g();
        } catch (qn2 e3) {
            q40.m("ProjectionRenderer", "Failed to bind uniforms", e3);
        }
        GLES20.glVertexAttribPointer(yc5Var2.d, 3, 5126, false, 12, (Buffer) z40Var5.c);
        try {
            ve2.g();
        } catch (qn2 e4) {
            q40.m("ProjectionRenderer", "Failed to load position data", e4);
        }
        GLES20.glVertexAttribPointer(yc5Var2.e, 2, 5126, false, 8, (Buffer) z40Var5.d);
        try {
            ve2.g();
        } catch (qn2 e5) {
            q40.m("ProjectionRenderer", "Failed to load texture data", e5);
        }
        GLES20.glDrawArrays(z40Var5.b, 0, z40Var5.a);
        try {
            ve2.g();
        } catch (qn2 e6) {
            q40.m("ProjectionRenderer", "Failed to render", e6);
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceChanged(GL10 gl10, int i, int i2) {
        GLES20.glViewport(0, 0, i, i2);
        float f = i / i2;
        Matrix.perspectiveM(this.y, 0, f > 1.0f ? (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / ((double) f))) * 2.0d) : 90.0f, f, 0.1f, 100.0f);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        ou6 ou6Var = this.H;
        ou6Var.B.post(new wp5(ou6Var, 8, this.x.c()));
    }
}
