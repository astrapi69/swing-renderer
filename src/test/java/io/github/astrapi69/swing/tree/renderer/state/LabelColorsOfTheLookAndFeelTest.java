/**
 * The MIT License
 *
 * Copyright (C) 2021 Asterios Raptis
 *
 * Permission is hereby granted, free of charge, to any person obtaining
 * a copy of this software and associated documentation files (the
 * "Software"), to deal in the Software without restriction, including
 * without limitation the rights to use, copy, modify, merge, publish,
 * distribute, sublicense, and/or sell copies of the Software, and to
 * permit persons to whom the Software is furnished to do so, subject to
 * the following conditions:
 *
 * The above copyright notice and this permission notice shall be
 * included in all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND,
 * EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF
 * MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
 * NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE
 * LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION
 * OF CONTRACT, TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION
 * WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
 */
package io.github.astrapi69.swing.tree.renderer.state;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.util.Map;
import java.util.TreeMap;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JTree;
import javax.swing.LookAndFeel;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.plaf.metal.MetalLookAndFeel;
import javax.swing.plaf.nimbus.NimbusLookAndFeel;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeCellRenderer;
import javax.swing.tree.TreeCellRenderer;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;

import io.github.astrapi69.gen.tree.BaseTreeNode;
import io.github.astrapi69.swing.renderer.tree.GenericTreeElement;
import io.github.astrapi69.swing.renderer.tree.renderer.state.NewGenericBaseTreeNodeCellRenderer;

/**
 * Tests that {@link NewGenericBaseTreeNodeCellRenderer} draws its labels in the colors of the look
 * and feel, whichever it is (#29). The tests paint a tree and compare the pixels of a label with
 * those the tree of the JDK paints for the same text: a color that is set on the label says nothing
 * about the background it is painted on, and Nimbus does not even paint every color it is given.
 */
class LabelColorsOfTheLookAndFeelTest
{

	private static final String TEXT = "MMMMMMMM";

	private static final int SELECTED_ROW = 1;
	private static final int OTHER_ROW = 2;

	private static final Color BACKGROUND_OF_THE_TREE = new Color(0x7FB08A);

	/** The looks and feels the labels are painted in */
	enum Look
	{
		METAL, NIMBUS,
		/** The colors of FlatLaf Dark: light text on dark grey, selected on blue */
		DARK,
		/** As the look of Windows: white text for the selected label, which only its blue shows */
		WHITE_ON_BLUE_WHEN_SELECTED;

		void set() throws UnsupportedLookAndFeelException
		{
			UIManager
				.setLookAndFeel(this == NIMBUS ? new NimbusLookAndFeel() : new MetalLookAndFeel());
			if (this == DARK)
			{
				names("Tree.background", 0x46494B);
				names("Tree.textBackground", 0x46494B);
				names("Tree.textForeground", 0xDDDDDD);
				names("Tree.selectionBackground", 0x4B6EAF);
				names("Tree.selectionForeground", 0xEEEEEE);
			}
			if (this == WHITE_ON_BLUE_WHEN_SELECTED)
			{
				names("Tree.selectionBackground", 0x0078D7);
				names("Tree.selectionForeground", 0xFFFFFF);
			}
		}

		private static void names(String key, int color)
		{
			UIManager.getLookAndFeelDefaults().put(key, new Color(color));
		}
	}

	private LookAndFeel previousLookAndFeel;

	@BeforeEach
	void rememberLookAndFeel()
	{
		previousLookAndFeel = UIManager.getLookAndFeel();
	}

	@AfterEach
	void restoreLookAndFeel() throws UnsupportedLookAndFeelException
	{
		UIManager.setLookAndFeel(previousLookAndFeel);
	}

	@ParameterizedTest(name = "{0}, selected: {1}")
	@CsvSource({ "METAL, true", "METAL, false", "NIMBUS, true", "NIMBUS, false", "DARK, true",
			"DARK, false", "WHITE_ON_BLUE_WHEN_SELECTED, true",
			"WHITE_ON_BLUE_WHEN_SELECTED, false" })
	void label_isPaintedAsTheTreeOfTheJdkPaintsIt(Look look, boolean selected) throws Exception
	{
		look.set();

		assertPaintedAsTheTreeOfTheJdk(new NewGenericBaseTreeNodeCellRenderer<>(), selected);
	}

	@ParameterizedTest(name = "selected: {0}")
	@CsvSource({ "true", "false" })
	void label_isPaintedInTheColorsOfALook_thatIsSetAfterTheRendererWasMade(boolean selected)
		throws Exception
	{
		Look.METAL.set();
		NewGenericBaseTreeNodeCellRenderer<String, String> renderer = new NewGenericBaseTreeNodeCellRenderer<>();
		assertPaintedAsTheTreeOfTheJdk(renderer, selected);

		Look.DARK.set();

		assertPaintedAsTheTreeOfTheJdk(renderer, selected);
	}

	@ParameterizedTest(name = "{0}, selected: {1}")
	@CsvSource({ "METAL, true", "METAL, false", "NIMBUS, true", "NIMBUS, false", "DARK, true",
			"DARK, false" })
	void label_ofANodeWithoutAValue_isPaintedAsTheTreeOfTheJdkPaintsIt(Look look, boolean selected)
		throws Exception
	{
		look.set();

		assertPaintedAsTheTreeOfTheJdk(new NewGenericBaseTreeNodeCellRenderer<>(), treeNodeOf(null),
			selected);
	}

