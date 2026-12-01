package com.artillery.wechat.helper;

import com.artillery.wechat.helper.C2780g0;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import p739xn.C20221e0;
import p739xn.C20233o;
import p739xn.C20234p;

/* JADX INFO: renamed from: com.artillery.wechat.helper.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2780g0 {

    /* JADX INFO: renamed from: a */
    public final ArrayDeque f13373a = new ArrayDeque();

    /* JADX INFO: renamed from: b */
    public boolean f13374b;

    /* JADX INFO: renamed from: c */
    public boolean f13375c;

    /* JADX INFO: renamed from: a */
    public static final C20221e0 m12244a(C2780g0 c2780g0, a aVar, InterfaceC16556a interfaceC16556a) {
        boolean z10;
        boolean z11;
        InterfaceC16556a interfaceC16556aM12247a;
        interfaceC16556a.getClass();
        synchronized (c2780g0) {
            if (!aVar.m12250b()) {
                z10 = true;
                aVar.m12249a(true);
                if (c2780g0.f13375c) {
                    z11 = false;
                } else {
                    aVar.m12248a(interfaceC16556a);
                    if (!c2780g0.f13374b) {
                        c2780g0.f13374b = true;
                        z11 = true;
                        z10 = false;
                    }
                }
            }
            z11 = false;
            z10 = false;
        }
        if (z10) {
            try {
                C20233o.a aVar2 = C20233o.f100018b;
                interfaceC16556a.invoke();
                C20233o.m95611b(C20221e0.f100007a);
            } catch (Throwable th2) {
                C20233o.a aVar3 = C20233o.f100018b;
                C20233o.m95611b(C20234p.m95620a(th2));
            }
        }
        if (z11) {
            while (true) {
                synchronized (c2780g0) {
                    try {
                        a aVar4 = (a) c2780g0.f13373a.peekFirst();
                        interfaceC16556aM12247a = null;
                        if (c2780g0.f13375c) {
                            c2780g0.f13374b = false;
                        } else {
                            if ((aVar4 != null ? aVar4.m12247a() : null) == null) {
                                c2780g0.f13374b = false;
                            } else {
                                c2780g0.f13373a.removeFirst();
                                interfaceC16556aM12247a = aVar4.m12247a();
                            }
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                if (interfaceC16556aM12247a == null) {
                    break;
                }
                try {
                    C20233o.a aVar5 = C20233o.f100018b;
                    interfaceC16556aM12247a.invoke();
                    C20233o.m95611b(C20221e0.f100007a);
                } catch (Throwable th4) {
                    C20233o.a aVar6 = C20233o.f100018b;
                    C20233o.m95611b(C20234p.m95620a(th4));
                }
            }
        }
        return C20221e0.f100007a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final InterfaceC16567l m12246b() {
        final a aVar = new a(null, false, 3, 0 == true ? 1 : 0);
        synchronized (this) {
            try {
                if (!this.f13375c) {
                    this.f13373a.addLast(aVar);
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return new InterfaceC16567l() { // from class: i8.u
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C2780g0.m12244a(this.f79769a, aVar, (InterfaceC16556a) obj);
            }
        };
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.g0$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public InterfaceC16556a f13376a;

        /* JADX INFO: renamed from: b */
        public boolean f13377b;

        public /* synthetic */ a(InterfaceC16556a interfaceC16556a, boolean z10, int i10, C15509j c15509j) {
            this((i10 & 1) != 0 ? null : interfaceC16556a, (i10 & 2) != 0 ? false : z10);
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC16556a m12247a() {
            return this.f13376a;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m12250b() {
            return this.f13377b;
        }

        /* JADX INFO: renamed from: a */
        public final void m12248a(InterfaceC16556a interfaceC16556a) {
            this.f13376a = interfaceC16556a;
        }

        /* JADX INFO: renamed from: a */
        public final void m12249a(boolean z10) {
            this.f13377b = z10;
        }

        public a(InterfaceC16556a interfaceC16556a, boolean z10) {
            this.f13376a = interfaceC16556a;
            this.f13377b = z10;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m12245a() {
        ArrayList<InterfaceC16556a> arrayList;
        synchronized (this) {
            try {
                this.f13375c = true;
                ArrayDeque arrayDeque = this.f13373a;
                arrayList = new ArrayList();
                Iterator it = arrayDeque.iterator();
                while (it.hasNext()) {
                    InterfaceC16556a interfaceC16556aM12247a = ((a) it.next()).m12247a();
                    if (interfaceC16556aM12247a != null) {
                        arrayList.add(interfaceC16556aM12247a);
                    }
                }
                this.f13373a.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        for (InterfaceC16556a interfaceC16556a : arrayList) {
            try {
                C20233o.a aVar = C20233o.f100018b;
                interfaceC16556a.invoke();
                C20233o.m95611b(C20221e0.f100007a);
            } catch (Throwable th3) {
                C20233o.a aVar2 = C20233o.f100018b;
                C20233o.m95611b(C20234p.m95620a(th3));
            }
        }
    }
}
