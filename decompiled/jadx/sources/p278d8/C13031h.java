package p278d8;

import com.artillery.ctc.base.ChatBodyRequest;
import com.artillery.ctc.base.KeyResult;
import com.google.gson.Gson;
import kotlin.jvm.internal.AbstractC15528u;
import ma.AbstractC15934a;
import ma.C15935b;
import no.InterfaceC16567l;
import p739xn.C20221e0;

/* JADX INFO: renamed from: d8.h */
/* JADX INFO: loaded from: classes.dex */
public final class C13031h extends AbstractC15528u implements InterfaceC16567l {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ KeyResult f73497f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ ChatBodyRequest f73498g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13031h(KeyResult keyResult, ChatBodyRequest chatBodyRequest) {
        super(1);
        this.f73497f = keyResult;
        this.f73498g = chatBodyRequest;
    }

    /* JADX INFO: renamed from: b */
    public final void m70188b(C15935b c15935b) {
        c15935b.getClass();
        AbstractC15934a.m81385e(c15935b, "ak", this.f73497f.getOverSeaAk(), false, 4, null);
        AbstractC15934a.m81385e(c15935b, "sn", this.f73497f.getDeviceId(), false, 4, null);
        c15935b.m81407A(new Gson().toJson(this.f73498g));
    }

    @Override // no.InterfaceC16567l
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m70188b((C15935b) obj);
        return C20221e0.f100007a;
    }
}
