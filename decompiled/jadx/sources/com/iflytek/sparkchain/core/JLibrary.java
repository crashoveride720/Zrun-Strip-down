package com.iflytek.sparkchain.core;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class JLibrary extends BaseLibrary {

    public static class Holder {
        private static final JLibrary instance = new JLibrary();

        private Holder() {
        }
    }

    private JLibrary() {
    }

    public static JLibrary getInst() {
        return Holder.instance;
    }

    @Override // com.iflytek.sparkchain.core.BaseLibrary
    public void registerListener(AiResponseListener aiResponseListener) {
        AiHelper.getInst().registerListener(aiResponseListener);
    }

    public void registerListener(CoreListener coreListener) {
        Auth.m61735c().m61741a(coreListener);
    }

    public void registerListener(CoreListener coreListener, AiResponseListener aiResponseListener) {
        registerListener(coreListener);
        registerListener(aiResponseListener);
    }

    public void registerListener(String str, AiListener aiListener) {
        AiHelper.getInst().registerListener(str, aiListener);
    }
}
