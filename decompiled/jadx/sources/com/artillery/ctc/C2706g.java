package com.artillery.ctc;

import ca.C2158a;
import ca.C2159b;
import com.artillery.ctc.base.KeyResult;
import com.artillery.ctc.base.StockQueryBody;
import com.drake.net.exception.ConvertException;
import com.drake.net.exception.NetException;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15512k0;
import kotlin.reflect.C15552r;
import ma.AbstractC15934a;
import ma.C15935b;
import ma.C15938e;
import ma.C15939f;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import okhttp3.Response;
import p278d8.AbstractC13035l;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.artillery.ctc.g */
/* JADX INFO: loaded from: classes.dex */
public final class C2706g {

    /* JADX INFO: renamed from: a */
    public static final b f12322a = new b(null);

    /* JADX INFO: renamed from: b */
    public static final InterfaceC20227i f12323b = C20228j.m95604b(EnumC20229k.SYNCHRONIZED, a.f12324f);

    /* JADX INFO: renamed from: com.artillery.ctc.g$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a {

        /* JADX INFO: renamed from: f */
        public static final a f12324f = new a();

        public a() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C2706g invoke() {
            return new C2706g(null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.g$c */
    public static final class c extends AbstractC15528u implements InterfaceC16567l {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ KeyResult f12325f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ StockQueryBody f12326g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(KeyResult keyResult, StockQueryBody stockQueryBody) {
            super(1);
            this.f12325f = keyResult;
            this.f12326g = stockQueryBody;
        }

        /* JADX INFO: renamed from: b */
        public final void m11232b(C15935b c15935b) {
            c15935b.getClass();
            AbstractC15934a.m81385e(c15935b, "ak", this.f12325f.getAk(), false, 4, null);
            AbstractC15934a.m81385e(c15935b, "sn", this.f12325f.getDeviceId(), false, 4, null);
            c15935b.m81407A(AbstractC13035l.m70201e(this.f12326g));
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m11232b((C15935b) obj);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.g$d */
    public static final class d extends AbstractC15528u implements InterfaceC16567l {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ KeyResult f12327f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ StockQueryBody f12328g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(KeyResult keyResult, StockQueryBody stockQueryBody) {
            super(1);
            this.f12327f = keyResult;
            this.f12328g = stockQueryBody;
        }

        /* JADX INFO: renamed from: b */
        public final void m11233b(C15935b c15935b) {
            c15935b.getClass();
            AbstractC15934a.m81385e(c15935b, "ak", this.f12327f.getAk(), false, 4, null);
            AbstractC15934a.m81385e(c15935b, "sn", this.f12327f.getDeviceId(), false, 4, null);
            c15935b.m81407A(AbstractC13035l.m70201e(this.f12328g));
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m11233b((C15935b) obj);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.g$e */
    public static final class e extends AbstractC15528u implements InterfaceC16567l {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ KeyResult f12329f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ StockQueryBody f12330g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(KeyResult keyResult, StockQueryBody stockQueryBody) {
            super(1);
            this.f12329f = keyResult;
            this.f12330g = stockQueryBody;
        }

        /* JADX INFO: renamed from: b */
        public final void m11234b(C15935b c15935b) {
            c15935b.getClass();
            AbstractC15934a.m81385e(c15935b, "ak", this.f12329f.getAk(), false, 4, null);
            AbstractC15934a.m81385e(c15935b, "sn", this.f12329f.getDeviceId(), false, 4, null);
            c15935b.m81407A(AbstractC13035l.m70201e(this.f12330g));
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m11234b((C15935b) obj);
            return C20221e0.f100007a;
        }
    }

    public C2706g() {
    }

    /* JADX INFO: renamed from: a */
    public final String m11225a(StockQueryBody stockQueryBody) {
        stockQueryBody.getClass();
        try {
            C15935b c15935bM9163f = C2158a.m9163f(m11226b("/thrid/stock/queryStockMessage"), null, new c(C2708i.f12386d.m11281a().m11276f(), stockQueryBody), 2, null);
            C2159b.f9801a.m9171h();
            C15938e.m81425d(c15935bM9163f.m81395k(), C15512k0.m79896e(String.class));
            Response responseExecute = c15935bM9163f.m81394j().newCall(c15935bM9163f.mo81390f()).execute();
            try {
                try {
                    try {
                        return (String) C15939f.m81427a(responseExecute.request()).mo73705a(C15552r.m79966f(C15512k0.m79896e(String.class)), responseExecute);
                    } catch (CancellationException e10) {
                        throw e10;
                    }
                } catch (Throwable th2) {
                    throw new ConvertException(responseExecute, "An unexpected error occurred in the converter", th2, null, 8, null);
                }
            } catch (NetException e11) {
                throw e11;
            }
        } catch (Exception e12) {
            e12.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m11226b(String str) {
        if (!CtHelper.Companion.get().isGPTDebugEnable()) {
            return str;
        }
        return "http://test-api.lizheng.design" + str;
    }

    /* JADX INFO: renamed from: d */
    public final String m11227d(StockQueryBody stockQueryBody) {
        stockQueryBody.getClass();
        try {
            C15935b c15935bM9163f = C2158a.m9163f(m11226b("/thrid/stock/queryStock"), null, new d(C2708i.f12386d.m11281a().m11276f(), stockQueryBody), 2, null);
            C2159b.f9801a.m9171h();
            C15938e.m81425d(c15935bM9163f.m81395k(), C15512k0.m79896e(String.class));
            Response responseExecute = c15935bM9163f.m81394j().newCall(c15935bM9163f.mo81390f()).execute();
            try {
                try {
                    try {
                        return (String) C15939f.m81427a(responseExecute.request()).mo73705a(C15552r.m79966f(C15512k0.m79896e(String.class)), responseExecute);
                    } catch (CancellationException e10) {
                        throw e10;
                    }
                } catch (Throwable th2) {
                    throw new ConvertException(responseExecute, "An unexpected error occurred in the converter", th2, null, 8, null);
                }
            } catch (NetException e11) {
                throw e11;
            }
        } catch (Exception e12) {
            e12.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public final String m11228e(StockQueryBody stockQueryBody) {
        stockQueryBody.getClass();
        try {
            C15935b c15935bM9163f = C2158a.m9163f(m11226b("/thrid/stock/queryStockHis"), null, new e(C2708i.f12386d.m11281a().m11276f(), stockQueryBody), 2, null);
            C2159b.f9801a.m9171h();
            C15938e.m81425d(c15935bM9163f.m81395k(), C15512k0.m79896e(String.class));
            Response responseExecute = c15935bM9163f.m81394j().newCall(c15935bM9163f.mo81390f()).execute();
            try {
                try {
                    try {
                        return (String) C15939f.m81427a(responseExecute.request()).mo73705a(C15552r.m79966f(C15512k0.m79896e(String.class)), responseExecute);
                    } catch (CancellationException e10) {
                        throw e10;
                    }
                } catch (Throwable th2) {
                    throw new ConvertException(responseExecute, "An unexpected error occurred in the converter", th2, null, 8, null);
                }
            } catch (NetException e11) {
                throw e11;
            }
        } catch (Exception e12) {
            e12.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.g$b */
    public static final class b {
        public b() {
        }

        /* JADX INFO: renamed from: a */
        public final C2706g m11230a() {
            return m11231b();
        }

        /* JADX INFO: renamed from: b */
        public final C2706g m11231b() {
            return (C2706g) C2706g.f12323b.getValue();
        }

        public /* synthetic */ b(C15509j c15509j) {
            this();
        }
    }

    public /* synthetic */ C2706g(C15509j c15509j) {
        this();
    }
}
