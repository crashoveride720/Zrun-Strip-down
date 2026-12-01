package com.baidu.navisdk.asr.p123i;

/* JADX INFO: renamed from: com.baidu.navisdk.asr.i.c */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC4345c {

    /* JADX INFO: renamed from: com.baidu.navisdk.asr.i.c$a */
    public enum a {
        START,
        LISTEN,
        RELISTEN,
        RECOGNIZE,
        PLAY,
        STOP,
        CANCEL,
        FINISH,
        TOGETHER,
        WAKEUPPLAY,
        RELISTENFULL,
        WAIT,
        MUTIPLYPLAY,
        MUTIPLYPLAYEND,
        CANCELALL,
        REJECT
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.asr.i.c$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void m19277a();

        /* JADX INFO: renamed from: a */
        void m19278a(boolean z10);

        /* JADX INFO: renamed from: b */
        void m19279b();

        void onStop();
    }
}
