package pharmacy;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public class Verify {
	static void layout(Container c) {
		c.doLayout();
		for (Component child : c.getComponents())
			if (child instanceof Container nested) layout(nested);
	}

	static void capture(PharmacyApp app, String name) throws Exception {
		BufferedImage image = new BufferedImage(650, 370, BufferedImage.TYPE_INT_RGB);
		Graphics2D g = image.createGraphics();
		app.printAll(g);
		g.dispose();
		ImageIO.write(image, "png", new File(name));
	}

	public static void main(String[] args) throws Exception {
		SwingUtilities.invokeAndWait(() -> {
			try {
				PharmacyApp app = new PharmacyApp();
				app.setSize(650, 370);
				layout(app);
				String[][] tests = {
					{"125,50", "×", "3", "Результат: 376.50"},
					{"12", "+", "8", "Результат: 20.00"},
					{"12", "−", "8", "Результат: 4.00"},
					{"10", "÷", "3", "Результат: 3.33"},
					{"10", "÷", "0", "Деление на ноль невозможно"},
					{"", "+", "2", "Введите число в каждое поле"}
				};
				for (int i = 0; i < tests.length; i++) {
					String[] t = tests[i];
					app.first.setText(t[0]);
					app.operation.setSelectedItem(t[1]);
					app.second.setText(t[2]);
					app.calculate.doClick();
					if (!app.answer.getText().equals(t[3])) throw new AssertionError(app.answer.getText());
					System.out.println(t[0]+" "+t[1]+" "+t[2]+" -> "+t[3]);
					app.banner.frame = i * 27;
					capture(app, args[0]+"/case"+i+".png");
				}
			} catch (Exception e) { throw new RuntimeException(e); }
		});
	}
}
