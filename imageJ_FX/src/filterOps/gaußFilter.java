package src.filterOps

import ij.ImagePlus;
import ij.plugin.filter.PlugInFilter;
import ij.process.ImageConverter;
import ij.process.ImageProcessor;
import javafx.scene.image.Image;
import ij.io.FileSaver;





public class gaußFilter implements PlugInFilter {
    ImagePlus im;

    public int setup(String args, ImagePlus im){
        this.im = im;
        return DOES_ALL;
    }

    public void run(ImageProcessor ip){
        
    }
}
