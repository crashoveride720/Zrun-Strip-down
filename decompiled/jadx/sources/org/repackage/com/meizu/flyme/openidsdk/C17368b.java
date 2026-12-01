package org.repackage.com.meizu.flyme.openidsdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: renamed from: org.repackage.com.meizu.flyme.openidsdk.b */
/* JADX INFO: loaded from: classes6.dex */
class C17368b {

    /* JADX INFO: renamed from: e */
    private static volatile C17368b f88626e = null;

    /* JADX INFO: renamed from: f */
    private static boolean f88627f = false;

    /* JADX INFO: renamed from: h */
    private BroadcastReceiver f88633h;

    /* JADX INFO: renamed from: a */
    OpenId f88628a = new OpenId("udid");

    /* JADX INFO: renamed from: b */
    OpenId f88629b = new OpenId("oaid");

    /* JADX INFO: renamed from: d */
    OpenId f88631d = new OpenId("vaid");

    /* JADX INFO: renamed from: c */
    OpenId f88630c = new OpenId("aaid");

    /* JADX INFO: renamed from: g */
    private SupportInfo f88632g = new SupportInfo();

    private C17368b() {
    }

    /* JADX INFO: renamed from: b */
    private String m84849b(Context context, OpenId openId) throws Throwable {
        Exception exc;
        String str;
        Throwable th2;
        String str2;
        String strValueOf;
        m84846a("queryId : " + openId.f88617c);
        Cursor cursor = null;
        str = null;
        str = null;
        String str3 = null;
        cursor = null;
        try {
            try {
                Cursor cursorQuery = context.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{openId.f88617c}, null);
                try {
                    if (cursorQuery != null) {
                        ValueData valueDataM84844a = m84844a(cursorQuery);
                        str3 = valueDataM84844a.f88623a;
                        openId.m84829a(str3);
                        openId.m84828a(valueDataM84844a.f88625c);
                        openId.m84827a(valueDataM84844a.f88624b);
                        m84846a(openId.f88617c + " errorCode : " + openId.f88618d);
                        if (valueDataM84844a.f88624b != 1000) {
                            m84851b(context);
                            if (!m84853a(context, false)) {
                                str2 = "not support, forceQuery isSupported: ";
                                strValueOf = String.valueOf(m84853a(context, true));
                                m84846a(str2.concat(strValueOf));
                            }
                        }
                    } else if (m84853a(context, false)) {
                        str2 = "forceQuery isSupported : ";
                        strValueOf = String.valueOf(m84853a(context, true));
                        m84846a(str2.concat(strValueOf));
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return str3;
                } catch (Exception e10) {
                    exc = e10;
                    str = str3;
                    cursor = cursorQuery;
                    m84846a("queryId, Exception : " + exc.getMessage());
                    if (cursor != null) {
                        cursor.close();
                    }
                    return str;
                } catch (Throwable th3) {
                    th2 = th3;
                    cursor = cursorQuery;
                    if (cursor == null) {
                        throw th2;
                    }
                    cursor.close();
                    throw th2;
                }
            } catch (Throwable th4) {
                th2 = th4;
            }
        } catch (Exception e11) {
            exc = e11;
            str = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m84853a(Context context, boolean z10) {
        if (this.f88632g.m84839a() && !z10) {
            return this.f88632g.m84842b();
        }
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            return false;
        }
        String strM84843a = m84843a(packageManager, "com.meizu.flyme.openidsdk");
        if (TextUtils.isEmpty(strM84843a)) {
            return false;
        }
        String strM84850b = m84850b(packageManager, strM84843a);
        if (this.f88632g.m84839a() && this.f88632g.m84840a(strM84850b)) {
            m84846a("use same version cache, safeVersion : ".concat(String.valueOf(strM84850b)));
            return this.f88632g.m84842b();
        }
        this.f88632g.m84841b(strM84850b);
        boolean zM84848a = m84848a(context);
        m84846a("query support, result : ".concat(String.valueOf(zM84848a)));
        this.f88632g.m84838a(zM84848a);
        return zM84848a;
    }

    /* JADX INFO: renamed from: a */
    private static String m84843a(PackageManager packageManager, String str) {
        ProviderInfo providerInfoResolveContentProvider;
        if (packageManager == null || (providerInfoResolveContentProvider = packageManager.resolveContentProvider(str, 0)) == null || (providerInfoResolveContentProvider.applicationInfo.flags & 1) == 0) {
            return null;
        }
        return providerInfoResolveContentProvider.packageName;
    }

    /* JADX INFO: renamed from: a */
    private static ValueData m84844a(Cursor cursor) {
        ValueData valueData = new ValueData(null, 0);
        if (cursor == null) {
            m84846a("parseValue fail, cursor is null.");
            return valueData;
        }
        if (cursor.isClosed()) {
            m84846a("parseValue fail, cursor is closed.");
            return valueData;
        }
        cursor.moveToFirst();
        int columnIndex = cursor.getColumnIndex("value");
        if (columnIndex >= 0) {
            valueData.f88623a = cursor.getString(columnIndex);
        } else {
            m84846a("parseValue fail, index < 0.");
        }
        int columnIndex2 = cursor.getColumnIndex("code");
        if (columnIndex2 >= 0) {
            valueData.f88624b = cursor.getInt(columnIndex2);
        } else {
            m84846a("parseCode fail, index < 0.");
        }
        int columnIndex3 = cursor.getColumnIndex("expired");
        if (columnIndex3 >= 0) {
            valueData.f88625c = cursor.getLong(columnIndex3);
            return valueData;
        }
        m84846a("parseExpired fail, index < 0.");
        return valueData;
    }

    /* JADX INFO: renamed from: a */
    public static final C17368b m84845a() {
        if (f88626e == null) {
            synchronized (C17368b.class) {
                try {
                    if (f88626e == null) {
                        f88626e = new C17368b();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f88626e;
    }

    /* JADX INFO: renamed from: a */
    public static void m84846a(String str) {
        if (f88627f) {
            Log.d("OpenIdManager", str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m84847a(boolean z10) {
        f88627f = z10;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m84848a(Context context) {
        m84846a("querySupport version : 1.0.8");
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = context.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{"supported"}, null);
                if (cursorQuery == null) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return false;
                }
                ValueData valueDataM84844a = m84844a(cursorQuery);
                boolean z10 = 1000 != valueDataM84844a.f88624b || "0".equals(valueDataM84844a.f88623a);
                cursorQuery.close();
                return z10;
            } catch (Exception e10) {
                m84846a("querySupport, Exception : " + e10.getMessage());
                if (cursorQuery != null) {
                }
            }
        } catch (Throwable th2) {
            if (cursorQuery == null) {
                throw th2;
            }
            cursorQuery.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m84852a(Context context, OpenId openId) {
        String str;
        if (openId == null) {
            str = "getId, openId = null.";
        } else {
            if (openId.m84830a()) {
                return openId.f88616b;
            }
            if (m84853a(context, true)) {
                return m84849b(context, openId);
            }
            str = "getId, isSupported = false.";
        }
        m84846a(str);
        return null;
    }

    /* JADX INFO: renamed from: b */
    private static String m84850b(PackageManager packageManager, String str) {
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
            if (packageInfo != null) {
                return packageInfo.versionName;
            }
            return null;
        } catch (Exception e10) {
            e10.printStackTrace();
            m84846a("getAppVersion, Exception : " + e10.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private synchronized void m84851b(Context context) {
        if (this.f88633h != null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.meizu.flyme.openid.ACTION_OPEN_ID_CHANGE");
        C17367a c17367a = new C17367a();
        this.f88633h = c17367a;
        context.registerReceiver(c17367a, intentFilter, "com.meizu.flyme.openid.permission.OPEN_ID_CHANGE", null);
    }
}
