package qgrapx;

import android.app.Activity;
import android.app.PictureInPictureParams;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Rational;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.core.view.GravityCompat;
import androidx.media3.common.C;
import androidx.media3.common.MediaItem;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DefaultDataSource;
import androidx.media3.datasource.DefaultHttpDataSource;
import androidx.media3.exoplayer.DefaultRenderersFactory;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.Renderer;
import androidx.media3.exoplayer.dash.DashMediaSource;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager;
import androidx.media3.exoplayer.drm.DrmSessionManager;
import androidx.media3.exoplayer.drm.DrmSessionManagerProvider;
import androidx.media3.exoplayer.drm.FrameworkMediaDrm;
import androidx.media3.exoplayer.drm.LocalMediaDrmCallback;
import androidx.media3.exoplayer.hls.HlsMediaSource;
import androidx.media3.exoplayer.smoothstreaming.SsMediaSource;
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import androidx.media3.ui.PlayerView;
import com.careerwillapp.ABhi.R;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: renamed from: qgrapx.ۦۜۘ, reason: contains not printable characters */
/* JADX INFO: compiled from: Media3Helper.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0150 {

    /* JADX INFO: renamed from: ۥۡۡۥ, reason: contains not printable characters */
    private PictureInPictureParams.Builder f699;

    /* JADX INFO: renamed from: ۥۡۢۥ, reason: contains not printable characters */
    private View f700;

    /* JADX INFO: renamed from: ۦۤۗۥ, reason: contains not printable characters */
    private DefaultRenderersFactory f702;

    /* JADX INFO: renamed from: ۦۤۡ, reason: contains not printable characters */
    private Context f703;

    /* JADX INFO: renamed from: ۦۤۥۥ, reason: contains not printable characters */
    private int f704;

    /* JADX INFO: renamed from: ۦ۫ۥ, reason: contains not printable characters */
    private String f705;

    /* JADX INFO: renamed from: ۦ۫ۦ, reason: contains not printable characters */
    private String f706;

    /* JADX INFO: renamed from: ۦ۫ۧ, reason: contains not printable characters */
    private String f707;

    /* JADX INFO: renamed from: ۦ۫ۨ, reason: contains not printable characters */
    private String f708;

    /* JADX INFO: renamed from: ۦ۫۫, reason: contains not printable characters */
    private String f709;

    /* JADX INFO: renamed from: ۦ۬ۘ, reason: contains not printable characters */
    private PlayerView f713;

    /* JADX INFO: renamed from: ۦ۬ۚ, reason: contains not printable characters */
    private ExoPlayer f715;

    /* JADX INFO: renamed from: ۦ۬ۛ, reason: contains not printable characters */
    private C0341 f716;

    /* JADX INFO: renamed from: ۦ۬ۜ, reason: contains not printable characters */
    private DefaultTrackSelector f717;

    /* JADX INFO: renamed from: ۦ۬ۦ, reason: contains not printable characters */
    private int f718;

    /* JADX INFO: renamed from: ۦ۬ۧ, reason: contains not printable characters */
    private ViewGroup.LayoutParams f719;

    /* JADX INFO: renamed from: ۦ۬ۨ, reason: contains not printable characters */
    private ViewGroup f720;

    /* JADX INFO: renamed from: ۦ۬۫, reason: contains not printable characters */
    private TrackSelectionParameters f721;

    /* JADX INFO: renamed from: ۦ۬۬, reason: contains not printable characters */
    private TextView f722;

    /* JADX INFO: renamed from: ۦ۬ۙ, reason: contains not printable characters */
    private final String[] f714 = {C0343.m2530("ZXp0GEA="), C0343.m2530("ZXpzVQ=="), C0343.m2530("ZXpxGEA="), C0343.m2530("Gzs0QFk5"), C0343.m2530("ZHp0GEA="), C0343.m2530("ZHpzVQ=="), C0343.m2530("ZHpxGEA="), C0343.m2530("Z3p2VQ=="), C0343.m2530("Z3p0GEA="), C0343.m2530("Z3pzVQ=="), C0343.m2530("Z3pxGEA="), C0343.m2530("Znp2VQ=="), C0343.m2530("Znp0GEA="), C0343.m2530("ZnpzVQ=="), C0343.m2530("ZnpxGEA="), C0343.m2530("YXp2VQ==")};

    /* JADX INFO: renamed from: ۦ۬ۖ, reason: contains not printable characters */
    private final float[] f711 = {0.25f, 0.5f, 0.75f, 1.0f, 1.25f, 1.5f, 1.75f, 2.0f, 2.25f, 2.5f, 2.75f, 3.0f, 3.25f, 3.5f, 3.75f, 4.0f};

    /* JADX INFO: renamed from: ۦ۬ۗ, reason: contains not printable characters */
    private int f712 = 3;

    /* JADX INFO: renamed from: ۦ۫۬, reason: contains not printable characters */
    private Map<String, String> f710 = new HashMap();

    /* JADX INFO: renamed from: ۥۨۥ, reason: contains not printable characters */
    private boolean f701 = true;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public static /* synthetic */ DrmSessionManager m2290(DefaultDrmSessionManager defaultDrmSessionManager, MediaItem mediaItem) {
        return defaultDrmSessionManager;
    }

    public void onStart() {
    }

    public C0150(Context context, PlayerView playerView) {
        this.f703 = context;
        this.f713 = playerView;
        m2336(true);
        m2325(C0343.m2530("GDs8RFQ5NWkYFmV0bnpROzApWkt1GhINCWV6dhYYAj0oGwxudD4bDHx0B11IOTERSFoePTICDWZjaB4OdXwNZWwYGGoNVDw/Iw1/MDctQhF1Fy5fVzgxaRQJe2RoGQxiZmgcCmF0FUxeNCYvAg1mY2geDg=="));
        m2315();
    }

    /* JADX INFO: renamed from: ۥۡ۬ۥ, reason: contains not printable characters */
    public void m2322(String str) {
        if (this.f713 == null || this.f722 == null || TextUtils.isEmpty(str)) {
            this.f722.setVisibility(8);
        } else {
            this.f722.setVisibility(0);
            this.f722.setText(str);
        }
    }

    /* JADX INFO: renamed from: ۦۖ۠, reason: contains not printable characters */
    public void m2324(String str) {
        this.f709 = str;
    }

    /* JADX INFO: renamed from: ۦۖ۬, reason: contains not printable characters */
    private void m2315() {
        ((Activity) this.f703).getWindow().getDecorView().setSystemUiVisibility(4102);
        this.f717 = new DefaultTrackSelector(this.f703);
        this.f702 = new DefaultRenderersFactory(this.f703).setEnableDecoderFallback(true).forceEnableMediaCodecAsynchronousQueueing();
        this.f721 = new TrackSelectionParameters.Builder(this.f703).build();
        ExoPlayer exoPlayerBuild = new ExoPlayer.Builder(this.f703).setTrackSelector(this.f717).build();
        this.f715 = exoPlayerBuild;
        this.f713.setPlayer(exoPlayerBuild);
        this.f716 = new C0341(this.f703, this.f713, this.f715, this.f717);
        this.f713.setOnTouchListener(new ViewOnTouchListenerC0151(this));
        this.f713.setRepeatToggleModes(2);
        this.f713.setShowSubtitleButton(false);
        this.f713.setShowVrButton(false);
        m2309();
        C0025.m2153(12.0f);
        C0025.m2153(0.0f);
        FrameLayout frameLayout = (FrameLayout) this.f713.findViewById(R.id.exo_controls_background);
        LinearLayout linearLayout = new LinearLayout(this.f703);
        linearLayout.setOrientation(0);
        linearLayout.setBackgroundResource(R.color.ui_controls_background);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        linearLayout.setPadding(C0025.m2153(8.0f), C0025.m2154(this.f703), C0025.m2153(8.0f), C0025.m2153(8.0f));
        frameLayout.addView(linearLayout);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(C0025.m2153(35.0f), C0025.m2153(35.0f));
        ImageView imageView = new ImageView(this.f703);
        int iM2153 = C0025.m2153(4.0f);
        imageView.setPadding(iM2153, iM2153, iM2153, iM2153);
        imageView.setImageResource(R.drawable.ic_ab_back);
        linearLayout.addView(imageView, layoutParams);
        imageView.setOnClickListener(new ViewOnClickListenerC0149(this));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, C0025.m2153(35.0f));
        layoutParams2.weight = 1.0f;
        TextView textView = new TextView(this.f703);
        this.f722 = textView;
        textView.setTextColor(-1);
        this.f722.setPadding(C0025.m2153(12.0f), 0, C0025.m2153(12.0f), 0);
        this.f722.setTextSize(2, 18.0f);
        this.f722.setVisibility(8);
        this.f722.setMaxLines(1);
        this.f722.setEllipsize(TextUtils.TruncateAt.END);
        this.f722.setTextDirection(5);
        this.f722.setGravity(16);
        linearLayout.addView(this.f722, layoutParams2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(C0025.m2153(35.0f), C0025.m2153(35.0f));
        ImageView imageView2 = new ImageView(this.f703);
        int iM2154 = C0025.m2153(4.0f);
        imageView2.setPadding(iM2154, iM2154, iM2154, iM2154);
        imageView2.setImageResource(R.drawable.media_download);
        linearLayout.addView(imageView2, layoutParams3);
        imageView2.setOnClickListener(new ViewOnClickListenerC0154(this));
        imageView2.setVisibility(0);
        ImageButton imageButton = (ImageButton) this.f713.findViewById(R.id.exo_track);
        imageButton.setImageResource(R.drawable.menu_quality_hd);
        imageButton.setOnClickListener(new ViewOnClickListenerC0152(this));
        ImageButton imageButton2 = (ImageButton) this.f713.findViewById(R.id.exo_settings);
        imageButton2.setImageResource(R.drawable.menu_settings);
        imageButton2.setOnClickListener(new ViewOnClickListenerC0153(this));
        ImageButton imageButton3 = (ImageButton) this.f713.findViewById(R.id.exo_pip);
        imageButton3.setImageResource(R.drawable.ic_flip_to_front_white);
        imageButton3.setOnClickListener(new ViewOnClickListenerC0033(this));
        if (Build.VERSION.SDK_INT >= 26) {
            this.f699 = new PictureInPictureParams.Builder();
        } else {
            imageButton3.setVisibility(8);
        }
        ImageButton imageButton4 = (ImageButton) this.f713.findViewById(R.id.exo_mute);
        imageButton4.setImageResource(R.drawable.ic_volume_down_white);
        imageButton4.setOnClickListener(new ViewOnClickListenerC0259(this, imageButton4));
        imageButton4.setVisibility(8);
        ImageButton imageButton5 = (ImageButton) this.f713.findViewById(R.id.exo_resize);
        imageButton5.setImageResource(R.drawable.ic_aspect_ratio_24dp);
        imageButton5.setOnClickListener(new ViewOnClickListenerC0032(this));
    }

    /* JADX INFO: renamed from: ۦۢۥ, reason: contains not printable characters */
    public void m2336(boolean z) {
        if (z) {
            ((Activity) this.f703).getWindow().addFlags(128);
        } else {
            ((Activity) this.f703).getWindow().clearFlags(128);
        }
    }

    /* JADX INFO: renamed from: ۦۖۢ, reason: contains not printable characters */
    public void m2326() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f699.setAspectRatio(new Rational(16, 9));
            ((Activity) this.f703).enterPictureInPictureMode(this.f699.build());
        }
    }

    /* JADX INFO: renamed from: ۥۡ۬ۥ, reason: contains not printable characters */
    private boolean m2300() {
        if (Build.VERSION.SDK_INT >= 24) {
            return ((Activity) this.f703).isInPictureInPictureMode();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۦۖ۫, reason: contains not printable characters */
    public void m2333(boolean z) {
        this.f701 = z;
        if (!z) {
            this.f713.hideController();
        } else {
            this.f713.showController();
        }
    }

    /* JADX INFO: renamed from: ۦۖ۠, reason: contains not printable characters */
    public void m2323() {
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(this.f703);
        materialAlertDialogBuilder.setTitle((CharSequence) C0343.m2530("BjEqSFshdBZBWSw2J05TdQc2SF0x"));
        materialAlertDialogBuilder.setSingleChoiceItems((CharSequence[]) this.f714, this.f712, new DialogInterface.OnClickListener() { // from class: qgrapx.ۦۜۘ$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.m2293(dialogInterface, i);
            }
        });
        materialAlertDialogBuilder.setNegativeButton((CharSequence) C0343.m2530("FjgpXl0="), new DialogInterface.OnClickListener() { // from class: qgrapx.ۦۜۘ$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        materialAlertDialogBuilder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public /* synthetic */ void m2293(DialogInterface dialogInterface, int i) {
        this.f712 = i;
        m2318(this.f711[i]);
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ۦۢۥ, reason: contains not printable characters */
    public void m2318(float f) {
        ExoPlayer exoPlayer = this.f715;
        if (exoPlayer != null) {
            exoPlayer.setPlaybackSpeed(f);
            Toast.makeText(this.f703, C0343.m2530("BiQjSFxvdA==") + f + C0343.m2530("LQ=="), 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ۦۖۡ, reason: contains not printable characters */
    public void m2307() {
        if (this.f715.isPlaying()) {
            this.f715.pause();
        } else {
            this.f715.play();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ۦۖۦ, reason: contains not printable characters */
    public void m2310() {
        this.f715.seekTo(Math.max(0L, this.f715.getCurrentPosition() - Renderer.DEFAULT_DURATION_TO_PROGRESS_US));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ۦۖۧ, reason: contains not printable characters */
    public void m2311() {
        this.f715.seekTo(Math.min(this.f715.getDuration(), this.f715.getCurrentPosition() + Renderer.DEFAULT_DURATION_TO_PROGRESS_US));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public void m2292(float f, float f2, String str, boolean z) {
        final FrameLayout frameLayout = new FrameLayout(this.f703);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        int i = this.f703.getResources().getDisplayMetrics().widthPixels;
        int i2 = this.f703.getResources().getDisplayMetrics().heightPixels;
        View view = new View(this.f703);
        int i3 = i / 2;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i3, i2);
        FrameLayout frameLayout2 = new FrameLayout(this.f703);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i3, i2 / 2);
        layoutParams2.gravity = 16;
        if (z) {
            layoutParams.gravity = GravityCompat.START;
            view.setBackground(ContextCompat.getDrawable(this.f703, R.drawable.left_half_screen_effect));
            layoutParams2.gravity = 8388627;
        } else {
            layoutParams.gravity = GravityCompat.END;
            view.setBackground(ContextCompat.getDrawable(this.f703, R.drawable.right_half_screen_effect));
            layoutParams2.gravity = 8388629;
        }
        view.setLayoutParams(layoutParams);
        TextView textView = new TextView(this.f703);
        textView.setText(str);
        textView.setTextSize(22.0f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 17;
        frameLayout2.addView(textView, layoutParams3);
        frameLayout.addView(view);
        frameLayout.addView(frameLayout2, layoutParams2);
        this.f713.addView(frameLayout);
        frameLayout.setAlpha(0.7f);
        frameLayout.animate().alpha(0.0f).setDuration(600L).withEndAction(new Runnable() { // from class: qgrapx.ۦۜۘ$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m2294(frameLayout);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public /* synthetic */ void m2294(FrameLayout frameLayout) {
        this.f713.removeView(frameLayout);
    }

    /* JADX INFO: renamed from: ۦۖۨ, reason: contains not printable characters */
    public void m2332(boolean z) {
        ExoPlayer exoPlayer = this.f715;
        if (exoPlayer != null) {
            exoPlayer.setVolume(z ? 0.0f : 1.0f);
        }
    }

    /* JADX INFO: renamed from: ۦۖۡ, reason: contains not printable characters */
    public void m2325(String str) {
        this.f707 = str;
    }

    /* JADX INFO: renamed from: ۦۖۦ, reason: contains not printable characters */
    public void m2330(String str) {
        this.f708 = str;
    }

    /* JADX INFO: renamed from: ۦۖۧ, reason: contains not printable characters */
    public void m2331(String str) {
        this.f705 = str;
    }

    /* JADX INFO: renamed from: ۦۖۤ, reason: contains not printable characters */
    public void m2327(String str) {
        this.f706 = str;
    }

    /* JADX INFO: renamed from: ۦۖۥ, reason: contains not printable characters */
    public void m2329(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        this.f710 = m2306(str);
    }

    /* JADX INFO: renamed from: ۦۖۤ, reason: contains not printable characters */
    private void m2309() {
        this.f713.setFullscreenButtonClickListener(new C0257(this));
    }

    /* JADX INFO: renamed from: ۦۖۥ, reason: contains not printable characters */
    public void m2328() {
        if (this.f700 != null) {
            ((FrameLayout) ((Activity) this.f703).getWindow().getDecorView()).removeView(this.f700);
            ViewGroup viewGroup = this.f720;
            if (viewGroup != null) {
                viewGroup.addView(this.f713, this.f718, this.f719);
            }
            this.f700 = null;
            ((Activity) this.f703).getWindow().getDecorView().setSystemUiVisibility(this.f704);
            ((Activity) this.f703).setRequestedOrientation(1);
        }
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public void m2321(View view) {
        if (this.f700 != null) {
            m2328();
            return;
        }
        this.f700 = view;
        this.f704 = ((Activity) this.f703).getWindow().getDecorView().getSystemUiVisibility();
        ViewGroup viewGroup = (ViewGroup) this.f713.getParent();
        this.f720 = viewGroup;
        this.f718 = viewGroup.indexOfChild(this.f713);
        this.f719 = this.f713.getLayoutParams();
        this.f720.removeView(this.f713);
        ((FrameLayout) ((Activity) this.f703).getWindow().getDecorView()).addView(this.f700, new FrameLayout.LayoutParams(-1, -1));
        ((Activity) this.f703).getWindow().getDecorView().setSystemUiVisibility(4102);
        ((Activity) this.f703).setRequestedOrientation(0);
    }

    /* JADX INFO: renamed from: ۦۢۥ, reason: contains not printable characters */
    public void m2335(String str, String str2, String str3, String str4) {
        Uri uri = Uri.parse(str);
        this.f715.setMediaSource(m2291(str4, new MediaItem.Builder().setUri(uri).setDrmConfiguration(new MediaItem.DrmConfiguration.Builder(m2304(str3)).setLicenseUri(str2).build()).build(), m2303()));
        this.f715.prepare();
        this.f715.play();
    }

    /* JADX INFO: renamed from: ۦۢۥ, reason: contains not printable characters */
    public void m2334(String str, String str2, String str3) {
        if (!str2.contains(C0343.m2530("bw==")) || str2.contains(C0343.m2530("PSAyXQJ6ew==")) || str2.contains(C0343.m2530("PSAyXUtve2k="))) {
            return;
        }
        if (str.contains(C0343.m2530("KQ=="))) {
            str = str.split(C0343.m2530("CSg="))[0];
        }
        String[] strArrSplit = str2.split(C0343.m2530("bw=="));
        String str4 = strArrSplit[0];
        String str5 = C0343.m2530("LnYtSEEmdnx2Q3c/MlQab3YpTkx3eGRGGm92") + Base64.encodeToString(m2302(strArrSplit[1]), 11) + C0343.m2530("d3hkRlExdnwP") + Base64.encodeToString(m2302(str4), 11) + C0343.m2530("dykbARohLTZIGm92MkhVJTs0TEosdjs=");
        MediaItem mediaItemBuild = new MediaItem.Builder().setUri(str).setMimeType(C0343.m2530("NCQ2QVE2NTJEVzt7IkxLPX8+QFQ=")).build();
        final DefaultDrmSessionManager defaultDrmSessionManagerBuild = new DefaultDrmSessionManager.Builder().setPlayClearSamplesWithoutKeys(true).setMultiSession(false).setKeyRequestParameters(new HashMap()).setUuidAndExoMediaDrmProvider(C.CLEARKEY_UUID, FrameworkMediaDrm.DEFAULT_PROVIDER).build(new LocalMediaDrmCallback(str5.getBytes()));
        DefaultMediaSourceFactory drmSessionManagerProvider = new DefaultMediaSourceFactory(m2303()).setDrmSessionManagerProvider(new DrmSessionManagerProvider() { // from class: qgrapx.ۦۜۘ$$ExternalSyntheticLambda3
            @Override // androidx.media3.exoplayer.drm.DrmSessionManagerProvider
            public final DrmSessionManager get(MediaItem mediaItem) {
                return C0150.m2290(defaultDrmSessionManagerBuild, mediaItem);
            }
        });
        this.f702 = new DefaultRenderersFactory(this.f703).setEnableDecoderFallback(true).forceEnableMediaCodecAsynchronousQueueing();
        ExoPlayer exoPlayerBuild = new ExoPlayer.Builder(this.f703, this.f702).setTrackSelector(this.f717).setMediaSourceFactory(drmSessionManagerProvider).setSeekForwardIncrementMs(Renderer.DEFAULT_DURATION_TO_PROGRESS_US).setSeekBackIncrementMs(Renderer.DEFAULT_DURATION_TO_PROGRESS_US).build();
        this.f715 = exoPlayerBuild;
        exoPlayerBuild.setTrackSelectionParameters(this.f721);
        this.f713.setPlayer(this.f715);
        this.f715.setMediaItem(mediaItemBuild);
        this.f715.prepare();
        this.f715.play();
    }

    /* JADX INFO: renamed from: ۦۖۚ, reason: contains not printable characters */
    private UUID m2304(String str) {
        String lowerCase = str.toLowerCase();
        int iHashCode = lowerCase.hashCode();
        if (iHashCode != -1860423953) {
            if (iHashCode != -1400551171) {
                if (iHashCode == 790309106 && lowerCase.equals(C0343.m2530("NjgjTEo+MT8="))) {
                    return C.CLEARKEY_UUID;
                }
            } else if (lowerCase.equals(C0343.m2530("Ij0iSE48OiM="))) {
                return C.WIDEVINE_UUID;
            }
        } else if (lowerCase.equals(C0343.m2530("JTgnVEowNSJU"))) {
            return C.PLAYREADY_UUID;
        }
        return C.WIDEVINE_UUID;
    }

    /* JADX INFO: renamed from: ۦۖۚ, reason: contains not printable characters */
    private DefaultDataSource.Factory m2303() {
        DefaultHttpDataSource.Factory factory = new DefaultHttpDataSource.Factory();
        String strM2530 = this.f707;
        if (strM2530 == null) {
            strM2530 = C0343.m2530("ETEgTE05IBNeXScVIUhWIQ==");
        }
        return new DefaultDataSource.Factory(this.f703, factory.setUserAgent(strM2530).setDefaultRequestProperties(m2305()));
    }

    /* JADX INFO: renamed from: ۦۖۛ, reason: contains not printable characters */
    private Map<String, String> m2305() {
        HashMap map = new HashMap();
        String str = this.f708;
        if (str != null && !str.isEmpty()) {
            map.put(C0343.m2530("FjspRlEw"), this.f708);
        }
        String str2 = this.f705;
        if (str2 != null && !str2.isEmpty()) {
            map.put(C0343.m2530("BzEgSEowJg=="), this.f705);
        }
        String str3 = this.f706;
        if (str3 != null && !str3.isEmpty()) {
            map.put(C0343.m2530("GiYvSlE7"), this.f706);
        }
        Map<String, String> map2 = this.f710;
        if (map2 != null) {
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                if (entry.getValue() != null && !entry.getValue().isEmpty()) {
                    map.put(entry.getKey(), entry.getValue());
                }
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: ۦۖۛ, reason: contains not printable characters */
    private Map<String, String> m2306(String str) {
        try {
            return (Map) new Gson().fromJson(str, new C0148(this).getType());
        } catch (Exception e) {
            e.printStackTrace();
            return new HashMap();
        }
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private MediaSource m2291(String str, MediaItem mediaItem, DefaultDataSource.Factory factory) {
        boolean zEqualsIgnoreCase = str.equalsIgnoreCase(C0343.m2530("ERUVZQ=="));
        boolean zEqualsIgnoreCase2 = str.equalsIgnoreCase(C0343.m2530("HRgV"));
        boolean zEqualsIgnoreCase3 = str.equalsIgnoreCase(C0343.m2530("Bgc="));
        boolean zEqualsIgnoreCase4 = str.equalsIgnoreCase(C0343.m2530("GgAOaGo="));
        if (zEqualsIgnoreCase) {
            return new DashMediaSource.Factory(factory).createMediaSource(mediaItem);
        }
        if (zEqualsIgnoreCase2) {
            return new HlsMediaSource.Factory(factory).createMediaSource(mediaItem);
        }
        if (zEqualsIgnoreCase3) {
            return new SsMediaSource.Factory(factory).createMediaSource(mediaItem);
        }
        if (zEqualsIgnoreCase4) {
            return new ProgressiveMediaSource.Factory(factory).createMediaSource(mediaItem);
        }
        int iM2289 = m2289(mediaItem.buildUpon().build().localConfiguration.uri);
        if (iM2289 == 0) {
            return new DashMediaSource.Factory(factory).createMediaSource(mediaItem);
        }
        if (iM2289 == 1) {
            return new SsMediaSource.Factory(factory).createMediaSource(mediaItem);
        }
        if (iM2289 == 2) {
            return new HlsMediaSource.Factory(factory).createMediaSource(mediaItem);
        }
        if (iM2289 == 4) {
            return new ProgressiveMediaSource.Factory(factory).createMediaSource(mediaItem);
        }
        C0025.m2158(C0343.m2530("ADo1WEglOzRZXTF0MlRIMG5m") + iM2289);
        throw new IllegalArgumentException(C0343.m2530("NiYjTEwwGSNJUTQHKVhKNjFmeFYmITZdVycgI0kYIS02SAJ1") + iM2289);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ۦۖۘ, reason: contains not printable characters */
    public void m2301() {
        C0341 c0341 = this.f716;
        if (c0341 != null) {
            c0341.m2527();
        }
    }

    public void finish() {
        if (Build.VERSION.SDK_INT < 24 || !m2300()) {
            ((Activity) this.f703).overridePendingTransition(R.anim.alpha_in, R.anim.alpha_out);
        }
    }

    public void onPause() {
        ExoPlayer exoPlayer;
        if ((Build.VERSION.SDK_INT < 24 || !m2300()) && (exoPlayer = this.f715) != null) {
            exoPlayer.pause();
        }
    }

    public void onResume() {
        ExoPlayer exoPlayer;
        if ((Build.VERSION.SDK_INT < 24 || !m2300()) && (exoPlayer = this.f715) != null) {
            exoPlayer.setPlayWhenReady(true);
            this.f715.play();
        }
    }

    public void onStop() {
        ExoPlayer exoPlayer = this.f715;
        if (exoPlayer != null) {
            exoPlayer.stop();
        }
    }

    public void onDestroy() {
        m2317();
    }

    /* JADX INFO: renamed from: ۦۡۥ, reason: contains not printable characters */
    private void m2317() {
        if (this.f715 != null) {
            m2336(false);
            this.f715.release();
            this.f715 = null;
        }
    }

    /* JADX INFO: renamed from: ۦۖۘ, reason: contains not printable characters */
    private byte[] m2302(String str) {
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        for (int i = 0; i < length; i += 2) {
            bArr[i / 2] = (byte) ((Character.digit(str.charAt(i), 16) << 4) + Character.digit(str.charAt(i + 1), 16));
        }
        return bArr;
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private int m2289(Uri uri) {
        return m2316(uri.toString());
    }

    /* JADX INFO: renamed from: ۦۡۥ, reason: contains not printable characters */
    private int m2316(String str) {
        return Util.inferContentType(str);
    }
}
