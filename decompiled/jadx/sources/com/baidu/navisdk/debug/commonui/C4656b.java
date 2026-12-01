package com.baidu.navisdk.debug.commonui;

import android.os.Message;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import com.baidu.platform.comapi.UIMsg;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: renamed from: com.baidu.navisdk.debug.commonui.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4656b {

    /* JADX INFO: renamed from: e */
    private static final SimpleDateFormat f22194e = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /* JADX INFO: renamed from: f */
    private static C4656b f22195f = null;

    /* JADX INFO: renamed from: a */
    private ConcurrentMap<String, C4657c> f22196a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b */
    private C4657c f22197b = null;

    /* JADX INFO: renamed from: c */
    private boolean f22198c = false;

    /* JADX INFO: renamed from: d */
    private HandlerC7426a f22199d = new b("DCUC");

    /* JADX INFO: renamed from: com.baidu.navisdk.debug.commonui.b$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f22200a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f22201b;

        public a(String str, String str2) {
            this.f22200a = str;
            this.f22201b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((C4657c) C4656b.this.f22196a.get(this.f22200a)).m20897a(C4656b.f22194e.format(new Date()) + " # " + this.f22201b, false);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.debug.commonui.b$b */
    public class b extends HandlerC7426a {
        public b(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            if (message.what == 1) {
                if (C4656b.this.f22197b != null) {
                    C4656b.this.f22197b.m20900c();
                }
                C4656b.this.f22199d.removeMessages(1);
                C4656b.this.f22199d.sendEmptyMessageDelayed(1, 1000L);
            }
        }
    }

    private C4656b() {
    }

    /* JADX INFO: renamed from: b */
    public static C4656b m20889b() {
        if (f22195f == null) {
            synchronized (C4656b.class) {
                try {
                    if (f22195f == null) {
                        f22195f = new C4656b();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f22195f;
    }

    /* JADX INFO: renamed from: c */
    private void m20892c() {
        if (this.f22198c) {
            return;
        }
        synchronized (C4656b.class) {
            try {
                if (!this.f22198c) {
                    this.f22198c = true;
                    this.f22199d.removeMessages(1);
                    this.f22199d.sendEmptyMessageDelayed(1, 1000L);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m20893a(String str, InterfaceC4655a interfaceC4655a, ViewGroup viewGroup) {
        C4657c c4657c;
        if (str == null || str.length() == 0) {
            return;
        }
        try {
            if (this.f22196a.containsKey(str)) {
                c4657c = this.f22196a.get(str);
            } else {
                C4657c c4657c2 = new C4657c(interfaceC4655a);
                this.f22196a.put(str, c4657c2);
                c4657c = c4657c2;
            }
            if (c4657c != null) {
                C4657c c4657c3 = this.f22197b;
                if (c4657c3 != null) {
                    c4657c3.m20899b();
                    if (viewGroup != null) {
                        viewGroup.removeView(this.f22197b.m20896a());
                    }
                }
                this.f22197b = c4657c;
                if (c4657c.m20896a().getParent() != null) {
                    ((ViewGroup) c4657c.m20896a().getParent()).removeView(c4657c.m20896a());
                }
                c4657c.m20901d();
                if (viewGroup != null) {
                    viewGroup.addView(c4657c.m20896a(), new LinearLayout.LayoutParams(Math.min(ScreenUtil.getInstance().dip2px(UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE), ScreenUtil.getInstance().getWidthPixels()), ScreenUtil.getInstance().dip2px(700)));
                    viewGroup.setVisibility(0);
                }
            }
            m20892c();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m20894a(String str, String str2) {
        if (str == null || str.length() == 0 || !this.f22196a.containsKey(str)) {
            return;
        }
        this.f22199d.post(new a(str, str2));
    }
}
