import ij.ImagePlus;
import ij.plugin.filter.PlugInFilter;
import ij.process.ImageProcessor;
import javafx.scene.image.Image;
import ij.io.FileSaver;


public class controller {
    filter gauß;

    public void setup_gauß(ImagePlus im){
        gauß = new filter();
        gauß.setup("",im );
        gauß.run(null);
    }

    public ImagePlus setImage(){
       return gauß.get_final_image();
    }


    
}