package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.content.Context;
import android.graphics.Rect;
import android.os.PowerManager;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.TextView;
import java.util.Iterator;
import java.util.List;
import org.bouncycastle.i18n.TextBundle;
import org.json.JSONException;
import org.json.JSONObject;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.qx */
/* JADX INFO: loaded from: classes4.dex */
public final class C9394qx extends Thread {

    /* JADX INFO: renamed from: a */
    public boolean f55224a;

    /* JADX INFO: renamed from: b */
    public boolean f55225b;

    /* JADX INFO: renamed from: c */
    public final Object f55226c;

    /* JADX INFO: renamed from: d */
    public final C9059hx f55227d;

    /* JADX INFO: renamed from: e */
    public final int f55228e;

    /* JADX INFO: renamed from: f */
    public final int f55229f;

    /* JADX INFO: renamed from: g */
    public final int f55230g;

    /* JADX INFO: renamed from: h */
    public final int f55231h;

    /* JADX INFO: renamed from: i */
    public final int f55232i;

    /* JADX INFO: renamed from: j */
    public final int f55233j;

    /* JADX INFO: renamed from: k */
    public final int f55234k;

    /* JADX INFO: renamed from: l */
    public final int f55235l;

    /* JADX INFO: renamed from: m */
    public final String f55236m;

    /* JADX INFO: renamed from: n */
    public final boolean f55237n;

    /* JADX INFO: renamed from: o */
    public final boolean f55238o;

    public C9394qx() {
        C9059hx c9059hx = new C9059hx();
        this.f55224a = false;
        this.f55225b = false;
        this.f55227d = c9059hx;
        this.f55226c = new Object();
        this.f55229f = ((Long) v50.f58333d.m53280e()).intValue();
        this.f55230g = ((Long) v50.f58330a.m53280e()).intValue();
        this.f55231h = ((Long) v50.f58334e.m53280e()).intValue();
        this.f55232i = ((Long) v50.f58332c.m53280e()).intValue();
        this.f55233j = ((Integer) C19327a0.m93451c().m58502d(b40.f43572N0)).intValue();
        this.f55234k = ((Integer) C19327a0.m93451c().m58502d(b40.f43589O0)).intValue();
        this.f55235l = ((Integer) C19327a0.m93451c().m58502d(b40.f43606P0)).intValue();
        this.f55228e = ((Long) v50.f58335f.m53280e()).intValue();
        this.f55236m = (String) C19327a0.m93451c().m58502d(b40.f43640R0);
        this.f55237n = ((Boolean) C19327a0.m93451c().m58502d(b40.f43657S0)).booleanValue();
        this.f55238o = ((Boolean) C19327a0.m93451c().m58502d(b40.f43674T0)).booleanValue();
        ((Boolean) C19327a0.m93451c().m58502d(b40.f43691U0)).getClass();
        setName("ContentFetchTask");
    }

