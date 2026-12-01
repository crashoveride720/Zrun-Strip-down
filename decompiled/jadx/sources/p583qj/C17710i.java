package p583qj;

import android.util.Log;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p739xn.C20221e0;
import retrofit2.C18113c0;

/* JADX INFO: renamed from: qj.i */
/* JADX INFO: loaded from: classes3.dex */
public final class C17710i {

    /* JADX INFO: renamed from: a */
    public static boolean f90436a = false;

    /* JADX INFO: renamed from: b */
    public static boolean f90437b = true;

    /* JADX INFO: renamed from: qj.i$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a<C20221e0> {

        /* JADX INFO: renamed from: f */
        public static final a f90438f = new a();

        public a() {
            super(0);
        }

        /* JADX INFO: renamed from: b */
        public final void m86356b() {
        }

        @Override // no.InterfaceC16556a
        public /* bridge */ /* synthetic */ C20221e0 invoke() {
            m86356b();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: qj.i$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C20221e0> {

        /* JADX INFO: renamed from: f */
        public static final b f90439f = new b();

        public b() {
            super(0);
        }

        /* JADX INFO: renamed from: b */
        public final void m86357b() {
        }

        @Override // no.InterfaceC16556a
        public /* bridge */ /* synthetic */ C20221e0 invoke() {
            m86357b();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m86350c(String str, String str2, InterfaceC16556a<C20221e0> interfaceC16556a) {
        str.getClass();
        str2.getClass();
        interfaceC16556a.getClass();
        if (C17709h.m86344l()) {
            Log.d("TheRouter::" + str, str2);
            interfaceC16556a.invoke();
            return;
        }
        C17709h.m86338f().invoke("TheRouter::" + str, str2);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m86351d(String str, String str2, InterfaceC16556a interfaceC16556a, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            interfaceC16556a = a.f90438f;
        }
        m86350c(str, str2, interfaceC16556a);
    }

    /* JADX INFO: renamed from: e */
    public static final void m86352e(String str, String str2, InterfaceC16556a<C20221e0> interfaceC16556a) {
        str.getClass();
        str2.getClass();
        interfaceC16556a.getClass();
        if (C17709h.m86344l()) {
            Log.d("TheRouter::" + str, str2);
            interfaceC16556a.invoke();
        }
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m86353f(String str, String str2, InterfaceC16556a interfaceC16556a, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            interfaceC16556a = b.f90439f;
        }
        m86352e(str, str2, interfaceC16556a);
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m86354g() {
        return f90437b;
    }

    /* JADX INFO: renamed from: h */
    public static final void m86355h(boolean z10, String str, String str2) {
        str.getClass();
        str2.getClass();
        if (z10) {
            return;
        }
        if (C17709h.m86344l()) {
            C18113c0.m88308a("TheRouter::", str, "::", str2);
            return;
        }
        C17709h.m86338f().invoke("TheRouter::" + str, str2);
    }
}
