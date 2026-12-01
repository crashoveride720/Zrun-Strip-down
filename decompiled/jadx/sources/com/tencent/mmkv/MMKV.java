package com.tencent.mmkv;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import dalvik.annotation.optimization.FastNative;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import p561pj.EnumC17466b;
import p561pj.EnumC17467c;
import p561pj.InterfaceC17465a;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes3.dex */
public class MMKV implements SharedPreferences, SharedPreferences.Editor {

    /* JADX INFO: renamed from: a */
    public static final EnumMap<EnumC17467c, Integer> f66426a;

    /* JADX INFO: renamed from: b */
    public static final EnumMap<EnumC17466b, Integer> f66427b;

    /* JADX INFO: renamed from: c */
    public static final EnumC17466b[] f66428c;

    /* JADX INFO: renamed from: d */
    public static final Set<Long> f66429d;

    /* JADX INFO: renamed from: e */
    public static String f66430e;

    /* JADX INFO: renamed from: f */
    public static boolean f66431f;

    /* JADX INFO: renamed from: g */
    public static final HashMap<String, Parcelable.Creator<?>> f66432g;

    /* JADX INFO: renamed from: h */
    public static boolean f66433h;
    private final long nativeHandle;

    /* JADX INFO: renamed from: com.tencent.mmkv.MMKV$a */
    public static /* synthetic */ class C11724a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f66434a;

