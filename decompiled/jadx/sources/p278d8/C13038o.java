package p278d8;

import com.artillery.ctc.base.ChatRequestBody;
import com.artillery.ctc.base.OverseasConfigModel;
import com.google.gson.Gson;
import kotlin.jvm.internal.AbstractC15528u;
import ma.AbstractC15934a;
import ma.C15935b;
import no.InterfaceC16567l;
import p739xn.C20221e0;

/* JADX INFO: renamed from: d8.o */
/* JADX INFO: loaded from: classes.dex */
public final class C13038o extends AbstractC15528u implements InterfaceC16567l {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ OverseasConfigModel f73503f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ ChatRequestBody f73504g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13038o(OverseasConfigModel overseasConfigModel, ChatRequestBody chatRequestBody) {
        super(1);
        this.f73503f = overseasConfigModel;
        this.f73504g = chatRequestBody;
    }

    /* JADX INFO: renamed from: b */
    public final void m70207b(C15935b c15935b) {
        c15935b.getClass();
        AbstractC15934a.m81385e(c15935b, "ak", this.f73503f.getAk(), false, 4, null);
        AbstractC15934a.m81385e(c15935b, "sn", this.f73503f.getSn(), false, 4, null);
        c15935b.m81407A(new Gson().toJson(this.f73504g.oversea));
    }

    @Override // no.InterfaceC16567l
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m70207b((C15935b) obj);
        return C20221e0.f100007a;
    }
}
