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

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;

import javax.swing.Icon;
import javax.swing.JLabel;
import javax.swing.JTree;

import org.junit.jupiter.api.Test;

import io.github.astrapi69.gen.tree.BaseTreeNode;
import io.github.astrapi69.swing.renderer.tree.GenericTreeElement;
import io.github.astrapi69.swing.renderer.tree.renderer.state.NewGenericBaseTreeNodeCellRenderer;

/**
 * Tests that {@link NewGenericBaseTreeNodeCellRenderer} shows the icon of a tree element for a leaf
 * as well as for a node, and falls back to the default icon for a path that names no resource.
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
	void leafWithIconPath_showsThatIcon_whenNotSelected()
	{
		Icon icon = render("leaf", ICON_PATH, null, true, false).getIcon();
		assertNotSame(renderer.getLeafIcon(), icon);
		assertEquals(ICON_WIDTH, icon.getIconWidth());
	}

	@Test
	void leafWithIconPath_showsThatIcon_whenSelectedAndNoSelectedIconPath()
	{
		Icon icon = render("leaf", ICON_PATH, null, true, true).getIcon();
		assertEquals(ICON_WIDTH, icon.getIconWidth());
	}

	@Test
	void leafWithSelectedIconPath_showsSelectedIcon_whenSelected()
	{
		Icon icon = render("leaf", ICON_PATH, SELECTED_ICON_PATH, true, true).getIcon();
		assertEquals(SELECTED_ICON_WIDTH, icon.getIconWidth());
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
	void leafWithMissingResource_fallsBackToDefaultLeafIcon_whenNameIsNull()
	{
		JLabel label = assertDoesNotThrow(() -> render(null, MISSING_ICON_PATH, null, true, false));
		assertSame(renderer.getLeafIcon(), label.getIcon());
	}

	@Test
	void nodeWithMissingResource_fallsBackToDefaultOpenIcon_whenNameIsNull()
	{
		JLabel label = assertDoesNotThrow(
			() -> render(null, MISSING_ICON_PATH, null, false, false));
		assertSame(renderer.getOpenIcon(), label.getIcon());
	}

	@Test
	void nodeWithMissingResource_fallsBackToDefaultOpenIcon_whenNameIsSet()
	{
		JLabel label = assertDoesNotThrow(
			() -> render("node", MISSING_ICON_PATH, MISSING_ICON_PATH, false, true));
		assertSame(renderer.getOpenIcon(), label.getIcon());
	}

	@Test
	void leafWithMissingSelectedResource_showsTheIcon_whenSelected()
	{
		Icon icon = render("leaf", ICON_PATH, MISSING_ICON_PATH, true, true).getIcon();
		assertEquals(ICON_WIDTH, icon.getIconWidth());
	}
}
