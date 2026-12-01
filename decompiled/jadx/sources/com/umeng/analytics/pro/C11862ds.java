package com.umeng.analytics.pro;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: renamed from: com.umeng.analytics.pro.ds */
/* JADX INFO: loaded from: classes3.dex */
public class C11862ds extends AbstractC11864du {

    /* JADX INFO: renamed from: a */
    protected InputStream f67361a;

    /* JADX INFO: renamed from: b */
    protected OutputStream f67362b;

    public C11862ds() {
        this.f67361a = null;
        this.f67362b = null;
    }

    @Override // com.umeng.analytics.pro.AbstractC11864du
    /* JADX INFO: renamed from: a */
    public int mo65029a(byte[] bArr, int i10, int i11) throws C11865dv {
        InputStream inputStream = this.f67361a;
        if (inputStream == null) {
            throw new C11865dv(1, "Cannot read from null inputStream");
        }
        try {
            int i12 = inputStream.read(bArr, i10, i11);
            if (i12 >= 0) {
                return i12;
            }
            throw new C11865dv(4);
        } catch (IOException e10) {
            throw new C11865dv(0, e10);
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC11864du
    /* JADX INFO: renamed from: b */
    public void mo65032b(byte[] bArr, int i10, int i11) throws C11865dv {
        OutputStream outputStream = this.f67362b;
        if (outputStream == null) {
            throw new C11865dv(1, "Cannot write to null outputStream");
        }
        try {
            outputStream.write(bArr, i10, i11);
        } catch (IOException e10) {
            throw new C11865dv(0, e10);
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC11864du
    /* JADX INFO: renamed from: c */
    public void mo65033c() {
        InputStream inputStream = this.f67361a;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            this.f67361a = null;
        }
        OutputStream outputStream = this.f67362b;
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
            this.f67362b = null;
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC11864du
    /* JADX INFO: renamed from: d */
    public void mo65034d() throws C11865dv {
        OutputStream outputStream = this.f67362b;
        if (outputStream == null) {
            throw new C11865dv(1, "Cannot flush null outputStream");
        }
        try {
            outputStream.flush();
        } catch (IOException e10) {
            throw new C11865dv(0, e10);
        }
    }

    public C11862ds(InputStream inputStream) {
        this.f67362b = null;
        this.f67361a = inputStream;
    }

    public C11862ds(OutputStream outputStream) {
        this.f67361a = null;
        this.f67362b = outputStream;
    }

    public C11862ds(InputStream inputStream, OutputStream outputStream) {
        this.f67361a = inputStream;
        this.f67362b = outputStream;
    }

    @Override // com.umeng.analytics.pro.AbstractC11864du
    /* JADX INFO: renamed from: b */
    public void mo65031b() throws C11865dv {
    }

    @Override // com.umeng.analytics.pro.AbstractC11864du
    /* JADX INFO: renamed from: a */
    public boolean mo65030a() {
        return true;
    }
}
