package p035bp;

import bo.InterfaceC2014e;
import co.C2524c;
import com.efs.sdk.memleaksdk.monitor.internal.C8347a0;
import java.util.List;
import no.InterfaceC16571p;
import no.InterfaceC16572q;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p765yn.C20771a0;
import p765yn.C20802q;
import p766yo.C20917x0;

/* JADX INFO: renamed from: bp.j0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2039j0 implements InterfaceC2033g0 {

    /* JADX INFO: renamed from: b */
    public final long f9347b;

    /* JADX INFO: renamed from: c */
    public final long f9348c;

    /* JADX INFO: renamed from: bp.j0$a */
    @InterfaceC13435f(m71960c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$1", m71961f = "SharingStarted.kt", m71962l = {174, 176, 178, 179, 181}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16572q<InterfaceC2028e<? super EnumC2029e0>, Integer, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f9349h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f9350i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ int f9351j;

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(3, interfaceC2014e);
        }

        @Override // no.InterfaceC16572q
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC2028e<? super EnumC2029e0> interfaceC2028e, Integer num, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return m8746j(interfaceC2028e, num.intValue(), interfaceC2014e);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x006f  */
        /* JADX WARN: Code duplicated, block: B:29:0x007c A[PHI: r1
          0x007c: PHI (r1v4 bp.e) = (r1v3 bp.e), (r1v9 bp.e) binds: [B:27:0x0079, B:13:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:32:0x008d A[PHI: r1
          0x008d: PHI (r1v5 bp.e) = (r1v3 bp.e), (r1v4 bp.e), (r1v11 bp.e) binds: [B:25:0x006d, B:30:0x008a, B:12:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x004f, code lost:
        
            if (r1.emit(r10, r9) == r0) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0098, code lost:
        
            if (r1.emit(r10, r9) == r0) goto L34;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC2028e interfaceC2028e;
            EnumC2029e0 enumC2029e0;
            long j10;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f9349h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                interfaceC2028e = (InterfaceC2028e) this.f9350i;
                if (this.f9351j > 0) {
                    EnumC2029e0 enumC2029e1 = EnumC2029e0.START;
                    this.f9349h = 1;
                } else {
                    long j11 = C2039j0.this.f9347b;
                    this.f9350i = interfaceC2028e;
                    this.f9349h = 2;
                    if (C20917x0.m98062a(j11, this) != objM10689f) {
                        if (C2039j0.this.f9348c > 0) {
                            enumC2029e0 = EnumC2029e0.STOP;
                            this.f9350i = interfaceC2028e;
                            this.f9349h = 3;
                            if (interfaceC2028e.emit(enumC2029e0, this) != objM10689f) {
                                j10 = C2039j0.this.f9348c;
                                this.f9350i = interfaceC2028e;
                                this.f9349h = 4;
                                if (C20917x0.m98062a(j10, this) != objM10689f) {
                                    EnumC2029e0 enumC2029e2 = EnumC2029e0.STOP_AND_RESET_REPLAY_CACHE;
                                    this.f9350i = null;
                                    this.f9349h = 5;
                                }
                            }
                        } else {
                            EnumC2029e0 enumC2029e3 = EnumC2029e0.STOP_AND_RESET_REPLAY_CACHE;
                            this.f9350i = null;
                            this.f9349h = 5;
                        }
                    }
                }
                return objM10689f;
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    interfaceC2028e = (InterfaceC2028e) this.f9350i;
                    C20234p.m95621b(obj);
                    if (C2039j0.this.f9348c > 0) {
                        enumC2029e0 = EnumC2029e0.STOP;
                        this.f9350i = interfaceC2028e;
                        this.f9349h = 3;
                        if (interfaceC2028e.emit(enumC2029e0, this) != objM10689f) {
                            j10 = C2039j0.this.f9348c;
                            this.f9350i = interfaceC2028e;
                            this.f9349h = 4;
                            if (C20917x0.m98062a(j10, this) != objM10689f) {
                            }
                        }
                    }
                    return objM10689f;
                }
                if (i10 == 3) {
                    interfaceC2028e = (InterfaceC2028e) this.f9350i;
                    C20234p.m95621b(obj);
                    j10 = C2039j0.this.f9348c;
                    this.f9350i = interfaceC2028e;
                    this.f9349h = 4;
                    if (C20917x0.m98062a(j10, this) != objM10689f) {
                    }
                    return objM10689f;
                }
                if (i10 == 4) {
                    interfaceC2028e = (InterfaceC2028e) this.f9350i;
                    C20234p.m95621b(obj);
                } else if (i10 != 5) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                EnumC2029e0 enumC2029e4 = EnumC2029e0.STOP_AND_RESET_REPLAY_CACHE;
                this.f9350i = null;
                this.f9349h = 5;
            }
            C20234p.m95621b(obj);
            return C20221e0.f100007a;
        }

        /* JADX INFO: renamed from: j */
        public final Object m8746j(InterfaceC2028e<? super EnumC2029e0> interfaceC2028e, int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            a aVar = C2039j0.this.new a(interfaceC2014e);
            aVar.f9350i = interfaceC2028e;
            aVar.f9351j = i10;
            return aVar.invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: bp.j0$b */
    @InterfaceC13435f(m71960c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$2", m71961f = "SharingStarted.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16571p<EnumC2029e0, InterfaceC2014e<? super Boolean>, Object> {

        /* JADX INFO: renamed from: h */
        public int f9353h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f9354i;

        public b(InterfaceC2014e<? super b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            b bVar = new b(interfaceC2014e);
            bVar.f9354i = obj;
            return bVar;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f9353h == 0) {
                C20234p.m95621b(obj);
                return C13431b.m71954a(((EnumC2029e0) this.f9354i) != EnumC2029e0.START);
            }
            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(EnumC2029e0 enumC2029e0, InterfaceC2014e<? super Boolean> interfaceC2014e) {
            return ((b) create(enumC2029e0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    public C2039j0(long j10, long j11) {
        this.f9347b = j10;
        this.f9348c = j11;
        if (j10 < 0) {
            C8347a0.m44115a("stopTimeout(", j10, " ms) cannot be negative");
            throw null;
        }
        if (j11 >= 0) {
            return;
        }
        C8347a0.m44115a("replayExpiration(", j11, " ms) cannot be negative");
        throw null;
    }

    @Override // p035bp.InterfaceC2033g0
    /* JADX INFO: renamed from: a */
    public InterfaceC2026d<EnumC2029e0> mo8723a(InterfaceC2041k0<Integer> interfaceC2041k0) {
        return C2030f.m8707m(C2030f.m8708n(C2030f.m8694H(interfaceC2041k0, new a(null)), new b(null)));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C2039j0)) {
            return false;
        }
        C2039j0 c2039j0 = (C2039j0) obj;
        return this.f9347b == c2039j0.f9347b && this.f9348c == c2039j0.f9348c;
    }

    @IgnoreJRERequirement
    public int hashCode() {
        return (Long.hashCode(this.f9347b) * 31) + Long.hashCode(this.f9348c);
    }

    public String toString() {
        List listM97717d = C20802q.m97717d(2);
        if (this.f9347b > 0) {
            listM97717d.add("stopTimeout=" + this.f9347b + "ms");
        }
        if (this.f9348c < Long.MAX_VALUE) {
            listM97717d.add("replayExpiration=" + this.f9348c + "ms");
        }
        return "SharingStarted.WhileSubscribed(" + C20771a0.m97542h0(C20802q.m97714a(listM97717d), null, null, null, 0, null, null, 63, null) + ')';
    }
}
