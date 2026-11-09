import ij.ImagePlus;
import ij.plugin.filter.PlugInFilter;
import ij.process.ImageProcessor;
import javafx.scene.image.Image;
import ij.io.FileSaver;


public class controller implements PlugInFilter{
    ImagePlus im;
    public int setup(String args, ImagePlus im){
        this.im = im;
        return DOES_ALL;
    }

    // ABSTRACT METHOD : PluginFIlter
    // implements actual filter-operation
    public void run(ImageProcessor ip){
        
    }
}