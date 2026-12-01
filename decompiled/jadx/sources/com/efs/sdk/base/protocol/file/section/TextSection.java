package com.efs.sdk.base.protocol.file.section;

import org.bouncycastle.i18n.TextBundle;

/* JADX INFO: loaded from: classes3.dex */
public class TextSection extends AbsSection {
    private String body;

    public TextSection(String str) {
        super(TextBundle.TEXT_ENTRY);
        this.name = str;
    }

    @Override // com.efs.sdk.base.protocol.file.section.AbsSection
    public String changeToStr() {
        return getDeclarationLine() + "\n" + this.body + "\n";
    }

    public void setBody(String str) {
        this.body = str;
    }
}
