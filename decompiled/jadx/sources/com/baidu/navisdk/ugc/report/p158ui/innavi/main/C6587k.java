package com.baidu.navisdk.ugc.report.p158ui.innavi.main;

import android.content.res.Configuration;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.baidu.navisdk.ugc.report.data.datarepository.C6561c;
import com.baidu.navisdk.ugc.report.data.datarepository.C6563e;
import com.baidu.navisdk.ugc.report.data.datastatus.C6569a;
import com.baidu.navisdk.ugc.report.p158ui.InterfaceC6572a;
import com.baidu.navisdk.ugc.report.p158ui.innavi.sub.C6592c;
import com.baidu.navisdk.ugc.report.p158ui.innavi.sub.C6593d;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.tts.client.SpeechSynthesizer;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.main.k */
/* JADX INFO: loaded from: classes2.dex */
public class C6587k {

    /* JADX INFO: renamed from: a */
    private C6585i f31101a;

    /* JADX INFO: renamed from: b */
    private InterfaceC6584h f31102b;

    /* JADX INFO: renamed from: c */
    private ViewGroup f31103c;

    /* JADX INFO: renamed from: d */
    private C6569a f31104d;

    /* JADX INFO: renamed from: e */
    private C6592c f31105e = null;

    /* JADX INFO: renamed from: f */
    private C6585i.j f31106f;

    /* JADX INFO: renamed from: g */
    private int f31107g;

    /* JADX INFO: renamed from: h */
    private Handler f31108h;

    public C6587k(InterfaceC6584h interfaceC6584h, C6569a c6569a, C6585i c6585i, C6585i.j jVar, Handler handler) {
        this.f31102b = interfaceC6584h;
        this.f31104d = c6569a;
        this.f31101a = c6585i;
        this.f31106f = jVar;
        this.f31108h = handler;
    }

    /* JADX INFO: renamed from: a */
    public void m33037a(boolean z10) {
        C6592c c6592c;
        if (C6585i.f31050B == null) {
            C6585i.f31050B = new C6569a();
        }
        C6593d c6593d = new C6593d(this.f31102b.mo32968b(), this.f31102b.mo32970c(), 4, false);
        C6563e c6563eM32729e = C6561c.m32729e(this.f31107g);
        if (!z10 || (c6592c = this.f31105e) == null) {
            this.f31105e = new C6592c(this.f31102b.mo32968b(), c6563eM32729e, c6593d, this.f31101a, this.f31104d, this.f31108h, 2, true, 4, null);
        } else {
            c6592c.mo32883a(c6593d);
        }
        c6593d.mo32711a((InterfaceC6572a) this.f31105e);
        View viewM32902h = c6593d.m32902h();
        ViewGroup viewGroupMo32971d = this.f31102b.mo32971d();
        this.f31103c = viewGroupMo32971d;
        if (viewGroupMo32971d == null || viewM32902h == null) {
            return;
        }
        viewGroupMo32971d.removeAllViews();
        this.f31103c.addView(viewM32902h, new FrameLayout.LayoutParams(-1, -1));
        if (z10) {
            this.f31105e.mo32882a((Configuration) null);
            return;
        }
        C7411b.m39083r().m39087a("3.u.4.2", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, c6563eM32729e.m32765j() + "", null);
        this.f31105e.mo32880D();
    }

    /* JADX INFO: renamed from: a */
    public void m33036a(InterfaceC6584h interfaceC6584h) {
        this.f31102b = interfaceC6584h;
    }

    /* JADX INFO: renamed from: a */
    public void m33035a(int i10) {
        this.f31107g = i10;
        this.f31101a.m33018c(false);
        this.f31106f.mo33024a(i10);
        C6569a c6569a = this.f31104d;
        if (c6569a != null) {
            c6569a.f30942e = i10;
            c6569a.f30922N = 1;
        }
        C6569a c6569a2 = C6585i.f31050B;
        if (c6569a2 != null && c6569a != null) {
            c6569a2.f30942e = c6569a.f30942e;
            c6569a2.f30922N = c6569a.f30922N;
        }
        m33037a(false);
    }
}
