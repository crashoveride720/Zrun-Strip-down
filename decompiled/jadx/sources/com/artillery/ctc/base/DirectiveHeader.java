package com.artillery.ctc.base;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class DirectiveHeader {
    private final String dialogRequestId;
    private final String messageId;
    private final String name;
    private final String namespace;

    public DirectiveHeader(String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.name = str;
        this.namespace = str2;
        this.messageId = str3;
        this.dialogRequestId = str4;
    }

    public static /* synthetic */ DirectiveHeader copy$default(DirectiveHeader directiveHeader, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = directiveHeader.name;
        }
        if ((i10 & 2) != 0) {
            str2 = directiveHeader.namespace;
        }
        if ((i10 & 4) != 0) {
            str3 = directiveHeader.messageId;
        }
        if ((i10 & 8) != 0) {
            str4 = directiveHeader.dialogRequestId;
        }
        return directiveHeader.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.namespace;
    }

    public final String component3() {
        return this.messageId;
    }

    public final String component4() {
        return this.dialogRequestId;
    }

    public final DirectiveHeader copy(String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        return new DirectiveHeader(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DirectiveHeader)) {
            return false;
        }
        DirectiveHeader directiveHeader = (DirectiveHeader) obj;
        return C15526s.m79938b(this.name, directiveHeader.name) && C15526s.m79938b(this.namespace, directiveHeader.namespace) && C15526s.m79938b(this.messageId, directiveHeader.messageId) && C15526s.m79938b(this.dialogRequestId, directiveHeader.dialogRequestId);
    }

    public final String getDialogRequestId() {
        return this.dialogRequestId;
    }

    public final String getMessageId() {
        return this.messageId;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNamespace() {
        return this.namespace;
    }

    public int hashCode() {
        return (((((this.name.hashCode() * 31) + this.namespace.hashCode()) * 31) + this.messageId.hashCode()) * 31) + this.dialogRequestId.hashCode();
    }

    public String toString() {
        return "DirectiveHeader(name=" + this.name + ", namespace=" + this.namespace + ", messageId=" + this.messageId + ", dialogRequestId=" + this.dialogRequestId + ')';
    }
}