        static {
            int[] iArr = new int[EnumC17466b.values().length];
            f66434a = iArr;
            try {
                iArr[EnumC17466b.LevelDebug.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f66434a[EnumC17466b.LevelWarning.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f66434a[EnumC17466b.LevelError.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f66434a[EnumC17466b.LevelNone.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f66434a[EnumC17466b.LevelInfo.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: com.tencent.mmkv.MMKV$b */
    public interface InterfaceC11725b {
        void loadLibrary(String str);
    }

    static {
        EnumMap<EnumC17467c, Integer> enumMap = new EnumMap<>(EnumC17467c.class);
        f66426a = enumMap;
        enumMap.put(EnumC17467c.OnErrorDiscard, 0);
        enumMap.put(EnumC17467c.OnErrorRecover, 1);
        EnumMap<EnumC17466b, Integer> enumMap2 = new EnumMap<>(EnumC17466b.class);
        f66427b = enumMap2;
        EnumC17466b enumC17466b = EnumC17466b.LevelDebug;
        enumMap2.put(enumC17466b, 0);
        EnumC17466b enumC17466b2 = EnumC17466b.LevelInfo;
        enumMap2.put(enumC17466b2, 1);
        EnumC17466b enumC17466b3 = EnumC17466b.LevelWarning;
        enumMap2.put(enumC17466b3, 2);
        EnumC17466b enumC17466b4 = EnumC17466b.LevelError;
        enumMap2.put(enumC17466b4, 3);
        EnumC17466b enumC17466b5 = EnumC17466b.LevelNone;
        enumMap2.put(enumC17466b5, 4);
        f66428c = new EnumC17466b[]{enumC17466b, enumC17466b2, enumC17466b3, enumC17466b4, enumC17466b5};
        f66429d = new HashSet();
        f66430e = null;
        f66431f = true;
        f66432g = new HashMap<>();
        f66433h = false;
    }

    public MMKV(long j10) {
        this.nativeHandle = j10;
    }

    /* JADX INFO: renamed from: B */
    public static void m63891B(EnumC17466b enumC17466b, String str) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        StackTraceElement stackTraceElement = stackTrace[stackTrace.length - 1];
        Integer num = f66427b.get(enumC17466b);
        mmkvLogImp(num == null ? 0 : num.intValue(), stackTraceElement.getFileName(), stackTraceElement.getLineNumber(), stackTraceElement.getMethodName(), str);
    }

    /* JADX INFO: renamed from: a */
    public static MMKV m63892a(long j10, String str, int i10) throws RuntimeException {
        String strConcat;
        if (j10 == 0) {
            throw new RuntimeException("Fail to create an MMKV instance [" + str + "] in JNI");
        }
        if (!f66431f) {
            return new MMKV(j10);
        }
        Set<Long> set = f66429d;
        synchronized (set) {
            try {
                if (!set.contains(Long.valueOf(j10))) {
                    if (!checkProcessMode(j10)) {
                        if (i10 == 1) {
                            strConcat = "Opening a multi-process MMKV instance [" + str + "] with SINGLE_PROCESS_MODE!";
                        } else {
                            strConcat = ("Opening an MMKV instance [" + str + "] with MULTI_PROCESS_MODE, ").concat("while it's already been opened with SINGLE_PROCESS_MODE by someone somewhere else!");
                        }
                        throw new IllegalArgumentException(strConcat);
                    }
                    set.add(Long.valueOf(j10));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return new MMKV(j10);
    }

    private native long actualSize(long j10);

    private native String[] allKeys(long j10, boolean z10);

    public static native long backupAllToDirectory(String str);

    public static native boolean backupOneToDirectory(String str, String str2, String str3);

    private static native boolean checkProcessMode(long j10);

    private native boolean containsKey(long j10, String str);

    private native long count(long j10, boolean z10);

    private static native long createNB(int i10);

    private native boolean decodeBool(long j10, String str, boolean z10);

    private native byte[] decodeBytes(long j10, String str);

    private native double decodeDouble(long j10, String str, double d10);

    private native float decodeFloat(long j10, String str, float f10);

    private native int decodeInt(long j10, String str, int i10);

    private native long decodeLong(long j10, String str, long j11);

    private native String decodeString(long j10, String str, String str2);

    private native String[] decodeStringSet(long j10, String str);

    private static native void destroyNB(long j10, int i10);

    private native boolean encodeBool(long j10, String str, boolean z10);

    private native boolean encodeBool_2(long j10, String str, boolean z10, int i10);

    private native boolean encodeBytes(long j10, String str, byte[] bArr);

    private native boolean encodeBytes_2(long j10, String str, byte[] bArr, int i10);

    private native boolean encodeDouble(long j10, String str, double d10);

    private native boolean encodeDouble_2(long j10, String str, double d10, int i10);

    private native boolean encodeFloat(long j10, String str, float f10);

    private native boolean encodeFloat_2(long j10, String str, float f10, int i10);

    private native boolean encodeInt(long j10, String str, int i10);

    private native boolean encodeInt_2(long j10, String str, int i10, int i11);

    private native boolean encodeLong(long j10, String str, long j11);

    private native boolean encodeLong_2(long j10, String str, long j11, int i10);

    private native boolean encodeSet(long j10, String str, String[] strArr);

    private native boolean encodeSet_2(long j10, String str, String[] strArr, int i10);

    private native boolean encodeString(long j10, String str, String str2);

    private native boolean encodeString_2(long j10, String str, String str2, int i10);

    private static native long getDefaultMMKV(int i10, String str);

    private static native long getMMKVWithAshmemFD(String str, int i10, int i11, String str2);

    private static native long getMMKVWithID(String str, int i10, String str2, String str3, long j10);

    private static native long getMMKVWithIDAndSize(String str, int i10, int i11, String str2);

    private native boolean isCompareBeforeSetEnabled();

    @FastNative
    private native boolean isEncryptionEnabled();

    @FastNative
    private native boolean isExpirationEnabled();

    public static native boolean isFileValid(String str, String str2);

    /* JADX INFO: renamed from: j */
    public static MMKV m63893j() throws RuntimeException {
        if (f66430e != null) {
            return m63892a(getDefaultMMKV(1, null), "DefaultMMKV", 1);
        }
        C18248r0.m88772a("You should Call MMKV.initialize() first.");
        return null;
    }

    private static native void jniInitialize(String str, String str2, int i10, boolean z10);

    /* JADX INFO: renamed from: k */
    public static void m63894k() {
        synchronized (f66429d) {
            f66431f = false;
        }
        Log.i("MMKV", "Disable checkProcessMode()");
    }

    /* JADX INFO: renamed from: l */
    public static String m63895l(String str, String str2, InterfaceC11725b interfaceC11725b, EnumC17466b enumC17466b, boolean z10) {
        if (interfaceC11725b != null) {
            interfaceC11725b.loadLibrary("mmkv");
        } else {
            System.loadLibrary("mmkv");
        }
        jniInitialize(str, str2, m63899w(enumC17466b), z10);
        f66430e = str;
        return str;
    }

    /* JADX INFO: renamed from: m */
    public static void m63896m() {
        synchronized (f66429d) {
            f66431f = true;
        }
        Log.i("MMKV", "Enable checkProcessMode()");
    }

    private static void mmkvLogImp(int i10, String str, int i11, String str2, String str3) {
        int i12 = C11724a.f66434a[f66428c[i10].ordinal()];
        if (i12 == 1) {
            Log.d("MMKV", str3);
            return;
        }
        if (i12 == 2) {
            Log.w("MMKV", str3);
        } else if (i12 == 3) {
            Log.e("MMKV", str3);
        } else {
            if (i12 != 5) {
                return;
            }
            Log.i("MMKV", str3);
        }
    }

    @FastNative
    private native void nativeEnableCompareBeforeSet();

    private static void onContentChangedByOuterProcess(String str) {
    }

    public static native void onExit();

    private static int onMMKVCRCCheckFail(String str) {
        EnumC17467c enumC17467c = EnumC17467c.OnErrorDiscard;
        m63891B(EnumC17466b.LevelInfo, "Recover strategic for " + str + " is " + enumC17467c);
        Integer num = f66426a.get(enumC17467c);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    private static int onMMKVFileLengthError(String str) {
        EnumC17467c enumC17467c = EnumC17467c.OnErrorDiscard;
        m63891B(EnumC17466b.LevelInfo, "Recover strategic for " + str + " is " + enumC17467c);
        Integer num = f66426a.get(enumC17467c);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static native int pageSize();

    public static native boolean removeStorage(String str, String str2);

    private native void removeValueForKey(long j10, String str);

    public static native long restoreAllFromDirectory(String str);

    public static native boolean restoreOneMMKVFromDirectory(String str, String str2, String str3);

    private static native void setCallbackHandler(boolean z10, boolean z11);

    private static native void setLogLevel(int i10);

    private static native void setWantsContentChangeNotify(boolean z10);

    private native void sync(boolean z10);

    private native long totalSize(long j10);

    /* JADX INFO: renamed from: u */
    public static String m63897u(Context context) {
        return m63898v(context, context.getFilesDir().getAbsolutePath() + "/mmkv", null, EnumC17466b.LevelInfo, null);
    }

    /* JADX INFO: renamed from: v */
    public static String m63898v(Context context, String str, InterfaceC11725b interfaceC11725b, EnumC17466b enumC17466b, InterfaceC17465a interfaceC17465a) {
        if ((context.getApplicationInfo().flags & 2) == 0) {
            m63894k();
        } else {
            m63896m();
        }
        return m63895l(str, context.getCacheDir().getAbsolutePath(), interfaceC11725b, enumC17466b, f66433h);
    }

    private native int valueSize(long j10, String str, boolean z10);

    public static native String version();

    /* JADX INFO: renamed from: w */
    public static int m63899w(EnumC17466b enumC17466b) {
        int i10 = C11724a.f66434a[enumC17466b.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        int i11 = 2;
        if (i10 != 2) {
            i11 = 3;
            if (i10 != 3) {
                i11 = 4;
                if (i10 != 4) {
                    return 1;
                }
            }
        }
        return i11;
    }

    private native int writeValueToNB(long j10, String str, long j11, int i10);

    /* JADX INFO: renamed from: x */
    public static MMKV m63900x(String str, int i10, int i11, String str2) throws RuntimeException {
        long mMKVWithAshmemFD = getMMKVWithAshmemFD(str, i10, i11, str2);
        if (mMKVWithAshmemFD != 0) {
            return new MMKV(mMKVWithAshmemFD);
        }
        throw new RuntimeException("Fail to create an ashmem MMKV instance [" + str + "] in JNI");
    }

    /* JADX INFO: renamed from: y */
    public static MMKV m63901y(String str, int i10) throws RuntimeException {
        if (f66430e != null) {
            return m63892a(getMMKVWithID(str, i10, null, null, 0L), str, i10);
        }
        C18248r0.m88772a("You should Call MMKV.initialize() first.");
        return null;
    }

    /* JADX INFO: renamed from: A */
    public void m63902A(String str) {
        removeValueForKey(this.nativeHandle, str);
    }

    @Override // android.content.SharedPreferences.Editor
    @Deprecated
    public void apply() {
        sync(false);
    }

    public native int ashmemFD();

    public native int ashmemMetaFD();

    /* JADX INFO: renamed from: b */
    public boolean m63903b(String str) {
        return containsKey(this.nativeHandle, str);
    }

    /* JADX INFO: renamed from: c */
    public boolean m63904c(String str, boolean z10) {
        return decodeBool(this.nativeHandle, str, z10);
    }

    public native void checkContentChangedByOuterProcess();

    public native void checkReSetCryptKey(String str);

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor clear() {
        clearAll();
        return this;
    }

    public native void clearAll();

    public native void clearAllWithKeepingSpace();

    public native void clearMemoryCache();

    public native void close();

    @Override // android.content.SharedPreferences.Editor
    @Deprecated
    public boolean commit() {
        sync(true);
        return true;
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        return m63903b(str);
    }

    public native String cryptKey();

    /* JADX INFO: renamed from: d */
    public byte[] m63905d(String str, byte[] bArr) {
        byte[] bArrDecodeBytes = decodeBytes(this.nativeHandle, str);
        return bArrDecodeBytes != null ? bArrDecodeBytes : bArr;
    }

    public native boolean disableAutoKeyExpire();

    public native void disableCompareBeforeSet();

    /* JADX INFO: renamed from: e */
    public long m63906e(String str, long j10) {
        return decodeLong(this.nativeHandle, str, j10);
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return this;
    }

    public native boolean enableAutoKeyExpire(int i10);

    /* JADX INFO: renamed from: f */
    public <T extends Parcelable> T m63907f(String str, Class<T> cls) {
        return (T) m63908g(str, cls, null);
    }

    /* JADX INFO: renamed from: g */
    public <T extends Parcelable> T m63908g(String str, Class<T> cls, T t10) {
        byte[] bArrDecodeBytes;
        Parcelable.Creator<?> creator;
        if (cls == null || (bArrDecodeBytes = decodeBytes(this.nativeHandle, str)) == null) {
            return t10;
        }
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArrDecodeBytes, 0, bArrDecodeBytes.length);
        parcelObtain.setDataPosition(0);
        try {
            try {
                String string = cls.toString();
                HashMap<String, Parcelable.Creator<?>> map = f66432g;
                synchronized (map) {
                    try {
                        creator = map.get(string);
                        if (creator == null && (creator = (Parcelable.Creator) cls.getField("CREATOR").get(null)) != null) {
                            map.put(string, creator);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (creator != null) {
                    T t11 = (T) creator.createFromParcel(parcelObtain);
                    parcelObtain.recycle();
                    return t11;
                }
                throw new Exception("Parcelable protocol requires a non-null static Parcelable.Creator object called CREATOR on class " + string);
            } catch (Exception e10) {
                m63891B(EnumC17466b.LevelError, e10.toString());
                parcelObtain.recycle();
                return t10;
            }
        } catch (Throwable th3) {
            parcelObtain.recycle();
            throw th3;
        }
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        throw new UnsupportedOperationException("Intentionally Not Supported. Use allKeys() instead, getAll() not implement because type-erasure inside mmkv");
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z10) {
        return decodeBool(this.nativeHandle, str, z10);
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f10) {
        return decodeFloat(this.nativeHandle, str, f10);
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i10) {
        return decodeInt(this.nativeHandle, str, i10);
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j10) {
        return decodeLong(this.nativeHandle, str, j10);
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        return decodeString(this.nativeHandle, str, str2);
    }

    @Override // android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        return m63909h(str, set);
    }

    /* JADX INFO: renamed from: h */
    public Set<String> m63909h(String str, Set<String> set) {
        return m63910i(str, set, HashSet.class);
    }

    /* JADX INFO: renamed from: i */
    public Set<String> m63910i(String str, Set<String> set, Class<? extends Set> cls) {
        String[] strArrDecodeStringSet = decodeStringSet(this.nativeHandle, str);
        if (strArrDecodeStringSet != null) {
            try {
                Set<String> setNewInstance = cls.newInstance();
                setNewInstance.addAll(Arrays.asList(strArrDecodeStringSet));
                return setNewInstance;
            } catch (IllegalAccessException | InstantiationException unused) {
            }
        }
        return set;
    }

    public native void lock();

    public native String mmapID();

    /* JADX INFO: renamed from: n */
    public boolean m63911n(String str, long j10) {
        return encodeLong(this.nativeHandle, str, j10);
    }

    /* JADX INFO: renamed from: o */
    public boolean m63912o(String str, Parcelable parcelable) {
        if (parcelable == null) {
            return encodeBytes(this.nativeHandle, str, null);
        }
        return encodeBytes(this.nativeHandle, str, m63917t(parcelable));
    }

    /* JADX INFO: renamed from: p */
    public boolean m63913p(String str, Set<String> set) {
        return encodeSet(this.nativeHandle, str, set == null ? null : (String[]) set.toArray(new String[0]));
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putBoolean(String str, boolean z10) {
        encodeBool(this.nativeHandle, str, z10);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putFloat(String str, float f10) {
        encodeFloat(this.nativeHandle, str, f10);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putInt(String str, int i10) {
        encodeInt(this.nativeHandle, str, i10);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putLong(String str, long j10) {
        encodeLong(this.nativeHandle, str, j10);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putString(String str, String str2) {
        encodeString(this.nativeHandle, str, str2);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putStringSet(String str, Set<String> set) {
        m63913p(str, set);
        return this;
    }

    /* JADX INFO: renamed from: q */
    public boolean m63914q(String str, boolean z10) {
        return encodeBool(this.nativeHandle, str, z10);
    }

    /* JADX INFO: renamed from: r */
    public boolean m63915r(String str, byte[] bArr) {
        return encodeBytes(this.nativeHandle, str, bArr);
    }

    public native boolean reKey(String str);

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        throw new UnsupportedOperationException("Intentionally Not implement in MMKV");
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor remove(String str) {
        m63902A(str);
        return this;
    }

    public native void removeValuesForKeys(String[] strArr);

    /* JADX INFO: renamed from: s */
    public byte[] m63916s(String str, byte[] bArr) {
        return m63905d(str, bArr);
    }

    /* JADX INFO: renamed from: t */
    public final byte[] m63917t(Parcelable parcelable) {
        Parcel parcelObtain = Parcel.obtain();
        parcelable.writeToParcel(parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return bArrMarshall;
    }

    public native void trim();

    public native boolean tryLock();

    public native void unlock();

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        throw new UnsupportedOperationException("Intentionally Not implement in MMKV");
    }

    /* JADX INFO: renamed from: z */
    public SharedPreferences.Editor m63918z(String str, byte[] bArr) {
        m63915r(str, bArr);
        return this;
    }
}
