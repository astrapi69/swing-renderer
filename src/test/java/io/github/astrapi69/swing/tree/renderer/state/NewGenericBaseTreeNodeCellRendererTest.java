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
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import javax.swing.Icon;
import javax.swing.JLabel;
import javax.swing.JTree;

import org.junit.jupiter.api.Test;

import io.github.astrapi69.gen.tree.BaseTreeNode;
import io.github.astrapi69.swing.renderer.tree.GenericTreeElement;
import io.github.astrapi69.swing.renderer.tree.renderer.state.NewGenericBaseTreeNodeCellRenderer;

/**
 * Pins today's behaviour of {@link NewGenericBaseTreeNodeCellRenderer} for the icon of a tree
 * element: a leaf ignores its icon paths, and a path that names no resource makes the render call
 * throw.
 */
class NewGenericBaseTreeNodeCellRendererTest
{

	private static final String ICON_PATH = "icons/test-icon.png";
	private static final int ICON_WIDTH = 7;
	private static final String SELECTED_ICON_PATH = "icons/test-icon-selected.png";
	private static final int SELECTED_ICON_WIDTH = 9;
	private static final String MISSING_ICON_PATH = "icons/no-such-icon.png";

	private final NewGenericBaseTreeNodeCellRenderer<String, String> renderer = new NewGenericBaseTreeNodeCellRenderer<>();

	private JLabel render(String name, String iconPath, String selectedIconPath, boolean leaf,
		boolean selected)
	{
		GenericTreeElement<String> element = GenericTreeElement.<String> builder().name(name)
			.leaf(leaf).iconPath(iconPath).selectedIconPath(selectedIconPath).build();
		BaseTreeNode<GenericTreeElement<String>, String> treeNode = BaseTreeNode
			.<GenericTreeElement<String>, String> builder().value(element).displayValue("display")
			.leaf(leaf).build();
		return (JLabel)renderer.getTreeCellRendererComponent(new JTree(), treeNode, selected, false,
			leaf, 0, false);
	}

	@Test
	void leafWithIconPath_showsDefaultLeafIcon_notTheIcon()
	{
		assertSame(renderer.getLeafIcon(), render("leaf", ICON_PATH, null, true, false).getIcon());
		assertSame(renderer.getLeafIcon(), render("leaf", ICON_PATH, null, true, true).getIcon());
		assertSame(renderer.getLeafIcon(),
			render("leaf", ICON_PATH, SELECTED_ICON_PATH, true, true).getIcon());
	}

	@Test
	void leafWithoutIconPath_showsDefaultLeafIcon()
	{
		assertSame(renderer.getLeafIcon(), render("leaf", null, null, true, false).getIcon());
	}

	@Test
	void nodeWithIconPath_showsThatIcon()
	{
		Icon icon = render("node", ICON_PATH, null, false, false).getIcon();
		assertEquals(ICON_WIDTH, icon.getIconWidth());
	}

	@Test
	void nodeWithSelectedIconPath_showsSelectedIcon_whenSelected()
	{
		Icon icon = render("node", ICON_PATH, SELECTED_ICON_PATH, false, true).getIcon();
		assertEquals(SELECTED_ICON_WIDTH, icon.getIconWidth());
	}

	@Test
	void pathThatNamesNoResource_throws_forLeafAndNode()
	{
		assertThrows(NullPointerException.class,
			() -> render(null, MISSING_ICON_PATH, null, true, false));
		assertThrows(NullPointerException.class,
			() -> render(null, MISSING_ICON_PATH, null, false, false));
		assertThrows(NullPointerException.class,
			() -> render("node", MISSING_ICON_PATH, MISSING_ICON_PATH, false, true));
		assertThrows(NullPointerException.class,
			() -> render("leaf", ICON_PATH, MISSING_ICON_PATH, true, true));
	}
}
