package qgrapx;

import android.content.Context;
import android.content.DialogInterface;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import androidx.media3.exoplayer.trackselection.MappingTrackSelector;
import androidx.media3.ui.PlayerView;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: qgrapx.ۦ۫ۘ, reason: contains not printable characters */
/* JADX INFO: compiled from: TrackSelectionHelper.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0341 {

    /* JADX INFO: renamed from: ۦۛۙۥ, reason: contains not printable characters */
    private int f1117 = -1;

    /* JADX INFO: renamed from: ۦۤۡ, reason: contains not printable characters */
    private Context f1118;

    /* JADX INFO: renamed from: ۦ۬ۘ, reason: contains not printable characters */
    private PlayerView f1119;

    /* JADX INFO: renamed from: ۦ۬ۛۥ, reason: contains not printable characters */
    private ExoPlayer f1120;

    /* JADX INFO: renamed from: ۦ۬ۜ, reason: contains not printable characters */
    private DefaultTrackSelector f1121;

    public C0341(Context context, PlayerView playerView, ExoPlayer exoPlayer, DefaultTrackSelector defaultTrackSelector) {
        this.f1118 = context;
        this.f1120 = exoPlayer;
        this.f1121 = defaultTrackSelector;
        this.f1119 = playerView;
    }

    /* JADX INFO: renamed from: ۦۖۘ, reason: contains not printable characters */
    public void m2527() {
        final MappingTrackSelector.MappedTrackInfo currentMappedTrackInfo = this.f1121.getCurrentMappedTrackInfo();
        if (currentMappedTrackInfo == null) {
            Toast.makeText(this.f1118, "Track info not available", 0).show();
            return;
        }
        final int i = 0;
        while (i < currentMappedTrackInfo.getRendererCount()) {
            if (currentMappedTrackInfo.getRendererType(i) == 2) {
                final ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add("Auto");
                int i2 = 0;
                while (i2 < currentMappedTrackInfo.getTrackGroups(i).length) {
                    ArrayList arrayList3 = arrayList;
                    int i3 = i;
                    for (int i4 = 0; i4 < currentMappedTrackInfo.getTrackGroups(i3).get(i2).length; i4++) {
                        arrayList3.add(new DefaultTrackSelector.SelectionOverride(i2, i4));
                        arrayList2.add(m2525(currentMappedTrackInfo.getTrackGroups(i3).get(i2).getFormat(i4).width, currentMappedTrackInfo.getTrackGroups(i3).get(i2).getFormat(i4).height));
                    }
                    i2++;
                    i = i3;
                    arrayList = arrayList3;
                }
                final String[] strArr = (String[]) arrayList2.toArray(new String[0]);
                if (this.f1117 == -1) {
                    this.f1117 = 0;
                }
                MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(this.f1118);
                materialAlertDialogBuilder.setTitle((CharSequence) "Select Resolution");
                materialAlertDialogBuilder.setSingleChoiceItems((CharSequence[]) strArr, this.f1117, new DialogInterface.OnClickListener() { // from class: qgrapx.ۦ۫ۘ$$ExternalSyntheticLambda0
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i5) {
                        this.f$0.m2524(i, arrayList, currentMappedTrackInfo, strArr, dialogInterface, i5);
                    }
                });
                materialAlertDialogBuilder.setNegativeButton((CharSequence) "Close", new DialogInterface.OnClickListener() { // from class: qgrapx.ۦ۫ۘ$$ExternalSyntheticLambda1
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i5) {
                        dialogInterface.dismiss();
                    }
                });
                materialAlertDialogBuilder.show();
                return;
            }
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public /* synthetic */ void m2524(int i, List list, MappingTrackSelector.MappedTrackInfo mappedTrackInfo, String[] strArr, DialogInterface dialogInterface, int i2) {
        if (i2 == 0) {
            this.f1121.setParameters(this.f1121.buildUponParameters().clearSelectionOverrides(i).build());
        } else {
            this.f1121.setParameters(this.f1121.buildUponParameters().clearSelectionOverrides(i).setSelectionOverride(i, mappedTrackInfo.getTrackGroups(i), (DefaultTrackSelector.SelectionOverride) list.get(i2 - 1)).build());
        }
        this.f1117 = i2;
        ((AlertDialog) dialogInterface).setTitle("Selected: " + strArr[i2]);
        dialogInterface.dismiss();
    }

    /* JADX INFO: renamed from: ۦۢۥ, reason: contains not printable characters */
    private String m2525(int i, int i2) {
        if (i2 >= 2160) {
            return "4K";
        }
        if (i2 >= 1440) {
            return "1440p";
        }
        if (i2 >= 1080) {
            return "1080p";
        }
        if (i2 >= 720) {
            return "720p";
        }
        if (i2 >= 480) {
            return "480p";
        }
        if (i2 >= 360) {
            return "360p";
        }
        if (i2 >= 240) {
            return "240p";
        }
        if (i2 >= 144) {
            return "144p";
        }
        if (i2 >= 120) {
            return "120p";
        }
        if (i2 >= 96) {
            return "96p";
        }
        if (i2 >= 72) {
            return "72p";
        }
        if (i2 >= 48) {
            return "48p";
        }
        return "Very Low";
    }
}
