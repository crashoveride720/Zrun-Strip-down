package com.drake.net.exception;

import p766yo.InterfaceC20877n0;

/* JADX INFO: loaded from: classes3.dex */
public final class NetCancellationExceptionKt {
    public static final NetCancellationException NetCancellationException(InterfaceC20877n0 interfaceC20877n0, String str) {
        interfaceC20877n0.getClass();
        return new NetCancellationException(interfaceC20877n0, str);
    }

    public static /* synthetic */ NetCancellationException NetCancellationException$default(InterfaceC20877n0 interfaceC20877n0, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        return NetCancellationException(interfaceC20877n0, str);
    }
}
