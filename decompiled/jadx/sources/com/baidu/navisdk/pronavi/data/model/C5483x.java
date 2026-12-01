package com.baidu.navisdk.pronavi.data.model;

import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.pageframe.store.data.C5403b;
import com.baidu.navisdk.pronavi.jmode.asr.EnumC5682a;
import com.baidu.navisdk.pronavi.jmode.panel.C5699a;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C5483x extends C5403b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC20227i f26803a = C20228j.m95603a(b.f26809a);

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f26804b = C20228j.m95603a(c.f26810a);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.x$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C4749c<C5699a>> {

        /* JADX INFO: renamed from: a */
        public static final b f26809a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4749c<C5699a> invoke() {
            return new C4749c<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.x$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C4749c<a>> {

        /* JADX INFO: renamed from: a */
        public static final c f26810a = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4749c<a> invoke() {
            return new C4749c<>();
        }
    }

    /* JADX INFO: renamed from: b */
    public final C4749c<C5699a> m26675b() {
        return (C4749c) this.f26803a.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final C4749c<a> m26676c() {
        return (C4749c) this.f26804b.getValue();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.x$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final String f26805a;

        /* JADX INFO: renamed from: b */
        private final EnumC5682a f26806b;

        /* JADX INFO: renamed from: c */
        private final String f26807c;

        /* JADX INFO: renamed from: d */
        private final String f26808d;

        public a(String str, EnumC5682a enumC5682a, String str2, String str3) {
            str.getClass();
            enumC5682a.getClass();
            str3.getClass();
            this.f26805a = str;
            this.f26806b = enumC5682a;
            this.f26807c = str2;
            this.f26808d = str3;
        }

        /* JADX INFO: renamed from: a */
        public final String m26677a() {
            return this.f26807c;
        }

        /* JADX INFO: renamed from: b */
        public final String m26678b() {
            return this.f26808d;
        }

        /* JADX INFO: renamed from: c */
        public final EnumC5682a m26679c() {
            return this.f26806b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C15526s.m79938b(this.f26805a, aVar.f26805a) && this.f26806b == aVar.f26806b && C15526s.m79938b(this.f26807c, aVar.f26807c) && C15526s.m79938b(this.f26808d, aVar.f26808d);
        }

        public int hashCode() {
            int iHashCode = ((this.f26805a.hashCode() * 31) + this.f26806b.hashCode()) * 31;
            String str = this.f26807c;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f26808d.hashCode();
        }

        public String toString() {
            return "RGVoicePacketMode(voiceId=" + this.f26805a + ", humanType=" + this.f26806b + ", digitalId=" + this.f26807c + ", digitalType=" + this.f26808d + ')';
        }

        public /* synthetic */ a(String str, EnumC5682a enumC5682a, String str2, String str3, int i10, C15509j c15509j) {
            this(str, (i10 & 2) != 0 ? EnumC5682a.NORMAL : enumC5682a, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? "4" : str3);
        }
    }
}
