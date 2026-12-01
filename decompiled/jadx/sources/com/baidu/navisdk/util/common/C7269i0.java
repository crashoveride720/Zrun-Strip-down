package com.baidu.navisdk.util.common;

import android.content.Context;
import android.content.SharedPreferences;
import com.baidu.nplatform.comapi.MapItem;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.i0 */
/* JADX INFO: loaded from: classes3.dex */
public class C7269i0 {

    /* JADX INFO: renamed from: d */
    private static volatile C7269i0 f34780d;

    /* JADX INFO: renamed from: a */
    private final SharedPreferences f34781a;

    /* JADX INFO: renamed from: b */
    private final SharedPreferences.Editor f34782b;

    /* JADX INFO: renamed from: c */
    private final Map<String, Object> f34783c = new HashMap();

    private C7269i0(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(MapItem.KEY_IS_MAP_ITEM, 0);
        this.f34781a = sharedPreferences;
        this.f34782b = sharedPreferences.edit();
    }

    /* JADX INFO: renamed from: a */
    public boolean m38137a(String str, boolean z10) {
        try {
            if (this.f34783c.containsKey(str)) {
                Object obj = this.f34783c.get(str);
                if (obj instanceof Boolean) {
                    return ((Boolean) obj).booleanValue();
                }
            }
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                e10.printStackTrace();
                LogUtil.printException("PreferenceHelper getBoolean exception!", e10);
            }
        }
        return this.f34781a.getBoolean(str, z10);
    }

    /* JADX INFO: renamed from: b */
    public boolean m38144b(String str, boolean z10) {
        try {
            this.f34783c.put(str, Boolean.valueOf(z10));
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                e10.printStackTrace();
                LogUtil.printException("PreferenceHelper putBoolean exception!", e10);
            }
        }
        this.f34782b.putBoolean(str, z10);
        this.f34782b.apply();
        return true;
    }

    /* JADX INFO: renamed from: c */
    public boolean m38145c(String str) {
        try {
            this.f34783c.remove(str);
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                e10.printStackTrace();
                LogUtil.printException("PreferenceHelper remove exception!", e10);
            }
        }
        this.f34782b.remove(str);
        this.f34782b.apply();
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m38138b(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f34781a.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    /* JADX INFO: renamed from: b */
    public void m38139b(String str) {
        if (this.f34781a.contains(str)) {
            this.f34782b.remove(str);
            this.f34782b.apply();
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m38141b(String str, int i10) {
        try {
            this.f34783c.put(str, Integer.valueOf(i10));
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                e10.printStackTrace();
                LogUtil.printException("PreferenceHelper putInt exception!", e10);
            }
        }
        this.f34782b.putInt(str, i10);
        this.f34782b.apply();
        return true;
    }

    /* JADX INFO: renamed from: a */
    public SharedPreferences m38133a() {
        return this.f34781a;
    }

    /* JADX INFO: renamed from: b */
    public boolean m38140b(String str, float f10) {
        try {
            this.f34783c.put(str, Float.valueOf(f10));
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                e10.printStackTrace();
                LogUtil.printException("PreferenceHelper putFloat exception!", e10);
            }
        }
        this.f34782b.putFloat(str, f10);
        this.f34782b.apply();
        return true;
    }

    /* JADX INFO: renamed from: a */
    public boolean m38136a(String str) {
        if (this.f34783c.containsKey(str)) {
            return true;
        }
        return this.f34781a.contains(str);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C7269i0 m38129a(Context context) {
        try {
            if (f34780d == null) {
                synchronized (C7269i0.class) {
                    try {
                        if (f34780d == null) {
                            if (context == null) {
                                f34780d = null;
                            } else {
                                f34780d = new C7269i0(context);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        } catch (Throwable th3) {
            throw th3;
        }
        return f34780d;
    }

    /* JADX INFO: renamed from: b */
    public boolean m38142b(String str, long j10) {
        try {
            this.f34783c.put(str, Long.valueOf(j10));
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                e10.printStackTrace();
                LogUtil.printException("PreferenceHelper putLong exception!", e10);
            }
        }
        this.f34782b.putLong(str, j10);
        this.f34782b.apply();
        return true;
    }

    /* JADX INFO: renamed from: a */
    public float m38130a(String str, float f10) {
        try {
            if (this.f34783c.containsKey(str)) {
                Object obj = this.f34783c.get(str);
                if (obj instanceof Float) {
                    return ((Float) obj).floatValue();
                }
            }
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                e10.printStackTrace();
                LogUtil.printException("PreferenceHelper getFloat exception!", e10);
            }
        }
        return this.f34781a.getFloat(str, f10);
    }

    /* JADX INFO: renamed from: b */
    public boolean m38143b(String str, String str2) {
        try {
            this.f34783c.put(str, str2);
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                e10.printStackTrace();
                LogUtil.printException("PreferenceHelper putString exception!", e10);
            }
        }
        this.f34782b.putString(str, str2);
        this.f34782b.apply();
        return true;
    }

    /* JADX INFO: renamed from: a */
    public int m38131a(String str, int i10) {
        try {
            if (this.f34783c.containsKey(str)) {
                Object obj = this.f34783c.get(str);
                if (obj instanceof Integer) {
                    return ((Integer) obj).intValue();
                }
            }
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                e10.printStackTrace();
                LogUtil.printException("PreferenceHelper getInt exception!", e10);
            }
        }
        return this.f34781a.getInt(str, i10);
    }

    /* JADX INFO: renamed from: a */
    public long m38132a(String str, long j10) {
        try {
            if (this.f34783c.containsKey(str)) {
                Object obj = this.f34783c.get(str);
                if (obj instanceof Long) {
                    return ((Long) obj).longValue();
                }
            }
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                e10.printStackTrace();
                LogUtil.printException("PreferenceHelper getLong exception!", e10);
            }
        }
        return this.f34781a.getLong(str, j10);
    }

    /* JADX INFO: renamed from: a */
    public String m38134a(String str, String str2) {
        try {
            if (this.f34783c.containsKey(str)) {
                Object obj = this.f34783c.get(str);
                if (obj instanceof String) {
                    return (String) obj;
                }
            }
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                e10.printStackTrace();
                LogUtil.printException("PreferenceHelper getLong exception!", e10);
            }
        }
        return this.f34781a.getString(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public void m38135a(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f34781a.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }
}
