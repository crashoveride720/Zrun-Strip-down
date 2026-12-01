package com.baidu.location.p074d;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.location.LLSInterface;
import com.baidu.location.ServiceC3747f;
import com.baidu.location.p069a.C3645a;
import com.baidu.location.p070b.C3647aa;
import com.baidu.location.p070b.C3648ab;
import com.baidu.location.p070b.C3649b;
import com.baidu.location.p070b.C3650c;
import com.baidu.location.p070b.C3652e;
import com.baidu.location.p070b.C3658k;
import com.baidu.location.p070b.C3659l;
import com.baidu.location.p070b.C3663p;
import com.baidu.location.p070b.C3670w;
import com.baidu.location.p070b.C3671x;
import com.baidu.location.p070b.C3673z;
import com.baidu.location.p071c.C3716d;
import com.baidu.location.p071c.C3718f;
import com.baidu.location.p075e.C3738b;
import com.baidu.location.p075e.C3746h;
import com.baidu.location.p075e.p076a.C3737a;
import com.baidu.p055ar.constants.HttpConstants;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.baidu.location.d.a */
/* JADX INFO: loaded from: classes2.dex */
public class ServiceC3735a extends Service implements LLSInterface {

    /* JADX INFO: renamed from: a */
    static a f17652a;

    /* JADX INFO: renamed from: c */
    public static long f17653c;

    /* JADX INFO: renamed from: g */
    private static long f17654g;

    /* JADX INFO: renamed from: b */
    Messenger f17655b = null;

    /* JADX INFO: renamed from: d */
    private Looper f17656d = null;

    /* JADX INFO: renamed from: e */
    private HandlerThread f17657e = null;

    /* JADX INFO: renamed from: f */
    private boolean f17658f = true;

    /* JADX INFO: renamed from: h */
    private int f17659h = 0;

    /* JADX INFO: renamed from: i */
    private boolean f17660i = true;

    /* JADX INFO: renamed from: com.baidu.location.d.a$a */
    public static class a extends Handler {

        /* JADX INFO: renamed from: a */
        private final WeakReference<ServiceC3735a> f17663a;

