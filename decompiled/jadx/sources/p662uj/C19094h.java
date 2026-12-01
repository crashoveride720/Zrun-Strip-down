package p662uj;

import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p583qj.C17710i;
import p739xn.C20221e0;

/* JADX INFO: renamed from: uj.h */
/* JADX INFO: loaded from: classes3.dex */
public final class C19094h {

    /* JADX INFO: renamed from: a */
    public static final C19091e f96778a = new C19091e();

    /* JADX INFO: renamed from: uj.h$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a<C20221e0> {

        /* JADX INFO: renamed from: f */
        public static final a f96779f = new a();

        public a() {
            super(0);
        }

        /* JADX INFO: renamed from: b */
        public final void m92530b() {
        }

        @Override // no.InterfaceC16556a
        public /* bridge */ /* synthetic */ C20221e0 invoke() {
            m92530b();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m92528b(String str, InterfaceC16556a<C20221e0> interfaceC16556a) {
        C17710i.m86350c("RouterInject", str, interfaceC16556a);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m92529c(String str, InterfaceC16556a interfaceC16556a, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            interfaceC16556a = a.f96779f;
        }
        m92528b(str, interfaceC16556a);
    }
}
