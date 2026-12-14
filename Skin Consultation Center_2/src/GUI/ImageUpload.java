package GUI;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;

public class ImageUpload extends JFrame {

    public ImageUpload(String image) throws IOException {

        setSize(500,500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel imageLbl = new JLabel();
        add(imageLbl);

        if(image.equals("")){
            imageLbl.setText("No image uploaded");
        }else {

            Image newImage = ImageIO.read(new File(image)).getScaledInstance(500,500,Image.SCALE_SMOOTH);

            ImageIcon icon = new ImageIcon(newImage);

            imageLbl.setIcon(icon);
        }

        setVisible(true);

    }


}
