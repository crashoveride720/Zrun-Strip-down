package p623s7;

import com.jieli.watchtool.tool.upgrade.OTAManager;

/* JADX INFO: renamed from: s7.c */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC18411c {
    JSON(".json"),
    ZIP(OTAManager.OTA_ZIP_SUFFIX),
    GZIP(".gz");


    /* JADX INFO: renamed from: a */
    public final String f93953a;

    EnumC18411c(String str) {
        this.f93953a = str;
    }

    /* JADX INFO: renamed from: b */
    public String m89350b() {
        return ".temp" + this.f93953a;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f93953a;
    }
}
