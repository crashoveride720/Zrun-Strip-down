package p336fl;

import bo.InterfaceC2014e;
import co.C2523b;
import co.C2524c;
import com.artillery.ctc.CtHelper;
import com.artillery.ctc.base.ChatPictureRequestBody;
import com.artillery.ctc.interfaces.IChatPictureCallback;
import java.util.List;
import p311el.AbstractC13409n;
import p311el.InterfaceC13406k;
import p314eo.C13431b;
import p314eo.C13437h;
import p467lq.C15836a;
import p739xn.C20232n;
import p739xn.C20233o;
import p766yo.C20876n;
import p766yo.InterfaceC20867l;

/* JADX INFO: renamed from: fl.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C13739e implements InterfaceC13406k {

    /* JADX INFO: renamed from: a */
    public final String f76598a = "CtHelperImageService";

    /* JADX INFO: renamed from: fl.e$a */
    public static final class a implements IChatPictureCallback {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC20867l<AbstractC13409n> f76600b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC20867l<? super AbstractC13409n> interfaceC20867l) {
            this.f76600b = interfaceC20867l;
        }

        @Override // com.artillery.ctc.interfaces.IChatFailCallback
        public void onFail(int i10, String str) {
            str.getClass();
            C15836a.f84054a.m80962q(C13739e.this.f76598a).mo80954b("AI image generation failed: " + i10 + ", " + str, new Object[0]);
            InterfaceC20867l<AbstractC13409n> interfaceC20867l = this.f76600b;
            C20233o.a aVar = C20233o.f100018b;
            interfaceC20867l.resumeWith(C20233o.m95611b(new AbstractC13409n.a(i10, str)));
        }

        @Override // com.artillery.ctc.interfaces.IChatPictureCallback
        public void onSuccess(List<C20232n<String, String>> list) {
            list.getClass();
            C15836a.f84054a.m80962q(C13739e.this.f76598a).mo80953a("AI image generation success: " + list, new Object[0]);
            InterfaceC20867l<AbstractC13409n> interfaceC20867l = this.f76600b;
            C20233o.a aVar = C20233o.f100018b;
            interfaceC20867l.resumeWith(C20233o.m95611b(new AbstractC13409n.b(list)));
        }
    }

    @Override // p311el.InterfaceC13406k
    /* JADX INFO: renamed from: a */
    public Object mo71944a(String str, int i10, int i11, String str2, String str3, InterfaceC2014e<? super AbstractC13409n> interfaceC2014e) {
        C20876n c20876n = new C20876n(C2523b.m10686c(interfaceC2014e), 1);
        c20876n.m97993G();
        CtHelper.Companion.get().aiImageWithBodyV3(new ChatPictureRequestBody(new ChatPictureRequestBody.ChatOverseasPictureParams(str, C13431b.m71958e(i10), C13431b.m71958e(i11), C13431b.m71958e(512), C13431b.m71958e(512), C13431b.m71958e(1), null, str2, null, null, null, null, null, null, 14336, null), null, str3, null, null, 24, null), new a(c20876n));
        Object objM97990A = c20876n.m97990A();
        if (objM97990A == C2524c.m10689f()) {
            C13437h.m71971c(interfaceC2014e);
        }
        return objM97990A;
    }
}
