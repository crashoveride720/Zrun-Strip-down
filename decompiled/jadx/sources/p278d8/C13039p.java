package p278d8;

import com.artillery.ctc.base.DirectChatBody;
import com.artillery.ctc.base.DirectChatHeader;
import kotlin.jvm.internal.AbstractC15528u;
import ma.C15935b;
import no.InterfaceC16567l;
import p739xn.C20221e0;

/* JADX INFO: renamed from: d8.p */
/* JADX INFO: loaded from: classes.dex */
public final class C13039p extends AbstractC15528u implements InterfaceC16567l {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ DirectChatBody f73505f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13039p(DirectChatBody directChatBody) {
        super(1);
        this.f73505f = directChatBody;
    }

    /* JADX INFO: renamed from: b */
    public final void m70208b(C15935b c15935b) {
        c15935b.getClass();
        DirectChatHeader header = this.f73505f.getHeader();
        String strM99602getApikey = header != null ? header.m99602getApikey() : null;
        if (strM99602getApikey == null) {
            strM99602getApikey = "";
        }
        c15935b.m81387b("api-key", strM99602getApikey);
        DirectChatHeader header2 = this.f73505f.getHeader();
        String strM99603getContenttype = header2 != null ? header2.m99603getContenttype() : null;
        c15935b.m81387b("content-type", strM99603getContenttype != null ? strM99603getContenttype : "");
        c15935b.m81407A(this.f73505f.getBody());
    }

    @Override // no.InterfaceC16567l
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m70208b((C15935b) obj);
        return C20221e0.f100007a;
    }
}
