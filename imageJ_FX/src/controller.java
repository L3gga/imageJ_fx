import ij.ImagePlus;
import ij.plugin.filter.PlugInFilter;
import ij.process.ImageConverter;
import ij.process.ImageProcessor;
import javafx.scene.image.Image;
import ij.io.FileSaver;
import filterOps.smoothFilter;
import filterOps.inverter;

public class controller {
    smoothFilter smooth;
    inverter inv;
    boolean smooth_check;
    boolean inverter_check;
    

    public void setup_smooth(ImagePlus im, String paramerters){
        smooth = new smoothFilter();
        smooth.setup("",im );
        smooth.setParamerters(paramerters);
        //gauß.grey_scale(im);
        smooth.run(im.getProcessor());

        smooth_check = true;
        inverter_check = false;
    }

    public void setup_inverter(ImagePlus im){
        inv = new inverter();
        inv.setup("", im);
        inv.run(im.getProcessor());

        smooth_check = false;
        inverter_check = true;
    }

    public ImagePlus setImage(){
        System.out.println("RETURNED AN IMAGE");
        ImagePlus temp;
        if(smooth_check){
            temp =  smooth.get_final_image();
        }
        else temp =  inv.get_final_image();

        return temp;
    }


    
}