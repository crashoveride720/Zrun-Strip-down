package com.baidu.navisdk.crash;

import android.content.Context;
import com.baidu.navisdk.interfaces.InterfaceC4819a;
import com.baidu.p057b.p065d.C3573d;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import org.json.JSONObject;
import p739xn.C20228j;
import p739xn.C20232n;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.crash.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4644c {

    /* JADX INFO: renamed from: c */
    public static final b f22156c = new b(null);

    /* JADX INFO: renamed from: d */
    private static final InterfaceC20227i<C4644c> f22157d = C20228j.m95603a(a.f22160a);

    /* JADX INFO: renamed from: a */
    private final C4642a f22158a;

    /* JADX INFO: renamed from: b */
    private WeakReference<InterfaceC4819a> f22159b;

    /* JADX INFO: renamed from: com.baidu.navisdk.crash.c$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a<C4644c> {

        /* JADX INFO: renamed from: a */
        public static final a f22160a = new a();

        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4644c invoke() {
            return new C4644c(null);
        }
    }

    private C4644c() {
        this.f22158a = new C4642a();
    }

    /* JADX INFO: renamed from: a */
    public final void m20817a(Thread thread, Throwable th2) {
        WeakReference<InterfaceC4819a> weakReference;
        InterfaceC4819a interfaceC4819a;
        thread.getClass();
        th2.getClass();
        boolean zBooleanValue = true;
        try {
            C20232n<Boolean, Integer> c20232nM20805a = this.f22158a.m20805a(thread, th2);
            zBooleanValue = c20232nM20805a.m95608c().booleanValue();
            if (!zBooleanValue && (weakReference = this.f22159b) != null && (interfaceC4819a = weakReference.get()) != null) {
                interfaceC4819a.mo21702a("30.0.30.1735", String.valueOf(c20232nM20805a.m95609d().intValue()));
            }
            if (zBooleanValue) {
                C3573d.m15456a(th2);
            }
        } catch (Throwable th3) {
            try {
                th3.printStackTrace();
                if (zBooleanValue) {
                    C3573d.m15456a(th2);
                }
            } catch (Throwable th4) {
                if (!zBooleanValue) {
                    throw th4;
                }
                C3573d.m15456a(th2);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.crash.c$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C4644c m20819a() {
            return (C4644c) C4644c.f22157d.getValue();
        }

        private b() {
        }
    }

    public /* synthetic */ C4644c(C15509j c15509j) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public final void m20816a(Context context, InterfaceC4819a interfaceC4819a) {
        this.f22158a.m20806a(context);
        this.f22159b = interfaceC4819a != null ? new WeakReference<>(interfaceC4819a) : null;
    }

    /* JADX INFO: renamed from: a */
    public final void m20818a(JSONObject jSONObject) {
        C4642a.m20801a(this.f22158a, jSONObject, false, 2, null);
    }
}
