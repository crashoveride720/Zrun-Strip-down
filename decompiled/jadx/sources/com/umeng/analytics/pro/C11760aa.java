package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.C11996d;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.umeng.analytics.pro.aa */
/* JADX INFO: loaded from: classes3.dex */
public class C11760aa {

    /* JADX INFO: renamed from: c */
    private static volatile C11760aa f66778c;

    /* JADX INFO: renamed from: a */
    private InterfaceC11888y f66779a = new C11889z();

    /* JADX INFO: renamed from: b */
    private String f66780b;

    /* JADX INFO: renamed from: d */
    private List<a> f66781d;

    /* JADX INFO: renamed from: e */
    private String f66782e;

    /* JADX INFO: renamed from: com.umeng.analytics.pro.aa$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo64529a(String str, long j10, long j11, long j12);

        /* JADX INFO: renamed from: a */
        void mo64530a(String str, String str2, long j10, long j11, long j12);
    }

    private C11760aa() {
    }

    /* JADX INFO: renamed from: f */
    private String m64514f(Context context) {
        try {
            SharedPreferences.Editor editorEdit = PreferenceWrapper.getDefault(context).edit();
            editorEdit.putString(C11886w.f67748d, m64527d(context));
            editorEdit.commit();
        } catch (Exception unused) {
        }
        long jM64516h = m64516h(context);
        long jM64517i = m64517i(context);
        String str = this.f66780b;
        long jM65229a = C11886w.m65229a(context);
        long j10 = jM65229a * 5000;
        UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>>*** 读取 foreground count 值完成，count次数：" + jM65229a);
        if (!FieldManager.allow(C11996d.f68472E)) {
            UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>>*** foreground count druation云控参数关闭。");
        } else if (UMWorkDispatch.eventHasExist()) {
            UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>>*** 读取 foreground count druation值完成，终止checker timer.");
            UMWorkDispatch.removeEvent();
        } else {
            UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>>*** 读取 foreground count druation值完成，无未处理check timer事件。");
        }
        m64513a(jM64517i, jM64516h, j10, str, false);
        this.f66780b = this.f66779a.mo65253a(context);
        m64513a(jM64517i, jM64516h, j10, str, true);
        this.f66779a.mo65255a(context, this.f66780b);
        return this.f66780b;
    }

    /* JADX INFO: renamed from: g */
    private boolean m64515g(Context context) {
        return !TextUtils.isEmpty(this.f66780b) && C11874k.m65073a(context).m65085a(this.f66780b) > 0;
    }

    /* JADX INFO: renamed from: h */
    private long m64516h(Context context) {
        return m64511a(context, C11886w.f67750f);
    }

    /* JADX INFO: renamed from: i */
    private long m64517i(Context context) {
        return m64511a(context, C11886w.f67745a);
    }

    /* JADX INFO: renamed from: j */
    private boolean m64518j(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        try {
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(appContext);
            long j10 = sharedPreferences.getLong(C11886w.f67749e, 0L);
            long j11 = sharedPreferences.getLong(C11886w.f67750f, 0L);
            if (FieldManager.allow(C11996d.f68472E) && j10 > 0 && j11 == 0) {
                long jM65229a = C11886w.m65229a(appContext);
                if (jM65229a > 0) {
                    UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> last session end time stamp = 0, reconstruct it by foreground count value.");
                    j11 = j10 + (jM65229a * 5000);
                }
            }
            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> interval of last session is: " + (j11 - j10));
            return this.f66779a.mo65256a(j10, j11);
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public String m64520a(Context context, long j10) {
        if (TextUtils.isEmpty(this.f66782e)) {
            String str = "SUB" + j10;
            this.f66782e = str.concat(String.format("%0" + (32 - str.length()) + "d", 0));
        }
        return this.f66782e;
    }

    /* JADX INFO: renamed from: b */
    public synchronized String m64524b(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        if (appContext == null) {
            return "";
        }
        this.f66780b = m64527d(appContext);
        if (m64528e(appContext)) {
            try {
                this.f66780b = m64514f(appContext);
            } catch (Exception unused) {
            }
        }
        return this.f66780b;
    }

    /* JADX INFO: renamed from: c */
    public String m64526c(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        if (appContext == null) {
            return "";
        }
        try {
            this.f66780b = m64514f(appContext);
        } catch (Exception unused) {
        }
        return this.f66780b;
    }

    /* JADX INFO: renamed from: d */
    public String m64527d(Context context) {
        if (TextUtils.isEmpty(this.f66780b)) {
            try {
                this.f66780b = PreferenceWrapper.getDefault(context).getString("session_id", null);
            } catch (Exception unused) {
            }
        }
        return this.f66780b;
    }

    /* JADX INFO: renamed from: e */
    public boolean m64528e(Context context) {
        if (TextUtils.isEmpty(this.f66780b)) {
            this.f66780b = m64527d(context);
        }
        return TextUtils.isEmpty(this.f66780b) || m64518j(context) || m64515g(context);
    }

    /* JADX INFO: renamed from: b */
    public long m64523b() {
        return this.f66779a.mo65252a();
    }

    /* JADX INFO: renamed from: b */
    public void m64525b(a aVar) {
        List<a> list;
        if (aVar == null || (list = this.f66781d) == null || list.size() == 0) {
            return;
        }
        this.f66781d.remove(aVar);
    }

    /* JADX INFO: renamed from: a */
    public void m64521a(long j10) {
        this.f66779a.mo65254a(j10);
    }

    /* JADX INFO: renamed from: a */
    public String m64519a(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        if (appContext == null) {
            return "";
        }
        String string = "";
        try {
            synchronized (C11760aa.class) {
                string = PreferenceWrapper.getDefault(appContext).getString(C11886w.f67748d, "");
            }
            return string;
        } catch (Exception unused) {
            return string;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C11760aa m64512a() {
        if (f66778c == null) {
            synchronized (C11760aa.class) {
                try {
                    if (f66778c == null) {
                        f66778c = new C11760aa();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f66778c;
    }

    /* JADX INFO: renamed from: a */
    private long m64511a(Context context, String str) {
        long j10;
        try {
            j10 = PreferenceWrapper.getDefault(context).getLong(str, 0L);
        } catch (Exception unused) {
            j10 = 0;
        }
        return j10 <= 0 ? System.currentTimeMillis() : j10;
    }

    /* JADX INFO: renamed from: a */
    private void m64513a(long j10, long j11, long j12, String str, boolean z10) {
        List<a> list = this.f66781d;
        if (list != null) {
            for (a aVar : list) {
                String str2 = this.f66780b;
                if (z10) {
                    try {
                        aVar.mo64530a(str, str2, j10, j11, j12);
                    } catch (Exception unused) {
                    }
                } else {
                    aVar.mo64529a(str2, j10, j11, j12);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m64522a(a aVar) {
        if (aVar == null) {
            return;
        }
        if (this.f66781d == null) {
            this.f66781d = new ArrayList();
        }
        if (this.f66781d.contains(aVar)) {
            return;
        }
        this.f66781d.add(aVar);
    }
}
