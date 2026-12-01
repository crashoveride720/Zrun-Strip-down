package com.iflytek.sparkchain.media.record;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: renamed from: com.iflytek.sparkchain.media.record.c */
/* JADX INFO: loaded from: classes4.dex */
public class C10798c {

    /* JADX INFO: renamed from: a */
    private RandomAccessFile f64190a;

    /* JADX INFO: renamed from: b */
    private short f64191b;

    /* JADX INFO: renamed from: c */
    private int f64192c;

    /* JADX INFO: renamed from: d */
    private short f64193d;

    public C10798c(File file, int i10) throws IOException {
        m61765a(file, (short) 1, i10, (short) 16);
    }

    /* JADX INFO: renamed from: a */
    private boolean m61765a(File file, short s10, int i10, short s11) throws IOException {
        if (file == null) {
            return false;
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        this.f64190a = randomAccessFile;
        this.f64191b = s10;
        this.f64192c = i10;
        this.f64193d = s11;
        randomAccessFile.write(new byte[44]);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public int m61770b() throws IOException {
        return (int) (this.f64190a.length() - 44);
    }

    /* JADX INFO: renamed from: c */
    public void m61771c() throws IOException {
        this.f64190a.seek(0L);
        m61768a("RIFF");
        m61767a(m61770b() + 36);
        m61768a("WAVE");
        m61768a("fmt ");
        m61767a(16);
        m61769a((short) 1);
        m61769a(this.f64191b);
        m61767a(this.f64192c);
        m61767a(((this.f64191b * this.f64192c) * this.f64193d) / 8);
        m61769a((short) ((this.f64191b * this.f64193d) / 8));
        m61769a(this.f64193d);
        m61768a("data");
        m61767a(m61770b());
    }

    /* JADX INFO: renamed from: a */
    public void m61767a(int i10) throws IOException {
        this.f64190a.write(i10);
        this.f64190a.write(i10 >> 8);
        this.f64190a.write(i10 >> 16);
        this.f64190a.write(i10 >> 24);
    }

    /* JADX INFO: renamed from: a */
    public void m61768a(String str) throws IOException {
        for (int i10 = 0; i10 < str.length(); i10++) {
            this.f64190a.write(str.charAt(i10));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m61769a(short s10) throws IOException {
        this.f64190a.write(s10);
        this.f64190a.write(s10 >> 8);
    }

    /* JADX INFO: renamed from: a */
    public void m61766a() throws IOException {
        RandomAccessFile randomAccessFile = this.f64190a;
        if (randomAccessFile != null) {
            randomAccessFile.close();
            this.f64190a = null;
        }
    }
}