        public a(Looper looper, ServiceC3735a serviceC3735a) {
            super(looper);
            this.f17663a = new WeakReference<>(serviceC3735a);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            ServiceC3735a serviceC3735a = this.f17663a.get();
            if (serviceC3735a == null) {
                return;
            }
            if (ServiceC3747f.isServing) {
                int i10 = message.what;
                if (i10 == 11) {
                    serviceC3735a.m16417a(message);
                } else if (i10 == 12) {
                    serviceC3735a.m16421b(message);
                } else if (i10 == 15) {
                    serviceC3735a.m16424c(message);
                } else if (i10 == 22) {
                    C3663p.m15989c().m16006b(message);
                } else if (i10 == 41) {
                    C3663p.m15989c().m16014i();
                } else if (i10 == 401) {
                    try {
                        message.getData();
                    } catch (Exception unused) {
                    }
                } else if (i10 == 406) {
                    C3658k.m15917a().m15929e();
                } else if (i10 == 705) {
                    C3649b.m15771a().m15781a(message.getData().getBoolean("foreground"));
                }
            }
            if (message.what == 1) {
                serviceC3735a.m16420b();
            }
            if (message.what == 0) {
                serviceC3735a.m16416a();
            }
            super.handleMessage(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16416a() {
        C3737a.m16427a().m16428b();
        C3738b.m16430a();
        C3652e.m15824a().m15832a(ServiceC3747f.getServiceContext());
        C3650c.m15807b().m15817b(false);
        C3650c.m15807b().m15818c();
        try {
            C3647aa.m15758a().m15764e();
        } catch (Exception unused) {
        }
        C3659l.m15931a().m15933a(ServiceC3747f.getServiceContext());
        C3658k.m15917a().m15926b();
        C3716d.m16239a().m16302b();
        C3718f.m16318a().m16349b();
        C3718f.m16318a().m16342a(ServiceC3747f.getServiceContext());
        C3663p.m15989c().m16009d();
        this.f17659h = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m16420b() {
        C3716d.m16239a().m16305e();
        C3647aa.m15758a().m15765f();
        C3718f.m16318a().m16354d();
        C3663p.m15989c().m16010e();
        C3658k.m15917a().m15927c();
        if (this.f17660i) {
            C3673z.m16106d();
        }
        C3649b.m15771a().m15782b();
        try {
            C3671x.m16081a().m16084d();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        this.f17659h = 4;
        if (this.f17658f) {
            return;
        }
        Process.killProcess(Process.myPid());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m16424c(Message message) {
        C3649b.m15771a().m15787c(message);
    }

    @Override // com.baidu.location.LLSInterface
    public double getVersion() {
        return 9.642999649047852d;
    }

    @Override // android.app.Service, com.baidu.location.LLSInterface
    public IBinder onBind(Intent intent) {
        String string;
        String string2;
        Bundle extras = intent.getExtras();
        if (extras != null) {
            C3738b.f17691h = extras.getString("key");
            C3738b.f17690g = extras.getString(HttpConstants.SIGN);
            this.f17658f = extras.getBoolean("kill_process");
            extras.getBoolean("cache_exception");
            string = extras.getString("auth_key");
            string2 = extras.getString("cuid");
            C3746h.f17846aZ = extras.getString("proxyHost");
            C3746h.f17874ba = extras.getInt("proxyPort");
            C3746h.f17875bb = extras.getString("username");
            C3746h.f17876bc = extras.getString("password");
        } else {
            string = null;
            string2 = null;
        }
        if (string != null) {
            C3645a.m15736a().m15740a(ServiceC3747f.getServiceContext(), string);
        }
        if (!TextUtils.isEmpty(C3746h.f17846aZ) && C3746h.f17874ba != -1) {
            LBSAuthManager.getInstance(ServiceC3747f.getServiceContext()).setProxy(C3746h.f17846aZ, C3746h.f17874ba);
        }
        if (!TextUtils.isEmpty(C3746h.f17875bb) && !TextUtils.isEmpty(C3746h.f17876bc)) {
            LBSAuthManager.getInstance(ServiceC3747f.getServiceContext()).setHttpProxyUsernameAndPassword(C3746h.f17875bb, C3746h.f17876bc);
        }
        C3645a.m15736a().m15739a(ServiceC3747f.getServiceContext());
        C3738b.m16430a().m16435a(string2);
        return this.f17655b.getBinder();
    }

    @Override // com.baidu.location.LLSInterface
    public void onCreate(Context context) {
        C3648ab.m15766a().m15769a(context);
        LBSAuthManager.getInstance(ServiceC3747f.getServiceContext()).setPrivacyMode(true);
        try {
            C3746h.f17869aw = context.getPackageName();
        } catch (Exception unused) {
        }
        f17654g = System.currentTimeMillis();
        HandlerThread handlerThreadM16080a = C3670w.m16080a();
        this.f17657e = handlerThreadM16080a;
        if (handlerThreadM16080a != null) {
            this.f17656d = handlerThreadM16080a.getLooper();
        }
        f17652a = this.f17656d == null ? new a(Looper.getMainLooper(), this) : new a(this.f17656d, this);
        f17653c = System.currentTimeMillis();
        this.f17655b = new Messenger(f17652a);
        f17652a.sendEmptyMessage(0);
        this.f17659h = 1;
    }

    @Override // android.app.Service, com.baidu.location.LLSInterface
    public void onDestroy() {
        try {
            f17652a.sendEmptyMessage(1);
        } catch (Exception unused) {
            Log.d("baidu_location_service", "baidu location service stop exception...");
            this.f17660i = false;
            m16420b();
            Process.killProcess(Process.myPid());
        }
        this.f17659h = 3;
        Handler handler = new Handler(Looper.getMainLooper());
        final WeakReference weakReference = new WeakReference(this);
        handler.postDelayed(new Runnable() { // from class: com.baidu.location.d.a.1
            @Override // java.lang.Runnable
            public void run() {
                ServiceC3735a serviceC3735a = (ServiceC3735a) weakReference.get();
                if (serviceC3735a == null || serviceC3735a.f17659h != 3) {
                    return;
                }
                Log.d("baidu_location_service", "baidu location service force stopped ...");
                serviceC3735a.f17660i = false;
                serviceC3735a.m16420b();
            }
        }, 1000L);
    }

    @Override // android.app.Service, com.baidu.location.LLSInterface
    public int onStartCommand(Intent intent, int i10, int i11) {
        return 2;
    }

    @Override // android.app.Service, com.baidu.location.LLSInterface
    public void onTaskRemoved(Intent intent) {
        Log.d("baidu_location_service", "baidu location service remove task...");
    }

    @Override // com.baidu.location.LLSInterface
    public boolean onUnBind(Intent intent) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m16421b(Message message) {
        C3649b.m15771a().m15783b(message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16417a(Message message) {
        C3649b.m15771a().m15779a(message);
    }
}
