import ij.ImagePlus;
import ij.plugin.filter.PlugInFilter;
import ij.process.ImageConverter;
import ij.process.ImageProcessor;
import javafx.scene.image.Image;
import ij.io.FileSaver;


public class smoothFilter implements PlugInFilter {
    ImagePlus im;
    public int setup(String args, ImagePlus im){
        this.im = im;
        return DOES_ALL;
    }

     // ABSTRACT METHOD : PluginFIlter
    // implements actual filter-operation
    // saves filterred image temporarily in ressources, so ui can access the processed png
    public void run(ImageProcessor ip){
        int M = ip.getWidth();
        int N = ip.getHeight();

        double [][] H = {
                        {0.100, 0.125, 0.100},
                        {0.125, 0.100, 0.125},
                        {0.100, 0.125, 0.100}};

        ImageProcessor copy = ip.duplicate();

        for(int u = 1; u <= M; u++){
            for(int v = 1; v <= N; v++){
                // sum for computation resukl
                double sum = 0;
                // Kernel loop for specifically a 3x3 Filter
                for(int i = -1; i <= 1; i++){
                    for(int j = -1; j <= 1; j++){
                        int pix = copy.getPixel(u + i, v + j);
                        // has to convert the Kernel-Coordinates back to Kernel-Index
                        double coe = H[j + 1][i + 1];
                        sum += coe * pix;
                    }
                }
                int q = (int)Math.round(sum);

                ip.putPixel(u, v, q);
            }
        }
    }

    public ImagePlus get_final_image(){
        return im;
    }

    public void grey_scale(ImagePlus im){
        ImageConverter.setDoScaling(true); 
        ImageConverter converter = new ImageConverter(im);
        converter.convertToGray8();
    }
        
}
