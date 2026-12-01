package androidx.room;

import bo.InterfaceC2014e;
import co.C2524c;
import java.util.Set;
import p035bp.C2045m0;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13433d;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p687vo.C19620j0;
import p739xn.C20234p;

/* JADX INFO: renamed from: androidx.room.s */
/* JADX INFO: loaded from: classes.dex */
public final class C1220s {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2058w<int[]> f5683a;

    /* JADX INFO: renamed from: androidx.room.s$a */
    @InterfaceC13435f(m71960c = "androidx.room.ObservedTableVersions", m71961f = "InvalidationTracker.kt", m71962l = {638}, m71963m = "collect")
    public static final class a extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public /* synthetic */ Object f5684h;

        /* JADX INFO: renamed from: j */
        public int f5686j;

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f5684h = obj;
            this.f5686j |= Integer.MIN_VALUE;
            return C1220s.this.m6603a(null, this);
        }
    }

    public C1220s(int i10) {
        this.f5683a = C2045m0.m8759a(new int[i10]);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m6603a(InterfaceC2028e<? super int[]> interfaceC2028e, InterfaceC2014e<?> interfaceC2014e) throws Throwable {
        a aVar;
        if (interfaceC2014e instanceof a) {
            aVar = (a) interfaceC2014e;
            int i10 = aVar.f5686j;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f5686j = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC2014e);
            }
        } else {
            aVar = new a(interfaceC2014e);
        }
        Object obj = aVar.f5684h;
        Object objM10689f = C2524c.m10689f();
        int i11 = aVar.f5686j;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            InterfaceC2058w<int[]> interfaceC2058w = this.f5683a;
            aVar.f5686j = 1;
            if (interfaceC2058w.mo1397a(interfaceC2028e, aVar) == objM10689f) {
                return objM10689f;
            }
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
        }
        C19620j0.m93943a();
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final void m6604b(Set<Integer> set) {
        int[] value;
        int[] iArr;
        set.getClass();
        if (set.isEmpty()) {
            return;
        }
        InterfaceC2058w<int[]> interfaceC2058w = this.f5683a;
        do {
            value = interfaceC2058w.getValue();
            int[] iArr2 = value;
            int length = iArr2.length;
            iArr = new int[length];
            for (int i10 = 0; i10 < length; i10++) {
                iArr[i10] = set.contains(Integer.valueOf(i10)) ? iArr2[i10] + 1 : iArr2[i10];
            }
        } while (!interfaceC2058w.mo8749e(value, iArr));
    }
}
