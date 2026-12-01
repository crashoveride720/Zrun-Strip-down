package p571q6;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import bo.InterfaceC2014e;
import com.jieli.component.audio.AudioConfig;
import java.io.FileNotFoundException;
import java.util.List;
import kotlin.jvm.internal.C15526s;
import p029b7.C1536q;
import p045c7.InterfaceC2136a;
import p490n6.C16410g0;
import p490n6.C16414i0;
import p490n6.C16416j0;
import p490n6.InterfaceC16424r;
import p508o6.C16660e;
import p508o6.C16687u;
import p508o6.EnumC16662f;
import p614rp.C18219e0;
import p765yn.C20771a0;

/* JADX INFO: renamed from: q6.h */
/* JADX INFO: loaded from: classes.dex */
public final class C17606h implements InterfaceC17610l {

    /* JADX INFO: renamed from: a */
    public final C16410g0 f90001a;

    /* JADX INFO: renamed from: b */
    public final C1536q f90002b;

    /* JADX INFO: renamed from: q6.h$a */
    public static final class a implements InterfaceC17610l.a<C16410g0> {
        @Override // p571q6.InterfaceC17610l.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC17610l mo74609a(C16410g0 c16410g0, C1536q c1536q, InterfaceC16424r interfaceC16424r) {
            if (m86011c(c16410g0)) {
                return new C17606h(c16410g0, c1536q);
            }
            return null;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m86011c(C16410g0 c16410g0) {
            return C15526s.m79938b(c16410g0.m82573c(), "content");
        }
    }

    public C17606h(C16410g0 c16410g0, C1536q c1536q) {
        this.f90001a = c16410g0;
        this.f90002b = c1536q;
    }

    @Override // p571q6.InterfaceC17610l
    /* JADX INFO: renamed from: a */
    public Object mo74608a(InterfaceC2014e<? super InterfaceC17609k> interfaceC2014e) throws FileNotFoundException {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        Uri uriM82628a = C16416j0.m82628a(this.f90001a);
        ContentResolver contentResolver = this.f90002b.m8121c().getContentResolver();
        if (m86007b(this.f90001a)) {
            assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uriM82628a, "r");
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                C17605g.m86006a("Unable to find a contact photo associated with '", uriM82628a, "'.");
                return null;
            }
        } else if (Build.VERSION.SDK_INT < 29 || !m86008c(this.f90001a)) {
            assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uriM82628a, "r");
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                C17605g.m86006a("Unable to open '", uriM82628a, "'.");
                return null;
            }
        } else {
            assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openTypedAssetFile(uriM82628a, "image/*", m86009d(), null);
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                C17605g.m86006a("Unable to find a music thumbnail associated with '", uriM82628a, "'.");
                return null;
            }
        }
        return new C17615q(C16687u.m83534a(C18219e0.m88561d(C18219e0.m88570m(assetFileDescriptorOpenAssetFileDescriptor.createInputStream())), this.f90002b.m8125g(), new C16660e(this.f90001a, assetFileDescriptorOpenAssetFileDescriptor)), contentResolver.getType(uriM82628a), EnumC16662f.DISK);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m86007b(C16410g0 c16410g0) {
        return C15526s.m79938b(c16410g0.m82571a(), "com.android.contacts") && C15526s.m79938b(C20771a0.m97545k0(C16414i0.m82607f(c16410g0)), "display_photo");
    }

    /* JADX INFO: renamed from: c */
    public final boolean m86008c(C16410g0 c16410g0) {
        List<String> listM82607f;
        int size;
        return C15526s.m79938b(c16410g0.m82571a(), "media") && (size = (listM82607f = C16414i0.m82607f(c16410g0)).size()) >= 3 && C15526s.m79938b(listM82607f.get(size + (-3)), AudioConfig.DIR_AUDIO) && C15526s.m79938b(listM82607f.get(size + (-2)), "albums");
    }

    /* JADX INFO: renamed from: d */
    public final Bundle m86009d() {
        InterfaceC2136a interfaceC2136aM9133d = this.f90002b.m8129k().m9133d();
        InterfaceC2136a.a aVar = interfaceC2136aM9133d instanceof InterfaceC2136a.a ? (InterfaceC2136a.a) interfaceC2136aM9133d : null;
        if (aVar == null) {
            return null;
        }
        int iM9123f = aVar.m9123f();
        InterfaceC2136a interfaceC2136aM9132c = this.f90002b.m8129k().m9132c();
        InterfaceC2136a.a aVar2 = interfaceC2136aM9132c instanceof InterfaceC2136a.a ? (InterfaceC2136a.a) interfaceC2136aM9132c : null;
        if (aVar2 == null) {
            return null;
        }
        int iM9123f2 = aVar2.m9123f();
        Bundle bundle = new Bundle(1);
        bundle.putParcelable("android.content.extra.SIZE", new Point(iM9123f, iM9123f2));
        return bundle;
    }
}
