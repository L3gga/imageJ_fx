package filterOps;

import ij.ImagePlus;
import ij.plugin.filter.PlugInFilter;
import ij.process.ImageConverter;
import ij.process.ImageProcessor;
import javafx.scene.image.Image;
import ij.io.FileSaver;



public class inverter implements PlugInFilter {
    ImagePlus im;

    public int setup(String args, ImagePlus im){
        this.im = im;
        return DOES_ALL;
    }

    public void run (ImageProcessor ip){
        int M = ip.getWidth();
        int N = ip.getHeight();
        

        for(int u = 0; u < M; u++ ){
            for(int v = 0; v < N; v++){
                int pix = ip.getPixel(u,v);
                double red = 255 - ((pix >> 16) & 0xff); // 0!!
                double green = 255 - ((pix >> 8) & 0xff); // 0!!
                double blue = 255 - (pix & 0xff); // 0!!
                //System.out.println(blue);
                //System.out.println(red);

                int q = ((int)red << 16 | (int)green << 8 | (int)blue);
                ip.putPixel(u, v, q);
            }
        }
    }

    public ImagePlus get_final_image(){
        return im;
    }
}
