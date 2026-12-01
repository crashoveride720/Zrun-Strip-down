package p571q6;

import bo.InterfaceC2014e;
import p029b7.C1536q;
import p490n6.InterfaceC16424r;
import p508o6.C16687u;
import p508o6.EnumC16662f;
import p614rp.C18231j;

/* JADX INFO: renamed from: q6.c */
/* JADX INFO: loaded from: classes.dex */
public final class C17601c implements InterfaceC17610l {

    /* JADX INFO: renamed from: a */
    public final byte[] f89995a;

    /* JADX INFO: renamed from: b */
    public final C1536q f89996b;

    /* JADX INFO: renamed from: q6.c$a */
    public static final class a implements InterfaceC17610l.a<byte[]> {
        @Override // p571q6.InterfaceC17610l.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC17610l mo74609a(byte[] bArr, C1536q c1536q, InterfaceC16424r interfaceC16424r) {
            return new C17601c(bArr, c1536q);
        }
    }

    public C17601c(byte[] bArr, C1536q c1536q) {
        this.f89995a = bArr;
        this.f89996b = c1536q;
    }

    @Override // p571q6.InterfaceC17610l
    /* JADX INFO: renamed from: a */
    public Object mo74608a(InterfaceC2014e<? super InterfaceC17609k> interfaceC2014e) {
        C18231j c18231j = new C18231j();
        c18231j.write(this.f89995a);
        return new C17615q(C16687u.m83536c(c18231j, this.f89996b.m8125g(), null, 4, null), null, EnumC16662f.MEMORY);
    }
}
