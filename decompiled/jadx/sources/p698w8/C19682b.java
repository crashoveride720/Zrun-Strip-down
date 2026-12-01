package p698w8;

import p365h9.C14196k;
import p510o8.InterfaceC16723v;

/* JADX INFO: renamed from: w8.b */
/* JADX INFO: loaded from: classes3.dex */
public class C19682b implements InterfaceC16723v<byte[]> {

    /* JADX INFO: renamed from: a */
    public final byte[] f98341a;

    public C19682b(byte[] bArr) {
        this.f98341a = (byte[]) C14196k.m74656d(bArr);
    }

    @Override // p510o8.InterfaceC16723v
    /* JADX INFO: renamed from: a */
    public void mo83702a() {
    }

    @Override // p510o8.InterfaceC16723v
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public byte[] get() {
        return this.f98341a;
    }

    @Override // p510o8.InterfaceC16723v
    /* JADX INFO: renamed from: c */
    public Class<byte[]> mo83704c() {
        return byte[].class;
    }

    @Override // p510o8.InterfaceC16723v
    public int getSize() {
        return this.f98341a.length;
    }
}
