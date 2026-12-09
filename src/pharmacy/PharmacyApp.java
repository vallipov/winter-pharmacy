package pharmacy;

import pharmacy.math.Calculator;

import javax.swing.*;
import java.awt.*;

public class PharmacyApp extends JPanel {
	final JTextField first = new JTextField("125,50", 8);
	final JTextField second = new JTextField("3", 8);
	final JComboBox<String> operation = new JComboBox<>(new String[]{"+", "−", "×", "÷"});
	final JButton calculate = new JButton("Рассчитать");
	final JLabel answer = new JLabel(" ");
	final Banner banner = new Banner();

	PharmacyApp() {
		super(new BorderLayout(0, 12));
		setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
		add(banner, BorderLayout.CENTER);
		JPanel inputs = new JPanel(new FlowLayout(FlowLayout.LEFT));
		inputs.add(first);
		inputs.add(operation);
		inputs.add(second);
		inputs.add(calculate);
		JPanel footer = new JPanel(new GridLayout(3, 1));
		footer.add(new JLabel("Калькулятор стоимости и количества упаковок"));
		footer.add(inputs);
		footer.add(answer);
		add(footer, BorderLayout.SOUTH);
		operation.setSelectedItem("×");
		calculate.addActionListener(event -> recalculate());
		recalculate();
	}

	private void recalculate() {
		try {
			answer.setText("Результат: " + Calculator.result(first.getText(),
					(String) operation.getSelectedItem(), second.getText()));
		} catch (NumberFormatException e) {
			answer.setText("Введите число в каждое поле");
		} catch (ArithmeticException e) {
			answer.setText("Деление на ноль невозможно");
		}
	}

	static class Banner extends JPanel {
		int frame;
		final Timer timer = new Timer(40, e -> { frame = (frame + 1) % 7000; repaint(); });
		public void addNotify() { super.addNotify(); timer.start(); }
		public void removeNotify() { timer.stop(); super.removeNotify(); }

		protected void paintComponent(Graphics graphics) {
			super.paintComponent(graphics);
			Graphics2D g = (Graphics2D) graphics.create();
			g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
			int w = getWidth(), h = getHeight();
			g.setColor(new Color(25, 77, 77));
			g.fillRoundRect(0, 0, w, h, 22, 22);
			g.setColor(new Color(126, 201, 188));
			for (int i = 0; i < 30; i++) {
				int x = (91 * i + frame) % Math.max(1, w);
				int y = (53 * i + 2 * frame) % Math.max(1, h);
				g.fillOval(x, y, 4 + i % 4, 4 + i % 4);
			}
			g.setColor(Color.WHITE);
			g.fillRoundRect(32, 38, 64, 64, 14, 14);
			g.setColor(new Color(17, 114, 94));
			g.fillRect(57, 48, 14, 44);
			g.fillRect(42, 63, 44, 14);
			g.setColor(Color.WHITE);
			g.setFont(new Font("Dialog", Font.BOLD, 28));
			g.drawString("Зимняя аптека", 115, 77);
			g.dispose();
		}
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			JFrame window = new JFrame("Аптека · рабочее место");
			window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			window.setContentPane(new PharmacyApp());
			window.setSize(650, 400);
			window.setLocationRelativeTo(null);
			window.setVisible(true);
		});
	}
}
