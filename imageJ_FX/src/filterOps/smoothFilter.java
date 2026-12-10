package filterOps;

import ij.ImagePlus;
import ij.plugin.filter.PlugInFilter;
import ij.process.ImageConverter;
import ij.process.ImageProcessor;
import javafx.scene.image.Image;
import ij.io.FileSaver;


public class smoothFilter implements PlugInFilter {
    ImagePlus im;
    String para;
    double [][] H_3x3 = {
                        {0.075, 0.125, 0.075},
                        {0.125, 0.200, 0.125},
                        {0.075, 0.125, 0.075}};
    double[][] H_5x5 = {
                        {0.027, 0.043, 0.054, 0.043, 0.027},
                        {0.043, 0.065, 0.082, 0.065, 0.043},
                        {0.054, 0.082, 0.102, 0.082, 0.054},
                        {0.043, 0.065, 0.082, 0.065, 0.043},
                        {0.027, 0.043, 0.054, 0.043, 0.027}
};
    public int setup(String args, ImagePlus im){
        this.im = im;
        return DOES_ALL;
    }

     // ABSTRACT METHOD : PluginFIlter
    // implements actual filter-operation
    // saves filterred image temporarily in ressources, so ui can access the processed pn
    public void run(ImageProcessor ip){
        int M = ip.getWidth();
        int N = ip.getHeight();
        int pix_8 = 0;
        float pix_24 = 0;
        int bitDepth = ip.getBitDepth();
        System.out.println(bitDepth);
        double coe;
        double [][] kernel;

        // switches between kernel-sizes
        switch (para) {
            case "3x3":
                kernel = H_3x3;
                break;
        
            case "5x5":
                kernel = H_5x5;
                break;
        }


        ImageProcessor copy = ip.duplicate();

        for(int u = 1; u <= M; u++){
            for(int v = 1; v <= N; v++){
                // sum for computation resukl
                double red = 0;
                double green = 0;
                double blue = 0;
                // Kernel loop for specifically a 3x3 Filter
                for(int i = -1; i <= 1; i++){
                    for(int j = -1; j <= 1; j++){
                        if(bitDepth >= 8){
                            pix_8 = copy.getPixel(u + i, v + j);
                            coe = H_3x3[j + 1][i + 1];
                            red =  red + coe * ((pix_8 >> 16) & 0xff);
                            green =  green + coe * ((pix_8 >> 8) & 0xff);
                            blue = blue + coe * (pix_8 & 0xff);
                            
                        }
                       
                     
                    }
                }
                Math.round(red);
                Math.round(green);
                Math.round(blue);

                int q = ((int)red << 16) | ((int)green << 8) | (int)blue;

                if(bitDepth >= 8){
                    ip.putPixel(u, v, q);
                }//else ip.putPixel(u, v, q);

                
            }
        }
    }

    public ImagePlus get_final_image(){
        return im;
    }

    public void setParamerters(String parameter){
        para = parameter;
    }

    public void grey_scale(ImagePlus im){
        ImageConverter.setDoScaling(true); 
        ImageConverter converter = new ImageConverter(im);
        converter.convertToGray8();
    }
        
}
