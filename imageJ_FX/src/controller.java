import ij.ImagePlus;
import ij.plugin.filter.PlugInFilter;
import ij.process.ImageConverter;
import ij.process.ImageProcessor;
import javafx.scene.image.Image;
import ij.io.FileSaver;


public class controller {
    smoothFilter gauß;

    public void setup_gauß(ImagePlus im){
        gauß = new smoothFilter();
        gauß.setup("",im );
        // ImagePlus has ImageProcessor obj, not the other way around!!
        //gauß.grey_scale(im);
        gauß.run(im.getProcessor());
        

        
    }

    public ImagePlus setImage(){
        System.out.println("RETURNED AN IMAGE");
        return gauß.get_final_image();
       
    }


    
}