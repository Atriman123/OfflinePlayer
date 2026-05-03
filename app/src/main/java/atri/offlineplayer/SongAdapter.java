package atri.offlineplayer;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;

import java.util.List;

public class SongAdapter extends RecyclerView.Adapter<SongAdapter.ViewHolder> {

    private final List<Song> songList;
    private final OnSongClickListener listener;
    private int selectedPosition = -1;

    public interface OnSongClickListener {
        void onSongClick(int position);
    }

    public SongAdapter(List<Song> songList, OnSongClickListener listener) {
        this.songList = songList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_song, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Song song = songList.get(position);
        holder.tvTitle.setText(song.getTitle());
        holder.tvArtist.setText(song.getArtist());

        // Highlight selected song
        if (selectedPosition == position) {
            holder.cardView.setStrokeWidth(4);
            holder.cardView.setStrokeColor(holder.itemView.getContext().getColor(R.color.md_theme_dark_primary));
            holder.ivPlaying.setVisibility(View.VISIBLE);
        } else {
            holder.cardView.setStrokeWidth(1);
            holder.cardView.setStrokeColor(holder.itemView.getContext().getColor(android.R.color.darker_gray));
            holder.ivPlaying.setVisibility(View.GONE);
        }

        holder.itemView.setOnClickListener(v -> {
            int oldPos = selectedPosition;
            selectedPosition = position;
            notifyItemChanged(oldPos);
            notifyItemChanged(selectedPosition);
            listener.onSongClick(position);
        });
    }

    @Override
    public int getItemCount() {
        return songList.size();
    }

    public void setSelectedPosition(int position) {
        int oldPos = selectedPosition;
        selectedPosition = position;
        notifyItemChanged(oldPos);
        notifyItemChanged(selectedPosition);
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvArtist;
        MaterialCardView cardView;
        ImageView ivPlaying;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvSongName);
            tvArtist = itemView.findViewById(R.id.tvArtist);
            cardView = itemView.findViewById(R.id.songCard);
            ivPlaying = itemView.findViewById(R.id.ivPlayingIndicator);
        }
    }
}