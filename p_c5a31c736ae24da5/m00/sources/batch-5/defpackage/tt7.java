package defpackage;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tt7 implements GLSurfaceView.Renderer {
    public static final String[] E = {"y_tex", "u_tex", "v_tex"};
    public static final FloatBuffer F = ve2.i(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f});
    public wd7 D;
    public final ut7 x;
    public final int[] y = new int[3];
    public final int[] z = new int[3];
    public final int[] A = new int[3];
    public final int[] B = new int[3];
    public final AtomicReference C = new AtomicReference();

    public tt7(ut7 ut7Var) {
        this.x = ut7Var;
        for (int i = 0; i < 3; i++) {
            int[] iArr = this.A;
            this.B[i] = -1;
            iArr[i] = -1;
        }
    }

    public final void a() {
        int[] iArr = this.y;
        try {
            GLES20.glGenTextures(3, iArr, 0);
            for (int i = 0; i < 3; i++) {
                wd7 wd7Var = this.D;
                GLES20.glUniform1i(GLES20.glGetUniformLocation(wd7Var.y, E[i]), i);
                GLES20.glActiveTexture(33984 + i);
                ve2.d(3553, iArr[i]);
            }
            ve2.g();
        } catch (qn2 e) {
            q40.m("VideoDecoderGLSV", "Failed to set up the textures", e);
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onDrawFrame(GL10 gl10) {
        if (this.C.getAndSet(null) == null) {
            return;
        }
        q80.b();
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceChanged(GL10 gl10, int i, int i2) {
        GLES20.glViewport(0, 0, i, i2);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        int[] iArr = this.z;
        try {
            wd7 wd7Var = new wd7("varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n", "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n");
            this.D = wd7Var;
            GLES20.glVertexAttribPointer(wd7Var.s("in_pos"), 2, 5126, false, 0, (Buffer) F);
            iArr[0] = this.D.s("in_tc_y");
            iArr[1] = this.D.s("in_tc_u");
            iArr[2] = this.D.s("in_tc_v");
            GLES20.glGetUniformLocation(this.D.y, "mColorConversion");
            ve2.g();
            a();
            ve2.g();
        } catch (qn2 e) {
            q40.m("VideoDecoderGLSV", "Failed to set up the textures and program", e);
        }
    }
}
