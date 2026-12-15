package defpackage;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class hb0 implements jh3, Serializable {
    public static final Object NO_RECEIVER = gb0.y;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient jh3 reflected;
    private final String signature;

    public hb0(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // defpackage.jh3
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // defpackage.jh3
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public jh3 compute() {
        jh3 jh3Var = this.reflected;
        if (jh3Var != null) {
            return jh3Var;
        }
        jh3 jh3VarComputeReflected = computeReflected();
        this.reflected = jh3VarComputeReflected;
        return jh3VarComputeReflected;
    }

    public abstract jh3 computeReflected();

    @Override // defpackage.ih3
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    @Override // defpackage.jh3
    public String getName() {
        return this.name;
    }

    public ci3 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? iz5.a.c(cls) : iz5.a.b(cls);
    }

    @Override // defpackage.jh3
    public List<hj3> getParameters() {
        return getReflected().getParameters();
    }

    public abstract jh3 getReflected();

    @Override // defpackage.jh3
    public fk3 getReturnType() {
        return getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // defpackage.jh3
    public List<ik3> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // defpackage.jh3
    public nk3 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // defpackage.jh3
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // defpackage.jh3
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // defpackage.jh3
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
