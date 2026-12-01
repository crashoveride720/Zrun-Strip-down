package p336fl;

import bo.InterfaceC2014e;
import cm.C2290r0;
import co.C2523b;
import co.C2524c;
import com.artillery.ctc.CtHelper;
import com.artillery.ctc.base.ChatRequestBody;
import com.artillery.ctc.base.NetChatBody;
import com.artillery.ctc.interfaces.IResultCallback;
import java.util.UUID;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16567l;
import np.AbstractC16581b;
import np.C16589f;
import np.C16613x;
import p311el.AbstractC13404i;
import p311el.InterfaceC13405j;
import p314eo.C13431b;
import p314eo.C13437h;
import p467lq.C15836a;
import p739xn.C20221e0;
import p739xn.C20233o;
import p766yo.C20876n;
import p766yo.InterfaceC20867l;

/* JADX INFO: renamed from: fl.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13736b implements InterfaceC13405j {

    /* JADX INFO: renamed from: a */
    public final String f76588a = "CtHelperAIChatService";

    /* JADX INFO: renamed from: b */
    public final AbstractC16581b f76589b = C16613x.m83265b(null, new InterfaceC16567l() { // from class: fl.a
        @Override // no.InterfaceC16567l
        public final Object invoke(Object obj) {
            return C13736b.m73141b((C16589f) obj);
        }
    }, 1, null);

    /* JADX INFO: renamed from: fl.b$a */
    public static final class a implements IResultCallback {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC20867l<AbstractC13404i> f76591b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC20867l<? super AbstractC13404i> interfaceC20867l) {
            this.f76591b = interfaceC20867l;
        }

        @Override // com.artillery.ctc.interfaces.IResultCallback
        public void onFail(Integer num, String str) {
        }

        @Override // com.artillery.ctc.interfaces.IResultCallback
        public void onSuccess(String str) {
            try {
                C15836a.a aVar = C15836a.f84054a;
                aVar.m80962q(C13736b.this.f76588a).mo80953a("AI对话回复内容： " + str, new Object[0]);
                if (str != null && str.length() != 0) {
                    AbstractC16581b abstractC16581b = C13736b.this.f76589b;
                    abstractC16581b.m83166d();
                    C2290r0 c2290r0 = (C2290r0) abstractC16581b.m83163a(C2290r0.Companion.serializer(), str);
                    aVar.m80962q(C13736b.this.f76588a).mo80953a("AI对话解析成功：" + c2290r0, new Object[0]);
                    if (c2290r0.m9558d().isEmpty()) {
                        InterfaceC20867l<AbstractC13404i> interfaceC20867l = this.f76591b;
                        C20233o.a aVar2 = C20233o.f100018b;
                        interfaceC20867l.resumeWith(C20233o.m95611b(new AbstractC13404i.a(-1, "Empty response")));
                    } else {
                        String strM9566a = c2290r0.m9558d().get(0).m9562a().m9566a();
                        InterfaceC20867l<AbstractC13404i> interfaceC20867l2 = this.f76591b;
                        C20233o.a aVar3 = C20233o.f100018b;
                        interfaceC20867l2.resumeWith(C20233o.m95611b(new AbstractC13404i.b(strM9566a)));
                    }
                }
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(C13736b.this.f76588a).mo80954b("AI对话解析失败：" + e10.getMessage(), new Object[0]);
                InterfaceC20867l<AbstractC13404i> interfaceC20867l3 = this.f76591b;
                String message = e10.getMessage();
                if (message == null) {
                    message = "Parse error";
                }
                interfaceC20867l3.resumeWith(C20233o.m95611b(new AbstractC13404i.a(-2, message)));
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static C20221e0 m73141b(C16589f c16589f) {
        c16589f.getClass();
        c16589f.m83186e(true);
        return C20221e0.f100007a;
    }

    @Override // p311el.InterfaceC13405j
    /* JADX INFO: renamed from: a */
    public Object mo71943a(String str, String str2, String str3, int i10, boolean z10, InterfaceC2014e<? super AbstractC13404i> interfaceC2014e) {
        C20876n c20876n = new C20876n(C2523b.m10686c(interfaceC2014e), 1);
        c20876n.m97993G();
        if (str3 != null) {
            C15526s.m79938b(str3, "zh");
        }
        CtHelper ctHelper = CtHelper.Companion.get();
        String string = UUID.randomUUID().toString();
        string.getClass();
        ctHelper.chatWithBodyOverseasNew(new NetChatBody(UUID.randomUUID().toString(), 0, new ChatRequestBody.Oversea(string, str, str2, C13431b.m71954a(false), null, null, str3, null, C13431b.m71954a(true), null, 688, null), 2, null), new a(c20876n));
        Object objM97990A = c20876n.m97990A();
        if (objM97990A == C2524c.m10689f()) {
            C13437h.m71971c(interfaceC2014e);
        }
        return objM97990A;
    }
}
