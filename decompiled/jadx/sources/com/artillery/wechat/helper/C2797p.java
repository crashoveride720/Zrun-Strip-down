package com.artillery.wechat.helper;

import com.artillery.wechat.helper.C2797p;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import p739xn.C20221e0;
import p739xn.C20233o;
import p739xn.C20234p;
import p765yn.C20771a0;
import p765yn.C20803r;

/* JADX INFO: renamed from: com.artillery.wechat.helper.p */
/* JADX INFO: loaded from: classes.dex */
public final class C2797p {

    /* JADX INFO: renamed from: a */
    public a f13448a;

    /* JADX INFO: renamed from: com.artillery.wechat.helper.p$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Object f13449a;

        /* JADX INFO: renamed from: b */
        public final List f13450b;

        public a(Object obj, List list) {
            list.getClass();
            this.f13449a = obj;
            this.f13450b = list;
        }

        /* JADX INFO: renamed from: a */
        public final List m12365a() {
            return this.f13450b;
        }

        /* JADX INFO: renamed from: b */
        public final Object m12366b() {
            return this.f13449a;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m12364a(Object obj, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        final a aVar;
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        synchronized (this) {
            a aVar2 = this.f13448a;
            if (aVar2 != null && C15526s.m79938b(aVar2.m12366b(), obj)) {
                aVar2.m12365a().add(interfaceC16567l);
                return;
            }
            if (aVar2 != null) {
                aVar = null;
            } else {
                a aVar3 = new a(obj, C20803r.m97730q(interfaceC16567l));
                this.f13448a = aVar3;
                aVar = aVar3;
            }
            if (aVar != null) {
                InterfaceC16567l interfaceC16567l3 = new InterfaceC16567l() { // from class: i8.b0
                    @Override // no.InterfaceC16567l
                    public final Object invoke(Object obj2) {
                        return C2797p.m12361a(this.f79710a, aVar, (C20233o) obj2);
                    }
                };
                try {
                    interfaceC16567l2.invoke(interfaceC16567l3);
                    return;
                } catch (Exception e10) {
                    C20233o.a aVar4 = C20233o.f100018b;
                    interfaceC16567l3.invoke(C20233o.m95610a(C20233o.m95611b(C20234p.m95620a(e10))));
                    return;
                }
            }
            try {
                C20233o.a aVar5 = C20233o.f100018b;
                interfaceC16567l.invoke(C20233o.m95610a(C20233o.m95611b(C20234p.m95620a(new IllegalStateException("另一配置正在初始化，请在本次结束后重试")))));
                C20233o.m95611b(C20221e0.f100007a);
            } catch (Throwable th2) {
                C20233o.a aVar6 = C20233o.f100018b;
                C20233o.m95611b(C20234p.m95620a(th2));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC16556a m12363a(final Exception exc) {
        final List listM97725l;
        List listM12365a;
        List listM12365a2;
        exc.getClass();
        synchronized (this) {
            try {
                a aVar = this.f13448a;
                listM97725l = null;
                this.f13448a = null;
                if (aVar != null && (listM12365a2 = aVar.m12365a()) != null) {
                    listM97725l = C20771a0.m97515D0(listM12365a2);
                }
                if (listM97725l == null) {
                    listM97725l = C20803r.m97725l();
                }
                if (aVar != null && (listM12365a = aVar.m12365a()) != null) {
                    listM12365a.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return new InterfaceC16556a() { // from class: i8.a0
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C2797p.m12362a(listM97725l, this, exc);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static final C20221e0 m12361a(C2797p c2797p, a aVar, C20233o c20233o) {
        List<InterfaceC16567l> listM97725l;
        synchronized (c2797p) {
            try {
                if (c2797p.f13448a != aVar) {
                    listM97725l = C20803r.m97725l();
                } else {
                    c2797p.f13448a = null;
                    List listM97515D0 = C20771a0.m97515D0(aVar.m12365a());
                    aVar.m12365a().clear();
                    listM97725l = listM97515D0;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        for (InterfaceC16567l interfaceC16567l : listM97725l) {
            try {
                C20233o.a aVar2 = C20233o.f100018b;
                interfaceC16567l.invoke(c20233o);
                C20233o.m95611b(C20221e0.f100007a);
            } catch (Throwable th3) {
                C20233o.a aVar3 = C20233o.f100018b;
                C20233o.m95611b(C20234p.m95620a(th3));
            }
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: a */
    public static final C20221e0 m12362a(List list, C2797p c2797p, Exception exc) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC16567l interfaceC16567l = (InterfaceC16567l) it.next();
            try {
                C20233o.a aVar = C20233o.f100018b;
                interfaceC16567l.invoke(C20233o.m95610a(C20233o.m95611b(C20234p.m95620a(exc))));
                C20233o.m95611b(C20221e0.f100007a);
            } catch (Throwable th2) {
                C20233o.a aVar2 = C20233o.f100018b;
                C20233o.m95611b(C20234p.m95620a(th2));
            }
        }
        return C20221e0.f100007a;
    }
}
