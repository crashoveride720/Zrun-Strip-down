package p454l8;

import android.graphics.Bitmap;
import android.util.Log;
import com.google.gson.reflect.C10683a;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: renamed from: l8.e */
/* JADX INFO: loaded from: classes3.dex */
public class C15658e implements InterfaceC15654a {

    /* JADX INFO: renamed from: u */
    public static final String f83741u = "e";

    /* JADX INFO: renamed from: a */
    public int[] f83742a;

    /* JADX INFO: renamed from: b */
    public final int[] f83743b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC15654a.a f83744c;

    /* JADX INFO: renamed from: d */
    public ByteBuffer f83745d;

    /* JADX INFO: renamed from: e */
    public byte[] f83746e;

    /* JADX INFO: renamed from: f */
    public short[] f83747f;

    /* JADX INFO: renamed from: g */
    public byte[] f83748g;

    /* JADX INFO: renamed from: h */
    public byte[] f83749h;

    /* JADX INFO: renamed from: i */
    public byte[] f83750i;

    /* JADX INFO: renamed from: j */
    public int[] f83751j;

    /* JADX INFO: renamed from: k */
    public int f83752k;

    /* JADX INFO: renamed from: l */
    public C15656c f83753l;

    /* JADX INFO: renamed from: m */
    public Bitmap f83754m;

    /* JADX INFO: renamed from: n */
    public boolean f83755n;

    /* JADX INFO: renamed from: o */
    public int f83756o;

    /* JADX INFO: renamed from: p */
    public int f83757p;

    /* JADX INFO: renamed from: q */
    public int f83758q;

    /* JADX INFO: renamed from: r */
    public int f83759r;

    /* JADX INFO: renamed from: s */
    public Boolean f83760s;

    /* JADX INFO: renamed from: t */
    public Bitmap.Config f83761t;

    public C15658e(InterfaceC15654a.a aVar) {
        this.f83743b = new int[256];
        this.f83761t = Bitmap.Config.ARGB_8888;
        this.f83744c = aVar;
        this.f83753l = new C15656c();
    }

