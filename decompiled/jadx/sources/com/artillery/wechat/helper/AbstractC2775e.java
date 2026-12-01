package com.artillery.wechat.helper;

import bo.InterfaceC2014e;
import co.C2524c;
import com.artillery.wechat.model.ProxyResult;
import java.net.SocketTimeoutException;
import java.util.concurrent.CancellationException;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p490n6.C16412h0;
import p614rp.C18248r0;
import p687vo.C19614g0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20831d3;
import p766yo.C20841f3;
import p766yo.InterfaceC20877n0;
import to.C18912h;

/* JADX INFO: renamed from: com.artillery.wechat.helper.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2775e {

    /* JADX INFO: renamed from: com.artillery.wechat.helper.e$a */
    public static final class a extends AbstractC13433d {

        /* JADX INFO: renamed from: a */
        public long f13357a;

        /* JADX INFO: renamed from: b */
        public Object f13358b;

        /* JADX INFO: renamed from: c */
        public Object f13359c;

        /* JADX INFO: renamed from: d */
        public Object f13360d;

        /* JADX INFO: renamed from: e */
        public /* synthetic */ Object f13361e;

        /* JADX INFO: renamed from: f */
        public int f13362f;

        public a(InterfaceC2014e interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f13361e = obj;
            this.f13362f |= Integer.MIN_VALUE;
            return AbstractC2775e.m12224a(0L, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.e$b */
    public static final class b extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: a */
        public int f13363a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC16567l f13364b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f13364b = interfaceC16567l;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new b(this.f13364b, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f13363a;
            if (i10 != 0) {
                if (i10 == 1) {
                    C20234p.m95621b(obj);
                    return obj;
                }
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            InterfaceC16567l interfaceC16567l = this.f13364b;
            this.f13363a = 1;
            Object objInvoke = interfaceC16567l.invoke(this);
            return objInvoke == objM10689f ? objM10689f : objInvoke;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m12224a(long j10, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, InterfaceC16567l interfaceC16567l3, String str, InterfaceC2014e interfaceC2014e) throws Throwable {
        a aVar;
        if (interfaceC2014e instanceof a) {
            aVar = (a) interfaceC2014e;
            int i10 = aVar.f13362f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f13362f = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC2014e);
            }
        } else {
            aVar = new a(interfaceC2014e);
        }
        Object objM97833c = aVar.f13361e;
        Object objM10689f = C2524c.m10689f();
        int i11 = aVar.f13362f;
        try {
            if (i11 == 0) {
                C20234p.m95621b(objM97833c);
                b bVar = new b(interfaceC16567l, null);
                aVar.f13358b = interfaceC16567l2;
                aVar.f13359c = interfaceC16567l3;
                aVar.f13360d = str;
                aVar.f13357a = j10;
                aVar.f13362f = 1;
                objM97833c = C20841f3.m97833c(j10, bVar, aVar);
                if (objM97833c == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i11 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j10 = aVar.f13357a;
                str = (String) aVar.f13360d;
                interfaceC16567l3 = (InterfaceC16567l) aVar.f13359c;
                interfaceC16567l2 = (InterfaceC16567l) aVar.f13358b;
                C20234p.m95621b(objM97833c);
            }
            try {
                interfaceC16567l3.invoke((String) objM97833c);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        } catch (C20831d3 e11) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException(str + "请求超时（" + C18912h.m91893e(j10 / 1000, 1L) + "秒）");
            socketTimeoutException.initCause(e11);
            try {
                interfaceC16567l2.invoke(socketTimeoutException);
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        } catch (CancellationException e13) {
            throw e13;
        } catch (Exception e14) {
            try {
                interfaceC16567l2.invoke(e14);
            } catch (Exception e15) {
                e15.printStackTrace();
            }
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: b */
    public static final ProxyResult m12227b(ProxyResult proxyResult) {
        String deviceId;
        proxyResult.getClass();
        String ak2 = proxyResult.getAk();
        if (ak2 != null && !C19614g0.m93923o0(ak2) && (deviceId = proxyResult.getDeviceId()) != null && !C19614g0.m93923o0(deviceId)) {
            return proxyResult;
        }
        C16412h0.m82600a("海外语音识别配置缺少 ak 或 deviceId");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static final void m12226a(InterfaceC16556a interfaceC16556a, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        interfaceC16556a.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        try {
            try {
                interfaceC16567l2.invoke((String) interfaceC16556a.invoke());
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        } catch (Exception e11) {
            try {
                interfaceC16567l.invoke(e11);
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Object m12225a(long j10, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, InterfaceC16567l interfaceC16567l3, String str, InterfaceC2014e interfaceC2014e, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            str = "海外语音识别";
        }
        return m12224a(j10, interfaceC16567l, interfaceC16567l2, interfaceC16567l3, str, interfaceC2014e);
    }

    /* JADX INFO: renamed from: a */
    public static final ProxyResult m12223a(ProxyResult proxyResult) {
        proxyResult.getClass();
        if (!C19614g0.m93923o0(proxyResult.getTtsAppKey()) && !C19614g0.m93923o0(proxyResult.getTtsAppSecret())) {
            return proxyResult;
        }
        C16412h0.m82600a("语音识别配置缺少 ttsAppKey 或 ttsAppSecret");
        return null;
    }
}
