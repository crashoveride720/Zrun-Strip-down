package com.baidu.p055ar;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.net.URI;
import java.util.Locale;

/* JADX INFO: renamed from: com.baidu.ar.dw */
/* JADX INFO: loaded from: classes.dex */
public class C3086dw implements InterfaceC3078dt {
    private Handler mHandler;

    /* JADX INFO: renamed from: pQ */
    private InterfaceC3079du f14727pQ;

    /* JADX INFO: renamed from: pR */
    private volatile C3077ds f14728pR;

    /* JADX INFO: renamed from: pS */
    private Runnable f14729pS = new Runnable() { // from class: com.baidu.ar.dw.1
        @Override // java.lang.Runnable
        public void run() {
            C3086dw.this.m13591dl();
            C3086dw.this.mHandler.postDelayed(C3086dw.this.f14729pS, 5000L);
        }
    };

    /* JADX INFO: renamed from: pv */
    private HandlerThread f14730pv;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dj */
    public void m13589dj() {
        HandlerThread handlerThread = this.f14730pv;
        if (handlerThread == null || !handlerThread.isAlive()) {
            return;
        }
        this.mHandler.removeCallbacks(this.f14729pS);
        this.mHandler.post(this.f14729pS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dk */
    public void m13590dk() {
        mo13554an(String.format(Locale.CHINA, "{\"requestId\":\"heart%d\",\"action\":\"HEART_BEAT\"}", Long.valueOf(System.currentTimeMillis())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dl */
    public void m13591dl() {
        Message.obtain(this.mHandler, 5).sendToTarget();
    }

    @Override // com.baidu.p055ar.InterfaceC3078dt
    /* JADX INFO: renamed from: am */
    public void mo13553am(String str) {
        this.f14728pR = new C3077ds(URI.create(str));
        this.f14728pR.m13547a(new InterfaceC3079du() { // from class: com.baidu.ar.dw.2
            @Override // com.baidu.p055ar.InterfaceC3079du
            /* JADX INFO: renamed from: a */
            public void mo13558a(int i10, String str2, boolean z10) {
                if (C3086dw.this.f14727pQ != null) {
                    C3086dw.this.f14727pQ.mo13558a(i10, str2, z10);
                }
            }

            @Override // com.baidu.p055ar.InterfaceC3079du
            /* JADX INFO: renamed from: al */
            public void mo13559al(String str2) {
                C3264kf.m14459c("WebSocket", "resp: " + str2);
                if (C3086dw.this.f14727pQ != null) {
                    C3086dw.this.f14727pQ.mo13559al(str2);
                }
            }

            @Override // com.baidu.p055ar.InterfaceC3079du
            public void onError(int i10, String str2) {
                if (C3086dw.this.f14727pQ != null) {
                    C3086dw.this.f14727pQ.onError(i10, str2);
                }
            }

            @Override // com.baidu.p055ar.InterfaceC3079du
            public void onOpen() {
                if (C3086dw.this.f14727pQ != null) {
                    C3086dw.this.f14727pQ.onOpen();
                }
                C3086dw.this.m13589dj();
            }
        });
        HandlerThread handlerThread = new HandlerThread("WebSocketManager");
        this.f14730pv = handlerThread;
        handlerThread.start();
        this.mHandler = new Handler(this.f14730pv.getLooper(), new Handler.Callback() { // from class: com.baidu.ar.dw.3
            /* JADX WARN: Code duplicated, block: B:40:0x008c  */
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (C3086dw.this.f14728pR == null) {
                    return true;
                }
                int i10 = message.what;
                try {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            if (i10 != 3) {
                                if (i10 != 4) {
                                    if (i10 == 5) {
                                        boolean zIsClosed = C3086dw.this.f14728pR.isClosed();
                                        C3086dw c3086dw = C3086dw.this;
                                        if (zIsClosed) {
                                            c3086dw.f14728pR.reconnect();
                                        } else {
                                            c3086dw.m13590dk();
                                        }
                                    }
                                } else if (message.obj instanceof byte[]) {
                                    boolean zIsOpen = C3086dw.this.f14728pR.isOpen();
                                    C3086dw c3086dw2 = C3086dw.this;
                                    if (zIsOpen) {
                                        c3086dw2.f14728pR.m14888t((byte[]) message.obj);
                                    } else if (c3086dw2.f14727pQ != null) {
                                        C3086dw.this.f14727pQ.onError(1002, "websocket not open");
                                    }
                                }
                            } else if (message.obj instanceof String) {
                                boolean zIsOpen2 = C3086dw.this.f14728pR.isOpen();
                                C3086dw c3086dw3 = C3086dw.this;
                                if (zIsOpen2) {
                                    c3086dw3.f14728pR.m14883cB((String) message.obj);
                                } else if (c3086dw3.f14727pQ != null) {
                                    C3086dw.this.f14727pQ.onError(1002, "websocket not open");
                                }
                            }
                        } else if (C3086dw.this.f14728pR != null) {
                            C3086dw.this.f14728pR.close();
                        }
                        return true;
                    }
                    C3086dw.this.f14728pR.connect();
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                return true;
            }
        });
    }

    @Override // com.baidu.p055ar.InterfaceC3078dt
    /* JADX INFO: renamed from: an */
    public void mo13554an(String str) {
        C3264kf.m14459c("WebSocket", "req: " + str);
        Message.obtain(this.mHandler, 3, str).sendToTarget();
    }

    @Override // com.baidu.p055ar.InterfaceC3078dt
    /* JADX INFO: renamed from: di */
    public void mo13556di() {
        Message.obtain(this.mHandler, 1).sendToTarget();
    }

    /* JADX INFO: renamed from: dm */
    public void m13595dm() {
        Message.obtain(this.mHandler, 2).sendToTarget();
    }

    @Override // com.baidu.p055ar.InterfaceC3078dt
    /* JADX INFO: renamed from: g */
    public void mo13557g(byte[] bArr) {
        if (bArr != null) {
            C3264kf.m14459c("WebSocket", "req: byte " + bArr.length);
            Message.obtain(this.mHandler, 4, bArr).sendToTarget();
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3078dt
    public void onPause() {
        this.mHandler.removeCallbacks(this.f14729pS);
    }

    @Override // com.baidu.p055ar.InterfaceC3078dt
    public void onResume() {
        m13589dj();
    }

    @Override // com.baidu.p055ar.InterfaceC3078dt
    public void release() {
        m13595dm();
        this.f14730pv.quit();
        if (this.f14728pR != null) {
            this.f14728pR.release();
            this.f14728pR = null;
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3078dt
    /* JADX INFO: renamed from: b */
    public void mo13555b(InterfaceC3079du interfaceC3079du) {
        this.f14727pQ = interfaceC3079du;
    }
}
