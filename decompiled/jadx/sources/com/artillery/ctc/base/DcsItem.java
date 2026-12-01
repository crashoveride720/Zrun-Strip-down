package com.artillery.ctc.base;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class DcsItem {
    private final DirectivePayload directive;

    public DcsItem(DirectivePayload directivePayload) {
        directivePayload.getClass();
        this.directive = directivePayload;
    }

    public static /* synthetic */ DcsItem copy$default(DcsItem dcsItem, DirectivePayload directivePayload, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            directivePayload = dcsItem.directive;
        }
        return dcsItem.copy(directivePayload);
    }

    public final DirectivePayload component1() {
        return this.directive;
    }

    public final DcsItem copy(DirectivePayload directivePayload) {
        directivePayload.getClass();
        return new DcsItem(directivePayload);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DcsItem) && C15526s.m79938b(this.directive, ((DcsItem) obj).directive);
    }

    public final DirectivePayload getDirective() {
        return this.directive;
    }

    public int hashCode() {
        return this.directive.hashCode();
    }

    public String toString() {
        return "DcsItem(directive=" + this.directive + ')';
    }
}
