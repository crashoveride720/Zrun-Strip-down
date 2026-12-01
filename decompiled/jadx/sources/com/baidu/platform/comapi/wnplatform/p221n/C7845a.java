package com.baidu.platform.comapi.wnplatform.p221n;

import android.os.Handler;
import android.os.Message;
import com.baidu.platform.comapi.walknavi.AbstractC7698a;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.wnplatform.model.datastruct.WLocData;
import com.baidu.platform.comapi.wnplatform.p208c.InterfaceC7796b;
import com.baidu.platform.comapi.wnplatform.p223p.C7852c;
import java.io.BufferedReader;
import java.io.File;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.n.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7845a extends AbstractC7698a {

    /* JADX INFO: renamed from: a */
    private static String f38224a;

    /* JADX INFO: renamed from: b */
    private static final Long f38225b = -1L;

    /* JADX INFO: renamed from: c */
    private File f38226c;

    /* JADX INFO: renamed from: d */
    private BufferedReader f38227d;

    /* JADX INFO: renamed from: g */
    private b f38230g;

    /* JADX INFO: renamed from: e */
    private boolean f38228e = false;

    /* JADX INFO: renamed from: f */
    private int f38229f = 0;

    /* JADX INFO: renamed from: h */
    private InterfaceC7796b f38231h = null;

    /* JADX INFO: renamed from: i */
    private Object f38232i = new Object();

    /* JADX INFO: renamed from: j */
    private boolean f38233j = true;

    /* JADX INFO: renamed from: k */
    private Long f38234k = 0L;

    /* JADX INFO: renamed from: l */
    private Long f38235l = 600L;

    /* JADX INFO: renamed from: m */
    private Handler f38236m = new a();

    /* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.n.a$a */
    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            WLocData wLocData = (WLocData) message.obj;
            if (C7845a.this.f38231h != null) {
                C7845a.this.f38231h.mo41981a(wLocData);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.n.a$b */
    public class b extends Thread {
    }

    public C7845a() {
        f38224a = C7852c.m42310a() + "/WNavi/track/track.txt";
    }

    /* JADX INFO: renamed from: b */
    private void m42250b() {
        synchronized (this.f38232i) {
            this.f38226c = null;
            this.f38227d = null;
            this.f38229f = 0;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m42252c() {
        if (this.f38228e) {
            if (this.f38230g != null) {
                throw null;
            }
            m42250b();
        }
    }

    @Override // com.baidu.platform.comapi.walknavi.AbstractC7698a
    public boolean ready() {
        C7699b.m41013m().m41116r().m41954i(3);
        return true;
    }

    @Override // com.baidu.platform.comapi.walknavi.AbstractC7698a
    public void release() {
        m42252c();
    }

    /* JADX INFO: renamed from: a */
    public void m42251a(InterfaceC7796b interfaceC7796b) {
        this.f38231h = interfaceC7796b;
    }
}
