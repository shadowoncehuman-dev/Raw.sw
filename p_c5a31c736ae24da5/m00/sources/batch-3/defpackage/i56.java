package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public enum i56 {
    UNKNOWN(0),
    DOUBLE,
    /* JADX INFO: Fake field, exist only in values array */
    INT,
    LONG,
    STRING,
    /* JADX INFO: Fake field, exist only in values array */
    BOOLEAN,
    /* JADX INFO: Fake field, exist only in values array */
    FLOAT,
    WRITEABLE_ARRAY,
    WRITEABLE_MAP,
    /* JADX INFO: Fake field, exist only in values array */
    JS_MODULE,
    /* JADX INFO: Fake field, exist only in values array */
    SHARED_OBJECT,
    JS_TYPED_ARRAY,
    JS_ARRAY_BUFFER,
    NATIVE_ARRAY_BUFFER,
    MAP,
    COLLECTION,
    DOUBLE_ARRAY,
    INT_ARRAY,
    /* JADX INFO: Fake field, exist only in values array */
    LONG_ARRAY,
    FLOAT_ARRAY,
    BOOLEAN_ARRAY,
    ARRAY_BUFFER;

    public final int x;

    /* JADX WARN: Illegal instructions before constructor call */
    i56() {
        int i = q23.w;
        q23.w = i + 1;
        this(1 << i);
    }

    i56(int i) {
        this.x = i;
    }
}
