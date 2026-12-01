package com.watchchat.whatsapp.sdk;

import com.watchchat.whatsapp.sdk.WhatsAppAccount;
import java.util.Iterator;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.s */
/* JADX INFO: loaded from: classes5.dex */
public final class C12146s implements WhatsAppEngine.Events {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WaTypes.AccountSlot f69196a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ WhatsAppAccount f69197b;

    public C12146s(WhatsAppAccount whatsAppAccount, WaTypes.AccountSlot accountSlot) {
        this.f69197b = whatsAppAccount;
        this.f69196a = accountSlot;
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine.Events
    public final void onError(WaException waException) {
        WhatsAppAccount whatsAppAccount = this.f69197b;
        if (waException == null) {
            waException = new WaException(WaErrorCode.INTERNAL, "null engine error");
        }
        if (whatsAppAccount.f68888d || whatsAppAccount.f68889e) {
            return;
        }
        Iterator it = whatsAppAccount.f68887c.iterator();
        while (it.hasNext()) {
            try {
                ((WhatsAppAccount.Listener) it.next()).onError(whatsAppAccount.f68885a, waException);
            } catch (RuntimeException unused) {
            }
        }
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine.Events
    public final void onExistingSession(final WaExistingSessionSnapshot waExistingSessionSnapshot) {
        WhatsAppAccount whatsAppAccount = this.f69197b;
        final WaTypes.AccountSlot accountSlot = this.f69196a;
        WhatsAppAccount.m66214a(whatsAppAccount, waExistingSessionSnapshot, new InterfaceC12147t() { // from class: ak.g2
            @Override // com.watchchat.whatsapp.sdk.InterfaceC12147t
            /* JADX INFO: renamed from: a */
            public final void mo1246a(WhatsAppAccount.Listener listener) {
                listener.onExistingSession(accountSlot, waExistingSessionSnapshot);
            }
        });
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine.Events
    public final void onLogin(final WaTypes.LoginSnapshot loginSnapshot) {
        WhatsAppAccount whatsAppAccount = this.f69197b;
        final WaTypes.AccountSlot accountSlot = this.f69196a;
        WhatsAppAccount.m66214a(whatsAppAccount, loginSnapshot, new InterfaceC12147t() { // from class: ak.f2
            @Override // com.watchchat.whatsapp.sdk.InterfaceC12147t
            /* JADX INFO: renamed from: a */
            public final void mo1246a(WhatsAppAccount.Listener listener) {
                listener.onLogin(accountSlot, loginSnapshot);
            }
        });
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine.Events
    public final void onMediaPending(final WaTypes.MediaPending mediaPending) {
        WhatsAppAccount whatsAppAccount = this.f69197b;
        final WaTypes.AccountSlot accountSlot = this.f69196a;
        WhatsAppAccount.m66214a(whatsAppAccount, mediaPending, new InterfaceC12147t() { // from class: ak.j2
            @Override // com.watchchat.whatsapp.sdk.InterfaceC12147t
            /* JADX INFO: renamed from: a */
            public final void mo1246a(WhatsAppAccount.Listener listener) {
                listener.onMediaPending(accountSlot, mediaPending);
            }
        });
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine.Events
    public final void onMessage(final WaTypes.Message message) {
        WhatsAppAccount whatsAppAccount = this.f69197b;
        final WaTypes.AccountSlot accountSlot = this.f69196a;
        WhatsAppAccount.m66214a(whatsAppAccount, message, new InterfaceC12147t() { // from class: ak.d2
            @Override // com.watchchat.whatsapp.sdk.InterfaceC12147t
            /* JADX INFO: renamed from: a */
            public final void mo1246a(WhatsAppAccount.Listener listener) {
                listener.onMessage(accountSlot, message);
            }
        });
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine.Events
    public final void onPasskeyConfirmation(String str, boolean z10) {
        if (this.f69197b.f68888d || this.f69197b.f68889e) {
            return;
        }
        Iterator it = this.f69197b.f68887c.iterator();
        while (it.hasNext()) {
            try {
                ((WhatsAppAccount.Listener) it.next()).onPasskeyConfirmation(this.f69196a, str, z10);
            } catch (RuntimeException unused) {
            }
        }
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine.Events
    public final void onPasskeyError(String str) {
        if (this.f69197b.f68888d || this.f69197b.f68889e) {
            return;
        }
        Iterator it = this.f69197b.f68887c.iterator();
        while (it.hasNext()) {
            try {
                ((WhatsAppAccount.Listener) it.next()).onPasskeyError(this.f69196a, str);
            } catch (RuntimeException unused) {
            }
        }
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine.Events
    public final void onPasskeyRequest(String str) {
        if (this.f69197b.f68888d || this.f69197b.f68889e) {
            return;
        }
        Iterator it = this.f69197b.f68887c.iterator();
        while (it.hasNext()) {
            try {
                ((WhatsAppAccount.Listener) it.next()).onPasskeyRequest(this.f69196a, str);
            } catch (RuntimeException unused) {
            }
        }
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine.Events
    public final void onQr(final WaTypes.QrChallenge qrChallenge) {
        WhatsAppAccount whatsAppAccount = this.f69197b;
        final WaTypes.AccountSlot accountSlot = this.f69196a;
        WhatsAppAccount.m66214a(whatsAppAccount, qrChallenge, new InterfaceC12147t() { // from class: ak.k2
            @Override // com.watchchat.whatsapp.sdk.InterfaceC12147t
            /* JADX INFO: renamed from: a */
            public final void mo1246a(WhatsAppAccount.Listener listener) {
                listener.onQr(accountSlot, qrChallenge);
            }
        });
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine.Events
    public final void onQrProgress(final WaTypes.QrProgress qrProgress) {
        WhatsAppAccount whatsAppAccount = this.f69197b;
        final WaTypes.AccountSlot accountSlot = this.f69196a;
        WhatsAppAccount.m66214a(whatsAppAccount, qrProgress, new InterfaceC12147t() { // from class: ak.h2
            @Override // com.watchchat.whatsapp.sdk.InterfaceC12147t
            /* JADX INFO: renamed from: a */
            public final void mo1246a(WhatsAppAccount.Listener listener) {
                listener.onQrProgress(accountSlot, qrProgress);
            }
        });
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine.Events
    public final void onReceipt(final WaTypes.Receipt receipt) {
        WhatsAppAccount whatsAppAccount = this.f69197b;
        final WaTypes.AccountSlot accountSlot = this.f69196a;
        WhatsAppAccount.m66214a(whatsAppAccount, receipt, new InterfaceC12147t() { // from class: ak.i2
            @Override // com.watchchat.whatsapp.sdk.InterfaceC12147t
            /* JADX INFO: renamed from: a */
            public final void mo1246a(WhatsAppAccount.Listener listener) {
                listener.onReceipt(accountSlot, receipt);
            }
        });
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppEngine.Events
    public final void onSync(final WaTypes.SyncProgress syncProgress) {
        WhatsAppAccount whatsAppAccount = this.f69197b;
        final WaTypes.AccountSlot accountSlot = this.f69196a;
        WhatsAppAccount.m66214a(whatsAppAccount, syncProgress, new InterfaceC12147t() { // from class: ak.e2
            @Override // com.watchchat.whatsapp.sdk.InterfaceC12147t
            /* JADX INFO: renamed from: a */
            public final void mo1246a(WhatsAppAccount.Listener listener) {
                listener.onSync(accountSlot, syncProgress);
            }
        });
    }
}
