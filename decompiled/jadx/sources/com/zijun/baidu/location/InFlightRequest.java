package com.zijun.baidu.location;

import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p610rk.C18158g;
import p610rk.InterfaceC18157f;

/* JADX INFO: loaded from: classes5.dex */
final class InFlightRequest {
    private final List<InterfaceC18157f> callbacks;
    private C18158g fallbackResult;
    private boolean hasDeliveredResult;

    public /* synthetic */ InFlightRequest(List list, boolean z10, C18158g c18158g, int i10, C15509j c15509j) {
        this(list, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? null : c18158g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InFlightRequest copy$default(InFlightRequest inFlightRequest, List list, boolean z10, C18158g c18158g, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = inFlightRequest.callbacks;
        }
        if ((i10 & 2) != 0) {
            z10 = inFlightRequest.hasDeliveredResult;
        }
        if ((i10 & 4) != 0) {
            c18158g = inFlightRequest.fallbackResult;
        }
        return inFlightRequest.copy(list, z10, c18158g);
    }

    public final List<InterfaceC18157f> component1() {
        return this.callbacks;
    }

    public final boolean component2() {
        return this.hasDeliveredResult;
    }

    public final C18158g component3() {
        return this.fallbackResult;
    }

    public final InFlightRequest copy(List<InterfaceC18157f> list, boolean z10, C18158g c18158g) {
        list.getClass();
        return new InFlightRequest(list, z10, c18158g);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InFlightRequest)) {
            return false;
        }
        InFlightRequest inFlightRequest = (InFlightRequest) obj;
        return C15526s.m79938b(this.callbacks, inFlightRequest.callbacks) && this.hasDeliveredResult == inFlightRequest.hasDeliveredResult && C15526s.m79938b(this.fallbackResult, inFlightRequest.fallbackResult);
    }

    public final List<InterfaceC18157f> getCallbacks() {
        return this.callbacks;
    }

    public final C18158g getFallbackResult() {
        return this.fallbackResult;
    }

    public final boolean getHasDeliveredResult() {
        return this.hasDeliveredResult;
    }

    public int hashCode() {
        int iHashCode = ((this.callbacks.hashCode() * 31) + Boolean.hashCode(this.hasDeliveredResult)) * 31;
        C18158g c18158g = this.fallbackResult;
        return iHashCode + (c18158g == null ? 0 : c18158g.hashCode());
    }

    public final void setFallbackResult(C18158g c18158g) {
        this.fallbackResult = c18158g;
    }

    public final void setHasDeliveredResult(boolean z10) {
        this.hasDeliveredResult = z10;
    }

    public String toString() {
        return "InFlightRequest(callbacks=" + this.callbacks + ", hasDeliveredResult=" + this.hasDeliveredResult + ", fallbackResult=" + this.fallbackResult + ")";
    }

    public InFlightRequest(List<InterfaceC18157f> list, boolean z10, C18158g c18158g) {
        list.getClass();
        this.callbacks = list;
        this.hasDeliveredResult = z10;
        this.fallbackResult = c18158g;
    }
}
