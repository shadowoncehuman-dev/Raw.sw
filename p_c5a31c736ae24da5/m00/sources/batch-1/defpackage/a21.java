package defpackage;

import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a21 {
    public static final String b = fa2.r("Data");
    public static final a21 c;
    public final HashMap a;

    static {
        a21 a21Var = new a21(new HashMap());
        b(a21Var);
        c = a21Var;
    }

    public a21(a21 a21Var) {
        this.a = new HashMap(a21Var.a);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0034 */
    /* JADX WARN: Code duplicated, block: B:51:0x005c */
    /* JADX WARN: Multi-variable type inference failed */
    public static a21 a(byte[] bArr) throws Throwable {
        Throwable th;
        Throwable e;
        Throwable e2;
        ObjectInputStream objectInputStream;
        String str = b;
        ObjectInputStream objectInputStream2 = 0;
        if (bArr.length > 10240) {
            a66.m("Data cannot occupy more than 10240 bytes when serialized");
            return null;
        }
        HashMap map = new HashMap();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            try {
                try {
                    try {
                        objectInputStream = new ObjectInputStream(byteArrayInputStream);
                        try {
                            for (int i = objectInputStream.readInt(); i > 0; i--) {
                                map.put(objectInputStream.readUTF(), objectInputStream.readObject());
                            }
                        } catch (IOException e3) {
                            e2 = e3;
                            Log.e(str, "Error in Data#fromByteArray: ", e2);
                            if (objectInputStream != null) {
                            }
                            try {
                                byteArrayInputStream.close();
                            } catch (IOException e4) {
                                Log.e(str, "Error in Data#fromByteArray: ", e4);
                            }
                            return new a21(map);
                        } catch (ClassNotFoundException e5) {
                            e2 = e5;
                            Log.e(str, "Error in Data#fromByteArray: ", e2);
                            if (objectInputStream != null) {
                            }
                            try {
                                byteArrayInputStream.close();
                            } catch (IOException e6) {
                                Log.e(str, "Error in Data#fromByteArray: ", e6);
                            }
                            return new a21(map);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        objectInputStream2 = bArr;
                        if (objectInputStream2 != 0) {
                            try {
                                objectInputStream2.close();
                            } catch (IOException e7) {
                                Log.e(str, "Error in Data#fromByteArray: ", e7);
                            }
                        }
                        try {
                            byteArrayInputStream.close();
                            throw th;
                        } catch (IOException e8) {
                            Log.e(str, "Error in Data#fromByteArray: ", e8);
                            throw th;
                        }
                    }
                } catch (IOException e9) {
                    e = e9;
                    e2 = e;
                    objectInputStream = null;
                    Log.e(str, "Error in Data#fromByteArray: ", e2);
                    if (objectInputStream != null) {
                        try {
                            objectInputStream.close();
                        } catch (IOException e10) {
                            Log.e(str, "Error in Data#fromByteArray: ", e10);
                        }
                    }
                    try {
                        byteArrayInputStream.close();
                    } catch (IOException e11) {
                        Log.e(str, "Error in Data#fromByteArray: ", e11);
                    }
                    return new a21(map);
                } catch (ClassNotFoundException e12) {
                    e = e12;
                    e2 = e;
                    objectInputStream = null;
                    Log.e(str, "Error in Data#fromByteArray: ", e2);
                    if (objectInputStream != null) {
                        try {
                            objectInputStream.close();
                        } catch (IOException e13) {
                            Log.e(str, "Error in Data#fromByteArray: ", e13);
                        }
                    }
                    try {
                        byteArrayInputStream.close();
                    } catch (IOException e14) {
                        Log.e(str, "Error in Data#fromByteArray: ", e14);
                    }
                    return new a21(map);
                } catch (Throwable th3) {
                    th = th3;
                    if (objectInputStream2 != 0) {
                        try {
                            objectInputStream2.close();
                        } catch (IOException e15) {
                            Log.e(str, "Error in Data#fromByteArray: ", e15);
                        }
                    }
                    try {
                        byteArrayInputStream.close();
                        throw th;
                    } catch (IOException e16) {
                        Log.e(str, "Error in Data#fromByteArray: ", e16);
                        throw th;
                    }
                }
                byteArrayInputStream.close();
            } catch (IOException e17) {
                Log.e(str, "Error in Data#fromByteArray: ", e17);
            }
            objectInputStream.close();
        } catch (IOException e18) {
            Log.e(str, "Error in Data#fromByteArray: ", e18);
        }
        return new a21(map);
    }

    public static byte[] b(a21 a21Var) throws Throwable {
        Throwable th;
        IOException e;
        String str = b;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream = null;
        try {
            try {
                ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(byteArrayOutputStream);
                try {
                    objectOutputStream2.writeInt(a21Var.a.size());
                    for (Map.Entry entry : a21Var.a.entrySet()) {
                        objectOutputStream2.writeUTF((String) entry.getKey());
                        objectOutputStream2.writeObject(entry.getValue());
                    }
                    try {
                        objectOutputStream2.close();
                    } catch (IOException e2) {
                        Log.e(str, "Error in Data#toByteArray: ", e2);
                    }
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e3) {
                        Log.e(str, "Error in Data#toByteArray: ", e3);
                    }
                    if (byteArrayOutputStream.size() <= 10240) {
                        return byteArrayOutputStream.toByteArray();
                    }
                    a66.m("Data cannot occupy more than 10240 bytes when serialized");
                    return null;
                } catch (IOException e4) {
                    e = e4;
                    objectOutputStream = objectOutputStream2;
                    Log.e(str, "Error in Data#toByteArray: ", e);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    if (objectOutputStream != null) {
                        try {
                            objectOutputStream.close();
                        } catch (IOException e5) {
                            Log.e(str, "Error in Data#toByteArray: ", e5);
                        }
                    }
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e6) {
                        Log.e(str, "Error in Data#toByteArray: ", e6);
                    }
                    return byteArray;
                } catch (Throwable th2) {
                    th = th2;
                    objectOutputStream = objectOutputStream2;
                    if (objectOutputStream != null) {
                        try {
                            objectOutputStream.close();
                        } catch (IOException e7) {
                            Log.e(str, "Error in Data#toByteArray: ", e7);
                        }
                    }
                    try {
                        byteArrayOutputStream.close();
                        throw th;
                    } catch (IOException e8) {
                        Log.e(str, "Error in Data#toByteArray: ", e8);
                        throw th;
                    }
                }
            } catch (IOException e9) {
                e = e9;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && a21.class == obj.getClass()) {
                HashMap map = ((a21) obj).a;
                HashMap map2 = this.a;
                Set<String> setKeySet = map2.keySet();
                if (setKeySet.equals(map.keySet())) {
                    for (String str : setKeySet) {
                        Object obj2 = map2.get(str);
                        Object obj3 = map.get(str);
                        if (!((obj2 == null || obj3 == null) ? obj2 == obj3 : ((obj2 instanceof Object[]) && (obj3 instanceof Object[])) ? Arrays.deepEquals((Object[]) obj2, (Object[]) obj3) : obj2.equals(obj3))) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Data {");
        HashMap map = this.a;
        if (!map.isEmpty()) {
            for (String str : map.keySet()) {
                sb.append(str);
                sb.append(" : ");
                Object obj = map.get(str);
                if (obj instanceof Object[]) {
                    sb.append(Arrays.toString((Object[]) obj));
                } else {
                    sb.append(obj);
                }
                sb.append(", ");
            }
        }
        sb.append("}");
        return sb.toString();
    }

    public a21(HashMap map) {
        this.a = new HashMap(map);
    }
}
