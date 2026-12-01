package com.baidu.navisdk.ugc.eventdetails.control;

import android.os.Handler;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.util.common.C7259d0;
import com.baidu.navisdk.util.common.C7291t0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.navisdk.util.http.center.C7336j;
import com.iflytek.sparkchain.utils.DataUtil;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.control.f */
/* JADX INFO: loaded from: classes2.dex */
public class C6487f implements C7291t0.b {

    /* JADX INFO: renamed from: a */
    private Handler f30045a;

    /* JADX INFO: renamed from: b */
    private String f30046b;

    /* JADX INFO: renamed from: c */
    private String f30047c;

    /* JADX INFO: renamed from: d */
    private String f30048d;

    /* JADX INFO: renamed from: e */
    private C7291t0 f30049e;

    /* JADX INFO: renamed from: f */
    private boolean f30050f = false;

    /* JADX INFO: renamed from: g */
    private boolean f30051g;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.control.f$a */
    public class a extends AbstractC6484c {
        public a() {
        }

        @Override // com.baidu.navisdk.ugc.eventdetails.control.AbstractC6484c
        /* JADX INFO: renamed from: a */
        public void mo31795a() throws UnsupportedEncodingException {
            this.f30032b.add(new C7336j("event_id", C6487f.this.f30047c));
            this.f30031a.append("event_id=");
            this.f30031a.append(URLEncoder.encode(C6487f.this.f30047c, DataUtil.UTF8));
            this.f30032b.add(new C7336j("comment_id", C6487f.this.f30048d));
            this.f30031a.append("comment_id=");
            this.f30031a.append(URLEncoder.encode(C6487f.this.f30048d, DataUtil.UTF8));
            this.f30032b.add(new C7336j("detail_id", C6487f.this.f30046b));
            this.f30031a.append("&detail_id=");
            this.f30031a.append(URLEncoder.encode(C6487f.this.f30046b, DataUtil.UTF8));
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public String getUrl() {
            return C7326b.m38528d().m38534b("getNewCommentNum");
        }
    }

    public C6487f(Handler handler, long j10, long j11, String str) {
        this.f30051g = false;
        this.f30045a = handler;
        this.f30046b = "" + j10;
        this.f30047c = "" + j11;
        this.f30048d = str;
        this.f30051g = false;
    }

    /* JADX INFO: renamed from: d */
    private void m31830d() {
        if (this.f30045a == null) {
            return;
        }
        if (C7259d0.m38033a(C4665a.m20958c().m20959a())) {
            new a().m31809a(this.f30045a, 6);
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcNewCommentNumControl", "asyncGetNewCommentNum network not work ");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m31831a() {
        this.f30051g = true;
        this.f30050f = false;
        Handler handler = this.f30045a;
        if (handler != null) {
            handler.removeMessages(6);
        }
        this.f30045a = null;
        C7291t0 c7291t0 = this.f30049e;
        if (c7291t0 != null) {
            c7291t0.m38305b();
            this.f30049e.m38301a();
        }
        this.f30049e = null;
    }

    /* JADX INFO: renamed from: b */
    public void m31833b() {
        if (this.f30050f) {
            return;
        }
        this.f30050f = true;
        if (this.f30049e == null) {
            C7291t0 c7291t0 = new C7291t0();
            this.f30049e = c7291t0;
            c7291t0.m38303a(5000L);
            this.f30049e.m38304a(this);
        }
        this.f30049e.m38302a(Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: c */
    public void m31834c() {
        if (this.f30050f) {
            C7291t0 c7291t0 = this.f30049e;
            if (c7291t0 != null) {
                c7291t0.m38301a();
            }
            this.f30050f = false;
        }
    }

    @Override // com.baidu.navisdk.util.common.C7291t0.b
    public void onTick(int i10) {
        if (this.f30051g) {
            return;
        }
        m31830d();
    }

    /* JADX INFO: renamed from: a */
    public void m31832a(String str) {
        this.f30048d = str;
    }
}
