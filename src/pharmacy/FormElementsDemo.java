package pharmacy;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.nio.file.*;
import javax.imageio.ImageIO;

public class FormElementsDemo extends JPanel {
	final JTextField input = new JTextField("Зимняя аптека", 20);
	final JLabel label = new JLabel("Текст ещё не перенесён");
	final JButton copy = new JButton("Показать текст");
	final JRadioButton receiving = new JRadioButton("Приёмка", true);
	final JRadioButton dispensing = new JRadioButton("Отпуск");
	final JButton apply = new JButton("Выбрать операцию");
	final JLabel result = new JLabel("Выбор ещё не подтверждён");

	public FormElementsDemo() {
		super(new GridLayout(6, 1, 8, 8));
		setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
		ButtonGroup group = new ButtonGroup();
		group.add(receiving);
		group.add(dispensing);
		JPanel choices = new JPanel(new FlowLayout(FlowLayout.LEFT));
		choices.add(receiving);
		choices.add(dispensing);
		add(input); add(copy); add(label);
		add(choices); add(apply); add(result);
		copy.addActionListener(e -> label.setText(input.getText()));
		apply.addActionListener(e -> result.setText("Выбрано: " +
			(receiving.isSelected() ? "Приёмка" : "Отпуск")));
	}

	private static void capture(FormElementsDemo p, Path file) throws Exception {
		p.setSize(520, 350);
		Verify.layout(p);
		BufferedImage image = new BufferedImage(520, 350, BufferedImage.TYPE_INT_RGB);
		Graphics2D g = image.createGraphics();
		p.printAll(g); g.dispose();
		ImageIO.write(image, "png", file.toFile());
	}

	public static void main(String[] args) throws Exception {
		SwingUtilities.invokeAndWait(() -> {
			try {
				FormElementsDemo p = new FormElementsDemo();
				if (args.length > 0) {
					Path dir = Paths.get(args[0]); Files.createDirectories(dir);
					p.copy.doClick(); p.apply.doClick();
					if (!p.label.getText().equals(p.input.getText())) throw new AssertionError();
					if (!p.result.getText().equals("Выбрано: Приёмка")) throw new AssertionError();
					capture(p, dir.resolve("form_receiving.png"));
					p.dispensing.doClick(); p.apply.doClick();
					if (p.receiving.isSelected()) throw new AssertionError("Группа переключателей");
					if (!p.result.getText().equals("Выбрано: Отпуск")) throw new AssertionError();
					capture(p, dir.resolve("form_dispensing.png"));
					System.out.println("PASS: перенос текста, Приёмка, Отпуск, взаимоисключение");
				} else {
					JFrame frame = new JFrame("Элементы формы — аптека");
					frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
					frame.setContentPane(p); frame.setSize(520, 380);
					frame.setLocationRelativeTo(null); frame.setVisible(true);
				}
			} catch (Exception e) { throw new RuntimeException(e); }
		});
	}
}
