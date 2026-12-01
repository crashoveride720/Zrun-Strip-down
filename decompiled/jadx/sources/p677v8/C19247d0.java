package p677v8;

import android.graphics.Bitmap;
import p365h9.C14197l;
import p477m8.C15927i;
import p477m8.InterfaceC15929k;
import p510o8.InterfaceC16723v;

/* JADX INFO: renamed from: v8.d0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19247d0 implements InterfaceC15929k<Bitmap, Bitmap> {

    /* JADX INFO: renamed from: v8.d0$a */
    public static final class a implements InterfaceC16723v<Bitmap> {

        /* JADX INFO: renamed from: a */
        public final Bitmap f97234a;

        public a(Bitmap bitmap) {
            this.f97234a = bitmap;
        }

        @Override // p510o8.InterfaceC16723v
        /* JADX INFO: renamed from: a */
        public void mo83702a() {
        }

        @Override // p510o8.InterfaceC16723v
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Bitmap get() {
            return this.f97234a;
        }

        @Override // p510o8.InterfaceC16723v
        /* JADX INFO: renamed from: c */
        public Class<Bitmap> mo83704c() {
            return Bitmap.class;
        }

        @Override // p510o8.InterfaceC16723v
        public int getSize() {
            return C14197l.m74666i(this.f97234a);
        }
    }

    @Override // p477m8.InterfaceC15929k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC16723v<Bitmap> mo81379a(Bitmap bitmap, int i10, int i11, C15927i c15927i) {
        return new a(bitmap);
    }

    @Override // p477m8.InterfaceC15929k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo81380b(Bitmap bitmap, C15927i c15927i) {
        return true;
    }
}
