package com.baidu.location.p069a;

import android.content.Context;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.lbsapi.auth.LBSAuthManagerListener;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.location.a.a */
/* JADX INFO: loaded from: classes2.dex */
public class C3645a implements LBSAuthManagerListener {

    /* JADX INFO: renamed from: b */
    private static Object f16698b = new Object();

    /* JADX INFO: renamed from: c */
    private static C3645a f16699c;

    /* JADX INFO: renamed from: d */
    private int f16701d = 0;

    /* JADX INFO: renamed from: e */
    private Context f16702e = null;

    /* JADX INFO: renamed from: f */
    private long f16703f = 0;

    /* JADX INFO: renamed from: g */
    private String f16704g = null;

    /* JADX INFO: renamed from: a */
    public int f16700a = 0;

    /* JADX INFO: renamed from: a */
    public static C3645a m15736a() {
        C3645a c3645a;
        synchronized (f16698b) {
            try {
                if (f16699c == null) {
                    f16699c = new C3645a();
                }
                c3645a = f16699c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c3645a;
    }

    /* JADX INFO: renamed from: b */
    public static String m15737b(Context context) {
        try {
            return LBSAuthManager.getInstance(context).getPublicKey(context);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m15742c() {
        int i10 = this.f16701d;
        boolean z10 = i10 == 0 || i10 == 602 || i10 == 601 || i10 == -10 || i10 == -11;
        if (this.f16702e != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f16703f;
            if (!z10 ? jCurrentTimeMillis < 0 || jCurrentTimeMillis > 10000 : jCurrentTimeMillis > 86400000) {
                LBSAuthManager.getInstance(this.f16702e).authenticate(false, "lbs_locsdk", null, this);
                this.f16703f = System.currentTimeMillis();
                return z10;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: d */
    public synchronized void m15743d() {
        try {
            wait(150L);
        } catch (InterruptedException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: e */
    public synchronized void m15744e() {
        notifyAll();
    }

    @Override // com.baidu.lbsapi.auth.LBSAuthManagerListener
    public void onAuthResult(int i10, String str) {
        this.f16701d = i10;
        m15744e();
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("token") && jSONObject.getString("token") != null) {
                    this.f16704g = jSONObject.getString("token");
                }
                if (!jSONObject.has("ak_permission") || jSONObject.getInt("ak_permission") == 0) {
                    return;
                }
                this.f16700a = jSONObject.getInt("ak_permission");
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public String m15741b() {
        return this.f16704g;
    }

    /* JADX INFO: renamed from: a */
    public void m15739a(Context context) {
        this.f16702e = context;
        LBSAuthManager.getInstance(context).authenticate(false, "lbs_locsdk", null, this);
        this.f16703f = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: a */
    public void m15740a(Context context, String str) {
        LBSAuthManager.getInstance(context).setKey(str);
    }

    /* JADX INFO: renamed from: c */
    public static String m15738c(Context context) {
        try {
            return LBSAuthManager.getInstance(context).getMCode();
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }
}
