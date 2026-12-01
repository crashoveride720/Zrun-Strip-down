package com.drake.net.exception;

import ca.C2158a;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.C15509j;
import p766yo.InterfaceC20863k0;
import p766yo.InterfaceC20877n0;

/* JADX INFO: loaded from: classes3.dex */
public final class NetCancellationException extends CancellationException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetCancellationException(InterfaceC20877n0 interfaceC20877n0, String str) {
        super(str);
        interfaceC20877n0.getClass();
        C2158a.m9158a(interfaceC20877n0.mo5312Z().mo6504j(InterfaceC20863k0.f102079o1));
    }

    public /* synthetic */ NetCancellationException(InterfaceC20877n0 interfaceC20877n0, String str, int i10, C15509j c15509j) {
        this(interfaceC20877n0, (i10 & 2) != 0 ? null : str);
    }
}
