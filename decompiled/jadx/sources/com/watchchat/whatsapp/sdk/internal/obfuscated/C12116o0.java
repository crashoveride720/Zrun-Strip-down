package com.watchchat.whatsapp.sdk.internal.obfuscated;

import com.watchchat.whatsapp.sdk.WaException;
import com.watchchat.whatsapp.sdk.WaExistingSessionSnapshot;
import com.watchchat.whatsapp.sdk.WaTypes;
import com.watchchat.whatsapp.sdk.WhatsAppAccount;
import com.watchchat.whatsapp.sdk.compat.SDKEventListener;
import com.watchchat.whatsapp.sdk.compat.WatchChatSDKClient;
import java.util.Locale;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.internal.obfuscated.o0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C12116o0 implements WhatsAppAccount.Listener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WatchChatSDKClient f69127a;

    public C12116o0(WatchChatSDKClient watchChatSDKClient) {
        this.f69127a = watchChatSDKClient;
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppAccount.Listener
    public final void onError(WaTypes.AccountSlot accountSlot, final WaException waException) {
        WatchChatSDKClient.m66309a(this.f69127a, new InterfaceC12124s0() { // from class: dk.m
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12124s0
            /* JADX INFO: renamed from: a */
            public final void mo8330a(SDKEventListener sDKEventListener) {
                sDKEventListener.onLogError(waException.code().name());
            }
        });
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppAccount.Listener
    public final void onExistingSession(WaTypes.AccountSlot accountSlot, final WaExistingSessionSnapshot waExistingSessionSnapshot) {
        WatchChatSDKClient.m66309a(this.f69127a, new InterfaceC12124s0() { // from class: dk.p
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12124s0
            /* JADX INFO: renamed from: a */
            public final void mo8330a(SDKEventListener sDKEventListener) {
                sDKEventListener.onExistingSession(waExistingSessionSnapshot);
            }
        });
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppAccount.Listener
    public final void onLogin(WaTypes.AccountSlot accountSlot, WaTypes.LoginSnapshot loginSnapshot) {
        WatchChatSDKClient watchChatSDKClient = this.f69127a;
        Object obj = WatchChatSDKClient.f68934j;
        watchChatSDKClient.m66322a(loginSnapshot);
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppAccount.Listener
    public final void onMessage(WaTypes.AccountSlot accountSlot, final WaTypes.Message message) {
        WatchChatSDKClient watchChatSDKClient = this.f69127a;
        Object obj = WatchChatSDKClient.f68934j;
        watchChatSDKClient.m66327b(message);
        WatchChatSDKClient.m66309a(this.f69127a, new InterfaceC12124s0() { // from class: dk.i
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12124s0
            /* JADX INFO: renamed from: a */
            public final void mo8330a(SDKEventListener sDKEventListener) {
                WaTypes.Message message2 = message;
                sDKEventListener.onNewMessage(message2.target.chatId, WatchChatSDKClient.m66300a(message2));
            }
        });
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppAccount.Listener
    public final void onPasskeyConfirmation(WaTypes.AccountSlot accountSlot, final String str, final boolean z10) {
        WatchChatSDKClient.m66309a(this.f69127a, new InterfaceC12124s0() { // from class: dk.l
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12124s0
            /* JADX INFO: renamed from: a */
            public final void mo8330a(SDKEventListener sDKEventListener) {
                sDKEventListener.onPasskeyConfirmation(str, z10);
            }
        });
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppAccount.Listener
    public final void onPasskeyError(WaTypes.AccountSlot accountSlot, final String str) {
        WatchChatSDKClient.m66309a(this.f69127a, new InterfaceC12124s0() { // from class: dk.n
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12124s0
            /* JADX INFO: renamed from: a */
            public final void mo8330a(SDKEventListener sDKEventListener) {
                sDKEventListener.onPasskeyError(str);
            }
        });
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppAccount.Listener
    public final void onPasskeyRequest(WaTypes.AccountSlot accountSlot, final String str) {
        WatchChatSDKClient.m66309a(this.f69127a, new InterfaceC12124s0() { // from class: dk.g
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12124s0
            /* JADX INFO: renamed from: a */
            public final void mo8330a(SDKEventListener sDKEventListener) {
                sDKEventListener.onPasskeyRequest(str);
            }
        });
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppAccount.Listener
    public final void onQr(WaTypes.AccountSlot accountSlot, final WaTypes.QrChallenge qrChallenge) {
        WatchChatSDKClient.m66309a(this.f69127a, new InterfaceC12124s0() { // from class: dk.j
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12124s0
            /* JADX INFO: renamed from: a */
            public final void mo8330a(SDKEventListener sDKEventListener) {
                sDKEventListener.onQRCodeReceived(qrChallenge.qrPayload, "ready");
            }
        });
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppAccount.Listener
    public final void onQrProgress(WaTypes.AccountSlot accountSlot, final WaTypes.QrProgress qrProgress) {
        if (qrProgress.status != WaTypes.QrStatus.READY) {
            WatchChatSDKClient.m66309a(this.f69127a, new InterfaceC12124s0() { // from class: dk.k
                @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12124s0
                /* JADX INFO: renamed from: a */
                public final void mo8330a(SDKEventListener sDKEventListener) {
                    sDKEventListener.onQRCodeReceived("", qrProgress.status.name().toLowerCase(Locale.ROOT));
                }
            });
        }
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppAccount.Listener
    public final void onReceipt(WaTypes.AccountSlot accountSlot, final WaTypes.Receipt receipt) {
        WatchChatSDKClient.m66309a(this.f69127a, new InterfaceC12124s0() { // from class: dk.h
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12124s0
            /* JADX INFO: renamed from: a */
            public final void mo8330a(SDKEventListener sDKEventListener) {
                WatchChatSDKClient.m66305a(receipt, sDKEventListener);
            }
        });
    }

    @Override // com.watchchat.whatsapp.sdk.WhatsAppAccount.Listener
    public final void onSync(WaTypes.AccountSlot accountSlot, final WaTypes.SyncProgress syncProgress) {
        WatchChatSDKClient.m66309a(this.f69127a, new InterfaceC12124s0() { // from class: dk.o
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12124s0
            /* JADX INFO: renamed from: a */
            public final void mo8330a(SDKEventListener sDKEventListener) {
                WaTypes.SyncProgress syncProgress2 = syncProgress;
                sDKEventListener.onSyncProgress(syncProgress2.chats, syncProgress2.contacts, syncProgress2.messages);
            }
        });
    }
}
