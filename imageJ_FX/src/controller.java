import ij.ImagePlus;
import ij.plugin.filter.PlugInFilter;
import ij.process.ImageProcessor;
import javafx.scene.image.Image;
import ij.io.FileSaver;


public class controller {
    filter gauß = new filter();

    public void setup_gauß(ImagePlus im){
        
        gauß.setup("",im );
        gauß.run(null);
    }

    public


    
}