    @Override // p454l8.InterfaceC15654a
    /* JADX INFO: renamed from: a */
    public synchronized Bitmap mo80317a() {
        try {
            if (this.f83753l.f83726c <= 0 || this.f83752k < 0) {
                String str = f83741u;
                if (Log.isLoggable(str, 3)) {
                    Log.d(str, "Unable to decode frame, frameCount=" + this.f83753l.f83726c + ", framePointer=" + this.f83752k);
                }
                this.f83756o = 1;
            }
            int i10 = this.f83756o;
            if (i10 != 1 && i10 != 2) {
                this.f83756o = 0;
                if (this.f83746e == null) {
                    this.f83746e = this.f83744c.mo80327b(255);
                }
                C15655b c15655b = this.f83753l.f83728e.get(this.f83752k);
                int i11 = this.f83752k - 1;
                C15655b c15655b2 = i11 >= 0 ? this.f83753l.f83728e.get(i11) : null;
                int[] iArr = c15655b.f83723k;
                if (iArr == null) {
                    iArr = this.f83753l.f83724a;
                }
                this.f83742a = iArr;
                if (iArr == null) {
                    String str2 = f83741u;
                    if (Log.isLoggable(str2, 3)) {
                        Log.d(str2, "No valid color table found for frame #" + this.f83752k);
                    }
                    this.f83756o = 1;
                    return null;
                }
                if (c15655b.f83718f) {
                    System.arraycopy(iArr, 0, this.f83743b, 0, iArr.length);
                    int[] iArr2 = this.f83743b;
                    this.f83742a = iArr2;
                    iArr2[c15655b.f83720h] = 0;
                    if (c15655b.f83719g == 2 && this.f83752k == 0) {
                        this.f83760s = Boolean.TRUE;
                    }
                }
                return m80363s(c15655b, c15655b2);
            }
            String str3 = f83741u;
            if (Log.isLoggable(str3, 3)) {
                Log.d(str3, "Unable to decode frame, status=" + this.f83756o);
            }
            return null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // p454l8.InterfaceC15654a
    /* JADX INFO: renamed from: b */
    public void mo80318b() {
        this.f83752k = (this.f83752k + 1) % this.f83753l.f83726c;
    }

    @Override // p454l8.InterfaceC15654a
    /* JADX INFO: renamed from: c */
    public int mo80319c() {
        return this.f83753l.f83726c;
    }

    @Override // p454l8.InterfaceC15654a
    public void clear() {
        this.f83753l = null;
        byte[] bArr = this.f83750i;
        if (bArr != null) {
            this.f83744c.mo80330e(bArr);
        }
        int[] iArr = this.f83751j;
        if (iArr != null) {
            this.f83744c.mo80331f(iArr);
        }
        Bitmap bitmap = this.f83754m;
        if (bitmap != null) {
            this.f83744c.mo80326a(bitmap);
        }
        this.f83754m = null;
        this.f83745d = null;
        this.f83760s = null;
        byte[] bArr2 = this.f83746e;
        if (bArr2 != null) {
            this.f83744c.mo80330e(bArr2);
        }
    }

    @Override // p454l8.InterfaceC15654a
    /* JADX INFO: renamed from: d */
    public void mo80320d(Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.f83761t = config;
        } else {
            C10683a.m61657a("Unsupported format: ", config, ", must be one of ", config3, " or ", config2);
        }
    }

    @Override // p454l8.InterfaceC15654a
    /* JADX INFO: renamed from: e */
    public int mo80321e() {
        int i10 = this.f83753l.f83736m;
        if (i10 == -1) {
            return 1;
        }
        if (i10 == 0) {
            return 0;
        }
        return i10 + 1;
    }

    @Override // p454l8.InterfaceC15654a
    /* JADX INFO: renamed from: f */
    public int mo80322f() {
        int i10;
        if (this.f83753l.f83726c <= 0 || (i10 = this.f83752k) < 0) {
            return 0;
        }
        return m80358n(i10);
    }

    @Override // p454l8.InterfaceC15654a
    /* JADX INFO: renamed from: g */
    public void mo80323g() {
        this.f83752k = -1;
    }

    @Override // p454l8.InterfaceC15654a
    public ByteBuffer getData() {
        return this.f83745d;
    }

    @Override // p454l8.InterfaceC15654a
    /* JADX INFO: renamed from: h */
    public int mo80324h() {
        return this.f83752k;
    }

    @Override // p454l8.InterfaceC15654a
    /* JADX INFO: renamed from: i */
    public int mo80325i() {
        return this.f83745d.limit() + this.f83750i.length + (this.f83751j.length * 4);
    }

    /* JADX INFO: renamed from: j */
    public final int m80354j(int i10, int i11, int i12) {
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        for (int i18 = i10; i18 < this.f83757p + i10; i18++) {
            byte[] bArr = this.f83750i;
            if (i18 >= bArr.length || i18 >= i11) {
                break;
            }
            int i19 = this.f83742a[bArr[i18] & 255];
            if (i19 != 0) {
                i13 += (i19 >> 24) & 255;
                i14 += (i19 >> 16) & 255;
                i15 += (i19 >> 8) & 255;
                i16 += i19 & 255;
                i17++;
            }
        }
        int i20 = i10 + i12;
        for (int i21 = i20; i21 < this.f83757p + i20; i21++) {
            byte[] bArr2 = this.f83750i;
            if (i21 >= bArr2.length || i21 >= i11) {
                break;
            }
            int i22 = this.f83742a[bArr2[i21] & 255];
            if (i22 != 0) {
                i13 += (i22 >> 24) & 255;
                i14 += (i22 >> 16) & 255;
                i15 += (i22 >> 8) & 255;
                i16 += i22 & 255;
                i17++;
            }
        }
        if (i17 == 0) {
            return 0;
        }
        return ((i13 / i17) << 24) | ((i14 / i17) << 16) | ((i15 / i17) << 8) | (i16 / i17);
    }

    /* JADX INFO: renamed from: k */
    public final void m80355k(C15655b c15655b) {
        int i10;
        int i11;
        int i12;
        int i13;
        int[] iArr = this.f83751j;
        int i14 = c15655b.f83716d;
        int i15 = this.f83757p;
        int i16 = i14 / i15;
        int i17 = c15655b.f83714b / i15;
        int i18 = c15655b.f83715c / i15;
        int i19 = c15655b.f83713a / i15;
        boolean z10 = this.f83752k == 0;
        int i20 = this.f83759r;
        int i21 = this.f83758q;
        byte[] bArr = this.f83750i;
        int[] iArr2 = this.f83742a;
        Boolean bool = this.f83760s;
        int i22 = 8;
        int i23 = 0;
        int i24 = 0;
        int i25 = 1;
        while (i24 < i16) {
            int[] iArr3 = iArr;
            if (c15655b.f83717e) {
                if (i23 >= i16) {
                    int i26 = i25 + 1;
                    i10 = i16;
                    if (i26 == 2) {
                        i25 = i26;
                        i23 = 4;
                    } else if (i26 == 3) {
                        i25 = i26;
                        i22 = 4;
                        i23 = 2;
                    } else if (i26 != 4) {
                        i25 = i26;
                    } else {
                        i25 = i26;
                        i23 = 1;
                        i22 = 2;
                    }
                } else {
                    i10 = i16;
                }
                i11 = i23 + i22;
            } else {
                i10 = i16;
                i11 = i23;
                i23 = i24;
            }
            int i27 = i23 + i17;
            boolean z11 = i15 == 1;
            if (i27 < i21) {
                int i28 = i27 * i20;
                int i29 = i28 + i19;
                int i30 = i29 + i18;
                int i31 = i28 + i20;
                if (i31 < i30) {
                    i30 = i31;
                }
                i12 = i11;
                int i32 = i24 * i15 * c15655b.f83715c;
                if (z11) {
                    int i33 = i29;
                    while (i33 < i30) {
                        int i34 = i33;
                        int i35 = iArr2[bArr[i32] & 255];
                        if (i35 != 0) {
                            iArr3[i34] = i35;
                        } else if (z10 && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i32 += i15;
                        i33 = i34 + 1;
                    }
                } else {
                    int i36 = ((i30 - i29) * i15) + i32;
                    i13 = i15;
                    int i37 = i29;
                    while (i37 < i30) {
                        int i38 = i30;
                        int iM80354j = m80354j(i32, i36, c15655b.f83715c);
                        if (iM80354j != 0) {
                            iArr3[i37] = iM80354j;
                        } else if (z10 && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i32 += i13;
                        i37++;
                        i30 = i38;
                    }
                }
                i24++;
                i15 = i13;
                iArr = iArr3;
                i16 = i10;
                i23 = i12;
            } else {
                i12 = i11;
            }
            i13 = i15;
            i24++;
            i15 = i13;
            iArr = iArr3;
            i16 = i10;
            i23 = i12;
        }
        if (this.f83760s == null) {
            this.f83760s = Boolean.valueOf(bool == null ? false : bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m80356l(C15655b c15655b) {
        C15655b c15655b2 = c15655b;
        int[] iArr = this.f83751j;
        int i10 = c15655b2.f83716d;
        int i11 = c15655b2.f83714b;
        int i12 = c15655b2.f83715c;
        int i13 = c15655b2.f83713a;
        boolean z10 = this.f83752k == 0;
        int i14 = this.f83759r;
        byte[] bArr = this.f83750i;
        int[] iArr2 = this.f83742a;
        int i15 = 0;
        byte b10 = -1;
        while (i15 < i10) {
            int i16 = (i15 + i11) * i14;
            int i17 = i16 + i13;
            int i18 = i17 + i12;
            int i19 = i16 + i14;
            if (i19 < i18) {
                i18 = i19;
            }
            int i20 = c15655b2.f83715c * i15;
            int i21 = i17;
            while (i21 < i18) {
                byte b11 = bArr[i20];
                int[] iArr3 = iArr;
                int i22 = b11 & 255;
                if (i22 != b10) {
                    int i23 = iArr2[i22];
                    if (i23 != 0) {
                        iArr3[i21] = i23;
                    } else {
                        b10 = b11;
                    }
                }
                i20++;
                i21++;
                iArr = iArr3;
            }
            i15++;
            c15655b2 = c15655b;
        }
        Boolean bool = this.f83760s;
        this.f83760s = Boolean.valueOf((bool != null && bool.booleanValue()) || (this.f83760s == null && z10 && b10 != -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v15, types: [short] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX INFO: renamed from: m */
    public final void m80357m(C15655b c15655b) {
        int i10;
        int i11;
        short s10;
        C15658e c15658e = this;
        if (c15655b != null) {
            c15658e.f83745d.position(c15655b.f83722j);
        }
        if (c15655b == null) {
            C15656c c15656c = c15658e.f83753l;
            i10 = c15656c.f83729f;
            i11 = c15656c.f83730g;
        } else {
            i10 = c15655b.f83715c;
            i11 = c15655b.f83716d;
        }
        int i12 = i10 * i11;
        byte[] bArr = c15658e.f83750i;
        if (bArr == null || bArr.length < i12) {
            c15658e.f83750i = c15658e.f83744c.mo80327b(i12);
        }
        byte[] bArr2 = c15658e.f83750i;
        if (c15658e.f83747f == null) {
            c15658e.f83747f = new short[4096];
        }
        short[] sArr = c15658e.f83747f;
        if (c15658e.f83748g == null) {
            c15658e.f83748g = new byte[4096];
        }
        byte[] bArr3 = c15658e.f83748g;
        if (c15658e.f83749h == null) {
            c15658e.f83749h = new byte[4097];
        }
        byte[] bArr4 = c15658e.f83749h;
        int iM80361q = c15658e.m80361q();
        int i13 = 1 << iM80361q;
        int i14 = i13 + 1;
        int i15 = i13 + 2;
        int i16 = iM80361q + 1;
        int i17 = (1 << i16) - 1;
        byte b10 = 0;
        for (int i18 = 0; i18 < i13; i18++) {
            sArr[i18] = 0;
            bArr3[i18] = (byte) i18;
        }
        byte[] bArr5 = c15658e.f83746e;
        int i19 = i16;
        int i20 = i15;
        int i21 = i17;
        int i22 = 0;
        int iM80360p = 0;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        int i28 = 0;
        int i29 = -1;
        while (i22 < i12) {
            if (iM80360p == 0) {
                iM80360p = c15658e.m80360p();
                if (iM80360p <= 0) {
                    c15658e.f83756o = 3;
                    break;
                }
                i23 = b10;
            }
            i25 += (bArr5[i23] & 255) << i24;
            i23++;
            iM80360p--;
            int i30 = i24 + 8;
            i20 = i20;
            int i31 = i19;
            int i32 = i29;
            short[] sArr2 = sArr;
            int i33 = i27;
            while (true) {
                bArr3 = bArr3;
                if (i30 < i31) {
                    i27 = i33;
                    break;
                }
                int i34 = i25 & i21;
                i25 >>= i31;
                i30 -= i31;
                if (i34 == i13) {
                    i31 = i16;
                    i20 = i15;
                    i21 = i17;
                    i32 = -1;
                } else {
                    if (i34 == i14) {
                        i27 = i33;
                        break;
                    }
                    byte[] bArr6 = bArr4;
                    if (i32 == -1) {
                        bArr2[i26] = bArr3[i34];
                        i26++;
                        i22++;
                        i32 = i34;
                        i33 = i32;
                        bArr4 = bArr6;
                    } else {
                        if (i34 >= i20) {
                            bArr6[i28] = (byte) i33;
                            i28++;
                            s10 = i32;
                        } else {
                            s10 = i34;
                        }
                        while (s10 >= i13) {
                            bArr6[i28] = bArr3[s10];
                            i28++;
                            s10 = sArr2[s10];
                        }
                        int i35 = bArr3[s10] & 255;
                        byte b11 = (byte) i35;
                        bArr2[i26] = b11;
                        while (true) {
                            i26++;
                            i22++;
                            if (i28 <= 0) {
                                break;
                            }
                            i28--;
                            bArr2[i26] = bArr6[i28];
                        }
                        if (i20 < 4096) {
                            sArr2[i20] = (short) i32;
                            bArr3[i20] = b11;
                            i20++;
                            if ((i20 & i21) == 0 && i20 < 4096) {
                                i31++;
                                i21 += i20;
                            }
                        }
                        i32 = i34;
                        bArr4 = bArr6;
                        i33 = i35;
                    }
                }
            }
            i24 = i30;
            sArr = sArr2;
            bArr3 = bArr3;
            b10 = 0;
            i29 = i32;
            i19 = i31;
            c15658e = this;
        }
        Arrays.fill(bArr2, i26, i12, b10);
    }

    /* JADX INFO: renamed from: n */
    public int m80358n(int i10) {
        if (i10 < 0) {
            return -1;
        }
        C15656c c15656c = this.f83753l;
        if (i10 < c15656c.f83726c) {
            return c15656c.f83728e.get(i10).f83721i;
        }
        return -1;
    }

    /* JADX INFO: renamed from: o */
    public final Bitmap m80359o() {
        Boolean bool = this.f83760s;
        Bitmap bitmapMo80328c = this.f83744c.mo80328c(this.f83759r, this.f83758q, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.f83761t);
        bitmapMo80328c.setHasAlpha(true);
        return bitmapMo80328c;
    }

    /* JADX INFO: renamed from: p */
    public final int m80360p() {
        int iM80361q = m80361q();
        if (iM80361q <= 0) {
            return iM80361q;
        }
        ByteBuffer byteBuffer = this.f83745d;
        byteBuffer.get(this.f83746e, 0, Math.min(iM80361q, byteBuffer.remaining()));
        return iM80361q;
    }

    /* JADX INFO: renamed from: q */
    public final int m80361q() {
        return this.f83745d.get() & 255;
    }

    /* JADX INFO: renamed from: r */
    public synchronized void m80362r(C15656c c15656c, ByteBuffer byteBuffer, int i10) {
        try {
            if (i10 <= 0) {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i10);
            }
            int iHighestOneBit = Integer.highestOneBit(i10);
            this.f83756o = 0;
            this.f83753l = c15656c;
            this.f83752k = -1;
            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            this.f83745d = byteBufferAsReadOnlyBuffer;
            byteBufferAsReadOnlyBuffer.position(0);
            this.f83745d.order(ByteOrder.LITTLE_ENDIAN);
            this.f83755n = false;
            Iterator<C15655b> it = c15656c.f83728e.iterator();
            while (it.hasNext()) {
                if (it.next().f83719g == 3) {
                    this.f83755n = true;
                    break;
                }
            }
            this.f83757p = iHighestOneBit;
            int i11 = c15656c.f83729f;
            this.f83759r = i11 / iHighestOneBit;
            int i12 = c15656c.f83730g;
            this.f83758q = i12 / iHighestOneBit;
            this.f83750i = this.f83744c.mo80327b(i11 * i12);
            this.f83751j = this.f83744c.mo80329d(this.f83759r * this.f83758q);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: s */
    public final Bitmap m80363s(C15655b c15655b, C15655b c15655b2) {
        int i10;
        int i11;
        Bitmap bitmap;
        int[] iArr = this.f83751j;
        int i12 = 0;
        if (c15655b2 == null) {
            Bitmap bitmap2 = this.f83754m;
            if (bitmap2 != null) {
                this.f83744c.mo80326a(bitmap2);
            }
            this.f83754m = null;
            Arrays.fill(iArr, 0);
        }
        if (c15655b2 != null && c15655b2.f83719g == 3 && this.f83754m == null) {
            Arrays.fill(iArr, 0);
        }
        if (c15655b2 != null && (i11 = c15655b2.f83719g) > 0) {
            if (i11 == 2) {
                if (!c15655b.f83718f) {
                    C15656c c15656c = this.f83753l;
                    int i13 = c15656c.f83735l;
                    if (c15655b.f83723k == null || c15656c.f83733j != c15655b.f83720h) {
                        i12 = i13;
                    }
                }
                int i14 = c15655b2.f83716d;
                int i15 = this.f83757p;
                int i16 = i14 / i15;
                int i17 = c15655b2.f83714b / i15;
                int i18 = c15655b2.f83715c / i15;
                int i19 = c15655b2.f83713a / i15;
                int i20 = this.f83759r;
                int i21 = (i17 * i20) + i19;
                int i22 = (i16 * i20) + i21;
                while (i21 < i22) {
                    int i23 = i21 + i18;
                    for (int i24 = i21; i24 < i23; i24++) {
                        iArr[i24] = i12;
                    }
                    i21 += this.f83759r;
                }
            } else if (i11 == 3 && (bitmap = this.f83754m) != null) {
                int i25 = this.f83759r;
                bitmap.getPixels(iArr, 0, i25, 0, 0, i25, this.f83758q);
            }
        }
        m80357m(c15655b);
        if (c15655b.f83717e || this.f83757p != 1) {
            m80355k(c15655b);
        } else {
            m80356l(c15655b);
        }
        if (this.f83755n && ((i10 = c15655b.f83719g) == 0 || i10 == 1)) {
            if (this.f83754m == null) {
                this.f83754m = m80359o();
            }
            Bitmap bitmap3 = this.f83754m;
            int i26 = this.f83759r;
            bitmap3.setPixels(iArr, 0, i26, 0, 0, i26, this.f83758q);
        }
        Bitmap bitmapM80359o = m80359o();
        int i27 = this.f83759r;
        bitmapM80359o.setPixels(iArr, 0, i27, 0, 0, i27, this.f83758q);
        return bitmapM80359o;
    }

    public C15658e(InterfaceC15654a.a aVar, C15656c c15656c, ByteBuffer byteBuffer, int i10) {
        this(aVar);
        m80362r(c15656c, byteBuffer, i10);
    }
}
