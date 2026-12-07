
import javax.sound.sampled.*;
import java.io.File;

public class Musica {

    private Clip clip;

    public void tocar() {
        try {
            File arquivo = new File("origin/recursos/Hedwigs_Theme.wav");
            //System.out.println("Caminho: " + arquivo.getAbsolutePath());
            //System.out.println("Arquivo encontrado: " + arquivo.exists());
            AudioInputStream audio = AudioSystem.getAudioInputStream(arquivo);

            clip = AudioSystem.getClip();
            clip.open(audio);
            clip.loop(Clip.LOOP_CONTINUOUSLY);
            clip.start();

        } catch (Exception e) {
            System.out.println("Erro ao reproduzir a música.");
        }
    }

    public void parar() {
        if (clip != null) {
            clip.stop();
            clip.close();
        }
    }
}
