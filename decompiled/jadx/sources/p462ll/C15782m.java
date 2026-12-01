package p462ll;

import p361h5.AbstractC14154a;
import p451l5.C15632a;
import p451l5.InterfaceC15633b;

/* JADX INFO: renamed from: ll.m */
/* JADX INFO: loaded from: classes5.dex */
public final class C15782m extends AbstractC14154a {
    public C15782m() {
        super(16, 17);
    }

    @Override // p361h5.AbstractC14154a
    public void migrate(InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        C15632a.m80246a(interfaceC15633b, "CREATE TABLE IF NOT EXISTS `ChatMessageEntity` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `text` TEXT NOT NULL, `sender` INTEGER NOT NULL, `timestamp` INTEGER NOT NULL, `msgType` INTEGER NOT NULL DEFAULT 0, `userID` TEXT, `filePath` TEXT, `chatId` TEXT)");
        C15632a.m80246a(interfaceC15633b, "CREATE TABLE IF NOT EXISTS `interpretation_history` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `title` TEXT NOT NULL, `createTime` INTEGER NOT NULL, `duration` INTEGER NOT NULL, `audioFilePath` TEXT NOT NULL, `sourceLanguage` TEXT NOT NULL, `targetLanguage` TEXT NOT NULL)");
        C15632a.m80246a(interfaceC15633b, "CREATE TABLE IF NOT EXISTS `interpretation_subtitle` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `historyId` INTEGER NOT NULL, `timestamp` INTEGER NOT NULL, `sourceText` TEXT NOT NULL, `translationText` TEXT NOT NULL, `sequenceNumber` INTEGER NOT NULL, FOREIGN KEY(`historyId`) REFERENCES `interpretation_history`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        C15632a.m80246a(interfaceC15633b, "CREATE INDEX IF NOT EXISTS `index_interpretation_subtitle_historyId` ON `interpretation_subtitle` (`historyId`)");
        C15632a.m80246a(interfaceC15633b, "CREATE TABLE IF NOT EXISTS `RecordEntity` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `title` TEXT NOT NULL, `dateTime` INTEGER NOT NULL, `duration` INTEGER NOT NULL, `filePath` TEXT NOT NULL, `audioTranscriptionJson` TEXT, `summarizationJson` TEXT)");
    }
}
