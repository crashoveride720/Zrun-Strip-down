package com.artillery.ctc.base;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class DirectivePayload {
    private final DirectiveHeader header;
    private final PayloadContent payload;

    public DirectivePayload(DirectiveHeader directiveHeader, PayloadContent payloadContent) {
        directiveHeader.getClass();
        payloadContent.getClass();
        this.header = directiveHeader;
        this.payload = payloadContent;
    }

    public static /* synthetic */ DirectivePayload copy$default(DirectivePayload directivePayload, DirectiveHeader directiveHeader, PayloadContent payloadContent, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            directiveHeader = directivePayload.header;
        }
        if ((i10 & 2) != 0) {
            payloadContent = directivePayload.payload;
        }
        return directivePayload.copy(directiveHeader, payloadContent);
    }

    public final DirectiveHeader component1() {
        return this.header;
    }

    public final PayloadContent component2() {
        return this.payload;
    }

    public final DirectivePayload copy(DirectiveHeader directiveHeader, PayloadContent payloadContent) {
        directiveHeader.getClass();
        payloadContent.getClass();
        return new DirectivePayload(directiveHeader, payloadContent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DirectivePayload)) {
            return false;
        }
        DirectivePayload directivePayload = (DirectivePayload) obj;
        return C15526s.m79938b(this.header, directivePayload.header) && C15526s.m79938b(this.payload, directivePayload.payload);
    }

    public final DirectiveHeader getHeader() {
        return this.header;
    }

    public final PayloadContent getPayload() {
        return this.payload;
    }

    public int hashCode() {
        return (this.header.hashCode() * 31) + this.payload.hashCode();
    }

    public String toString() {
        return "DirectivePayload(header=" + this.header + ", payload=" + this.payload + ')';
    }
}
