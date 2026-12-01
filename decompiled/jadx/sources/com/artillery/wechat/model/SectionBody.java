package com.artillery.wechat.model;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16284h1;
import mp.C16340s2;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15833d;

/* JADX INFO: loaded from: classes.dex */
@Keep
@InterfaceC14683j
public final class SectionBody {
    public static final Companion Companion = new Companion(null);
    public final Long DataLen;
    public final Long StartPos;

    public /* synthetic */ SectionBody(int i10, Long l10, Long l11, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.DataLen = null;
        } else {
            this.DataLen = l10;
        }
        if ((i10 & 2) == 0) {
            this.StartPos = null;
        } else {
            this.StartPos = l11;
        }
    }

    public static /* synthetic */ SectionBody copy$default(SectionBody sectionBody, Long l10, Long l11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l10 = sectionBody.DataLen;
        }
        if ((i10 & 2) != 0) {
            l11 = sectionBody.StartPos;
        }
        return sectionBody.copy(l10, l11);
    }

    public static final /* synthetic */ void write$Self$WeChat_release(SectionBody sectionBody, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || sectionBody.DataLen != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 0, C16284h1.f85469a, sectionBody.DataLen);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 1) && sectionBody.StartPos == null) {
            return;
        }
        interfaceC15833d.mo80914B(interfaceC15559f, 1, C16284h1.f85469a, sectionBody.StartPos);
    }

    public final Long component1() {
        return this.DataLen;
    }

    public final Long component2() {
        return this.StartPos;
    }

    public final SectionBody copy(Long l10, Long l11) {
        return new SectionBody(l10, l11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SectionBody)) {
            return false;
        }
        SectionBody sectionBody = (SectionBody) obj;
        return C15526s.m79938b(this.DataLen, sectionBody.DataLen) && C15526s.m79938b(this.StartPos, sectionBody.StartPos);
    }

    public int hashCode() {
        Long l10 = this.DataLen;
        int iHashCode = (l10 == null ? 0 : l10.hashCode()) * 31;
        Long l11 = this.StartPos;
        return iHashCode + (l11 != null ? l11.hashCode() : 0);
    }

    public String toString() {
        return "SectionBody(DataLen=" + this.DataLen + ", StartPos=" + this.StartPos + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<SectionBody> serializer() {
            return SectionBody$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SectionBody(Long l10) {
        this(l10, (Long) null, 2, (C15509j) (0 == true ? 1 : 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SectionBody() {
        this((Long) null, (Long) (0 == true ? 1 : 0), 3, (C15509j) (0 == true ? 1 : 0));
    }

    public SectionBody(Long l10, Long l11) {
        this.DataLen = l10;
        this.StartPos = l11;
    }

    public /* synthetic */ SectionBody(Long l10, Long l11, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : l10, (i10 & 2) != 0 ? null : l11);
    }
}
