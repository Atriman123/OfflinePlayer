package atri.offlineplayer;

import android.net.Uri;

public class Song {
    private final String title;
    private final String artist;
    private final String path;
    private final long duration;
    private final Uri albumArtUri;

    public Song(String title, String artist, String path, long duration, Uri albumArtUri) {
        this.title = title;
        this.artist = artist;
        this.path = path;
        this.duration = duration;
        this.albumArtUri = albumArtUri;
    }

    public String getTitle() { return title; }
    public String getArtist() { return artist; }
    public String getPath() { return path; }
    public long getDuration() { return duration; }
    public Uri getAlbumArtUri() { return albumArtUri; }
}