package com.artillery.wechat.helper;

import android.app.Application;
import android.os.SystemClock;
import bo.InterfaceC2014e;
import co.C2524c;
import com.artillery.wechat.exts.AbstractC2763b;
import com.blankj.utilcode.util.C8196h;
import kotlin.jvm.internal.C15526s;
import p314eo.AbstractC13433d;
import p314eo.C13431b;
import p614rp.C18248r0;
import p739xn.C20234p;
import to.C18912h;

/* JADX INFO: renamed from: com.artillery.wechat.helper.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2792m0 {

    /* JADX INFO: renamed from: a */
    public Long f13435a;

    /* JADX INFO: renamed from: com.artillery.wechat.helper.m0$a */
    public static final class a extends AbstractC13433d {

        /* JADX INFO: renamed from: a */
        public Object f13436a;

        /* JADX INFO: renamed from: b */
        public Object f13437b;

        /* JADX INFO: renamed from: c */
        public long f13438c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f13439d;

        /* JADX INFO: renamed from: f */
        public int f13441f;

        public a(InterfaceC2014e interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f13439d = obj;
            this.f13441f |= Integer.MIN_VALUE;
            return C2792m0.this.m12347a(null, 0L, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: a */
    public final Object m12347a(C2813x c2813x, long j10, C2796o0 c2796o0, InterfaceC2014e interfaceC2014e) throws Throwable {
        a aVar;
        if (interfaceC2014e instanceof a) {
            aVar = (a) interfaceC2014e;
            int i10 = aVar.f13441f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f13441f = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC2014e);
            }
        } else {
            aVar = new a(interfaceC2014e);
        }
        a aVar2 = aVar;
        Object obj = aVar2.f13439d;
        Object objM10689f = C2524c.m10689f();
        int i11 = aVar2.f13441f;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            if (this.f13435a == null) {
                this.f13435a = C13431b.m71959f(SystemClock.elapsedRealtime());
            }
            AbstractC2763b.m11968a("[LoginPoll] session=" + j10 + " 设备断网，等待联网后核实原二维码", null, 1, null);
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j10 = aVar2.f13438c;
            c2796o0 = (C2796o0) aVar2.f13437b;
            c2813x = (C2813x) aVar2.f13436a;
            C20234p.m95621b(obj);
        }
        C2813x c2813x2 = c2813x;
        long j11 = j10;
        while (c2813x2.m12507b(j11)) {
            long jM12346a = m12346a(c2796o0, SystemClock.elapsedRealtime());
            if (jM12346a <= 0) {
                return C13431b.m71954a(false);
            }
            if (!m12348a()) {
                return C13431b.m71954a(true);
            }
            long jMin = Math.min(jM12346a, 1000L);
            aVar2.f13436a = c2813x2;
            aVar2.f13437b = c2796o0;
            aVar2.f13438c = j11;
            aVar2.f13441f = 1;
            if (c2813x2.m12506b(j11, jMin, aVar2) == objM10689f) {
                return objM10689f;
            }
        }
        return C13431b.m71954a(false);
    }

    /* JADX INFO: renamed from: a */
    public final long m12346a(C2796o0 c2796o0, long j10) {
        c2796o0.getClass();
        Long l10 = this.f13435a;
        if (l10 != null) {
            return C18912h.m91893e(Math.min(300000 - (j10 - l10.longValue()), C18912h.m91897i(c2796o0.m12360b() - (j10 - c2796o0.m12354a()), 300000L) + 60000), 0L);
        }
        return 0L;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m12348a() {
        Application applicationM43469a = C8196h.m43469a();
        applicationM43469a.getClass();
        return C15526s.m79938b(AbstractC2794n0.m12350a(applicationM43469a), Boolean.FALSE);
    }
}
