package com.baidu.navisdk.pronavi.data.model;

import android.os.Bundle;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.pageframe.store.data.C5403b;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C5468k extends C5403b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC20227i f26700a = C20228j.m95603a(b.f26704a);

    /* JADX INFO: renamed from: b */
    private final AtomicBoolean f26701b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.k$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C4750d<a>> {

        /* JADX INFO: renamed from: a */
        public static final b f26704a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<a> invoke() {
            return new C4750d<>();
        }
    }

    /* JADX INFO: renamed from: b */
    public final C4750d<a> m26504b() {
        return (C4750d) this.f26700a.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final AtomicBoolean m26505c() {
        return this.f26701b;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.k$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private boolean f26702a;

        /* JADX INFO: renamed from: b */
        private Bundle f26703b;

        public /* synthetic */ a(boolean z10, Bundle bundle, int i10, C15509j c15509j) {
            this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? null : bundle);
        }

        /* JADX INFO: renamed from: a */
        public final Bundle m26506a() {
            return this.f26703b;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m26509b() {
            return this.f26702a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f26702a == aVar.f26702a && C15526s.m79938b(this.f26703b, aVar.f26703b);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        public int hashCode() {
            boolean z10 = this.f26702a;
            ?? r10 = z10;
            if (z10) {
                r10 = 1;
            }
            int i10 = r10 * 31;
            Bundle bundle = this.f26703b;
            return i10 + (bundle == null ? 0 : bundle.hashCode());
        }

        public String toString() {
            return "HudData(isUpdate=" + this.f26702a + ", data=" + this.f26703b + ')';
        }

        /* JADX INFO: renamed from: a */
        public final void m26507a(Bundle bundle) {
            this.f26703b = bundle;
        }

        /* JADX INFO: renamed from: a */
        public final void m26508a(boolean z10) {
            this.f26702a = z10;
        }

        public a(boolean z10, Bundle bundle) {
            this.f26702a = z10;
            this.f26703b = bundle;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(false, null, 3, 0 == true ? 1 : 0);
        }
    }
}
