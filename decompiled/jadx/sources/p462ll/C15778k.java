package p462ll;

import p361h5.AbstractC14154a;
import p451l5.C15632a;
import p451l5.InterfaceC15633b;

/* JADX INFO: renamed from: ll.k */
/* JADX INFO: loaded from: classes5.dex */
public final class C15778k extends AbstractC14154a {
    public C15778k() {
        super(14, 15);
    }

    @Override // p361h5.AbstractC14154a
    public void migrate(InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        C15632a.m80246a(interfaceC15633b, "CREATE TABLE IF NOT EXISTS `WeChatVoiceEntity` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `fromUserName` TEXT NOT NULL, `friendNickName` TEXT NOT NULL, `msgSeq` INTEGER NOT NULL, `mp3FilePath` TEXT NOT NULL, `time` INTEGER NOT NULL)");
        C15632a.m80246a(interfaceC15633b, "CREATE UNIQUE INDEX IF NOT EXISTS `index_WeChatVoiceEntity_fromUserName_msgSeq` ON `WeChatVoiceEntity` (`fromUserName`, `msgSeq`)");
    }
}
