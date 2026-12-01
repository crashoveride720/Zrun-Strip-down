package p278d8;

import com.artillery.ctc.AbstractC2712m;
import com.artillery.ctc.C2705f;
import com.artillery.ctc.base.ChatRequestBody;
import com.artillery.ctc.base.KeyResult;
import com.google.gson.Gson;
import kotlin.jvm.internal.AbstractC15528u;
import ma.C15935b;
import no.InterfaceC16567l;
import p739xn.C20221e0;

/* JADX INFO: renamed from: d8.f */
/* JADX INFO: loaded from: classes.dex */
public final class C13029f extends AbstractC15528u implements InterfaceC16567l {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ KeyResult f73493f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ ChatRequestBody f73494g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C2705f f73495h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13029f(KeyResult keyResult, ChatRequestBody chatRequestBody, C2705f c2705f) {
        super(1);
        this.f73493f = keyResult;
        this.f73494g = chatRequestBody;
        this.f73495h = c2705f;
    }

    /* JADX INFO: renamed from: b */
    public final void m70184b(C15935b c15935b) {
        c15935b.getClass();
        c15935b.m81402r("Authorization", this.f73493f.getAccountAiResult().getAccess_token());
        c15935b.m81402r("Client-Id", this.f73493f.getClientId());
        c15935b.m81402r("Device-Id", this.f73493f.getDeviceId());
        ChatRequestBody.DcsData dcsData = this.f73494g.dcs_data;
        String str = dcsData != null ? dcsData.events : null;
        if (str == null) {
            str = "";
        }
        int length = str.length();
        ChatRequestBody chatRequestBodyCopy$default = this.f73494g;
        if (length == 0) {
            ChatRequestBody.DcsData dcsData2 = chatRequestBodyCopy$default.dcs_data;
            chatRequestBodyCopy$default = ChatRequestBody.copy$default(chatRequestBodyCopy$default, null, null, null, null, dcsData2 != null ? ChatRequestBody.DcsData.copy$default(dcsData2, null, null, this.f73495h.m11214g(), null, 11, null) : null, null, null, null, 239, null);
        }
        AbstractC2712m.m11518d("GPT body => " + new Gson().toJson(chatRequestBodyCopy$default), null, 1, null);
        String json = new Gson().toJson(chatRequestBodyCopy$default);
        json.getClass();
        c15935b.m81407A(AbstractC2712m.m11515a(json));
    }

    @Override // no.InterfaceC16567l
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m70184b((C15935b) obj);
        return C20221e0.f100007a;
    }
}
