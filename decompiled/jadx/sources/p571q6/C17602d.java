package p571q6;

import bo.InterfaceC2014e;
import java.nio.ByteBuffer;
import p029b7.C1536q;
import p490n6.InterfaceC16424r;
import p508o6.C16658d;
import p508o6.C16687u;
import p508o6.EnumC16662f;
import p614rp.C18219e0;

/* JADX INFO: renamed from: q6.d */
/* JADX INFO: loaded from: classes.dex */
public final class C17602d implements InterfaceC17610l {

    /* JADX INFO: renamed from: a */
    public final ByteBuffer f89997a;

    /* JADX INFO: renamed from: b */
    public final C1536q f89998b;

    /* JADX INFO: renamed from: q6.d$a */
    public static final class a implements InterfaceC17610l.a<ByteBuffer> {
        @Override // p571q6.InterfaceC17610l.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC17610l mo74609a(ByteBuffer byteBuffer, C1536q c1536q, InterfaceC16424r interfaceC16424r) {
            return new C17602d(byteBuffer, c1536q);
        }
    }

    public C17602d(ByteBuffer byteBuffer, C1536q c1536q) {
        this.f89997a = byteBuffer;
        this.f89998b = c1536q;
    }

    @Override // p571q6.InterfaceC17610l
    /* JADX INFO: renamed from: a */
    public Object mo74608a(InterfaceC2014e<? super InterfaceC17609k> interfaceC2014e) {
        return new C17615q(C16687u.m83534a(C18219e0.m88561d(C17603e.m86004a(this.f89997a)), this.f89998b.m8125g(), new C16658d(this.f89997a)), null, EnumC16662f.MEMORY);
    }
}
