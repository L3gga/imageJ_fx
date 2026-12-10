import java.awt.Color;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
// JAVAFX LIBRARIES
import javafx.application.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.scene.paint.Paint;
import ij.IJ;
// IMAGEJ LIBRARIES
import ij.ImagePlus;

public class ui extends Application{

    controller controller = new controller();

     public static void main(String[] args){
        System.out.println("das ist ein test");
        // initiates start-process
        launch(args);
    }

    @Override //overides existing func start() (Application-func) in this class (extending Application) with the following
    public void start(Stage primaryStage) throws FileNotFoundException{
        primaryStage.setTitle("GAUß_FILTER");
        

        GridPane root = new GridPane(); 
        root.setStyle("-fx-background-color : #303030");
        var windows = new HBox();

        // implementiert DropDown-Menu
        ObservableList<String> options = 
                               FXCollections.observableArrayList(
                    "3x3",
                              "5x5",
                              "7x7",
                              "9x9"
        );
        final ComboBox dropdown = new ComboBox(options);
        dropdown.setValue("3x3");
        dropdown.setStyle( "-fx-background-color : #7a5e84;" +
                           "-fx-border-color : #000000");
        String val = (String)dropdown.getValue();
        VBox listContainer = new VBox(dropdown);
        listContainer.setAlignment(Pos.TOP_LEFT);

        // arguments for Borderstrok-Object
        CornerRadii rad_im = new CornerRadii(2.5);
        BorderWidths wiidth = new BorderWidths(4);
        Color grimm_purple = new Color(188, 84, 255);

        // defines the image-border (is reused several times!!)
        BorderStroke strokes = new BorderStroke (
                                Paint.valueOf("darkorchid"),
                                BorderStrokeStyle.SOLID,
                                rad_im,
                                wiidth
        );
                            
        // loads and views original Image
        FileInputStream newInput = new FileInputStream("/home/luca/Projects/imageJ_fx/imageJ_FX/resources/voener.png");
        // Hands image to filter-controller
        ImagePlus image = IJ.openImage("/home/luca/Projects/imageJ_fx/imageJ_FX/resources/voener.png");
        controller.setup_smooth(image, val);
        IJ.saveAs(controller.setImage(), "PNG", "/home/luca/Projects/imageJ_fx/imageJ_FX/resources/cam_proc.png");
        FileInputStream procImage = new FileInputStream("/home/luca/Projects/imageJ_fx/imageJ_FX/resources/cam_proc.png");
        


        Image im_or = new Image(newInput);
        Image im_proc = new Image(procImage);
        ImageView viewer_1 = new ImageView(im_or);
        ImageView viewer_2 = new ImageView(im_proc);
        
       

        // COLUMN constraints that set the column widths!!!
        for(int i = 0; i <= 9; i++){
            var temp = new ColumnConstraints();
            temp.setPercentWidth(10);
            temp.setHgrow(Priority.ALWAYS);
            root.getColumnConstraints().add(temp);
        }
        
        // ROW contraints 
        for(int j = 0; j <= 3; j++){
            var temp = new RowConstraints();
            temp.setPercentHeight(25);
            temp.setVgrow(Priority.ALWAYS);
            root.getRowConstraints().add(temp);
        }

        // IMAGEVIEWER_1 configurations
        viewer_1.setSmooth(true);
        VBox container_1 = new VBox(viewer_1);
        container_1.setBorder(new Border(strokes));
        container_1.setMinSize(0, 0);
        container_1.setMaxHeight(Double.MAX_VALUE);
        container_1.setMaxWidth(Double.MAX_VALUE);
        viewer_1.setCache(true);
        var imageInsets = container_1.getInsets();
        viewer_1.fitHeightProperty().bind(container_1.heightProperty().subtract(imageInsets.getTop() + imageInsets.getBottom()));
        viewer_1.fitWidthProperty().bind(container_1.widthProperty().subtract(imageInsets.getLeft() + imageInsets.getRight()));
       
        
        // IMAGEVIEWER_2 configurations
        viewer_2.setSmooth(true);
        viewer_2.setCache(true);
        VBox container_2 = new VBox(viewer_2);
        container_2.setBorder(new Border(strokes));
        container_2.setMinSize(0, 0);
        container_2.setMaxHeight(Double.MAX_VALUE);
        container_2.setMaxWidth(Double.MAX_VALUE);
        var imageInsets_2 = container_2.getInsets();
        viewer_2.fitHeightProperty().bind(container_2.heightProperty().subtract(imageInsets_2.getTop() + imageInsets_2.getBottom()));
        viewer_2.fitWidthProperty().bind(container_2.widthProperty().subtract(imageInsets_2.getLeft() + imageInsets_2.getRight()));
        
        
         // defines stackPanes children
        root.add(container_1, 0, 1, 4,2);
        root.add(container_2, 6, 1, 4, 2);
        root.add(listContainer, 5, 1);
        //root.setGridLinesVisible(true);
        GridPane.setHgrow(container_1, Priority.ALWAYS);
        GridPane.setVgrow(container_1, Priority.ALWAYS);


        // initialises primaryStage with a scene (and the scene with the stackpane-sceneGraph)
        Scene scene = new Scene(root, 1000.0, 1000.0, javafx.scene.paint.Color.BLACK);
        primaryStage.setScene(scene);
        primaryStage.show();
        primaryStage.setMaximized(true);

        // defines EVENTS to make GUI dynamic/interactable
        dropdown.setOnAction((event) -> refresh(image, (String)dropdown.getValue(),viewer_2));;
    }

    public void refresh(ImagePlus im, String para, ImageView viwer_proc ){
        try{
            // creates a new intstance of smoothFIlter
            controller.setup_smooth(im, para);  
            IJ.saveAs(controller.setImage(), "PNG", "/home/luca/Projects/imageJ_fx/imageJ_FX/resources/cam_proc.png");
            FileInputStream procImage = new FileInputStream("/home/luca/Projects/imageJ_fx/imageJ_FX/resources/cam_proc.png");
            Image temp = new Image(procImage);
            viwer_proc.setImage(temp);
        } catch (FileNotFoundException ex) {
            System.out.println("FILE IS NON-EXISTENT");
            }
        System.out.println("REFRESHED");   

        }
}





