package jo;

import java.io.File;
import java.io.IOException;

/* JADX INFO: renamed from: jo.g */
/* JADX INFO: loaded from: classes5.dex */
public class C15103g extends IOException {

    /* JADX INFO: renamed from: a */
    public final File f81727a;

    /* JADX INFO: renamed from: b */
    public final File f81728b;

    /* JADX INFO: renamed from: c */
    public final String f81729c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15103g(File file, File file2, String str) {
        super(C15100d.m78095b(file, file2, str));
        file.getClass();
        this.f81727a = file;
        this.f81728b = file2;
        this.f81729c = str;
    }
}
