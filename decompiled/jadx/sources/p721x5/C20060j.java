package p721x5;

import androidx.webkit.ProfileStore;
import java.lang.reflect.InvocationHandler;
import java.util.List;
import org.chromium.support_lib_boundary.ProfileBoundaryInterface;
import org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface;
import p667up.C19142a;
import p695w5.InterfaceC19661b;

/* JADX INFO: renamed from: x5.j */
/* JADX INFO: loaded from: classes.dex */
public class C20060j implements ProfileStore {

    /* JADX INFO: renamed from: b */
    public static ProfileStore f99550b;

    /* JADX INFO: renamed from: a */
    public final ProfileStoreBoundaryInterface f99551a;

    public C20060j(ProfileStoreBoundaryInterface profileStoreBoundaryInterface) {
        this.f99551a = profileStoreBoundaryInterface;
    }

    public static ProfileStore getInstance() {
        if (f99550b == null) {
            f99550b = new C20060j(C20067q.m95177c().getProfileStore());
        }
        return f99550b;
    }

    @Override // androidx.webkit.ProfileStore
    public boolean deleteProfile(String str) throws IllegalStateException {
        if (C20066p.f99590c0.mo95162c()) {
            return this.f99551a.deleteProfile(str);
        }
        throw C20066p.m95172a();
    }

    @Override // androidx.webkit.ProfileStore
    public List<String> getAllProfileNames() {
        if (C20066p.f99590c0.mo95162c()) {
            return this.f99551a.getAllProfileNames();
        }
        throw C20066p.m95172a();
    }

    @Override // androidx.webkit.ProfileStore
    public InterfaceC19661b getOrCreateProfile(String str) {
        if (C20066p.f99590c0.mo95162c()) {
            return new C20059i((ProfileBoundaryInterface) C19142a.m92620a(ProfileBoundaryInterface.class, this.f99551a.getOrCreateProfile(str)));
        }
        throw C20066p.m95172a();
    }

    @Override // androidx.webkit.ProfileStore
    public InterfaceC19661b getProfile(String str) {
        if (!C20066p.f99590c0.mo95162c()) {
            throw C20066p.m95172a();
        }
        InvocationHandler profile = this.f99551a.getProfile(str);
        if (profile != null) {
            return new C20059i((ProfileBoundaryInterface) C19142a.m92620a(ProfileBoundaryInterface.class, profile));
        }
        return null;
    }
}