    /* JADX INFO: renamed from: a */
    public final void m54878a() {
        synchronized (this.f55226c) {
            try {
                if (this.f55224a) {
                    int i10 = C21183m1.f102850b;
                    C0195o.m902a("Content hash thread already started, quitting...");
                } else {
                    this.f55224a = true;
                    start();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m54879b(View view) {
        try {
            C9022gx c9022gx = new C9022gx(this.f55229f, this.f55230g, this.f55231h, this.f55232i, this.f55233j, this.f55234k, this.f55235l, this.f55238o);
            Context contextM52520e = C19070s.m92445k().m52520e();
            if (contextM52520e != null) {
                String str = this.f55236m;
                if (!TextUtils.isEmpty(str)) {
                    String str2 = (String) view.getTag(contextM52520e.getResources().getIdentifier((String) C19327a0.m93451c().m58502d(b40.f43623Q0), "id", contextM52520e.getPackageName()));
                    if (str2 != null && str2.equals(str)) {
                        return;
                    }
                }
            }
            C9357px c9357pxM54880c = m54880c(view, c9022gx);
            c9022gx.m50073i();
            if (c9357pxM54880c.f54679a == 0 && c9357pxM54880c.f54680b == 0) {
                return;
            }
            int i10 = c9357pxM54880c.f54680b;
            if (i10 == 0 && c9022gx.m50076l() == 0) {
                return;
            }
            if (i10 == 0 && this.f55227d.m50470a(c9022gx)) {
                return;
            }
            this.f55227d.m50472c(c9022gx);
        } catch (Exception e10) {
            int i11 = C21183m1.f102850b;
            C0195o.m905d("Exception in fetchContentOnUIThread", e10);
            C19070s.m92446l().m57511l(e10, "ContentFetchTask.fetchContent");
        }
    }

    /* JADX INFO: renamed from: c */
    public final C9357px m54880c(View view, C9022gx c9022gx) {
        if (view == null) {
            return new C9357px(this, 0, 0);
        }
        boolean globalVisibleRect = view.getGlobalVisibleRect(new Rect());
        if ((view instanceof TextView) && !(view instanceof EditText)) {
            CharSequence text = ((TextView) view).getText();
            if (TextUtils.isEmpty(text)) {
                return new C9357px(this, 0, 0);
            }
            c9022gx.m50071g(text.toString(), globalVisibleRect, view.getX(), view.getY(), view.getWidth(), view.getHeight());
            return new C9357px(this, 1, 0);
        }
        if ((view instanceof WebView) && !(view instanceof sv0)) {
            WebView webView = (WebView) view;
            c9022gx.m50069e();
            webView.post(new RunnableC9319ox(this, c9022gx, webView, globalVisibleRect));
            return new C9357px(this, 0, 1);
        }
        if (!(view instanceof ViewGroup)) {
            return new C9357px(this, 0, 0);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < viewGroup.getChildCount(); i12++) {
            C9357px c9357pxM54880c = m54880c(viewGroup.getChildAt(i12), c9022gx);
            i10 += c9357pxM54880c.f54679a;
            i11 += c9357pxM54880c.f54680b;
        }
        return new C9357px(this, i10, i11);
    }

    /* JADX INFO: renamed from: d */
    public final void m54881d(C9022gx c9022gx, WebView webView, String str, boolean z10) {
        C9022gx c9022gx2;
        c9022gx.m50068d();
        try {
            if (TextUtils.isEmpty(str)) {
                c9022gx2 = c9022gx;
            } else {
                String strOptString = new JSONObject(str).optString(TextBundle.TEXT_ENTRY);
                if (this.f55237n || TextUtils.isEmpty(webView.getTitle())) {
                    c9022gx2 = c9022gx;
                    c9022gx2.m50070f(strOptString, z10, webView.getX(), webView.getY(), webView.getWidth(), webView.getHeight());
                } else {
                    String title = webView.getTitle();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(title).length() + 1 + String.valueOf(strOptString).length());
                    sb2.append(title);
                    sb2.append("\n");
                    sb2.append(strOptString);
                    c9022gx.m50070f(sb2.toString(), z10, webView.getX(), webView.getY(), webView.getWidth(), webView.getHeight());
                    c9022gx2 = c9022gx;
                }
            }
            if (c9022gx2.m50065a()) {
                this.f55227d.m50471b(c9022gx2);
            }
        } catch (JSONException unused) {
            int i10 = C21183m1.f102850b;
            C0195o.m902a("Json string may be malformed.");
        } catch (Throwable th2) {
            int i11 = C21183m1.f102850b;
            C0195o.m903b("Failed to get webview content.", th2);
            C19070s.m92446l().m57511l(th2, "ContentFetchTask.processWebViewContent");
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m54882e() {
        synchronized (this.f55226c) {
            this.f55225b = true;
            StringBuilder sb2 = new StringBuilder(40);
            sb2.append("ContentFetchThread: paused, pause = true");
            String string = sb2.toString();
            int i10 = C21183m1.f102850b;
            C0195o.m902a(string);
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x00f7 */
    /* JADX WARN: Code duplicated, block: B:64:0x00e8 A[EXC_TOP_SPLITTER, LOOP:1: B:64:0x00e8->B:73:0x00e8, LOOP_START, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Object obj;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        PowerManager powerManager;
        while (true) {
            try {
                Context contextM52520e = C19070s.m92445k().m52520e();
                try {
                    if (contextM52520e != null) {
                        ActivityManager activityManager = (ActivityManager) contextM52520e.getSystemService("activity");
                        KeyguardManager keyguardManager = (KeyguardManager) contextM52520e.getSystemService("keyguard");
                        if (activityManager != null && keyguardManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
                            Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    ActivityManager.RunningAppProcessInfo next = it.next();
                                    if (Process.myPid() == next.pid) {
                                        if (next.importance == 100 && !keyguardManager.inKeyguardRestrictedInputMode() && (powerManager = (PowerManager) contextM52520e.getSystemService("power")) != null && powerManager.isScreenOn()) {
                                            Activity activityM52519d = C19070s.m92445k().m52519d();
                                            if (activityM52519d == null) {
                                                int i10 = C21183m1.f102850b;
                                                C0195o.m902a("ContentFetchThread: no activity. Sleeping.");
                                                m54882e();
                                            } else {
                                                View viewFindViewById = null;
                                                try {
                                                    if (activityM52519d.getWindow() != null && activityM52519d.getWindow().getDecorView() != null) {
                                                        viewFindViewById = activityM52519d.getWindow().getDecorView().findViewById(R.id.content);
                                                    }
                                                } catch (Exception e10) {
                                                    C19070s.m92446l().m57511l(e10, "ContentFetchTask.extractContent");
                                                    int i11 = C21183m1.f102850b;
                                                    C0195o.m902a("Failed getting root view of activity. Content not extracted.");
                                                }
                                                if (viewFindViewById != null) {
                                                    viewFindViewById.post(new RunnableC9244mx(this, viewFindViewById));
                                                }
                                            }
                                        }
                                        Thread.sleep(this.f55228e * 1000);
                                    }
                                }
                            }
                        }
                        obj = this.f55226c;
                        synchronized (obj) {
                            while (this.f55225b) {
                                try {
                                    int i12 = C21183m1.f102850b;
                                    C0195o.m902a("ContentFetchTask: waiting");
                                    obj.wait();
                                } catch (InterruptedException unused) {
                                }
                            }
                        }
                    }
                    int i13 = C21183m1.f102850b;
                    C0195o.m902a("ContentFetchTask: sleeping");
                    m54882e();
                    Thread.sleep(this.f55228e * 1000);
                } catch (InterruptedException e11) {
                    int i14 = C21183m1.f102850b;
                    C0195o.m905d("Error in ContentFetchTask", e11);
                } catch (Exception e12) {
                    int i15 = C21183m1.f102850b;
                    C0195o.m905d("Error in ContentFetchTask", e12);
                    C19070s.m92446l().m57511l(e12, "ContentFetchTask.run");
                }
            } catch (Throwable th2) {
                C19070s.m92446l().m57511l(th2, "ContentFetchTask.isInForeground");
            }
            obj = this.f55226c;
            synchronized (obj) {
                while (this.f55225b) {
                    int i16 = C21183m1.f102850b;
                    C0195o.m902a("ContentFetchTask: waiting");
                    obj.wait();
                }
            }
        }
    }
}
