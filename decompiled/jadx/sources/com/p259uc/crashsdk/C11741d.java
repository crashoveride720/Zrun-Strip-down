package com.p259uc.crashsdk;

import android.os.Bundle;
import android.webkit.ValueCallback;
import com.p259uc.crashsdk.export.ICrashClient;
import com.p259uc.crashsdk.p260a.C11730a;
import com.p259uc.crashsdk.p260a.C11736g;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.uc.crashsdk.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C11741d {

    /* JADX INFO: renamed from: a */
    private static ICrashClient f66597a = null;

    /* JADX INFO: renamed from: b */
    private static int f66598b = 3;

    /* JADX INFO: renamed from: c */
    private static volatile List<ValueCallback<Bundle>> f66599c;

    /* JADX INFO: renamed from: d */
    private static volatile List<ValueCallback<Bundle>> f66600d;

    /* JADX INFO: renamed from: e */
    private static volatile List<ValueCallback<Bundle>> f66601e;

    /* JADX INFO: renamed from: f */
    private static volatile List<ValueCallback<Bundle>> f66602f;

    /* JADX INFO: renamed from: g */
    private static final Object f66603g = new Object();

    /* JADX INFO: renamed from: a */
    public static void m64174a(String str, String str2, String str3) {
        if (C11736g.m64023a(str)) {
            C11730a.m63967a("crashsdk", "onLogGenerated file name is null!", null);
            return;
        }
        boolean zEquals = C11742e.m64280h().equals(str2);
        if (f66597a != null) {
            File file = new File(str);
            try {
                if (zEquals) {
                    f66597a.onLogGenerated(file, str3);
                } else {
                    f66597a.onClientProcessLogGenerated(str2, file, str3);
                }
            } catch (Throwable th2) {
                C11736g.m64018a(th2);
            }
        }
        List<ValueCallback<Bundle>> list = f66599c;
        if (!zEquals) {
            list = f66600d;
        }
        if (list != null) {
            synchronized (list) {
                try {
                    for (ValueCallback<Bundle> valueCallback : list) {
                        try {
                            Bundle bundle = new Bundle();
                            bundle.putString("filePathName", str);
                            if (!zEquals) {
                                bundle.putString("processName", str2);
                            }
                            bundle.putString("logType", str3);
                            valueCallback.onReceiveValue(bundle);
                        } catch (Throwable th3) {
                            C11736g.m64018a(th3);
                        }
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m64177b(ValueCallback<Bundle> valueCallback) {
        if (f66600d == null) {
            synchronized (f66603g) {
                try {
                    if (f66600d == null) {
                        f66600d = new ArrayList();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        synchronized (f66600d) {
            try {
                if (f66600d.size() >= f66598b) {
                    return false;
                }
                f66600d.add(valueCallback);
                return true;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m64178c(ValueCallback<Bundle> valueCallback) {
        if (f66601e == null) {
            synchronized (f66603g) {
                try {
                    if (f66601e == null) {
                        f66601e = new ArrayList();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        synchronized (f66601e) {
            try {
                if (f66601e.size() >= f66598b) {
                    return false;
                }
                f66601e.add(valueCallback);
                return true;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m64179d(ValueCallback<Bundle> valueCallback) {
        if (f66602f == null) {
            synchronized (f66603g) {
                try {
                    if (f66602f == null) {
                        f66602f = new ArrayList();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        synchronized (f66602f) {
            try {
                if (f66602f.size() >= f66598b) {
                    return false;
                }
                f66602f.add(valueCallback);
                return true;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m64172a(ICrashClient iCrashClient) {
        f66597a = iCrashClient;
    }

    /* JADX INFO: renamed from: a */
    public static File m64170a(File file) {
        ICrashClient iCrashClient = f66597a;
        if (iCrashClient != null) {
            try {
                return iCrashClient.onBeforeUploadLog(file);
            } catch (Throwable th2) {
                C11736g.m64018a(th2);
            }
        }
        return file;
    }

    /* JADX INFO: renamed from: a */
    public static void m64175a(boolean z10) {
        ICrashClient iCrashClient = f66597a;
        if (iCrashClient != null) {
            try {
                iCrashClient.onCrashRestarting(z10);
            } catch (Throwable th2) {
                C11736g.m64018a(th2);
            }
        }
        if (f66601e != null) {
            synchronized (f66601e) {
                try {
                    for (ValueCallback<Bundle> valueCallback : f66601e) {
                        try {
                            Bundle bundle = new Bundle();
                            bundle.putBoolean("isJava", z10);
                            valueCallback.onReceiveValue(bundle);
                        } catch (Throwable th3) {
                            C11736g.m64018a(th3);
                        }
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m64173a(String str, int i10, int i11) {
        ICrashClient iCrashClient = f66597a;
        if (iCrashClient != null) {
            iCrashClient.onAddCrashStats(str, i10, i11);
        }
        if (f66602f != null) {
            synchronized (f66602f) {
                try {
                    for (ValueCallback<Bundle> valueCallback : f66602f) {
                        try {
                            Bundle bundle = new Bundle();
                            bundle.putString("processName", str);
                            bundle.putInt("key", i10);
                            bundle.putInt("count", i11);
                            valueCallback.onReceiveValue(bundle);
                        } catch (Throwable th2) {
                            C11736g.m64018a(th2);
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m64171a(String str, boolean z10) {
        ICrashClient iCrashClient = f66597a;
        if (iCrashClient != null) {
            return iCrashClient.onGetCallbackInfo(str, z10);
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    public static boolean m64176a(ValueCallback<Bundle> valueCallback) {
        if (f66599c == null) {
            synchronized (f66603g) {
                try {
                    if (f66599c == null) {
                        f66599c = new ArrayList();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        synchronized (f66599c) {
            try {
                if (f66599c.size() >= f66598b) {
                    return false;
                }
                f66599c.add(valueCallback);
                return true;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
