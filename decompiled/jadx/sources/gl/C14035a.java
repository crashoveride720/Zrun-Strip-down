package gl;

import com.jieli.jl_filebrowse.bean.FileStruct;

/* JADX INFO: renamed from: gl.a */
/* JADX INFO: loaded from: classes5.dex */
public class C14035a {

    /* JADX INFO: renamed from: a */
    public FileStruct f77617a;

    /* JADX INFO: renamed from: b */
    public String f77618b = "";

    /* JADX INFO: renamed from: c */
    public String f77619c = "";

    /* JADX INFO: renamed from: a */
    public String m74025a() {
        return this.f77619c;
    }

    /* JADX INFO: renamed from: b */
    public String m74026b() {
        return this.f77618b;
    }

    /* JADX INFO: renamed from: c */
    public FileStruct m74027c() {
        return this.f77617a;
    }

    /* JADX INFO: renamed from: d */
    public void m74028d(String str) {
        this.f77619c = str;
    }

    /* JADX INFO: renamed from: e */
    public void m74029e(String str) {
        this.f77618b = str;
    }

    /* JADX INFO: renamed from: f */
    public void m74030f(FileStruct fileStruct) {
        this.f77617a = fileStruct;
    }

    public String toString() {
        return "JLFileBean{fileStruct=" + this.f77617a + ", filePath='" + this.f77618b + "', fileName='" + this.f77619c + "'}";
    }
}
