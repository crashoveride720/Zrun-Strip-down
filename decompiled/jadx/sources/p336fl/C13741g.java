package p336fl;

import bo.InterfaceC2014e;
import cm.C2268j1;
import co.C2523b;
import co.C2524c;
import com.artillery.ctc.CtHelper;
import com.artillery.ctc.base.QueryBody;
import com.artillery.ctc.base.TranslateBody;
import com.artillery.ctc.interfaces.ISimpleCallback;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.Iterator;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16567l;
import np.AbstractC16581b;
import np.C16589f;
import np.C16613x;
import p311el.AbstractC13410o;
import p311el.InterfaceC13408m;
import p314eo.C13437h;
import p467lq.C15836a;
import p687vo.C19606c0;
import p739xn.C20221e0;
import p739xn.C20233o;
import p765yn.C20802q;
import p766yo.C20876n;
import p766yo.InterfaceC20867l;

/* JADX INFO: renamed from: fl.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C13741g implements InterfaceC13408m {

    /* JADX INFO: renamed from: a */
    public final String f76601a = "CtHelperTranslateService";

    /* JADX INFO: renamed from: b */
    public final AbstractC16581b f76602b = C16613x.m83265b(null, new InterfaceC16567l() { // from class: fl.f
        @Override // no.InterfaceC16567l
        public final Object invoke(Object obj) {
            return C13741g.m73147a((C16589f) obj);
        }
    }, 1, null);

    /* JADX INFO: renamed from: fl.g$a */
    public static final class a implements ISimpleCallback {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC20867l<AbstractC13410o> f76604b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC20867l<? super AbstractC13410o> interfaceC20867l) {
            this.f76604b = interfaceC20867l;
        }

        @Override // com.artillery.ctc.interfaces.ISimpleCallback
        public void onSuccess(String str) {
            Object next;
            str.getClass();
            try {
                AbstractC16581b abstractC16581b = C13741g.this.f76602b;
                abstractC16581b.m83166d();
                C13744j c13744j = (C13744j) abstractC16581b.m83163a(C13744j.Companion.serializer(), str);
                Iterator<T> it = c13744j.m73158d().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((C13742h) next).m73151a().length() <= 0);
                C13742h c13742h = (C13742h) next;
                String strM73151a = c13742h != null ? c13742h.m73151a() : null;
                if (c13744j.m73159e() && strM73151a != null && strM73151a.length() != 0) {
                    InterfaceC20867l<AbstractC13410o> interfaceC20867l = this.f76604b;
                    C20233o.a aVar = C20233o.f100018b;
                    interfaceC20867l.resumeWith(C20233o.m95611b(new AbstractC13410o.b(strM73151a)));
                    return;
                }
                AbstractC16581b abstractC16581b2 = C13741g.this.f76602b;
                abstractC16581b2.m83166d();
                C2268j1 c2268j1 = (C2268j1) abstractC16581b2.m83163a(C2268j1.Companion.serializer(), str);
                if (C15526s.m79938b(c2268j1.m9475b(), "success") && c2268j1.m9474a().m9479a().length() > 0) {
                    InterfaceC20867l<AbstractC13410o> interfaceC20867l2 = this.f76604b;
                    C20233o.a aVar2 = C20233o.f100018b;
                    interfaceC20867l2.resumeWith(C20233o.m95611b(new AbstractC13410o.b(c2268j1.m9474a().m9479a())));
                    return;
                }
                C15836a.f84054a.m80962q(C13741g.this.f76601a).mo80954b("翻译返回无有效数据: " + str, new Object[0]);
                InterfaceC20867l<AbstractC13410o> interfaceC20867l3 = this.f76604b;
                C20233o.a aVar3 = C20233o.f100018b;
                interfaceC20867l3.resumeWith(C20233o.m95611b(new AbstractC13410o.a(-1, "Translate failed")));
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(C13741g.this.f76601a).mo80955c(e10, "Parse translate response failed", new Object[0]);
                InterfaceC20867l<AbstractC13410o> interfaceC20867l4 = this.f76604b;
                String message = e10.getMessage();
                if (message == null) {
                    message = "Parse error";
                }
                interfaceC20867l4.resumeWith(C20233o.m95611b(new AbstractC13410o.a(-2, message)));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C20221e0 m73147a(C16589f c16589f) {
        c16589f.getClass();
        c16589f.m83186e(true);
        return C20221e0.f100007a;
    }

    @Override // p311el.InterfaceC13408m
    public Object translate(String str, String str2, String str3, String str4, InterfaceC2014e<? super AbstractC13410o> interfaceC2014e) {
        C20876n c20876n = new C20876n(C2523b.m10686c(interfaceC2014e), 1);
        c20876n.m97993G();
        CtHelper.Companion.get().translateWithBody(new QueryBody<>(C20802q.m97718e(new TranslateBody(str, str2, str3, 2, null, 16, null)), C19606c0.m93824Q(str4, SystemInfoUtil.COLON, "", false, 4, null)), new a(c20876n));
        Object objM97990A = c20876n.m97990A();
        if (objM97990A == C2524c.m10689f()) {
            C13437h.m71971c(interfaceC2014e);
        }
        return objM97990A;
    }
}
