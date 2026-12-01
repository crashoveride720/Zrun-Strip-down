package com.baidu.navisdk.pronavi.data.model;

import android.graphics.drawable.Drawable;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.pageframe.store.data.C5403b;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C5482w extends C5403b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC20227i f26792a = C20228j.m95603a(e.f26802a);

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f26793b = C20228j.m95603a(c.f26800a);

    /* JADX INFO: renamed from: c */
    private final InterfaceC20227i f26794c = C20228j.m95603a(d.f26801a);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.w$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<a> {

        /* JADX INFO: renamed from: a */
        public static final c f26800a = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final a invoke() {
            int i10 = 0;
            return new a(i10, i10, 3, null);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.w$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<C4750d<a>> {

        /* JADX INFO: renamed from: a */
        public static final d f26801a = new d();

        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<a> invoke() {
            return new C4750d<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.w$e */
    public static final class e extends AbstractC15528u implements InterfaceC16556a<b> {

        /* JADX INFO: renamed from: a */
        public static final e f26802a = new e();

        public e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final b invoke() {
            return new b(null, null, null, 7, null);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m26659a(int i10, int i11) {
        boolean z10;
        boolean z11 = true;
        if (i10 != m26662c().m26665a()) {
            m26662c().m26666a(i10);
            z10 = true;
        } else {
            z10 = false;
        }
        if (i11 != m26662c().m26667b()) {
            m26662c().m26668b(i11);
        } else {
            z11 = z10;
        }
        if (z11) {
            m26663d().setValue(m26662c());
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m26661b() {
        m26664e().m26673b(null);
        m26664e().m26671a((String) null);
        m26664e().m26670a((Drawable) null);
    }

    /* JADX INFO: renamed from: c */
    public final a m26662c() {
        return (a) this.f26793b.getValue();
    }

    /* JADX INFO: renamed from: d */
    public final C4750d<a> m26663d() {
        return (C4750d) this.f26794c.getValue();
    }

    /* JADX INFO: renamed from: e */
    public final b m26664e() {
        return (b) this.f26792a.getValue();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.w$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private int f26795a;

        /* JADX INFO: renamed from: b */
        private int f26796b;

        public /* synthetic */ a(int i10, int i11, int i12, C15509j c15509j) {
            this((i12 & 1) != 0 ? -1 : i10, (i12 & 2) != 0 ? 0 : i11);
        }

        /* JADX INFO: renamed from: a */
        public final int m26665a() {
            return this.f26795a;
        }

        /* JADX INFO: renamed from: b */
        public final int m26667b() {
            return this.f26796b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f26795a == aVar.f26795a && this.f26796b == aVar.f26796b;
        }

        public int hashCode() {
            return (Integer.hashCode(this.f26795a) * 31) + Integer.hashCode(this.f26796b);
        }

        public String toString() {
            return "RGVdrData(vdrState=" + this.f26795a + ", vdrType=" + this.f26796b + ')';
        }

        /* JADX INFO: renamed from: a */
        public final void m26666a(int i10) {
            this.f26795a = i10;
        }

        /* JADX INFO: renamed from: b */
        public final void m26668b(int i10) {
            this.f26796b = i10;
        }

        public a(int i10, int i11) {
            this.f26795a = i10;
            this.f26796b = i11;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public a() {
            int i10 = 0;
            this(i10, i10, 3, null);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.w$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private String f26797a;

        /* JADX INFO: renamed from: b */
        private String f26798b;

        /* JADX INFO: renamed from: c */
        private Drawable f26799c;

        public /* synthetic */ b(String str, String str2, Drawable drawable, int i10, C15509j c15509j) {
            this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : drawable);
        }

        /* JADX INFO: renamed from: a */
        public final String m26669a() {
            return this.f26798b;
        }

        /* JADX INFO: renamed from: b */
        public final void m26673b(String str) {
            this.f26797a = str;
        }

        /* JADX INFO: renamed from: c */
        public final String m26674c() {
            return this.f26797a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return C15526s.m79938b(this.f26797a, bVar.f26797a) && C15526s.m79938b(this.f26798b, bVar.f26798b) && C15526s.m79938b(this.f26799c, bVar.f26799c);
        }

        public int hashCode() {
            String str = this.f26797a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f26798b;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Drawable drawable = this.f26799c;
            return iHashCode2 + (drawable != null ? drawable.hashCode() : 0);
        }

        public String toString() {
            return "VDRStartMiddleLowData(roadName=" + this.f26797a + ", nextRoadName=" + this.f26798b + ", nextTurnDrawable=" + this.f26799c + ')';
        }

        /* JADX INFO: renamed from: a */
        public final void m26671a(String str) {
            this.f26798b = str;
        }

        /* JADX INFO: renamed from: b */
        public final Drawable m26672b() {
            return this.f26799c;
        }

        /* JADX INFO: renamed from: a */
        public final void m26670a(Drawable drawable) {
            this.f26799c = drawable;
        }

        public b(String str, String str2, Drawable drawable) {
            this.f26797a = str;
            this.f26798b = str2;
            this.f26799c = drawable;
        }

        public b() {
            this(null, null, null, 7, null);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m26660a(String str, String str2, Drawable drawable) {
        m26664e().m26673b(str);
        m26664e().m26671a(str2);
        m26664e().m26670a(drawable);
    }
}
