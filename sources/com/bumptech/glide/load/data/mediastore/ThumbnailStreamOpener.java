package com.bumptech.glide.load.data.mediastore;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ImageHeaderParserUtils;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class ThumbnailStreamOpener {
    private static final FileService DEFAULT_SERVICE = new FileService();
    private static final String TAG = "ThumbStreamOpener";
    private final ArrayPool byteArrayPool;
    private final ContentResolver contentResolver;
    private final List<ImageHeaderParser> parsers;
    private final ThumbnailQuery query;
    private final FileService service;

    ThumbnailStreamOpener(List<ImageHeaderParser> parsers, ThumbnailQuery query, ArrayPool byteArrayPool, ContentResolver contentResolver) {
        this(parsers, DEFAULT_SERVICE, query, byteArrayPool, contentResolver);
    }

    ThumbnailStreamOpener(List<ImageHeaderParser> parsers, FileService service, ThumbnailQuery query, ArrayPool byteArrayPool, ContentResolver contentResolver) {
        this.service = service;
        this.query = query;
        this.byteArrayPool = byteArrayPool;
        this.contentResolver = contentResolver;
        this.parsers = parsers;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0020 A[Catch: all -> 0x003f, TRY_LEAVE, TryCatch #5 {all -> 0x003f, blocks: (B:3:0x0001, B:9:0x0017, B:11:0x0020), top: B:33:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x003a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    int getOrientation(Uri uri) {
        Exception e;
        InputStream is = null;
        try {
            try {
                is = this.contentResolver.openInputStream(uri);
                int orientation = ImageHeaderParserUtils.getOrientation(this.parsers, is, this.byteArrayPool);
                if (is != null) {
                    try {
                        return orientation;
                    } catch (IOException e2) {
                        return orientation;
                    }
                }
                return orientation;
            } finally {
                if (0 != 0) {
                    try {
                        is.close();
                    } catch (IOException e3) {
                    }
                }
            }
        } catch (IOException e4) {
            e = e4;
            if (Log.isLoggable(TAG, 3)) {
                Log.d(TAG, "Failed to open uri: " + uri, e);
            }
            if (is != null) {
                try {
                    is.close();
                } catch (IOException e5) {
                }
            }
            return -1;
        } catch (NullPointerException e6) {
            e = e6;
            if (Log.isLoggable(TAG, 3)) {
                Log.d(TAG, "Failed to open uri: " + uri, e);
            }
            if (is != null) {
                is.close();
            }
            return -1;
        }
    }

    public InputStream open(Uri uri) throws FileNotFoundException {
        String path = getPath(uri);
        if (TextUtils.isEmpty(path)) {
            return null;
        }
        File file = this.service.get(path);
        if (!isValid(file)) {
            return null;
        }
        Uri thumbnailUri = Uri.fromFile(file);
        try {
            return this.contentResolver.openInputStream(thumbnailUri);
        } catch (NullPointerException e) {
            throw ((FileNotFoundException) new FileNotFoundException("NPE opening uri: " + uri + " -> " + thumbnailUri).initCause(e));
        }
    }

    @Nullable
    private String getPath(@NonNull Uri uri) {
        String string = null;
        Cursor cursor = null;
        try {
            cursor = this.query.query(uri);
            if (cursor != null && cursor.moveToFirst()) {
                string = cursor.getString(0);
            }
        } catch (SecurityException e) {
            if (Log.isLoggable(TAG, 3)) {
                Log.d(TAG, "Failed to query for thumbnail for Uri: " + uri, e);
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
        return string;
    }

    private boolean isValid(File file) {
        return this.service.exists(file) && 0 < this.service.length(file);
    }
}
