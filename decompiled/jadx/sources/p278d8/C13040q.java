package p278d8;

import com.google.gson.Gson;
import kotlin.jvm.internal.AbstractC15528u;
import ma.AbstractC15934a;
import ma.C15935b;
import no.InterfaceC16567l;
import p739xn.C20221e0;
import p739xn.C20238t;
import p765yn.C20795m0;

/* JADX INFO: renamed from: d8.q */
/* JADX INFO: loaded from: classes.dex */
public final class C13040q extends AbstractC15528u implements InterfaceC16567l {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f73506f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ String f73507g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ String f73508h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ String f73509i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f73510j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13040q(String str, String str2, String str3, String str4, boolean z10) {
        super(1);
        this.f73506f = str;
        this.f73507g = str2;
        this.f73508h = str3;
        this.f73509i = str4;
        this.f73510j = z10;
    }

    /* JADX INFO: renamed from: b */
    public final void m70209b(C15935b c15935b) {
        c15935b.getClass();
        AbstractC15934a.m81385e(c15935b, "api-version", this.f73506f, false, 4, null);
        c15935b.m81387b("Authorization", this.f73507g + ' ' + this.f73508h);
        c15935b.m81407A(new Gson().toJson(C20795m0.m97645k(C20238t.m95628a("assistant_id", this.f73509i), C20238t.m95628a("stream", Boolean.valueOf(this.f73510j)))));
    }

    @Override // no.InterfaceC16567l
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m70209b((C15935b) obj);
        return C20221e0.f100007a;
    }
}
