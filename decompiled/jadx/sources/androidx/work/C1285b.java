package androidx.work;

import android.util.Log;
import com.baidu.p055ar.C3050d0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import p614rp.C18248r0;
import p748y5.AbstractC20542j;

/* JADX INFO: renamed from: androidx.work.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1285b {

    /* JADX INFO: renamed from: b */
    public static final String f6022b = AbstractC20542j.m96938f("Data");

    /* JADX INFO: renamed from: c */
    public static final C1285b f6023c = new a().m6844a();

    /* JADX INFO: renamed from: a */
    public Map<String, Object> f6024a;

    /* JADX INFO: renamed from: androidx.work.b$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public Map<String, Object> f6025a = new HashMap();

        /* JADX INFO: renamed from: a */
        public C1285b m6844a() throws Throwable {
            C1285b c1285b = new C1285b((Map<String, ?>) this.f6025a);
            C1285b.m6840k(c1285b);
            return c1285b;
        }

        /* JADX INFO: renamed from: b */
        public a m6845b(String str, Object obj) {
            if (obj == null) {
                this.f6025a.put(str, null);
                return this;
            }
            Class<?> cls = obj.getClass();
            if (cls == Boolean.class || cls == Byte.class || cls == Integer.class || cls == Long.class || cls == Float.class || cls == Double.class || cls == String.class || cls == Boolean[].class || cls == Byte[].class || cls == Integer[].class || cls == Long[].class || cls == Float[].class || cls == Double[].class || cls == String[].class) {
                this.f6025a.put(str, obj);
                return this;
            }
            if (cls == boolean[].class) {
                this.f6025a.put(str, C1285b.m6833a((boolean[]) obj));
                return this;
            }
            if (cls == byte[].class) {
                this.f6025a.put(str, C1285b.m6834b((byte[]) obj));
                return this;
            }
            if (cls == int[].class) {
                this.f6025a.put(str, C1285b.m6837e((int[]) obj));
                return this;
            }
            if (cls == long[].class) {
                this.f6025a.put(str, C1285b.m6838f((long[]) obj));
                return this;
            }
            if (cls == float[].class) {
                this.f6025a.put(str, C1285b.m6836d((float[]) obj));
                return this;
            }
            if (cls == double[].class) {
                this.f6025a.put(str, C1285b.m6835c((double[]) obj));
                return this;
            }
            C3050d0.m13405a("Key %s has invalid type %s", new Object[]{str, cls});
            return null;
        }

        /* JADX INFO: renamed from: c */
        public a m6846c(Map<String, Object> map) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                m6845b(entry.getKey(), entry.getValue());
            }
            return this;
        }

        /* JADX INFO: renamed from: d */
        public a m6847d(String str, String str2) {
            this.f6025a.put(str, str2);
            return this;
        }
    }

    public C1285b(C1285b c1285b) {
        this.f6024a = new HashMap(c1285b.f6024a);
    }

    /* JADX INFO: renamed from: a */
    public static Boolean[] m6833a(boolean[] zArr) {
        Boolean[] boolArr = new Boolean[zArr.length];
        for (int i10 = 0; i10 < zArr.length; i10++) {
            boolArr[i10] = Boolean.valueOf(zArr[i10]);
        }
        return boolArr;
    }

    /* JADX INFO: renamed from: b */
    public static Byte[] m6834b(byte[] bArr) {
        Byte[] bArr2 = new Byte[bArr.length];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            bArr2[i10] = Byte.valueOf(bArr[i10]);
        }
        return bArr2;
    }

    /* JADX INFO: renamed from: c */
    public static Double[] m6835c(double[] dArr) {
        Double[] dArr2 = new Double[dArr.length];
        for (int i10 = 0; i10 < dArr.length; i10++) {
            dArr2[i10] = Double.valueOf(dArr[i10]);
        }
        return dArr2;
    }

    /* JADX INFO: renamed from: d */
    public static Float[] m6836d(float[] fArr) {
        Float[] fArr2 = new Float[fArr.length];
        for (int i10 = 0; i10 < fArr.length; i10++) {
            fArr2[i10] = Float.valueOf(fArr[i10]);
        }
        return fArr2;
    }

    /* JADX INFO: renamed from: e */
    public static Integer[] m6837e(int[] iArr) {
        Integer[] numArr = new Integer[iArr.length];
        for (int i10 = 0; i10 < iArr.length; i10++) {
            numArr[i10] = Integer.valueOf(iArr[i10]);
        }
        return numArr;
    }

    /* JADX INFO: renamed from: f */
    public static Long[] m6838f(long[] jArr) {
        Long[] lArr = new Long[jArr.length];
        for (int i10 = 0; i10 < jArr.length; i10++) {
            lArr[i10] = Long.valueOf(jArr[i10]);
        }
        return lArr;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0061 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0031 A[EXC_TOP_SPLITTER, PHI: r3
      0x0031: PHI (r3v8 java.io.ObjectInputStream) = (r3v7 java.io.ObjectInputStream), (r3v10 java.io.ObjectInputStream) binds: [B:31:0x0056, B:7:0x001b] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX INFO: renamed from: g */
    public static C1285b m6839g(byte[] bArr) throws Throwable {
        Throwable th2;
        ObjectInputStream objectInputStream;
        Throwable e10;
        if (bArr.length > 10240) {
            C18248r0.m88772a("Data cannot occupy more than 10240 bytes when serialized");
            return null;
        }
        HashMap map = new HashMap();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        ObjectInputStream objectInputStream2 = null;
        try {
            try {
                try {
                    try {
                        objectInputStream = new ObjectInputStream(byteArrayInputStream);
                        try {
                            for (int i10 = objectInputStream.readInt(); i10 > 0; i10--) {
                                map.put(objectInputStream.readUTF(), objectInputStream.readObject());
                            }
                        } catch (IOException e11) {
                            e10 = e11;
                            Log.e(f6022b, "Error in Data#fromByteArray: ", e10);
                            if (objectInputStream != null) {
                            }
                            byteArrayInputStream.close();
                            return new C1285b(map);
                        } catch (ClassNotFoundException e12) {
                            e10 = e12;
                            Log.e(f6022b, "Error in Data#fromByteArray: ", e10);
                            if (objectInputStream != null) {
                            }
                            byteArrayInputStream.close();
                            return new C1285b(map);
                        }
                    } catch (Throwable th3) {
                        th2 = th3;
                        if (0 != 0) {
                            try {
                                objectInputStream2.close();
                            } catch (IOException e13) {
                                Log.e(f6022b, "Error in Data#fromByteArray: ", e13);
                            }
                        }
                        try {
                            byteArrayInputStream.close();
                            throw th2;
                        } catch (IOException e14) {
                            Log.e(f6022b, "Error in Data#fromByteArray: ", e14);
                            throw th2;
                        }
                    }
                } catch (IOException e15) {
                    e = e15;
                    Throwable th4 = e;
                    objectInputStream = null;
                    e10 = th4;
                    Log.e(f6022b, "Error in Data#fromByteArray: ", e10);
                    if (objectInputStream != null) {
                        objectInputStream.close();
                    }
                    byteArrayInputStream.close();
                    return new C1285b(map);
                } catch (ClassNotFoundException e16) {
                    e = e16;
                    Throwable th5 = e;
                    objectInputStream = null;
                    e10 = th5;
                    Log.e(f6022b, "Error in Data#fromByteArray: ", e10);
                    if (objectInputStream != null) {
                        objectInputStream.close();
                    }
                    byteArrayInputStream.close();
                    return new C1285b(map);
                } catch (Throwable th6) {
                    th2 = th6;
                    if (0 != 0) {
                        objectInputStream2.close();
                    }
                    byteArrayInputStream.close();
                    throw th2;
                }
                byteArrayInputStream.close();
            } catch (IOException e17) {
                Log.e(f6022b, "Error in Data#fromByteArray: ", e17);
            }
            objectInputStream.close();
        } catch (IOException e18) {
            Log.e(f6022b, "Error in Data#fromByteArray: ", e18);
        }
        return new C1285b(map);
    }

    /* JADX INFO: renamed from: k */
    public static byte[] m6840k(C1285b c1285b) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream = null;
        try {
            try {
                ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(byteArrayOutputStream);
                try {
                    objectOutputStream2.writeInt(c1285b.m6843j());
                    for (Map.Entry<String, Object> entry : c1285b.f6024a.entrySet()) {
                        objectOutputStream2.writeUTF(entry.getKey());
                        objectOutputStream2.writeObject(entry.getValue());
                    }
                    try {
                        objectOutputStream2.close();
                    } catch (IOException e10) {
                        Log.e(f6022b, "Error in Data#toByteArray: ", e10);
                    }
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e11) {
                        Log.e(f6022b, "Error in Data#toByteArray: ", e11);
                    }
                    if (byteArrayOutputStream.size() <= 10240) {
                        return byteArrayOutputStream.toByteArray();
                    }
                    C18248r0.m88772a("Data cannot occupy more than 10240 bytes when serialized");
                    return null;
                } catch (IOException e12) {
                    e = e12;
                    objectOutputStream = objectOutputStream2;
                    Log.e(f6022b, "Error in Data#toByteArray: ", e);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    if (objectOutputStream != null) {
                        try {
                            objectOutputStream.close();
                        } catch (IOException e13) {
                            Log.e(f6022b, "Error in Data#toByteArray: ", e13);
                        }
                    }
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e14) {
                        Log.e(f6022b, "Error in Data#toByteArray: ", e14);
                    }
                    return byteArray;
                } catch (Throwable th2) {
                    th = th2;
                    objectOutputStream = objectOutputStream2;
                    if (objectOutputStream != null) {
                        try {
                            objectOutputStream.close();
                        } catch (IOException e15) {
                            Log.e(f6022b, "Error in Data#toByteArray: ", e15);
                        }
                    }
                    try {
                        byteArrayOutputStream.close();
                        throw th;
                    } catch (IOException e16) {
                        Log.e(f6022b, "Error in Data#toByteArray: ", e16);
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e17) {
            e = e17;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1285b.class != obj.getClass()) {
            return false;
        }
        C1285b c1285b = (C1285b) obj;
        Set<String> setKeySet = this.f6024a.keySet();
        if (!setKeySet.equals(c1285b.f6024a.keySet())) {
            return false;
        }
        for (String str : setKeySet) {
            Object obj2 = this.f6024a.get(str);
            Object obj3 = c1285b.f6024a.get(str);
            if (!((obj2 == null || obj3 == null) ? obj2 == obj3 : ((obj2 instanceof Object[]) && (obj3 instanceof Object[])) ? Arrays.deepEquals((Object[]) obj2, (Object[]) obj3) : obj2.equals(obj3))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public Map<String, Object> m6841h() {
        return Collections.unmodifiableMap(this.f6024a);
    }

    public int hashCode() {
        return this.f6024a.hashCode() * 31;
    }

    /* JADX INFO: renamed from: i */
    public String m6842i(String str) {
        Object obj = this.f6024a.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public int m6843j() {
        return this.f6024a.size();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Data {");
        if (!this.f6024a.isEmpty()) {
            for (String str : this.f6024a.keySet()) {
                sb2.append(str);
                sb2.append(" : ");
                Object obj = this.f6024a.get(str);
                if (obj instanceof Object[]) {
                    sb2.append(Arrays.toString((Object[]) obj));
                } else {
                    sb2.append(obj);
                }
                sb2.append(", ");
            }
        }
        sb2.append("}");
        return sb2.toString();
    }

    public C1285b() {
    }

    public C1285b(Map<String, ?> map) {
        this.f6024a = new HashMap(map);
    }
}
