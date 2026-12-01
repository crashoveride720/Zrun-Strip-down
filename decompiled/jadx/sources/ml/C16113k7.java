package ml;

import androidx.room.AbstractC1189c0;
import androidx.room.AbstractC1192e;
import androidx.room.AbstractC1196g;
import bo.InterfaceC2014e;
import co.C2524c;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.reflect.InterfaceC15538d;
import nl.C16506e0;
import no.InterfaceC16567l;
import p406j5.C14758b;
import p406j5.C14767k;
import p451l5.InterfaceC15633b;
import p451l5.InterfaceC15635d;
import p739xn.C20221e0;
import p765yn.C20803r;

/* JADX INFO: renamed from: ml.k7 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16113k7 implements InterfaceC16086h7 {

    /* JADX INFO: renamed from: d */
    public static final c f85020d = new c(null);

    /* JADX INFO: renamed from: a */
    public final AbstractC1189c0 f85021a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1196g<C16506e0> f85022b;

    /* JADX INFO: renamed from: c */
    public final AbstractC1192e<C16506e0> f85023c;

    /* JADX INFO: renamed from: ml.k7$a */
    public static final class a extends AbstractC1196g<C16506e0> {
        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: b */
        public String mo6497b() {
            return "INSERT OR REPLACE INTO `WeChatVoiceEntity` (`id`,`fromUserName`,`friendNickName`,`msgSeq`,`mp3FilePath`,`time`) VALUES (nullif(?, 0),?,?,?,?,?)";
        }

        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo6496a(InterfaceC15635d interfaceC15635d, C16506e0 c16506e0) {
            interfaceC15635d.getClass();
            c16506e0.getClass();
            interfaceC15635d.mo73567i(1, c16506e0.m82964c());
            interfaceC15635d.mo73563G(2, c16506e0.m82963b());
            interfaceC15635d.mo73563G(3, c16506e0.m82962a());
            interfaceC15635d.mo73567i(4, c16506e0.m82966e());
            interfaceC15635d.mo73563G(5, c16506e0.m82965d());
            interfaceC15635d.mo73567i(6, c16506e0.m82967f());
        }
    }

    /* JADX INFO: renamed from: ml.k7$b */
    public static final class b extends AbstractC1192e<C16506e0> {
        @Override // androidx.room.AbstractC1192e
        /* JADX INFO: renamed from: b */
        public String mo6485b() {
            return "DELETE FROM `WeChatVoiceEntity` WHERE `id` = ?";
        }

        @Override // androidx.room.AbstractC1192e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo6484a(InterfaceC15635d interfaceC15635d, C16506e0 c16506e0) {
            interfaceC15635d.getClass();
            c16506e0.getClass();
            interfaceC15635d.mo73567i(1, c16506e0.m82964c());
        }
    }

    public C16113k7(AbstractC1189c0 abstractC1189c0) {
        abstractC1189c0.getClass();
        this.f85021a = abstractC1189c0;
        this.f85022b = new a();
        this.f85023c = new b();
    }

    /* JADX INFO: renamed from: c */
    public static C16506e0 m81903c(String str, String str2, long j10, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73567i(2, j10);
            return interfaceC15635dMo73562t1.mo73568r1() ? new C16506e0((int) interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "id")), interfaceC15635dMo73562t1.mo73565a1(C14767k.m76545c(interfaceC15635dMo73562t1, "fromUserName")), interfaceC15635dMo73562t1.mo73565a1(C14767k.m76545c(interfaceC15635dMo73562t1, "friendNickName")), interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "msgSeq")), interfaceC15635dMo73562t1.mo73565a1(C14767k.m76545c(interfaceC15635dMo73562t1, "mp3FilePath")), interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "time"))) : null;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: d */
    public static C20221e0 m81904d(C16113k7 c16113k7, C16506e0 c16506e0, InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        c16113k7.f85022b.m6499d(interfaceC15633b, c16506e0);
        return C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16086h7
    /* JADX INFO: renamed from: a */
    public Object mo81876a(final String str, final long j10, InterfaceC2014e<? super C16506e0> interfaceC2014e) {
        final String str2 = "SELECT * FROM WeChatVoiceEntity WHERE fromUserName = ? AND msgSeq = ? LIMIT 1";
        return C14758b.m76510f(this.f85021a, true, false, new InterfaceC16567l() { // from class: ml.i7
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16113k7.m81903c(str2, str, j10, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16086h7
    /* JADX INFO: renamed from: b */
    public Object mo81877b(final C16506e0 c16506e0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76510f = C14758b.m76510f(this.f85021a, false, true, new InterfaceC16567l() { // from class: ml.j7
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16113k7.m81904d(this.f84998a, c16506e0, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: ml.k7$c */
    public static final class c {
        public /* synthetic */ c(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List<InterfaceC15538d<?>> m81907a() {
            return C20803r.m97725l();
        }

        public c() {
        }
    }
}
