package app.export;
import java.nio.file.Path;
import app.exception.*;
import app.donnees.Playlist;

/**
 * Interface définissant un exporteur de playlist.
 */
public interface ExporteurPlaylist {
	public void exporter(Playlist playlist, Path outputPath) throws MonException;
	 public String getFormatName();
}