	@ParameterizedTest
	@EnumSource(Look.class)
	void label_showsTheBackgroundOfTheTree_whenItIsNotSelected(Look look) throws Exception
	{
		look.set();
		SwingUtilities.invokeAndWait(() -> {
			Map<String, Integer> colors = paintedColors(new NewGenericBaseTreeNodeCellRenderer<>(),
				treeNode(), OTHER_ROW, BACKGROUND_OF_THE_TREE);

			assertTrue(colors.containsKey(hex(BACKGROUND_OF_THE_TREE)), "painted: " + colors);
			assertFalse(colors.containsKey(hex(UIManager.getColor("Tree.textBackground"))),
				"painted: " + colors);
		});
	}

	@Test
	void label_hasTheColorsOfASubclass_whenItNamesItsOwn()
	{
		NewGenericBaseTreeNodeCellRenderer<String, String> renderer = new NewGenericBaseTreeNodeCellRenderer<>()
		{
			@Override
			protected Color getSelectedLabelForeground()
			{
				return Color.ORANGE;
			}

			@Override
			protected Color getLabelForeground()
			{
				return Color.PINK;
			}
		};

		assertEquals(Color.ORANGE, label(renderer, true).getForeground());
		assertEquals(Color.PINK, label(renderer, false).getForeground());
	}

	@Test
	void label_showsTheTextAsItIs_whateverTheTreeMakesOfAValue()
	{
		JTree tree = new JTree()
		{
			@Override
			public String convertValueToText(Object value, boolean selected, boolean expanded,
				boolean leaf, int row, boolean hasFocus)
			{
				return "made by the tree";
			}
		};

		JLabel label = (JLabel)new NewGenericBaseTreeNodeCellRenderer<String, String>()
			.getTreeCellRendererComponent(tree, treeNode(), true, false, true, 0, false);

		assertEquals(TEXT, label.getText());
	}

	@Test
	void label_ofADisabledTree_showsTheIconOfTheNodeAndNotTheOneOfTheLook()
	{
		Icon iconOfTheNode = new ImageIcon(new BufferedImage(31, 7, BufferedImage.TYPE_INT_RGB));
		NewGenericBaseTreeNodeCellRenderer<String, String> renderer = new NewGenericBaseTreeNodeCellRenderer<>()
		{
			@Override
			protected Icon initializeCustomTreeIcon(GenericTreeElement<String> value)
			{
				return iconOfTheNode;
			}
		};
		JTree tree = new JTree();
		tree.setEnabled(false);

		JLabel label = (JLabel)renderer.getTreeCellRendererComponent(tree, treeNode(), false, false,
			true, 0, false);

		assertFalse(label.isEnabled());
		assertEquals(31, label.getDisabledIcon().getIconWidth());
	}

	private static JLabel label(NewGenericBaseTreeNodeCellRenderer<String, String> renderer,
		boolean selected)
	{
		return (JLabel)renderer.getTreeCellRendererComponent(new JTree(), treeNode(), selected,
			false, true, 0, false);
	}

	private static BaseTreeNode<GenericTreeElement<String>, String> treeNode()
	{
		return treeNodeOf(GenericTreeElement.<String> builder().name("name").leaf(true).build());
	}

	private static BaseTreeNode<GenericTreeElement<String>, String> treeNodeOf(
		GenericTreeElement<String> element)
	{
		return BaseTreeNode.<GenericTreeElement<String>, String> builder().value(element)
			.displayValue(TEXT).leaf(true).build();
	}

	private static void assertPaintedAsTheTreeOfTheJdk(
		NewGenericBaseTreeNodeCellRenderer<String, String> renderer, boolean selected)
		throws Exception
	{
		assertPaintedAsTheTreeOfTheJdk(renderer, treeNode(), selected);
	}

	private static void assertPaintedAsTheTreeOfTheJdk(
		NewGenericBaseTreeNodeCellRenderer<String, String> renderer,
		BaseTreeNode<GenericTreeElement<String>, String> node, boolean selected) throws Exception
	{
		int row = selected ? SELECTED_ROW : OTHER_ROW;
		SwingUtilities.invokeAndWait(() -> {
			Map<String, Integer> expected = paintedColors(new DefaultTreeCellRenderer(), TEXT, row,
				null);
			assertTrue(1 < expected.size(), "the tree of the JDK paints a text on a background");
			assertEquals(expected, paintedColors(renderer, node, row, null));
		});
	}

	/**
	 * The colors of the pixels behind the icon of a row, with how often each one is painted, in a
	 * tree with the given background or, for null, with the one of the look and feel
	 */
	private static Map<String, Integer> paintedColors(TreeCellRenderer renderer, Object userObject,
		int row, Color background)
	{
		DefaultMutableTreeNode root = new DefaultMutableTreeNode(userObject);
		root.add(new DefaultMutableTreeNode(userObject));
		root.add(new DefaultMutableTreeNode(userObject));
		JTree tree = new JTree(root);
		tree.setCellRenderer(renderer);
		if (background != null)
		{
			tree.setBackground(background);
		}
		tree.setSize(tree.getPreferredSize());
		tree.setSelectionRow(SELECTED_ROW);
		BufferedImage image = new BufferedImage(tree.getWidth(), tree.getHeight(),
			BufferedImage.TYPE_INT_RGB);
		Graphics2D graphics = image.createGraphics();
		tree.paint(graphics);
		graphics.dispose();

		Rectangle label = tree.getRowBounds(row);
		int iconWidth = new DefaultTreeCellRenderer().getLeafIcon().getIconWidth();
		Map<String, Integer> colors = new TreeMap<>();
		for (int x = label.x + iconWidth; x < label.x + label.width; x++)
		{
			for (int y = label.y; y < label.y + label.height; y++)
			{
				colors.merge(hex(new Color(image.getRGB(x, y))), 1, Integer::sum);
			}
		}
		return colors;
	}

	private static String hex(Color color)
	{
		return String.format("%06x", color.getRGB() & 0xFFFFFF);
	}
}
